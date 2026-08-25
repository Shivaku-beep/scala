@main
def returnfunction():Unit={
  def createMultiplier(n:Int):(Int,Int)=>Int ={
    (x:Int,y : Int)=> x*n*y
  }
  val mutiply10=createMultiplier(10)
  print(mutiply10(9,8))
}