/*
 * Copyright © 2025 Allan Galarza
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */



plugins {
    id("com.galarzaa.library")
    id("com.galarzaa.docs")
    id("com.galarzaa.linting")
    id("com.galarzaa.publish")
    kotlin("plugin.serialization") version libs.versions.kotlin
    id("org.jetbrains.kotlinx.kover")
}

dependencies {
    implementation(libs.jsoup)
    implementation(libs.kotlinx.serialization.json)
    api(libs.kotlinx.datetime)
    testImplementation(libs.bundles.kotest)
}

val sharedFixtures = rootProject.file("test-fixtures/tibia-fixtures/fixtures")

tasks.processTestResources {
    from(sharedFixtures) {
        include("**/*.html")
        into("shared-fixtures")
    }
    doFirst {
        check(sharedFixtures.isDirectory) {
            "Shared test fixtures are missing. Run: git submodule update --init --recursive"
        }
    }
}
