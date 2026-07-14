package net.actualaubrey.tf2buffmod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class Tf2BuffModCommonConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.DoubleValue ENGINEER_HEALTH;
    public static final ForgeConfigSpec.DoubleValue ENGINEER_SPEED;
    public static final ForgeConfigSpec.DoubleValue ENGINEER_DAMAGE;

    public static final ForgeConfigSpec.DoubleValue SOLDIER_HEALTH;
    public static final ForgeConfigSpec.DoubleValue SOLDIER_SPEED;

    public static final ForgeConfigSpec.DoubleValue BOTTLEPROJECTILE_DAMAGE;


    static {
        BUILDER.push("Common Configs for TF2 Buff Mercenaries");

        ENGINEER_HEALTH = BUILDER.comment("Engineer's Health")
                .defineInRange("engineer hp", 125.0, 1.0, 1000.0);
        ENGINEER_SPEED = BUILDER.comment("Engineer's Speed" )
                        .defineInRange("engineer speed", 0.7, 0.1, 1000.0);
        ENGINEER_DAMAGE = BUILDER.comment("Engineer's Damage" )
                .defineInRange("engineer damage", 2.0, 0.1, 1000.0);

        SOLDIER_HEALTH = BUILDER.comment("Soldier's Health" )
                .defineInRange("soldier hp", 200, 0.1, 1000.0);
        SOLDIER_SPEED = BUILDER.comment("Soldier's Speed" )
                .defineInRange("soldier speed ", 0.5, 0.1, 1000.0);

        BOTTLEPROJECTILE_DAMAGE = BUILDER.comment("Bottle Projectile's Damage" )
                .defineInRange("projectile damage", 1.0, 0.1, 1000.0);


        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
