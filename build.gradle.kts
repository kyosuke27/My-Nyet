plugins {
    kotlin("jvm") version "2.0.21" // 手元の Kotlin に合わせて OK
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("MainKt")
}
