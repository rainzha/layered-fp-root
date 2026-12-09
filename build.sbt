scalaVersion := "3.9.0"

lazy val root = rootProject
  .aggregate(domain)
  .settings(
    name := "layered-fp-root",
    publish := {},
    publishLocal := {}
  )

lazy val domain = project
  .in(file("modules/domain"))
  .settings(
    name := "domain",
    scalaVersion := "3.9.0",
    libraryDependencies ++= Seq(
      // 后续MUnit再加
    )
  )
