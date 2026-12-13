package qoby.tiny_item_counters.mixin.client;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import qoby.tiny_item_counters.ConfigScreen;

/**
 * 26.4 dropped the mouse and delta arguments from Screen.extractRenderState.
 * The config screen compiled for 26.1 no longer overrides that method, so the
 * title is drawn here instead.
 */
@Mixin(Screen.class)
public abstract class ConfigScreenTitleMixin264 {
    @Shadow
    protected Font font;

    @Shadow
    protected Component title;

    @Inject(method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V", at = @At("RETURN"))
    private void tinyItemCounters$title(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!((Object) this instanceof ConfigScreen)) {
            return;
        }
        Screen screen = (Screen) (Object) this;
        graphics.centeredText(this.font, this.title, screen.width / 2, 20, 0xFFFFFFFF);
    }
}
