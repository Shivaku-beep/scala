@main
def mutableMap(): Unit = {
  import scala.collection.mutable.Map
  val mmap=Map("a" ->10,"b" ->20,"c" ->30)
  println(mmap.getClass)
  mmap.update("a",20)
  println(mmap)
  mmap("b")=30
  println(mmap)
  mmap.remove("a")
  println(mmap)
  for ((k,v) <- mmap){
    println(s"$k:$v")
  }

}