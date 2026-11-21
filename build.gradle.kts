plugins {
  id("java-library")
}

java {
  // LTS versions: 8, 11, 17, 21, 25
  sourceCompatibility = JavaVersion.VERSION_25
}

group = "org.toolforger"
version = "0.9-SNAPSHOT"

repositories {
  mavenCentral()
}

tasks.compileJava {
  options.javaModuleVersion = provider { version as String }
}

// Note that there is a /src/test/ directory, but it only contains just a demo, no actual tests.
