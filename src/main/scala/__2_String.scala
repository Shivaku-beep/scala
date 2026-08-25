@main
def Strings():Unit={
  val st="scala programming language"
  println(st(0))
  println(st.slice(0,4))
  println(st.length)
  println(st.toUpperCase())
  println(st.toLowerCase())
  println(st.substring(4,9))
  val words:Array[String]=st.split(" ")
  println(words.mkString(","))
  println(st.replace("scala","python"))
  
}