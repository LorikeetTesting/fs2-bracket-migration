import sbt._

case class ComparisonAxis(customSuffix: String) extends VirtualAxis.WeakAxis {
  override val idSuffix = customSuffix
  override val directorySuffix = customSuffix.toLowerCase
}