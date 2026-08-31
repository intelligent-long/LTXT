plugins {
    id("java")
}

group = "com.longx.intelligent.lib.ltxt"
version = "1.0"
val manualBuildTime = "2026 年 9 月 1 日"

val generatedSourcesDir = layout.projectDirectory.dir("src/main/java")

val generateBuildInfoTask = tasks.register("generateBuildInfo") {
    inputs.property("version", project.version.toString())
    inputs.property("buildTime", manualBuildTime)
    outputs.dir(generatedSourcesDir)
    doLast {
        val outDir = generatedSourcesDir.asFile
        val packageDir = File(outDir, "com/longx/intelligent/lib/ltxt/_build")
        if (!packageDir.exists()) {
            packageDir.mkdirs()
        }
        File(packageDir, "BuildInfo.java").writeText("""
            package com.longx.intelligent.lib.ltxt._build;

            public class BuildInfo {
                public static final String VERSION = "${project.version}";
                public static final String BUILD_TIME = "$manualBuildTime";
            }
        """.trimIndent())
    }
}

tasks.compileJava {
    dependsOn(generateBuildInfoTask)
}

repositories {
    maven {
        name = "central-aliyun"
        url = uri("https://maven.aliyun.com/repository/central")
    }
    maven {
        name = "jcenter-central-aliyun"
        url = uri("https://maven.aliyun.com/repository/public")
    }
    maven {
        name = "google-aliyun"
        url = uri("https://maven.aliyun.com/repository/google")
    }
    mavenCentral()
    maven {
        name = "JetBrainsReleases"
        url = uri("https://www.jetbrains.com/intellij-repository/releases")
    }
    maven("https://cache-redirector.jetbrains.com/intellij-dependencies")
}

tasks.test {
    useJUnitPlatform()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}