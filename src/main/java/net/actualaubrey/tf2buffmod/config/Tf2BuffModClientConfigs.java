package net.actualaubrey.tf2buffmod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class Tf2BuffModClientConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue JUMPSCARE_CHANCE;
    public static final ForgeConfigSpec.IntValue JUMPSCARE_DURATION;
    public static final ForgeConfigSpec.DoubleValue JUMPSCARE_VOLUME;

    static {
        BUILDER.push("Client Configs for TF2 Buff Mercenaries");

        JUMPSCARE_CHANCE = BUILDER
                .comment("Chance of the jumpscare happening. Lower = more likely.")
                .defineInRange("Jumpscare Chance", 10000, 1, 1000000);

        JUMPSCARE_DURATION = BUILDER
                .comment("How long the jumpscare will stay on screen. In ticks")
                .defineInRange("Jumpscare Duration", 40, 1, 600);

        JUMPSCARE_VOLUME = BUILDER
                .comment("Adjust Volume of the jumpscare.")
                .defineInRange("Jumpscare Volume", 1.0, 0.0, 10.0);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
