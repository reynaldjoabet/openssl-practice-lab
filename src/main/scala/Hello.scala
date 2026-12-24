import java.nio.charset.StandardCharsets
import java.security.spec.AlgorithmParameterSpec
import javax.crypto.KDF
import javax.crypto.SecretKey
import javax.crypto.spec.HKDFParameterSpec

object Hello extends Greeting {
  def main(args: Array[String]): Unit = {
    println(greeting)
  }
}

trait Greeting {
  lazy val greeting: String = "hello"

  val salt: Array[Byte] = Array.emptyByteArray
  val ikm: String = "input keying material"
  val info: Array[Byte] = Array.emptyByteArray

  // HKDF (RFC 5869): extract a pseudorandom key from the input keying material, then expand it to 32 bytes.
  val kdfHkdf: KDF = KDF.getInstance("HKDF-SHA256")
  val derivationSpec: AlgorithmParameterSpec =
    HKDFParameterSpec
      .ofExtract()
      .addIKM(ikm.getBytes(StandardCharsets.UTF_8))
      .addSalt(salt)
      .thenExpand(info, 32)
  val sKey: SecretKey = kdfHkdf.deriveKey("AES", derivationSpec)

  // Extract only: two pieces of input keying material, concatenated in order.
  val label: Array[Byte] = Array.emptyByteArray
  val derivationSpec2: AlgorithmParameterSpec =
    HKDFParameterSpec
      .ofExtract()
      .addIKM(label)
      .addIKM(ikm.getBytes(StandardCharsets.UTF_8))
      .addSalt(salt)
      .extractOnly()
}
