package collext

import java.util.{Collection, SortedSet, TreeSet}

// TODO: Task 4.2. Extension methods for Collection[E] with E being Comparable

extension[E <: Comparable[_ >: E]](coll: Collection[E]) {

  def toSortedSet : SortedSet[E] = ???

  def min : Option[E] = ???

  def max : Option[E] = ???

}
