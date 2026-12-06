package info.mudbourn.mmsorigins;

import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.power.CooldownPower;
import io.github.apace100.apoli.power.Power;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.apoli.power.PowerTypeReference;
import io.github.apace100.apoli.power.VariableIntPower;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

/**
 * References to powers this mod ships that also need a Java-side check.
 *
 * <p>Apoli resolves a {@link PowerTypeReference} lazily by id, so these are safe
 * to create before the power datapack has loaded. Only powers that no Apoli
 * factory can express belong here; everything else stays pure data.
 */
public final class MmsOriginsPowers {

    /**
     * Fishman trade penalty. Apoli has no merchant-offer power type, so
     * the power itself is a marker and the pricing happens in
     * {@code VillagerSwindleMixin}.
     */
    public static final PowerType<?> LANGUAGE_BARRIER =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "language_barrier"));

    /**
     * Beastfolk trade markup. Villagers charge the beast-tongued more, the same
     * markup a fishman's {@link #LANGUAGE_BARRIER} draws but without its crop
     * penalty, so {@code VillagerSwindleMixin} reads this too.
     */
    public static final PowerType<?> BEAST_TONGUE =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "beast_tongue"));

    /**
     * Piglin kinship. Piglins and brutes leave the bearer alone; Apoli has no
     * factory to pacify a brain-driven mob, so {@code PiglinKinshipMixin} clears
     * their target while this is active and the bearer is not zombified.
     */
    public static final PowerType<?> KINSMEN =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "kinsmen"));

    /**
     * Brute arms dealing. Piglin brutes carry no bartering behaviour at all, so
     * {@code PiglinBruteBarterMixin} adds one and gates it on the gold's thrower
     * holding this power.
     */
    public static final PowerType<?> ARMS_DEALING =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "arms_dealing"));

    /**
     * The zombified state, gated on the overworld meter reaching its cap. Read
     * Java-side by {@code PiglinKinshipMixin} to drop kinship while it holds.
     */
    public static final PowerType<?> ZOMBIFIED =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "zombified"));

    /**
     * The overworld zombification meter. Read client-side by the render mixins so
     * a piglin whose sickness has passed the halfway mark visibly quivers.
     */
    public static final PowerType<?> ZOMBIE_METER =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "zombie_meter"));

    /** Half of the zombie meter's cap, past which the shakes set in. */
    public static final int ZOMBIE_SHAKE_THRESHOLD = 300;

    /**
     * Piglin trade shunning. Villagers refuse to open trade with the bearer, a
     * merchant-interaction call no Apoli factory reaches, so
     * {@code VillagerBeastlyRefusalMixin} cancels the interaction unless a carved
     * pumpkin hides the face.
     */
    public static final PowerType<?> BEASTLY =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "beastly"));

    /**
     * Fairy charm. Villagers, taken with the fairy, discount their goods. The
     * mirror of {@link #LANGUAGE_BARRIER}: no Apoli factory reaches a merchant
     * offer, so the power is a marker and {@code VillagerCharmMixin} does the
     * pricing.
     */
    public static final PowerType<?> FAIRY_CHARM =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "fairy_charm"));

    /** Wayfarer charm. The Explorer class's smaller villager discount, priced by {@code VillagerCharmMixin}. */
    public static final PowerType<?> WAYFARER_CHARM =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "wayfarer_charm"));

    /**
     * Fairy allure. The mystique that charms villagers draws monsters too: they
     * hunt a fairy from farther off and in preference to others. Mob targeting
     * has no Apoli hook, so the power is a marker and {@code FairyAllureMixin}
     * draws hostile mobs to the bearer.
     */
    public static final PowerType<?> FAIRY_ALLURE =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "fairy_allure"));

    /** Fairy's blessing. Nearby players' nurturing powers grow stronger, read through {@code FairyBlessing}. */
    public static final PowerType<?> FAIRY_BLESSING =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "fairy_blessing"));

    /**
     * Floran growth aura. Apoli has no factory that quickens block growth, so
     * the power is a marker and {@code VerdantGrowth} hastens plants around the
     * bearer each world tick.
     */
    public static final PowerType<?> VERDANT_GROWTH =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "verdant_growth"));

    /**
     * Enderian gaze kinship. Endermen aggro when a player stares at them, a
     * check baked into the mob with no Apoli hook, so the power is a marker and
     * {@code EndermanKinshipMixin} spares the bearer from it.
     */
    public static final PowerType<?> ENDER_KINSHIP =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "ender_kinship"));

    /**
     * Phantom kinship. Phantoms pick their prey in their own goal with no Apoli
     * hook, so {@code PhantomKinshipMixin} reads this sub-power to spare the bearer.
     */
    public static final PowerType<?> PHANTOM_KINSHIP =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "phantom_kinship_harmless"));

    /**
     * Arachnid arthropod kinship. Arthropod mobs leave the bearer alone unless
     * struck and defend them when hurt. The power is a marker read by
     * {@code ArthropodKinshipMixin} and {@code ArthropodDefendMixin}.
     */
    public static final PowerType<?> ARTHROPOD_KINSHIP =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "arthropod_kinship"));

    /**
     * Guardian kinship. Guardians and elder guardians take a fishman for one of
     * their own and never hunt them. Their targeting carries no Apoli hook, so
     * the power is a marker and {@code GuardianKinshipMixin} and
     * {@code GuardianForgetTargetMixin} spare the bearer while unprovoked.
     */
    public static final PowerType<?> GUARDIAN_KINSHIP =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "guardian_kinship"));

    /**
     * Avian peace. The overworld's hostile mobs leave the beloved bird-folk be,
     * a truce baked into mob targeting with no Apoli hook, so the power is a
     * marker and {@code AvianPeaceMixin} and {@code AvianForgetTargetMixin} spare
     * the bearer while they have not struck first.
     */
    public static final String DOWNED_TAG = "mms_combat_downed";

    public static final PowerType<?> AVIAN_PEACE =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "avian_peace"));

    /**
     * Avian slow mending. Natural regeneration runs inside the hunger tick with
     * no Apoli hook, so the power is a marker and {@code AvianSlowRegenMixin}
     * shrinks each regeneration step for the bearer.
     */
    public static final PowerType<?> AVIAN_SLOW_REGEN =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "slow_healing"));

    /**
     * Floran leaf form. Apoli handles the phasing, climbing and breath cost; the
     * toggle is read on the client so the player renders as a leaf block.
     */
    public static final PowerType<?> LEAF_FORM =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "leaf_form_toggle"));

    /**
     * Floran leaf form morph progress; the leaf block replaces the body only once it is full.
     */
    public static final PowerType<?> LEAF_FORM_MORPH =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "leaf_form_morph"));

    /**
     * Ticks the leaf form morph takes to complete.
     */
    public static final int LEAF_FORM_MORPH_TICKS = 10;

    /** Whether the entity has finished morphing into leaf form. */
    public static boolean leafFormComplete(Entity entity) {
        Power power = LEAF_FORM_MORPH.get(entity);
        return LEAF_FORM.isActive(entity)
            && power instanceof VariableIntPower morph
            && morph.getValue() >= LEAF_FORM_MORPH_TICKS;
    }

    /**
     * Phantom form. Apoli handles the morph ramp; the toggle is read on both
     * sides so the player renders as a phantom and flies on its wings.
     */
    public static final PowerType<?> PHANTOM_FORM =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "phantomize_toggle"));

    /**
     * Phantom form morph progress; the phantom body replaces the player only once it is full.
     */
    public static final PowerType<?> PHANTOM_FORM_MORPH =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "phantomize_morph"));

    /**
     * Ticks the phantom form morph takes to complete.
     */
    public static final int PHANTOM_FORM_MORPH_TICKS = 10;

    /** Whether the entity has finished morphing into phantom form. */
    public static boolean phantomFormComplete(Entity entity) {
        Power power = PHANTOM_FORM_MORPH.get(entity);
        return PHANTOM_FORM.isActive(entity)
            && power instanceof VariableIntPower morph
            && morph.getValue() >= PHANTOM_FORM_MORPH_TICKS;
    }

    /**
     * The fairy's anxious-heart cooldown. Apoli's {@code action_when_hit} sees
     * only the raw incoming damage, so {@code FairyStartleMixin} measures the
     * true health lost to a single blow and triggers this cooldown when it
     * reaches the faint threshold; {@code fairy_flight} is gated on it.
     */
    public static final PowerType<CooldownPower> ANXIOUS_HEART_TIMER =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "anxious_heart_timer"));

    /** Health lost to one blow, at or above which a fairy is startled from the air. */
    public static final float STARTLE_DAMAGE_THRESHOLD = 8.0F;

    /**
     * Beastfolk dread. A predator's mien sends the overworld's timid creatures
     * bolting, a flight response baked into mob AI with no Apoli hook, so the
     * power is a marker and {@code ViciousAppearanceMixin} drives the nearby
     * quarry away.
     */
    public static final PowerType<?> VICIOUS_APPEARANCE =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "vicious_appearance"));

    /**
     * Blazeborn fire power, the resource bar a bearer spends to fly. Holding it
     * lets {@code LavaSwimMixin} swim lava like water and lowers the fire overlay.
     */
    public static final PowerType<?> FIRE_POWER =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "fire_power"));

    /** Fishman water power, the moisture bar; holding it lets {@code ShallowSwimMixin} swim in water one block deep. */
    public static final PowerType<?> WATER_POWER =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "water_power"));

    /** Beastfolk claw mode, the toggle that bares the claws the client draws on their hands. */
    public static final PowerType<?> CLAW_MODE =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "claw_mode"));

    /** Arachnid wall climbing toggle, read by {@code ArachnidClimbMixin} to climb at running speed. */
    public static final PowerType<?> ARACHNID_CLIMBING =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "climbing_toggle"));

    /** Avian surge recoil, triggered by every surge and read by {@code FlightSpeedCapMixin} to hold the surge's speed. */
    public static final PowerType<CooldownPower> AVIAN_SURGE_RECOIL =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath("mms_origins", "gift_of_the_skies_surge_recoil"));

    /** Range, in blocks, at which a beastfolk's viciousness spooks timid mobs. */
    public static final double VICIOUS_APPEARANCE_RANGE = 12.0;


    /** Whether mms-combat has marked the entity as downed, which grounds every flying origin. */
    public static boolean downed(Entity entity) {
        return entity.entityTags().contains(DOWNED_TAG);
    }

    public static final PowerType<?> FRESH_KILL =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "arachnid_diet"));
    public static final PowerType<?> ROT_EATER =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "saprophyte_diet"));
    public static final PowerType<?> TURNED_CRAVING =
        new PowerTypeReference<>(Identifier.fromNamespaceAndPath(MmsOrigins.MOD_ID, "zombification_flesh_craving"));

    /** Whether the entity holds the power at all, active or not, by a single map lookup. */
    public static boolean holds(Entity entity, PowerType<?> type) {
        PowerHolderComponent component = PowerHolderComponent.KEY.getNullable(entity);
        return component != null && component.hasPower(type);
    }

    private MmsOriginsPowers() {
    }
}
