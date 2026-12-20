package info.mudbourn.mmsorigins.sound;

import info.mudbourn.mmsorigins.MmsOrigins;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public final class MmsSounds {

    public static final SoundEvent FLANDRE_HURT = register("flandre.hurt");
    public static final SoundEvent FLANDRE_DEATH = register("flandre.death");

    public static final SoundEvent BEASTFOLK_HURT = register("beastfolk.hurt");
    public static final SoundEvent BEASTFOLK_DEATH = register("beastfolk.death");
    public static final SoundEvent BEASTFOLK_COLLAR_HURT = register("beastfolk.collar_hurt");
    public static final SoundEvent BEASTFOLK_COLLAR_DEATH = register("beastfolk.collar_death");
    public static final SoundEvent BEASTFOLK_FOX_HURT = register("beastfolk.fox_hurt");
    public static final SoundEvent BEASTFOLK_FOX_DEATH = register("beastfolk.fox_death");
    public static final SoundEvent BEASTFOLK_FOX_COLLARLESS_HURT = register("beastfolk.fox_collarless_hurt");
    public static final SoundEvent BEASTFOLK_FOX_COLLARLESS_DEATH = register("beastfolk.fox_collarless_death");
    public static final SoundEvent BEASTFOLK_WOLF_LUNGE = register("beastfolk.wolf_lunge");
    public static final SoundEvent BEASTFOLK_FOX_LUNGE = register("beastfolk.fox_lunge");

    public static final SoundEvent FLORAN_HURT = register("floran.hurt");
    public static final SoundEvent FLORAN_DEATH = register("floran.death");
    public static final SoundEvent FLORAN_SUN_POWER_ON = register("floran.sun_power_on");
    public static final SoundEvent FLORAN_SUN_POWER_OFF = register("floran.sun_power_off");
    public static final SoundEvent FLORAN_NOON_CLOCK = register("floran.noon_clock");

    public static final SoundEvent FLORAN_HENCHMAN_AMBIENT = register("floran_henchman.ambient");
    public static final SoundEvent FLORAN_HENCHMAN_HURT = register("floran_henchman.hurt");
    public static final SoundEvent FLORAN_HENCHMAN_DEATH = register("floran_henchman.death");
    public static final SoundEvent FLORAN_HENCHMAN_ATTACK = register("floran_henchman.attack");
    public static final SoundEvent FLORAN_HENCHMAN_FREEZE = register("floran_henchman.freeze");
    public static final SoundEvent FLORAN_HENCHMAN_UNFREEZE = register("floran_henchman.unfreeze");
    public static final SoundEvent FLORAN_HENCHMAN_SWAY = register("floran_henchman.sway");

    private MmsSounds() {
    }

    public static void register() {
    }

    private static SoundEvent register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }
}
