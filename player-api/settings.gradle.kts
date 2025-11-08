rootProject.name = "player-api"

includeBuild("../build-logic")

include("api")

dependencyResolutionManagement {
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}