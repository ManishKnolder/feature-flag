ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.13.5"

lazy val root = (project in file("."))
  .settings(
    name := "feature-flag-scala"
  )

libraryDependencies += "com.typesafe" % "config" % "1.4.3"
