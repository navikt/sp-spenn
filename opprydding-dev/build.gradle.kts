plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.opprydding.AppKt"
}

dependencies {
    implementation(libs.rapids.and.rivers)
    implementation(libs.cloud.sql.postgres.socket.factory)
    implementation(libs.hikaricp)
    implementation(libs.postgresql)
    implementation(libs.kotliquery)

    testImplementation(project(":sp-spenn"))
    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(libs.tbd.libs.postgres.testdatabaser)
}
