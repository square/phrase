plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.vanniktech.publish)
  checkstyle
}

android {
  namespace = "com.squareup.phrase"
  compileSdk = 35

  defaultConfig {
    minSdk = 11
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
}

dependencies {
  implementation(libs.androidx.annotation)

  testImplementation(libs.junit)
  testImplementation(libs.fest.assert)
  testImplementation(libs.robolectric)
}

checkstyle {
  configFile = file("checkstyle.xml")
  isIgnoreFailures = true
  isShowViolations = false
  configProperties = mapOf(
    "checkstyle.suppressions.file" to file("checkstyle-suppressions.xml")
  )
}

tasks.register<Checkstyle>("checkstyle") {
  configFile = file("checkstyle.xml")
  source("src/main/java")
  isIgnoreFailures = false
  isShowViolations = true
  include("**/*.java")
  exclude("**/gen/**")
  classpath = files()
}

tasks.register("printVersion") {
  doLast {
    println(project.property("VERSION_NAME"))
  }
}
