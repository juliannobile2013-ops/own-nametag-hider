package cookie.nametaghider;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class NameTagHiderClient implements ClientModInitializer {
    /** true = your own nametag is forced hidden. Default: ON. */
    public static volatile boolean hideOwn = true;

    private static KeyMapping toggleKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category =
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("nametaghider", "main"));

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.nametaghider.toggle",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                category));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (toggleKey.consumeClick()) {
                hideOwn = !hideOwn;
                if (mc.player != null) {
                    mc.player.displayClientMessage(
                            Component.literal("Own nametag: " + (hideOwn ? "\u00a7aHIDDEN" : "\u00a7cSHOWN")),
                            true);
                }
            }
        });
    }
}
