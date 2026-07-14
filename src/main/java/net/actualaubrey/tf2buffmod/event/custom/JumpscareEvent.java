package net.actualaubrey.tf2buffmod.event.custom;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.config.Tf2BuffModClientConfigs;
import net.actualaubrey.tf2buffmod.sounds.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.Random;

    @Mod.EventBusSubscriber(
            modid = Tf2buffmod.MOD_ID,
            value = Dist.CLIENT
    )
    public class JumpscareEvent {
        private static final Random GAMBLING = new Random();
        private static boolean active = false;
        private static int ticks = 0;

        private static final ResourceLocation BUFFMERC =
                new ResourceLocation(Tf2buffmod.MOD_ID, "textures/gui/soldierjumpscare.png");

        @SubscribeEvent
        public static void onTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.level == null)
                return;

            if (mc.level.getGameTime() % 20 == 0 && !active && GAMBLING.nextInt (Tf2BuffModClientConfigs.JUMPSCARE_CHANCE.get()) == 0) {
                active = true;
                ticks = Tf2BuffModClientConfigs.JUMPSCARE_DURATION.get();

                mc.player.playSound(
                        ModSounds.BUFFJUMPSCARESOUND.get(),
                        Tf2BuffModClientConfigs.JUMPSCARE_VOLUME.get().floatValue(),
                        1.0F
                );
            }
            if (active) {
                ticks--;

                if (ticks <= 0) {
                    active = false;
                }
            }
        }

        @SubscribeEvent
        public static void renderOverlay(RenderGuiOverlayEvent.Post event) {
            if (!active)
                return;

            Minecraft mc = Minecraft.getInstance();
            int screenWidth = mc.getWindow().getGuiScaledWidth();
            int screenHeight = mc.getWindow().getGuiScaledHeight();
            event.getGuiGraphics().blit(BUFFMERC,0, 0, 0, 0,
                    screenWidth, screenHeight, screenWidth, screenHeight);
        }
    }