// Patched versions of libraries that the Android build tooling pulls in.
// Build-time only: none of these reach the published library. Drop each one once the tools ship a fixed version.
buildscript {
    val patchedBuildLibraries = listOf(
        "com.google.guava:guava:33.7.2-jre",
        "org.apache.commons:commons-lang3:3.22.0",
        "org.apache.httpcomponents:httpclient:4.5.14",
        "org.bitbucket.b_c:jose4j:0.9.7",
        "org.bouncycastle:bcpkix-jdk18on:1.87",
        "org.bouncycastle:bcprov-jdk18on:1.87",
        "org.bouncycastle:bcutil-jdk18on:1.87",
        "org.jdom:jdom2:2.0.6.1",
    )
    extra.set("patchedBuildLibraries", patchedBuildLibraries)
    dependencies {
        constraints {
            patchedBuildLibraries.forEach { classpath(it) }
        }
    }
}

plugins {
    id("com.android.application") version "9.5.3" apply false
    id("com.android.library") version "9.5.3" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.4.21" apply false
    id("com.google.devtools.ksp") version "2.3.16" apply false
    id("com.vanniktech.maven.publish") version "0.37.0" apply false
}

allprojects {
    group = "com.xrayradar"
    version = "0.3.1"
}

// Lint and KSP resolve their own classpaths in each module, which the buildscript constraints don't cover.
@Suppress("UNCHECKED_CAST")
val patchedBuildLibraries = extra["patchedBuildLibraries"] as List<String>
subprojects {
    configurations
        .matching { it.name == "androidLintTool" || it.name.matches(Regex("(?i).*ksp.*Classpath")) }
        .configureEach {
            patchedBuildLibraries.forEach {
                dependencyConstraints.add(project.dependencies.constraints.create(it))
            }
        }
}
