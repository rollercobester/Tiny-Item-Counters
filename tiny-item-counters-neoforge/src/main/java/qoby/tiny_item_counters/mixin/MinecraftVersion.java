package qoby.tiny_item_counters.mixin;

import net.neoforged.fml.loading.FMLLoader;

final class MinecraftVersion {
    private MinecraftVersion() {
    }

    static boolean inRange(String minInclusive, String maxExclusive) {
        String current = FMLLoader.getCurrent().getVersionInfo().mcVersion();
        return compare(current, minInclusive) >= 0 && compare(current, maxExclusive) < 0;
    }

    private static int compare(String left, String right) {
        int[] a = parts(left);
        int[] b = parts(right);
        int length = Math.max(a.length, b.length);
        for (int i = 0; i < length; i++) {
            int av = i < a.length ? a[i] : 0;
            int bv = i < b.length ? b[i] : 0;
            if (av != bv) {
                return Integer.compare(av, bv);
            }
        }
        return 0;
    }

    private static int[] parts(String version) {
        String numeric = version.split("[^0-9.]", 2)[0];
        if (numeric.isEmpty()) {
            throw new IllegalArgumentException("Bad Minecraft version: " + version);
        }
        String[] raw = numeric.split("\\.");
        int[] parts = new int[raw.length];
        for (int i = 0; i < raw.length; i++) {
            if (raw[i].isEmpty()) {
                throw new IllegalArgumentException("Bad Minecraft version: " + version);
            }
            parts[i] = Integer.parseInt(raw[i]);
        }
        return parts;
    }
}
