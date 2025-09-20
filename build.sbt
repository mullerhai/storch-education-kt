ThisBuild / version := "0.1.0"

ThisBuild / scalaVersion := "3.6.3"


def javaMajorVersion: Int = System.getProperty("java.version").split("\\.").head.toInt
lazy val javaDeepLearningSettings = Seq(
  // JDK17+ https://github.com/apache/spark/blob/v3.5.1/pom.xml#L299-L317
  javaOptions ++= {
    if (javaMajorVersion >= 17)
      Seq(
        "-XX:+IgnoreUnrecognizedVMOptions",
        "--add-modules=jdk.incubator.vector",
        "--add-opens=java.base/java.lang=ALL-UNNAMED",
        "--add-opens=java.base/java.lang.invoke=ALL-UNNAMED",
        "--add-opens=java.base/java.lang.reflect=ALL-UNNAMED",
        "--add-opens=java.base/java.io=ALL-UNNAMED",
        "--add-opens=java.base/java.net=ALL-UNNAMED",
        "--add-opens=java.base/java.nio=ALL-UNNAMED",
        "--add-opens=java.base/java.util=ALL-UNNAMED",
        "--add-opens=java.base/java.util.concurrent=ALL-UNNAMED",
        "--add-opens=java.base/java.util.concurrent.atomic=ALL-UNNAMED",
        "--add-opens=java.base/jdk.internal.ref=ALL-UNNAMED",
        "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED",
        "--add-opens=java.base/sun.nio.cs=ALL-UNNAMED",
        "--add-opens=java.base/sun.security.action=ALL-UNNAMED",
        "--add-opens=java.base/sun.util.calendar=ALL-UNNAMED",
        "-Djdk.reflect.useDirectMethodHandle=false",
        "-Dio.netty.tryReflectionSetAccessible=true"
      )
    else Nil
  }
)
lazy val root = (project in file("."))
  .settings(
    name := "storch-education-kt",
    javaOptions ++= Seq(
      "--add-modules=jdk.incubator.vector",
      "-Dorg.apache.lucene.store.MMapDirectory.enableMemorySegments=false"
    )
  )
libraryDependencies +=   "io.github.mullerhai" % "storch_core_3" % "0.5.3-1.15.2"

libraryDependencies +=  "org.scalameta" %% "munit" % "0.7.29" //% Test
libraryDependencies +=  "org.scalameta" %% "munit-scalacheck" % "0.7.29" // % Test
ThisBuild  / assemblyMergeStrategy := {
  case v if v.contains("main$package$.class") => MergeStrategy.first
  case v if v.contains("main.class")          => MergeStrategy.first
  case v if v.contains("main$package.class")  => MergeStrategy.first
  case v if v.contains("main$package.tasty")  => MergeStrategy.first
  case v if v.contains("main.tasty")          => MergeStrategy.first
  case v if v.contains("module-info.class")   => MergeStrategy.discard
  case v if v.contains("UnusedStub")          => MergeStrategy.first
  case v if v.contains("aopalliance")         => MergeStrategy.first
  case v if v.contains("inject")              => MergeStrategy.first
  case v if v.contains("jline")               => MergeStrategy.discard
  case v if v.contains("scala-asm")           => MergeStrategy.discard
  case v if v.contains("asm")                 => MergeStrategy.discard
  case v if v.contains("scala-compiler")      => MergeStrategy.deduplicate
  case v if v.contains("reflect-config.json") => MergeStrategy.discard
  case v if v.contains("jni-config.json")     => MergeStrategy.discard
  case v if v.contains("git.properties")      => MergeStrategy.discard
  case v if v.contains("reflect.properties")      => MergeStrategy.discard
  case v if v.contains("compiler.properties")      => MergeStrategy.discard
  case v if v.contains("scala-collection-compat.properties")      => MergeStrategy.discard
  case x =>
    val oldStrategy = (assembly / assemblyMergeStrategy).value
    oldStrategy(x)
}