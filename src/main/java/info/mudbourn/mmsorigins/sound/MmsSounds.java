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
    public static final SoundEvent BEASTFOLK_LEAP = register("beastfolk.leap");
    public static final SoundEvent BEASTFOLK_PURR = register("beastfolk.purr");

    public static final SoundEvent FLORAN_HURT = register("floran.hurt");
    public static final SoundEvent FLORAN_DEATH = register("floran.death");
    public static final SoundEvent FLORAN_SUN_POWER_ON = register("floran.sun_power_on");
    public static final SoundEvent FLORAN_SUN_POWER_OFF = register("floran.sun_power_off");
    public static final SoundEvent FLORAN_NOON_CLOCK = register("floran.noon_clock");
    public static final SoundEvent FLORAN_CALL_HENCHMEN = register("floran.call_henchmen");

    public static final SoundEvent FLORAN_HENCHMAN_AMBIENT = register("floran_henchman.ambient");
    public static final SoundEvent FLORAN_HENCHMAN_HURT = register("floran_henchman.hurt");
    public static final SoundEvent FLORAN_HENCHMAN_DEATH = register("floran_henchman.death");
    public static final SoundEvent FLORAN_HENCHMAN_ATTACK = register("floran_henchman.attack");
    public static final SoundEvent FLORAN_HENCHMAN_FREEZE = register("floran_henchman.freeze");
    public static final SoundEvent FLORAN_HENCHMAN_UNFREEZE = register("floran_henchman.unfreeze");
    public static final SoundEvent FLORAN_HENCHMAN_SWAY = register("floran_henchman.sway");
    public static final SoundEvent FLORAN_HENCHMAN_SPAWN = register("floran_henchman.spawn");

    public static final SoundEvent ARACHNID_HURT = register("arachnid.hurt");
    public static final SoundEvent ARACHNID_DEATH = register("arachnid.death");

    public static final SoundEvent AVIAN_HURT = register("avian.hurt");
    public static final SoundEvent AVIAN_DEATH = register("avian.death");
    public static final SoundEvent AVIAN_FLAP = register("avian.flap");
    public static final SoundEvent AVIAN_LAY_EGG = register("avian.lay_egg");

    public static final SoundEvent BLAZEBORN_HURT = register("blazeborn.hurt");
    public static final SoundEvent BLAZEBORN_DEATH = register("blazeborn.death");
    public static final SoundEvent BLAZEBORN_EAT_FUEL = register("blazeborn.eat_fuel");
    public static final SoundEvent BLAZEBORN_EAT_MAGMA = register("blazeborn.eat_magma");

    public static final SoundEvent ENDERIAN_HURT = register("enderian.hurt");
    public static final SoundEvent ENDERIAN_DEATH = register("enderian.death");

    public static final SoundEvent FAIRY_HURT = register("fairy.hurt");
    public static final SoundEvent FAIRY_DEATH = register("fairy.death");

    public static final SoundEvent FISHMAN_HURT = register("fishman.hurt");
    public static final SoundEvent FISHMAN_DEATH = register("fishman.death");
    public static final SoundEvent FISHMAN_BEAM = register("fishman.beam");
    public static final SoundEvent FISHMAN_BEAM_CHAIN = register("fishman.beam_chain");

    public static final SoundEvent PHANTOM_HURT = register("phantom.hurt");
    public static final SoundEvent PHANTOM_DEATH = register("phantom.death");
    public static final SoundEvent PHANTOM_PHASE = register("phantom.phase");
    public static final SoundEvent PHANTOM_SHIFT_FORM = register("phantom.shift_form");
    public static final SoundEvent PHANTOM_SUMMON = register("phantom.summon");
    public static final SoundEvent PHANTOM_WAIL = register("phantom.wail");

    public static final SoundEvent PIGLIN_HURT = register("piglin.hurt");
    public static final SoundEvent PIGLIN_DEATH = register("piglin.death");
    public static final SoundEvent PIGLIN_ZOMBIFIED_HURT = register("piglin.zombified_hurt");
    public static final SoundEvent PIGLIN_ZOMBIFIED_DEATH = register("piglin.zombified_death");
    public static final SoundEvent PIGLIN_ZOMBIFY = register("piglin.zombify");
    public static final SoundEvent PIGLIN_CURE_START = register("piglin.cure_start");
    public static final SoundEvent PIGLIN_CURED = register("piglin.cured");

    public static final SoundEvent SHULK_HURT = register("shulk.hurt");
    public static final SoundEvent SHULK_DEATH = register("shulk.death");
    public static final SoundEvent SHULK_SHELL_CRACK = register("shulk.shell_crack");
    public static final SoundEvent SHULK_SHELL_GROW = register("shulk.shell_grow");
    public static final SoundEvent SHULK_SHOOT = register("shulk.shoot");

    public static final SoundEvent TRUFFLE_HURT = register("truffle.hurt");
    public static final SoundEvent TRUFFLE_DEATH = register("truffle.death");

    private MmsSounds() {
    }

    public static void register() {
    }

    private static SoundEvent register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }
}
