// Scala 3 集合方法示例
@main
def main(): Unit =
  val nums = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

  // map: 转换每个元素
  println(s"map(_ * 2): ${nums.map(_ * 2)}")

  // filter: 过滤元素
  println(s"filter(_ > 5): ${nums.filter(_ > 5)}")

  // flatMap: 扁平化
  println(s"flatMap(n => List(n, n*2)): ${nums.flatMap(n => List(n, n*2))}")

  // fold/reduce: 归约
  println(s"sum (reduce): ${nums.reduce(_ + _)}")
  println(s"product (fold): ${nums.fold(1)(_ * _)}")

  // partition/splitAt: 分割
  val (evens, odds) = nums.partition(_ % 2 == 0)
  println(s"evens: $evens, odds: $odds")

  // groupBy: 分组
  val grouped = nums.groupBy(n => n % 3)
  println(s"groupBy(_ % 3): $grouped")

  // find/first/last
  println(s"find(_ > 5): ${nums.find(_ > 5)}")

  // takeWhile/dropWhile
  println(s"takeWhile(_ < 5): ${nums.takeWhile(_ < 5)}")
  println(s"dropWhile(_ < 5): ${nums.dropWhile(_ < 5)}")

  // 链式操作
  val result = nums
    .filter(_ % 2 == 0)
    .map(_ * 2)
    .take(3)
  println(s"链式操作: $result")

  // zip/zipWithIndex
  val zipped = List("a", "b", "c").zipWithIndex
  println(s"zipWithIndex: $zipped")

  // distinct/unique
  println(s"distinct: ${List(1, 2, 2, 3, 3, 3).distinct}")

  // 集合之间的操作
  val a = Set(1, 2, 3)
  val b = Set(2, 3, 4)
  println(s"union: ${a | b}")
  println(s"intersect: ${a & b}")
  println(s"diff: ${a - b}")

// ==================== 不可变集合示例 ====================
@main
def immutableDemo(): Unit =
  // Vector: 随机访问高效
  val vector = Vector(1, 2, 3, 4, 5)
  println(s"Vector(3): ${vector(3)}")

  // Set: 无序不重复
  val set = Set(1, 2, 2, 3)
  println(s"Set: $set")

  // Map: 键值对
  val map = Map("a" -> 1, "b" -> 2)
  println(s"Map: $map")
  println(s"Map get 'a': ${map.get("a")}")

  // Seq: 有序序列
  val seq = Seq(1, 2, 3)
  println(s"Seq: $seq")

  // 集合字面量
  val list = List(1, 2, 3)
  val vector2 = Vector(1, 2, 3)
  val set2 = Set(1, 2, 3)
  val map2 = Map("a" -> 1, "b" -> 2)
