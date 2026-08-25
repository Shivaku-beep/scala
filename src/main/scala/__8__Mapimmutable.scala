@main
def mapexample():Unit={
  val immutablemap=Map("a" -> 1,"b" ->2)
  // immutable("a")=10 // ERROR:cannot modify
  println(immutablemap("a"))
  println(immutablemap("b"))
  println(immutablemap.get("a"))
  println(immutablemap.keys)
  println(immutablemap.values)
  println(immutablemap.getOrElse("c",0))
}