val scala3Version = "3.8.4"

lazy val root = project
  .in(file("."))
  .dependsOn(`scalafix-rules` % ScalafixConfig)
  .settings(
    name := "fs2-bracket",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := "2.12.20",

    libraryDependencies += "co.fs2" %% "fs2-core" % "0.10.7",
    semanticdbEnabled := true,
    semanticdbVersion := scalafixSemanticdb.revision,
    scalafixCaching := false
  )

import _root_.scalafix.sbt.{BuildInfo => ScalafixBuildInfo}

lazy val `scalafix-rules` = (project in file("scalafix/rules"))
  .disablePlugins(ScalafixPlugin)
  .settings(
    libraryDependencies +=
      ("ch.epfl.scala" %% "scalafix-core" % ScalafixBuildInfo.scalafixVersion)
        .cross(CrossVersion.for3Use2_13)
  )