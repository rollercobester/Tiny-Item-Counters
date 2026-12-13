package qoby.tiny_item_counters;

import net.minecraft.client.gui.screens.Screen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/**
 * NeoForge has changed createScreen's parameters before (Minecraft, then ModContainer).
 * A lambda compiled against 26.1 would break if a later 26 minor changed them again, so
 * a proxy answers whichever createScreen the running NeoForge declares. The mods list
 * screen is always the last argument.
 */
final class ConfigScreenFactory {
	private ConfigScreenFactory() {
	}

	static IConfigScreenFactory create() {
		InvocationHandler handler = (proxy, method, args) -> {
			switch (method.getName()) {
				case "equals":
					return proxy == args[0];
				case "hashCode":
					return System.identityHashCode(proxy);
				case "toString":
					return "Tiny Item Counters config screen factory";
				default:
					break;
			}
			if ("createScreen".equals(method.getName()) && args != null && args.length > 0
					&& args[args.length - 1] instanceof Screen parent) {
				return new ConfigScreen(parent);
			}
			if (method.isDefault()) {
				return InvocationHandler.invokeDefault(proxy, method, args);
			}
			throw new UnsupportedOperationException(method.toString());
		};
		return (IConfigScreenFactory) Proxy.newProxyInstance(
				IConfigScreenFactory.class.getClassLoader(),
				new Class<?>[] { IConfigScreenFactory.class },
				handler);
	}
}
