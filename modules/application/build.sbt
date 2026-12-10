name := "application"

libraryDependencies ++= Seq(
  "dev.zio" %% "zio"          % "2.1.27",
  "dev.zio" %% "zio-test"     % "2.1.27" % Test,
  "dev.zio" %% "zio-test-sbt" % "2.1.27" % Test
)
