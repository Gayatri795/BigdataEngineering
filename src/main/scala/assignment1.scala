import scala.io.StdIn
object assignment1 {
    def value9(num1: Int): Boolean = {
      (num1 % 5 == 0) && (num1 % 7 == 0)
    }
    def main(args: Array[String]): Unit = {
      //9.Check if a number is divisible by both 5 and 7.
      println("enter number num1 :")
      val num1 = StdIn.readInt()
      if (value9(num1)) {
        println("divisible by both")
      }
      else {
        println("not divisible by both")
      }
    }
  }
  
