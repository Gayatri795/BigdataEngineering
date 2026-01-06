import scala.collection.mutable.{ArrayBuffer, Set}
object class1 {
  println("hello")
  def main(args: Array[String]): Unit = {
//    var b=2
//    b=9 //allow
//    val a: Int =4 //a=8 not allow
//    val name="gayatri"
//    val n:String ="ABC"
//    println(name+n)
//    val m: Double=50.00
//    val x:Float=5000.0f
//    val v:Boolean=true
//    println(v.getClass)
//    var y:Any=5
//    println(y.getClass)
//    y=88
//    y=9.0
//    println(y)
//    println(m)
//    println(n)
//    println(x)
//    println(v)
//    //comparision operators ==,!=,<,>,<=.=
//    val c=30
//    val c1=70
//    val c2=100
//    println(c==c1)
//    println(c!=c1)
//    println(c>c1)
//    println(c<c1)
//    println(c>=c1)
//    println(c<=c1)
//    //logical operators &&,||,!
//    println((c<c1) && (c1<c2))
//    println((c<c1) && (c>c2))
//    println((c==c1) || (c<c2))
//    println(!(c<c1))
//    //arithmetic operators +,-,*,/,%
//    println(c+c1+c2)
//    println(c-c1-c2)
//    println(c*c1*c2)
//    println(c/c1/c2)
//    println(c%c1%c2)
//    print(c+c1)

    //bitwise operators &,|,^  256 128 64 32 16 8 4 2 1
//    val a1=80 //001010000
//    val a2=90 //001011010
//    println(a1&a2) //80
//    println(a1|a2) //90
//    println(a1^a2) //10

    //type conversion(method)
//    val u:Int=55
//    println(u.getClass)
//    val u1=u.toString
//    println(u1.getClass)
//    val u2=u.toByte
//    println(u2.getClass)
//    val u3=u.toDouble
//    println(u3.getClass)

//    val unique = Set(10, 20, 30, 10, 40, 50)
//    println(System.identityHashCode(unique))
//    unique+=60
//    println(unique)
//
//    val cities =Set("Delhi", "Mumbai", "Chennai", "Kolkata", "Delhi")
//    cities += "pune"
//    println(cities)
//
//    val currentCities = Set("Delhi", "Mumbai", "Chennai")
//    val updatedCities = currentCities - "Mumbai"
//    val up = updatedCities + "Pune"
//    println(up)
//
//    val set1=Set("spark","bigdata","apple","gayatri")
//    set1 ++= Set("banana","khadgi")
//    println(set1)
//    val set2=Set("spark","bigdata","banana")
//    val set3= set1 ++ set2 //val set3= set1 union set2
//    val subset1 = set2 subsetOf(set1)
//    val  set5= set2 -- set1 //val  set5= set2 diff set1
//    val set6=set1 & set2 //val set6=set1 intersect set2
//    println("union"+set3)
//    println(subset1)
//    println(set5)
//    println(set6)
//    val city=Set("nagpur","mumbai","delhi","pune","chennai","darjeeling")
//    val fcity=city.filter(el=>el.startsWith("d"))
//    val uppercity=city.map(t=>t.toUpperCase)
//    val setlist=city.toList
//    println(setlist)
//    println(uppercity)
//    println(fcity)
//    val num=Set(5,10,15,20,25,30,35,40,45,50,55,60,65,70,75,80,85,90,95,100)
//    val num1=num.filter(e=>e %4==0)
//    val num2=num.map(x=>x * 2)
//    val setarray=num.toArray
//    println(setarray.mkString(","))
//    println(num2)
//    println(num1)
//
//    val marks = Set(10,20,30,40,50)
//    var sum=0
//    for(mark <- marks){
//      sum+=mark
//    }
//    println(sum)
//
//    val marks1 =Set(35,70,91,60,32,22,12,11)
//    var even =0
//    var odd =0
//    for(mark1 <- marks1){
//      if(mark1 % 2 ==0) {
//        even+=mark1
//      } else
//        odd+=mark1
//    }
//    println(even + odd)
//
//    val marks2 = Set(10,85,60,50,90,5,100)
//    var min = marks2.head //10
//    for (mark1 <- marks2) {
//      if (mark1 < min) {
//        min = mark1
//      }
//    }
//    println(min)
//
//    val m=List(23,56,78,90,87,67,56)
//    for (i <- m.length -1 to 0 by -1){
//      print(m(i) + " ")
//    }
//     println()
//
//    val arr = List(70, 85, 60, 50, 90, 95, 70)
//    println(arr.distinct)
//       val duplicates = arr.diff(arr.distinct)
//      println("Duplicates: " + duplicates)
//
//    val uniqueElements =
//      arr.foldLeft(List[Int]()) { (x, y) =>
//        if (x.contains(y)) x else x :+ y
//      }
//    println("Unique elements : " + uniqueElements)
//
//    val empty = Set[Int]()
//    for (a <- arr){
//      if(empty.contains(a)) println(a)
//      else empty+=a
//    }
//    println(empty)
//    var arr1=ArrayBuffer[Int](20,30,40,50,60)
//    arr1 -=40
//    println(arr1.mkString(" , "))
//    println(arr1.reduce((a,b)=>a+b))

//    val person = ("Raj", 28, "Bangalore", true)
//    val name = person._1  // Access first element
//    val age = person._2   // Access second element
//    val city = person._3  // Access third element
//    println(s"Name: $name, Age: $age, City: $city")
//
//    println(person.productElement(0))
//    println(person.productElement(1))
//    println(person.productElement(2))
//    println(person.productElement(3))
//
//    val arr = Array("Big Data", 2025, 99.99)
//    arr.foreach(println)

    val tuple4 = Tuple1(10, "Spark", 3)
    println(tuple4.canEqual(Tuple1(1, "Scala", true))) // Output: true
    println(tuple4.canEqual((1))) // Output: false

  }
  }