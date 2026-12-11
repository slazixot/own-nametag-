# Own Name Tag (Fabric, client-side)

Shows YOUR name tag (including server-added icons, e.g. the DonutSMP media icon)
when you are in third person (F5). First person is unchanged.

Target: Minecraft 1.21.4 + Fabric Loader. Client-only, nothing is sent to the server.

## Build
1. Install JDK 21.
2. In this folder run:  `gradle build`  (needs Gradle 8.12+ installed; or open the folder in
   IntelliJ IDEA and run the `build` Gradle task. No wrapper is included.)
3. Your mod is `build/libs/owntag-1.0.0.jar`. Put it in `.minecraft/mods`.
4. You also need Fabric Loader for 1.21.4 installed.

## Other Minecraft versions
Edit `gradle.properties` (minecraft_version, yarn_mappings, loader_version) and the
`"minecraft"` line in `src/main/resources/fabric.mod.json`. Look up matching yarn
versions at https://fabricmc.net/develop. The mixin may need a signature tweak on
very different versions.

## No-install build (GitHub)
1. Make a free account at github.com and create a new repository.
2. Upload everything in this folder, including the hidden `.github` folder
   (drag the folder contents onto the "uploading an existing file" page).
3. Open the repo's **Actions** tab, click the latest "Build mod" run, wait for the green check.
4. Download the **owntag-jar** artifact at the bottom, unzip it, and put `owntag-1.0.0.jar` in your mods folder.
