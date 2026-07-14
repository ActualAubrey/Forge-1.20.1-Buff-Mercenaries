package net.actualaubrey.tf2buffmod.sounds;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Tf2buffmod.MOD_ID);

    public static final RegistryObject<SoundEvent> BUFFJUMPSCARESOUND = registerSoundEvents("rolandahh");

    public static final RegistryObject<SoundEvent> ENGINEERIDLESOUND = registerSoundEvents("engineeridle");
    public static final RegistryObject<SoundEvent> ENGINEERDEATHSOUND = registerSoundEvents("engineerdeath");

    public static final RegistryObject<SoundEvent> SOLDIERIDLESOUND = registerSoundEvents("soldieridle");
    public static final RegistryObject<SoundEvent> SOLDIERDEATHSOUND = registerSoundEvents("soldierdeath");

    public static final RegistryObject<SoundEvent> MUSICDISCSOUND = registerSoundEvents("ticktock_music");

    private static RegistryObject<SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(Tf2buffmod.MOD_ID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
