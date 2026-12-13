
package collext

import java.util.Collection
import java.util.ArrayList
import java.util.HashSet
import java.util.HashMap

trait CollExtensions[E]:

  extension (coll: Collection[E])

    def toList: java.util.List[E]

    def toSet: java.util.Set[E]

    def map[R](mapper: E => R): java.util.List[R]

    def filter(predicate: E => Boolean): java.util.List[E]

    def toMap[K, V](
      keyMapper: E => K,
      valMapper: E => V
    ): java.util.Map[K, V]


object CollExtensions:

  given [E]: CollExtensions[E] with

    extension (coll: Collection[E])

      def toList: java.util.List[E] =
        new ArrayList[E](coll)

      def toSet: java.util.Set[E] =
        new HashSet[E](coll)

      def map[R](mapper: E => R): java.util.List[R] =
        val result = new ArrayList[R]()

        coll.forEach { element =>
          result.add(mapper(element))
        }

        result

      def filter(predicate: E => Boolean): java.util.List[E] =
        val result = new ArrayList[E]()

        coll.forEach { element =>
          if predicate(element) then
            result.add(element)
        }

        result

      def toMap[K, V](
        keyMapper: E => K,
        valMapper: E => V
      ): java.util.Map[K, V] =

        val result = new HashMap[K, V]()

        coll.forEach { element =>
          result.put(
            keyMapper(element),
            valMapper(element)
          )
        }

        result
