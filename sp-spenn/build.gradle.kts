plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spenn.ApplicationKt"
}

dependencies {
    api(libs.flyway.database.postgresql)

    implementation(libs.rapids.and.rivers)
    implementation(libs.hikaricp)
    implementation(libs.postgresql)
    implementation(libs.kotliquery)

    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(libs.tbd.libs.postgres.testdatabaser)
    testImplementation(libs.mockk)
}
