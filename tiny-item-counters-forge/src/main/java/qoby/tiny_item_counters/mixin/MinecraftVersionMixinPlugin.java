package qoby.tiny_item_counters.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/**
 * Conditional mixins: every minor-version break ships in this jar, and only the
 * mixin whose range contains the running game is applied.
 */
public final class MinecraftVersionMixinPlugin implements IMixinConfigPlugin {
    private static final String MIXIN_PACKAGE = "qoby.tiny_item_counters.mixin.client.";

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String name = mixinClassName.startsWith(MIXIN_PACKAGE)
                ? mixinClassName.substring(MIXIN_PACKAGE.length())
                : mixinClassName;
        return switch (name) {
            case "GuiGraphicsMixin121" -> MinecraftVersion.inRange("1.21", "1.21.2");
            case "GuiGraphicsMixin1212" -> MinecraftVersion.inRange("1.21.2", "1.21.6");
            case "GuiGraphicsMixin1216" -> MinecraftVersion.inRange("1.21.6", "1.22");
            default -> false;
        };
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
