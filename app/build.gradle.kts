plugins {
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.fusesource.jansi:jansi:2.4.0")
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.9.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.9.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass.set("ru.university.lab2.App")
}

tasks.register("myTask") {
    doLast {
        println("This is my custom Gradle task!")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
