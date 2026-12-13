package qoby.tiny_item_counters.mixin;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;

final class MinecraftVersion {
    private MinecraftVersion() {
    }

    static boolean inRange(String minInclusive, String maxExclusive) {
        Version current = FabricLoader.getInstance()
                .getModContainer("minecraft")
                .orElseThrow()
                .getMetadata()
                .getVersion();
        return current.compareTo(parse(minInclusive)) >= 0 && current.compareTo(parse(maxExclusive)) < 0;
    }

    private static Version parse(String version) {
        try {
            return Version.parse(version);
        } catch (VersionParsingException e) {
            throw new IllegalArgumentException("Bad Minecraft version bound: " + version, e);
        }
    }
}
