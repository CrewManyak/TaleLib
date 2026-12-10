plugins {
    id("net.fabricmc.fabric-loom-remap") version "1.14-SNAPSHOT"
    id("io.freefair.lombok") version "9.1.0"

    id("maven-publish")
}

version = "${project.property("mod_version")}+${project.property("minecraft_version")}${getVersionMetadata()}"
group = project.property("maven_group") as String

val archiveName = project.property("archives_base_name") as String

repositories {
    maven {
        url = uri(rootProject.file("../talelib-maven"))
    }
    maven {
        url = uri("https://maven.terraformersmc.com/releases/")
    }
}

dependencies {
    // To change the versions see the gradle.properties file
    minecraft("com.mojang:minecraft:${project.property("minecraft_version")}")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")

    include(implementation("com.moandjiezana.toml:toml4j:${project.property("toml4j_version")}")!!)

    include(modImplementation(fabricApi.module("fabric-resource-loader-v1", project.property("fabric_version") as String))!!)
    include(modImplementation(fabricApi.module("fabric-command-api-v2", project.property("fabric_version") as String))!!)
    include(modImplementation(fabricApi.module("fabric-key-binding-api-v1", project.property("fabric_version") as String))!!)

    // optional deps
    modCompileOnly("com.terraformersmc:modmenu:${project.property("modmenu_version")}")
}

base {
    archivesName = archiveName
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21

    withSourcesJar()
    withJavadocJar()
}

tasks.processResources {
    inputs.property("version", version)
    filteringCharset = "UTF-8"

    filesMatching("fabric.mod.json") {
        expand("version" to version)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.jar {
    from("LICENSE") {
        rename { "${it}_${archiveName}" }
    }
}

tasks.javadoc {
    exclude(
        "net/xtale/talelib/config/impl/TalelibConfig.java",
        "net/xtale/talelib/config/option/widget/TextInputWidget.java",
        "net/xtale/talelib/mixin/*"
    )
}

publishing {
    publications {
        register<MavenPublication>("mavenJava") {
            artifactId = "talelib"
            from(components.getByName("java"))
        }
    }

    repositories {
        maven {
            name = "TaleLibWorkspace"
            url = uri(rootProject.file("../talelib-maven"))
        }
    }
}

var releaseType = "release"
if (version.toString().contains("alpha")) releaseType = "alpha"
else if (version.toString().contains("beta")) releaseType = "beta"

fun getVersionMetadata(): String {
    if (System.getenv().containsKey("PUBLISH_RELEASE")) return ""

    val buildId = System.getenv("GITHUB_RUN_NUMBER")

    // CI builds only
    return if (buildId != null) {
        "-build.${buildId}"
    } else {
        "-local"
    }
}
