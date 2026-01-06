import scala.io.StdIn
import scala.util.control.Breaks._
object assignment3 {
  def main(args: Array[String]): Unit = {
    //5.Print numbers from 1 to 10, skip 5 and 6.
    for (i <-1 to 10){
      if(i==5 || i==6) {
      }
      else {
        println(i)
      }
    }
  }
}
