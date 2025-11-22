package semigroupExample

// A Semigroup is a rule for combining things.

// Analogy:
// You have two piles of Lego bricks. Semigroup says you can join them into one bigger pile.

// combine is the magic that helps you join the piles.

import cats.Semigroup
import cats.implicits.*

def firstExample(text: String): Unit =
    val result = Semigroup[Int].combine(2, 3) // 5
    println(s"$text: $result")