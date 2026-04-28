import org.gradle.internal.impldep.com.google.common.reflect.ClassPath
import org.gradle.kotlin.dsl.provider.inClassPathMode

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

    }

   // ClassPath  ("com.android.tools.build:gradle:8.4.0")


}



rootProject.name = "My ApplicationUrbus"
include(":app")
 