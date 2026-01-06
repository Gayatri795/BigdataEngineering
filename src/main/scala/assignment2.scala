import scala.io.StdIn
object assignment2 {
  def main(args: Array[String]): Unit = {
    //10.Print Even Numbers: 350 to 500 Output all even numbers in this range.
    var num3 = 350
    while (num3 <= 500) {
      if (num3 % 2 == 0) {
        println(s"$num3")
      }
      num3 += 1
    }
  }
}