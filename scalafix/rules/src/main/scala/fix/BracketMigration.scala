package fix

import scalafix.v1._
import scala.meta._

class BracketMigration extends SemanticRule("BracketMigration") {

  private val bracketMatcher =
    SymbolMatcher.normalized("fs2/Stream.bracket.")

  override def fix(implicit doc: SemanticDocument): Patch =
    doc.tree.collect {
      case t @ Term.Apply(
            Term.Apply(Term.Select(_, method), List(_)),
            List(_, _)
          ) if bracketMatcher.matches(method) =>
        rewriteBracket(t)
    }.asPatch

  private def rewriteBracket(
      t: Term.Apply
  )(implicit doc: SemanticDocument): Patch =
    t match {
      case Term.Apply(
            inner @ Term.Apply(sel @ Term.Select(_, method), List(acquire)),
            List(use, release)
          ) if bracketMatcher.matches(method) =>
        val newTree =
          Term.Apply(
            Term.Select(
              Term.Apply(inner, List(release)),
              Term.Name("flatMap")
            ),
            List(use)
          )
        Patch.replaceTree(t, newTree.syntax)
      case _ => Patch.empty
    }
}
