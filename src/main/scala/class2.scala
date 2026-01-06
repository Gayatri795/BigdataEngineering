import scala.io.StdIn

object class2 {
  def main(args: Array[String]): Unit = {
    println("enter first no a. :")
    val a=StdIn.readInt()
    println("enter second no b. :")
    val b=StdIn.readInt()
    println("enter third no c. :")
    val c=StdIn.readInt()

    //if else condition
    if(a>=20){
      println("eligible for driving licence")
    }
    else {
      println("not eligible")
    }

    //if-elseif-else
    if (a<b){
      //nested
      if (a>c){
        println("a is greater then c")
      }
      else {
        println("sorry")
      }
    }
    else if (b>c){
      println("b is greater then c")
    }
    else {
      println("c is greater then a")
    }
//case statement
    println("enter char. ")
    val p=StdIn.readLine()
    p match {
      case "bigdata" => println (s"enter course is $p")
      case "python" => println(s"enter course is $p")
      case "scala" => println(s"enter course is $p")
      case _ =>{
        println("entered something wrong")
      }
    }
    println("enter no. ")
    val k = StdIn.readInt()
    k match {
      case 90 => println(s"enter no is $k")
      case 80 => println(s"enter no is $k")
      case 70 => println(s"enter no is $k")
      case 60 => println(s"enter no is $k")
      case _ => {
        println("entered something wrong")
      }
    }
    val arr=Array(9,8,6,5,4,3)
    println(arr.contains(5))
    val list=arr.toList
    println(list)
    println(arr.reverse.mkString(","))
  }
}
