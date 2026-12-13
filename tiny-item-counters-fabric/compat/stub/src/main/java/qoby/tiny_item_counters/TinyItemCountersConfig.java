package qoby.tiny_item_counters;

/**
 * Compile-only stand-in so version-specific mixins can read the config flags.
 * The real class is packaged from the root project; this one is not.
 */
public class TinyItemCountersConfig {
    public static boolean shrinkItemCount = true;
    public static boolean shrinkDurabilityBar = true;
}
