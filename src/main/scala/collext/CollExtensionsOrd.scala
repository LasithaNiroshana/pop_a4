package collext

import java.util.{Collection, Comparator, SortedSet, TreeSet}

// TODO: Task 4.3. Extension methods for Collection[E] using Ord type class 

extension[E](coll: Collection[E]) {
 
  def minOrd[O](orderedBy: E => O)(using ord: Ord[O]): Option[E] = ???

  def maxOrd[O](orderedBy: E => O)(using ord: Ord[O]): Option[E] = ???

  def toOrdSet[O](orderedBy: E => O)(using ord: Ord[O]) : SortedSet[E] = ???

}
