@main
def Tuple_example():Unit={
  val person =("alice",30,"engineer")
  println(person._1)
  println(person._2)
  println(person._3)
  //using product element
  println(person.productElement(0))
  println(person.productArity)
  println(person.productElementName(2))
  person.productIterator.foreach(println)
}