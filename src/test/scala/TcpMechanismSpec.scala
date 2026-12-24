class TcpMechanismSpec extends munit.FunSuite {
  test("orders out-of-order segments by sequence number") {
    val state = TcpReceiver(initialRcvNxt = 100)
      .receive(TcpSegment(104, "efgh"))
      .receive(TcpSegment(100, "abcd"))
      .state

    assertEquals(state.delivered, Vector("abcd", "efgh"))
    assertEquals(state.rcvNxt, 108L)
  }

  test("drops retransmitted segments below rcv_nxt") {
    val state = TcpReceiver(initialRcvNxt = 100)
      .receive(TcpSegment(100, "abcd"))
      .receive(TcpSegment(100, "abcd"))
      .state

    assertEquals(state.delivered, Vector("abcd"))
    assertEquals(state.rcvNxt, 104L)
  }

  test("turns a received gap into a duplicate ACK for rcv_nxt") {
    val state =
      TcpReceiver(initialRcvNxt = 100).receive(TcpSegment(104, "efgh")).state

    assertEquals(state.duplicateAcks, Vector(100L))
    assertEquals(state.rcvNxt, 100L)
  }

  test("delivers a run of buffered segments once the gap is filled") {
    val state = TcpReceiver(initialRcvNxt = 0)
      .receive(TcpSegment(2, "c"))
      .receive(TcpSegment(1, "b"))
      .receive(TcpSegment(3, "d"))
      .receive(TcpSegment(0, "a"))
      .state

    assertEquals(state.delivered, Vector("a", "b", "c", "d"))
    assertEquals(state.rcvNxt, 4L)
    assertEquals(state.duplicateAcks, Vector(0L, 0L, 0L))
  }

  test("delivers a long buffered run without overflowing the stack") {
    val count = 100000
    val buffered =
      (count - 1 to 1 by -1).foldLeft(TcpReceiver(initialRcvNxt = 0)) {
        (receiver, n) =>
          receiver.receive(TcpSegment(n.toLong, "x"))
      }

    assertEquals(
      buffered.receive(TcpSegment(0, "x")).state.rcvNxt,
      count.toLong
    )
  }

  test("fast retransmits after three duplicate ACKs") {
    val sender = TcpSender(SendWindow(sndUna = 1000, size = 500))

    assertEquals(sender.fastRetransmit(Seq(1000L, 1000L, 1000L)), Some(1000L))
  }

  test(
    "does not fast retransmit below the threshold, and picks the lowest ACK above it"
  ) {
    val sender = TcpSender(SendWindow(sndUna = 1000, size = 500))

    assertEquals(sender.fastRetransmit(Seq(1000L, 1000L)), None)
    assertEquals(
      sender.fastRetransmit(Seq(1200L, 1100L, 1200L, 1100L, 1200L, 1100L)),
      Some(1100L)
    )
  }

  test("measures the send window from snd_una") {
    val sender = TcpSender(SendWindow(sndUna = 1000, size = 500))

    assert(sender.canSend(1000))
    assert(sender.canSend(1499))
    assert(!sender.canSend(999))
    assert(!sender.canSend(1500))
  }

  test("accepts injected segments only inside the current window") {
    val window = SendWindow(sndUna = 2000, size = 100)

    assert(window.contains(2000))
    assert(window.contains(2099))
    assert(!window.contains(1999))
    assert(!window.contains(2100))
  }
}
