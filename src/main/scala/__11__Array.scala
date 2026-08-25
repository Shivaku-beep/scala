@main
def arrayExample(): Unit = {

  val fruits = Array("Apple", "Mango", "Orange", "Banana")

  println(fruits)
  println(fruits(0))
  println(fruits(2))
  fruits(1) = "Papaya"
  println(fruits(1))
  println(fruits.mkString(", "))
  println(fruits.map( x =>(x, x.length)).mkString(","))
  println(fruits.filter(x => x.length >5).mkString(","))
  println(fruits.head)
  println(fruits.tail.mkString(","))
  println(fruits.take(3).mkString(","))
  println(fruits.contains("Mango"))
  println(fruits.sorted.mkString(","))
  println(fruits.reverse.mkString(","))

  fruits.foreach(println)
  val numbers =Array(10,20,30,40,50)
  println(numbers.max)
  println(numbers.min)
  println(numbers.sum)
  for ( i <- numbers){
    println(i)
  }
}