import scala.annotation.tailrec

final case class TcpSegment(sequence: Long, payload: String) derives CanEqual

final case class TcpState(
    rcvNxt: Long,
    delivered: Vector[String],
    duplicateAcks: Vector[Long]
) derives CanEqual

final case class SendWindow(sndUna: Long, size: Long) derives CanEqual {
  require(size >= 0, "window size must be non-negative")

  def contains(sequence: Long): Boolean =
    sequence >= sndUna && sequence < sndUna + size
}

/** A small sequence-space model of the TCP receive-side mechanisms.
  *
  * Immutable: `receive` returns the receiver after the segment has arrived, so
  * a run of arrivals is a chain of calls. Segments that arrive ahead of
  * `rcvNxt` wait in `pending` until the gap before them is filled.
  */
final case class TcpReceiver private (
    state: TcpState,
    pending: Map[Long, TcpSegment]
) {

  def receive(segment: TcpSegment): TcpReceiver = {
    if (segment.sequence < state.rcvNxt) {
      // Already delivered: a retransmission, dropped.
      this
    } else if (segment.sequence > state.rcvNxt) {
      // A gap: keep the segment and acknowledge rcvNxt again.
      TcpReceiver(
        state.copy(duplicateAcks = state.duplicateAcks :+ state.rcvNxt),
        pending.updated(segment.sequence, segment)
      )
    } else {
      TcpReceiver.drain(TcpReceiver.deliver(state, segment), pending)
    }
  }
}

object TcpReceiver {
  def apply(initialRcvNxt: Long): TcpReceiver = {
    require(initialRcvNxt >= 0, "initial receive sequence must be non-negative")
    TcpReceiver(TcpState(initialRcvNxt, Vector.empty, Vector.empty), Map.empty)
  }

  private def deliver(state: TcpState, segment: TcpSegment): TcpState =
    state.copy(
      rcvNxt = state.rcvNxt + segment.payload.length,
      delivered = state.delivered :+ segment.payload
    )

  /** Delivers every pending segment that now starts exactly at `rcvNxt`. A
    * loop, so a long run can't overflow the stack.
    */
  @tailrec
  private def drain(
      state: TcpState,
      pending: Map[Long, TcpSegment]
  ): TcpReceiver =
    pending.get(state.rcvNxt) match {
      case Some(next) => drain(deliver(state, next), pending - state.rcvNxt)
      case None       => TcpReceiver(state, pending)
    }
}

final case class TcpSender(
    window: SendWindow,
    fastRetransmitThreshold: Int = 3
) {
  require(
    fastRetransmitThreshold > 0,
    "fast retransmit threshold must be positive"
  )

  def canSend(sequence: Long): Boolean = window.contains(sequence)

  /** The lowest acknowledgement number repeated at least
    * `fastRetransmitThreshold` times, if any.
    */
  def fastRetransmit(acknowledgements: Seq[Long]): Option[Long] =
    acknowledgements
      .groupBy(identity)
      .collect {
        case (ack, values) if values.size >= fastRetransmitThreshold => ack
      }
      .minOption
}
