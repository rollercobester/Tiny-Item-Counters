package qoby.tiny_item_counters;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Compile-only stand-in so the 26.4 title mixin can name the real screen. */
public class ConfigScreen extends Screen {
    public ConfigScreen(Screen parent) {
        super(Component.empty());
    }
}
