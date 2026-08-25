@main
def UdfExample():Unit={
//  def greet(a:String):Unit={
//    println(s"$a shiva")
//  }
//
//  greet("hello")
//  greet("HI")


//  def add(a: Int, b: Int): Int = {
//    a + b
//  }

//  println(add(10, 20))
//  def sumList(nums:List[Int]):Int={
//    nums.sum
//  }
//  println(sumList(List(10,20,30,40,50)))
//
//
    def varNumarg(num:Int*): Unit={
      var count=0
      for (i <- num){
        count = count + i
      }
      println(count)
    }
    varNumarg(10,20,30,40,50)
}




