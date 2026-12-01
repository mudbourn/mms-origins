package info.mudbourn.mmsorigins.mixin;

import info.mudbourn.mmsorigins.MmsOriginsPowers;
import info.mudbourn.mmsorigins.power.action.SummonPhantomsAction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Phantom;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * A summoned phantom serves its summoner: it drops the summoner and the summoner's allies as prey,
 * turns on whatever hurt the summoner, and otherwise joins the summoner's own fight.
 */
@Mixin(Mob.class)
public class PhantomServeOwnerMixin {

    // How long, in ticks, a blow given or taken keeps the summoner's fight fresh.
    @Unique
    private static final int MMS_FIGHT_MEMORY = 100;

    @Inject(method = "serverAiStep", at = @At("RETURN"))
    private void mmsOrigins$serveOwner(CallbackInfo ci) {
        if (!((Object) this instanceof Phantom phantom)) {
            return;
        }
        LivingEntity owner = SummonPhantomsAction.ownerOf(phantom);
        if (owner == null || !owner.isAlive()) {
            return;
        }
        LivingEntity target = phantom.getTarget();
        if (target != null && !mmsOrigins$fair(owner, target)) {
            phantom.setTarget(null);
            target = null;
        }
        LivingEntity fight = mmsOrigins$ownersFight(owner);
        if (fight != null && fight != target && mmsOrigins$fair(owner, fight)) {
            phantom.setTarget(fight);
        }
    }

    // Who the summoner is fighting: what hurt it lately first, then its own target, then what it hit lately.
    @Unique
    private static LivingEntity mmsOrigins$ownersFight(LivingEntity owner) {
        LivingEntity attacker = owner.getLastHurtByMob();
        if (attacker != null && attacker.isAlive() && owner.tickCount - owner.getLastHurtByMobTimestamp() < MMS_FIGHT_MEMORY) {
            return attacker;
        }
        if (owner instanceof Mob mob && mob.getTarget() != null && mob.getTarget().isAlive()) {
            return mob.getTarget();
        }
        LivingEntity struck = owner.getLastHurtMob();
        if (struck != null && struck.isAlive() && owner.tickCount - owner.getLastHurtMobTimestamp() < MMS_FIGHT_MEMORY) {
            return struck;
        }
        return null;
    }

    // Never the summoner, its allies, another phantom, or a fellow phantom bearer who has not struck the summoner.
    @Unique
    private static boolean mmsOrigins$fair(LivingEntity owner, LivingEntity target) {
        if (target == owner || target instanceof Phantom || owner.isAlliedTo(target)) {
            return false;
        }
        return !MmsOriginsPowers.PHANTOM_KINSHIP.isActive(target) || owner.getLastHurtByMob() == target;
    }
}
