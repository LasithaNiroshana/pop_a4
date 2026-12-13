package collext

trait Ord[T] {
  def compare(x: T, y: T) : Int
  def lt(x: T, y: T) : Boolean = compare(x, y) < 0
  def gt(x: T, y: T) : Boolean = compare(x, y) > 0
  def leqt(x: T, y: T) : Boolean = compare(x, y) <= 0
  def geqt(x: T, y: T) : Boolean = compare(x, y) >= 0
}

object Ord {
  given intOrd : Ord[Int] = new Ord[Int] {
    override def compare(x: Int, y: Int): Int =
      Integer.compare(x, y)
  }
  given doubleOrd : Ord[Double] = new Ord[Double] {
    override def compare(x: Double, y: Double): Int = java.lang.Double.compare(x, y)

  }
  given stringOrd : Ord[String] = new Ord[String] {
    override def compare(x: String, y: String): Int = x.compareTo(y)
  }
}
