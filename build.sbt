import _root_.scalafix.sbt.{BuildInfo => ScalafixBuildInfo}

val scala212Version = "2.12.21"
scalaVersion := scala212Version

val ScalafixAxis = ComparisonAxis("Scalafix")
val LorikeetAxis = ComparisonAxis("Lorikeet")

lazy val bracket = (projectMatrix in file("."))
  .settings(
    scalaVersion := scala212Version,
    name := "fs2-bracket",
    version := "0.1.0-SNAPSHOT",
    libraryDependencies += "co.fs2" %% "fs2-core" % "0.10.7",
    semanticdbEnabled := true,
    semanticdbVersion := scalafixSemanticdb.revision,
    scalafixCaching := false
  )
  // Local Scalafix Rule Config
  .customRow(
    Seq(scala212Version),
    Seq(ScalafixAxis, VirtualAxis.jvm),
    project =>
      project
        .dependsOn(`scalafix-rules` % ScalafixConfig)
        .settings(
          scalafixScalaBinaryVersion := "2.12",
          scalafixDependencies += "ch.epfl.scala" %% "scalafix-core" % ScalafixBuildInfo.scalafixVersion
        )
  )
  // Lorikeet Rule Config
  .customRow(
    Seq(scala212Version),
    Seq(LorikeetAxis, VirtualAxis.jvm),
    project =>
      project.settings(
        scalafixScalaBinaryVersion := "2.13",
        scalafixDependencies += "ch.epfl.systemf" % "lorikeet_3" % "0.1.0-SNAPSHOT"
      )
  )

lazy val `scalafix-rules` = (project in file("scalafix/rules"))
  .disablePlugins(ScalafixPlugin)
  .settings(
    scalaVersion := scala212Version,
    libraryDependencies += "ch.epfl.scala" %% "scalafix-core" % ScalafixBuildInfo.scalafixVersion
  )
