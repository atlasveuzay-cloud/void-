
package com.example.sentryvoid;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

public class SentryVoidClient implements ClientModInitializer {

    private static KeyBinding toggleKey;
    private static boolean voidEnabled = false;

    @Override
    public void onInitializeClient() {

        toggleKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.sentry_void.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_B,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (toggleKey.wasPressed()) {
                voidEnabled = !voidEnabled;
            }

            if (client.player == null || client.world == null) return;

            if (voidEnabled) {
                client.player.getAbilities().allowFlying = true;
                client.player.getAbilities().flying = true;
                client.player.sendAbilitiesUpdate();

                client.world.addParticle(
                    ParticleTypes.PORTAL,
                    client.player.getX(),
                    client.player.getY() + 1,
                    client.player.getZ(),
                    0, 0.02, 0
                );

                if (client.options.useKey.isPressed()) {
                    HitResult hit = client.crosshairTarget;

                    if (hit instanceof EntityHitResult entityHit
                        && entityHit.getEntity() instanceof LivingEntity target) {

                        client.world.addParticle(
                            ParticleTypes.REVERSE_PORTAL,
                            target.getX(),
                            target.getY() + 1,
                            target.getZ(),
                            0, 0.03, 0
                        );
                    }
                }
            } else {
                client.player.getAbilities().flying = false;
                client.player.getAbilities().allowFlying = false;
                client.player.sendAbilitiesUpdate();
            }
        });
    }
}
