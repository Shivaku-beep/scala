@main
def HelloWorld (): Unit={
  println("Hello World")

  val age =20  //integer
  println(age)

  var name: String ="Babjee"  //string
  println(name)
  name ="Praveen"
  println(name)
  var gender ="Female" //string
  println(gender)
  println(gender.getClass)

  val pi  =3.47
  println(pi)
  println(pi.getClass)

  val isActive = 10 >20  //boolean
  println(isActive)
  println(isActive.getClass)
  val alpha ='A'
  println(alpha.getClass)
}
