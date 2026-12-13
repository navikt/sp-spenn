plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spenn.ApplicationKt"
}

dependencies {
    implementation(libs.rapids.and.rivers)
    implementation(libs.tbd.libs.azure)
    implementation(libs.jackson.module.kotlin)
    implementation(libs.tbd.libs.retry)

    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(libs.tbd.libs.mock.http.client)
    testImplementation(libs.mockk)
}
