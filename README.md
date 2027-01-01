# Sentry Void

Client-side Fabric mod for Minecraft Java 26.4.1.

## Features
- Press **B** to toggle Void mode.
- Void mode enables flight and emits portal particles for a purple/dark atmosphere.
- While Void mode is active, right-click a targeted entity to apply a temporary client-side glowing mark and portal particles.

## Build
Requires **Java 25**. From this folder run:

```sh
./gradlew build
```

The mod JAR is written to `build/libs/`.

## Install
Copy `build/libs/sentry-void-1.0.0.jar` into the Minecraft instance's `mods` folder. Fabric Loader 0.20.1 and Fabric API 0.170.1+26.4.1 are dependencies.

## Notes
- Minecraft 26.4 uses the newer deobfuscated toolchain. This project uses Fabric Loom's `net.fabricmc.fabric-loom` plugin and does not declare Yarn mappings.
- The requested Java 21 workflow setting conflicts with the Minecraft 26.4 toolchain requirement. CI is set to Java 25 so the requested Minecraft target can build.
- The shadow marker is client-side. It is a visual effect, not a server-authoritative status effect, and other players will not necessarily see it.
