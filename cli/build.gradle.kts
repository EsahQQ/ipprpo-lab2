plugins {
    application
}
repositories {
    mavenCentral()
}
dependencies {
    implementation(project(":core"))
    implementation("org.fusesource.jansi:jansi:2.4.0")
}
application {
    mainClass.set("ru.university.lab2.cli.App")
}