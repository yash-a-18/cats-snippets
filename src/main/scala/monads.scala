package monadExample

// A Monad is like having a magical backpack.
// Whatever you take out of it still comes wrapped in a backpack.

// Analogy:
// You get a candy inside a bag. When you open it, the candy is still in another small bag. 
// The Monad helps you open it properly.

//flatMap is the magic that helps you with the nested bags.

import cats.implicits.*

def firstExample(text: String): Unit = 
    val bag = Option(5)

    // flatMap knows how to handle the nested bags
    val biggerBag = bag.flatMap(x => Some(x + 10))
    // Some(15)
    println(s"$text: $biggerBag")