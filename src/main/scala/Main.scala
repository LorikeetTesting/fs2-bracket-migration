import fs2._
import cats.effect.IO

object Example {

  // Simple bracket: open a resource, use it, then release it
  val simple: Stream[IO, String] =
    Stream.bracket(IO(println("acquire")))(
      _ => Stream.emit("hello"),
      _ => IO(println("release"))
    )

  // Bracket where the use produces a stream of ints
  val withInts: Stream[IO, Int] =
    Stream.bracket(IO(42))(
      r => Stream.emits(List(r, r + 1, r + 2)),
      r => IO(println(s"releasing $r"))
    )

  // Bracket with named functions rather than inline lambdas
  def acquire: IO[Int]             = IO(println("open")).map(_ => 99)
  def use(r: Int): Stream[IO, Int] = Stream.emit(r)
  def release(r: Int): IO[Unit]    = IO(println(s"close $r"))

  val withNamedFunctions: Stream[IO, Int] =
    Stream.bracket(acquire)(use, release)

}
