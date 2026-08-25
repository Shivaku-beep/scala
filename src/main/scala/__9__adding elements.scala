@main
def addingElements(): Unit = {
  val map=Map("a" -> 1,"b" -> 2)
  val map1=map+("c" -> 3)
  println(map1)
  val map2=map+("c" ->3,"d" ->4)
  println(map2)
  val map3=map++Map("c" ->3,"d" ->4)
  println(map3)
  val map4=map+("a" ->10)
  println(map4)
  val map5=map.updated("a",10)
  val map6=map -("a")
  println(map6)
}