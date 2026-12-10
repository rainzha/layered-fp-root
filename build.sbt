ThisBuild / scalaVersion := "3.9.0"

lazy val root = rootProject
  .aggregate(domain, application)
  .settings(
    name         := "layered-fp-root",
    publish      := {},
    publishLocal := {}
  )

lazy val domain = project
  .in(file("modules/domain"))

lazy val application = project
  .in(file("modules/application"))
  .dependsOn(domain)
