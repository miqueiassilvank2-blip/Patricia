pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS); repositories { google(); mavenCentral() } }
rootProject.name = "PatriciaOEX"
include(":app", ":chessEngineSupportLibrary")
project(":chessEngineSupportLibrary").projectDir = file("ChessEngineSupportLibrary/chessEngineSupportLibrary")
