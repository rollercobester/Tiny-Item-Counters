package qoby.tiny_item_counters;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;


// 26.1+: Screen.render() replaced by Screen.extractRenderState(GuiGraphicsExtractor, ...)
public class ConfigScreen extends Screen {

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int SPACING = 4;

    private final Screen parent;

    public ConfigScreen(Screen parent) {
        super(Component.translatable("tiny-item-counters.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - (BUTTON_HEIGHT * 2 + SPACING) / 2;

        addRenderableWidget(Button.builder(
                toggleLabel("tiny-item-counters.config.option.shrink_item_count", TinyItemCountersConfig.shrinkItemCount),
                button -> {
                    TinyItemCountersConfig.shrinkItemCount = !TinyItemCountersConfig.shrinkItemCount;
                    button.setMessage(toggleLabel("tiny-item-counters.config.option.shrink_item_count", TinyItemCountersConfig.shrinkItemCount));
                    TinyItemCountersConfig.save();
                })
                .bounds(centerX - BUTTON_WIDTH / 2, startY, BUTTON_WIDTH, BUTTON_HEIGHT)
                .tooltip(Tooltip.create(Component.translatable("tiny-item-counters.config.option.shrink_item_count.desc")))
                .build());

        addRenderableWidget(Button.builder(
                toggleLabel("tiny-item-counters.config.option.shrink_durability_bar", TinyItemCountersConfig.shrinkDurabilityBar),
                button -> {
                    TinyItemCountersConfig.shrinkDurabilityBar = !TinyItemCountersConfig.shrinkDurabilityBar;
                    button.setMessage(toggleLabel("tiny-item-counters.config.option.shrink_durability_bar", TinyItemCountersConfig.shrinkDurabilityBar));
                    TinyItemCountersConfig.save();
                })
                .bounds(centerX - BUTTON_WIDTH / 2, startY + BUTTON_HEIGHT + SPACING, BUTTON_WIDTH, BUTTON_HEIGHT)
                .tooltip(Tooltip.create(Component.translatable("tiny-item-counters.config.option.shrink_durability_bar.desc")))
                .build());

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
                .bounds(centerX - BUTTON_WIDTH / 2, startY + (BUTTON_HEIGHT + SPACING) * 2 + SPACING * 2, BUTTON_WIDTH, BUTTON_HEIGHT)
                .build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
        super.extractRenderState(extractor, mouseX, mouseY, delta);
        // centeredText() is the 26.1 replacement for drawCenteredString()
        extractor.centeredText(this.font, this.title, this.width / 2, 20, 0xFFFFFF);
    }

    @Override
    public void onClose() {
        tinyItemCounters$setScreen(parent);
    }

    /**
     * 26.1 closes through Minecraft.setScreen. 26.2 moved that onto Minecraft.gui,
     * and 26.4 calls Minecraft.setScreenAndShow. Reflection covers each of those.
     */
    private void tinyItemCounters$setScreen(Screen screen) {
        if (tinyItemCounters$invoke(this.minecraft, "setScreen", screen)
                || tinyItemCounters$invoke(this.minecraft, "setScreenAndShow", screen)) {
            return;
        }

        try {
            Object gui = this.minecraft.getClass().getField("gui").get(this.minecraft);
            if (tinyItemCounters$invoke(gui, "setScreen", screen)
                    || tinyItemCounters$invoke(gui, "setScreenAndShow", screen)) {
                return;
            }
        } catch (ReflectiveOperationException ignored) {
            // No gui screen manager on this version.
        }

        throw new IllegalStateException("Unable to close the Tiny Item Counters configuration screen");
    }

    private static boolean tinyItemCounters$invoke(Object target, String name, Screen screen) {
        try {
            target.getClass().getMethod(name, Screen.class).invoke(target, screen);
            return true;
        } catch (ReflectiveOperationException ignored) {
            return false;
        }
    }

    private static Component toggleLabel(String key, boolean value) {
        return Component.translatable(key)
                .append(": ")
                .append(value ? CommonComponents.OPTION_ON : CommonComponents.OPTION_OFF);
    }
}
