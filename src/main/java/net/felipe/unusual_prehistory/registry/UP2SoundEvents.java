package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class UP2SoundEvents {

    public static final DeferredRegister<SoundEvent> SOUND_EVENT = DeferredRegister.create(Registries.SOUND_EVENT, UnusualPrehistory2.MOD_ID);

    public static final RegistryObject<SoundEvent> EGG_HATCH = registerSoundEvent("egg_hatch");
    public static final RegistryObject<SoundEvent> TRANSMOGRIFIER_PROCESSING = registerSoundEvent("transmogrifier_processing");

    public static final RegistryObject<SoundEvent> AMMONITE_HURT = registerSoundEvent("ammonite_hurt");
    public static final RegistryObject<SoundEvent> AMMONITE_DEATH = registerSoundEvent("ammonite_death");
    public static final RegistryObject<SoundEvent> AMMONITE_IDLE = registerSoundEvent("ammonite_idle");
    public static final RegistryObject<SoundEvent> AMMONITE_FLOP = registerSoundEvent("ammonite_flop");
    public static final RegistryObject<SoundEvent> AMMONITE_SWIM = registerSoundEvent("ammonite_swim");

    public static final RegistryObject<SoundEvent> LEEDSICHTHYS_HURT = registerSoundEvent("leedsichthys_hurt");
    public static final RegistryObject<SoundEvent> LEEDSICHTHYS_DEATH = registerSoundEvent("leedsichthys_death");
    public static final RegistryObject<SoundEvent> LEEDSICHTHYS_IDLE = registerSoundEvent("leedsichthys_idle");
    public static final RegistryObject<SoundEvent> LEEDSICHTHYS_SWIM = registerSoundEvent("leedsichthys_swim");

    private static RegistryObject<SoundEvent> registerSoundEvent(final String soundName) {
        return SOUND_EVENT.register(soundName, () -> SoundEvent.createVariableRangeEvent(UnusualPrehistory2.location(soundName)));
    }
}
