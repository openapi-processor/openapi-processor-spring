import org.gradle.accessors.dm.LibrariesForBuild

plugins {
    jacoco
    id("org.barfuin.gradle.jacocolog")
}

// see buildSrc/build.gradle.kts
val build = the<LibrariesForBuild>()

jacoco {
    toolVersion = build.versions.jacoco.get()
}

tasks.named<JacocoReport>("jacocoTestReport") {
    reports {
        xml.required.set(true)
        csv.required.set(false)
        html.required.set(false)
        //html.outputLocation.set(layout.buildDirectory.dir("jacocoHtml"))
    }
}
