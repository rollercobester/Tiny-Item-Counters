package qoby.tiny_item_counters.mixin;

final class MinecraftVersion {
    private static String current;

    private MinecraftVersion() {
    }

    static boolean inRange(String minInclusive, String maxExclusive) {
        String version = current();
        return compare(version, minInclusive) >= 0 && compare(version, maxExclusive) < 0;
    }

    /**
     * NeoForge 21.0 through 21.8 expose FMLLoader.versionInfo(). 21.9 moved FML state
     * onto FMLLoader.getCurrent(). Reflection reads whichever the running loader has.
     */
    private static synchronized String current() {
        if (current != null) {
            return current;
        }
        try {
            Class<?> loader = Class.forName("net.neoforged.fml.loading.FMLLoader");
            Object info;
            try {
                info = loader.getMethod("versionInfo").invoke(null);
            } catch (NoSuchMethodException e) {
                Object instance = loader.getMethod("getCurrent").invoke(null);
                info = instance.getClass().getMethod("getVersionInfo").invoke(instance);
            }
            current = (String) info.getClass().getMethod("mcVersion").invoke(info);
            return current;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to read the Minecraft version from FML", e);
        }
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
