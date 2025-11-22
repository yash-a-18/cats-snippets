import functorExample as fe
import monadExample as me
import semigroupExample as sge
import monoidExample as moe
import applicativeExample as ae
import boundsemilatticeExample as bse

@main def hello(): Unit =
  println("Hello world!")
  println(msg)
  fe.firstExample("Functor Example")
  me.firstExample("Monad Example")
  sge.firstExample("Semigroup Example")
  moe.firstExample("Monoid Example")
  ae.firstExample("Applicative Example")
  bse.firstExample("BoundedSemilattice Set Example")
  bse.secondExample("BoundedSemilattice Max Int Example")
  bse.thirdExample("BoundedSemilattice Min Int Example")

def msg = "I was compiled by Scala 3. :)"
