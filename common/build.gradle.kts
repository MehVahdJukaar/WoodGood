plugins {
    id("com.possible-triangle.common")
}

common {
    //pinned so the build doesn't need to hit maven.neoforged.net to list versions
    neoformVersion = "26.1.2-1"
    accessWidener()
}

val modId: String = property("mod_id").toString()
val modVersion: String = property("mod_version").toString()
tasks.named<Jar>("jar") {
    archiveBaseName.set(modId)
    archiveVersion.set(modVersion)
    archiveClassifier.set("common")
}
tasks.named<Jar>("sourcesJar") {
    from(sourceSets.main.get().allSource)
    archiveBaseName.set(modId)
    archiveVersion.set(modVersion)
    archiveClassifier.set("common-sources")
}

// local dev repos root, only needed when enable_moonlight_test is on
val localReposDir: String? = System.getenv("REPOS21_1")
dependencies {

//!! MOONLIGHT LIB (REQUIRED) --------------------------------------------------------------------------------------- \\

    //- LOCAL
    if (findProperty("enable_moonlight_test").toString().toBoolean()) {
        val repos = requireNotNull(localReposDir) { "enable_moonlight_test is on but the REPOS21_1 env var is not set" }
        modApi(files("$repos/Moonlight/neoforge/build/libs/moonlight-${property("moonlight_testVersion")}-neoforge.jar"))
    }
    //+ MAVEN
    else {
        if (findProperty("maven_backup")?.toString().toBoolean()) modApi("maven.modrinth:moonlight:${property("moonlight_version")}-neoforge")
        else modApi("net.mehvahdjukaar:moonlight-common:${property("moonlight_version")}") { isTransitive = false }
    }
    accessTransformers("net.mehvahdjukaar:moonlight-common:${property("moonlight_version")}")


//!! ============================================= DEPENDENCIES ========================================================
    //+ REQUIRED - The modules access libaries from below
//    modApi("curse.maven:configured-457570:7122913") // v2.6.2 - NOT ADDED YET
    modCompileOnly("curse.maven:framework-549225:7964506") // +Refurbished-Furniture, Mighty-Mail, Backpacked
    modCompileOnly("curse.maven:architectury-api-419699:9111154")
    modCompileOnly("curse.maven:valhelsia-core-416935:7916512") // Valhelsia-Furniture
    modCompileOnly("curse.maven:supermartijn642s-core-lib-454372:9352750") // v1.1.24 | Rechiseled

//    modCompileOnly("org.violetmoon.zeta:Zeta:1.1-40-SNAPSHOT") // Quark - @ DNU - https://maven.blamejared.com/org/violetmoon/zeta/Zeta/
//    modCompileOnly("curse.maven:zeta-968868:7980010") // TEMP BACKUP MAVEN

    // OTHER MAVENs
    modCompileOnly("com.teamresourceful.resourcefullib:resourcefullib-neoforge-26.1:${property("resourcefullib_version")}") // -Chipped, Handcrafted, Cozy, Friends&Foes

//!! ================================================ IMPORTS ==========================================================
    //+ REQUIRED - The modules access libaries from below
    // ~/common/mods LOCAL
//    modCompileOnly("local-dawnoftimebuilder:dawnoftimebuilder-neoforge-1.21.1-1.6.6")
    modCompileOnly("copper-age-common:copperagebackport-neoforge-1.21.1-0.1.4")
//    modCompileOnly("local-bibliocraft_legacy_expanded:bibliocraftfabric-1.1.0") //@ Dont import because it was built with Loom-1.14+

    // MACAW's
//    modCompileOnly("curse.maven:macaws-bridges-351725:5465222")
//    modCompileOnly("curse.maven:macaws-doors-378646:5439190")
//    modCompileOnly("curse.maven:macaws-fences-and-walls-453925:5442197")
//    modCompileOnly("curse.maven:macaws-lights-and-lamps-502372:5473592")
//    modCompileOnly("curse.maven:macaws-paths-and-pavings-629153:5430737")
//    modCompileOnly("curse.maven:macaws-roofs-352039:5554934")
//    modCompileOnly("curse.maven:macaws-trapdoors-400933:5431124")
//    modCompileOnly("curse.maven:macaws-windows-363569:5592083")
//    modCompileOnly("curse.maven:macaws-furniture-359540:7255584")
//    modCompileOnly("curse.maven:macaws-stairs-1119394:5802484") // Not needed

    //+ GENERAL
//    modCompileOnly("curse.maven:another-furniture-610492:7355747")
//    modCompileOnly("curse.maven:architects-palette-433862:6861008") //!! BETA
    modCompileOnly("curse.maven:backpacked-352835:7943167")
//    modCompileOnly("curse.maven:beautiful-campfires-1085950:6162194")
//    modCompileOnly("curse.maven:camp-chair-531744:4579679") //!! 1.20.1
//    modCompileOnly("curse.maven:create-624165:5168511")
//    modCompileOnly("curse.maven:corail-pillar-266228:5669131")
    modCompileOnly("curse.maven:decorative-blocks-reborn-1327768:8959324")
//    modCompileOnly("curse.maven:exlines-bark-carpets-527296:5259192")
//    modCompileOnly("curse.maven:farmersdelight-398521:8083481")
//    modCompileOnly("curse.maven:handcrafted-538214:6330030")
//    modCompileOnly("curse.maven:hearth-and-home-849364:5310272") //!! 1.20.1
//    modCompileOnly("curse.maven:missing-wilds-622590:6302230")
//    modCompileOnly("curse.maven:mighty-mail-902986:6542124")
    modCompileOnly("curse.maven:more-beautiful-torches-860325:8988924") // MonoLib
    modCompileOnly("curse.maven:more-chest-variants-lieonlion-858032:7858207")
//    modCompileOnly("curse.maven:more-crafting-tables-lieonlion-913586:5520190")
    modCompileOnly("curse.maven:refurbished-furniture-897116:7943178") // Framework
    modCompileOnly("curse.maven:rechiseled-558998:8875922") // Fusion, supermartijn642s-[ Config-Lib, Core-Lib ]
    modCompileOnly("curse.maven:storage-drawers-223852:8915908") // 1.21.1-13.11.4 NeoForge
//    modCompileOnly("curse.maven:table-top-craft-467136:5318681") //!! 1.20.1
//    modCompileOnly("curse.maven:twigs-496913:8191595")
//    modCompileOnly("curse.maven:unusual-furniture-1278034:9372047") // 2.0.2 NeoForge
//    modCompileOnly("curse.maven:valhelsia-furniture-694349:6341023")
//    modCompileOnly("curse.maven:villagersplus-forge-817272:4996995") //!! 1.20.1

    //+ SPECIAL - For Mixins
//    modCompileOnly("curse.maven:sleep-tight-817564:9434225")

    //+ OTHER MAVENS
//    modCompileOnly("earth.terrarium.chipped:chipped-neoforge-${property("minecraft_version")}:4.0.2") //INCLUDED: Athena, Resourceful-Lib, REQUIRED: +Bytecodecs

}

tasks.named("copyAccessTransformersPublications") {
    dependsOn(":common:transformAccessWidener")
}
