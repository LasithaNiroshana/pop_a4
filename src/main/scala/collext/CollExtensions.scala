package collext

import java.util
import java.util.*

// TODO: Task 4.1. Extension methods for Collection[E]

extension [E](coll: Collection[E]) {

  def toList: List[E] = ???

  def toSet: Set[E] = ???

  def map[R](mapper: E => R): List[R] = ???

  def filter(predicate: E => Boolean): List[E] = ???

  def toMap[K, V](keyMapper: E => K, valMapper: E => V): Map[K, V] = ???
}
