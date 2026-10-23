package jackiecrazy.wardance.skill.bursts;

import jackiecrazy.footwork.capability.resources.CombatData;
import jackiecrazy.footwork.capability.stylish.StylishData;
import jackiecrazy.footwork.client.particle.FootworkParticles;
import jackiecrazy.footwork.entity.flyingweapon.FlyingWeaponEffect;
import jackiecrazy.footwork.event.GainAdrenalineEvent;
import jackiecrazy.footwork.move.motionframe.*;
import jackiecrazy.footwork.utils.EasingFunctionEnum;
import jackiecrazy.footwork.utils.ParticleUtils;
import jackiecrazy.wardance.capability.flyingweapon.FlyingWeaponData;
import jackiecrazy.wardance.capability.skill.CasterData;
import jackiecrazy.wardance.config.weapon.WeaponStats;
import jackiecrazy.wardance.config.weapon.interactions.Animation;
import jackiecrazy.wardance.config.weapon.interactions.SweepAttack;
import jackiecrazy.wardance.config.weapon.interactions.WeaponInteractions;
import jackiecrazy.wardance.event.BasicSweepEvent;
import jackiecrazy.wardance.event.MeleePostureEvent;
import jackiecrazy.wardance.event.ProjectileDefendEvent;
import jackiecrazy.wardance.skill.Skill;
import jackiecrazy.wardance.skill.SkillData;
import jackiecrazy.wardance.skill.SkillTags;
import jackiecrazy.wardance.utils.CombatUtils;
import jackiecrazy.wardance.utils.SkillUtils;
import jackiecrazy.wardance.utils.SweepAnimationBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4d;

import javax.annotation.Nonnull;
import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

public class Montante extends Skill {
    public static final java.util.List<MotionFrame> c = List.of(
            new MotionFrame(new Vec3(0, 0, -1), new Vec3(0, 0, 1), new Vector4d(0, 0, -1, 90)),
            new MotionFrame(new Vec3(-1, 0, 0), new Vec3(0, 0, 1), new Vector4d(-1, 0, 0, 90)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1), new Vector4d(0, 0, 1, 90)),
            new MotionFrame(new Vec3(1, 0, 0), new Vec3(0, 0, 1), new Vector4d(1, 0, 0, 90)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1), new Vector4d(0, 0, 1, 90)));
    private static final MotionManager CIRCLE = new MotionManagers.DefinitionMM(new MotionGroup(c, EasingFunctionEnum.LINEAR, 11,
                                                                       new FrameEffects()
                                                                               .setEffects(FlyingWeaponEffect.WEAPON, FlyingWeaponEffect.TRAIL).setTrail_color(Color.GREEN).setHit(new HitInfo(1,1,1,false,false,1)).setRange(5)));
    private static final AttributeModifier bad = new AttributeModifier(UUID.fromString("abe24c38-73e3-4551-9df4-e06e117600c1"), "flurry", -0.5, AttributeModifier.Operation.MULTIPLY_TOTAL);
    private static final ResourceLocation rl = new ResourceLocation("wardance:textures/skill/montante.png");

    @Override
    public CastStatus castingCheck(LivingEntity caster, SkillData sd) {
        if (!StylishData.getCap(caster).maxAdrenaline()) return CastStatus.OTHER;
        return super.castingCheck(caster, sd);
    }

    @Override
    public ResourceLocation icon() {
        return rl;
    }

    /*
    Whirlwind: until your might is emptied, continuously attack with alternating hands as soon as they recharge. Requires at least 5 might to start.
Blade storm: after every attack, choose one direction to lunge forward in
Sinawali: all attacks will sweep for range 3
Montante: incoming melee attacks are deflected at high posture damage to the attacker, your attack speed is doubled but you only attack with the main hand
Helicopter kick: disables both hands, instead dealing 7 posture damage per attack with large knockback and deflecting projectiles
Flow: cooldown of all attack skills are halved, and any cooled attack skill is automatically cast
     */
    @Override
    public HashSet<String> getTags() {
        return burst;
    }

    @Nonnull
    @Override
    public HashSet<String> getSoftIncompatibility(LivingEntity caster) {
        return burst;
    }

    @Override
    public boolean equippedTick(LivingEntity caster, SkillData stats) {
        if (stats.getState() != STATE.ACTIVE) return false;
        if(!StylishData.getCap(caster).drainAdrenaline(0.01f/stats.getEffectiveness())) {
            markUsed(caster);
            return true;
        }
        if (stats.getState() == STATE.ACTIVE && caster.tickCount % 10 == 0) {
            //spin to win!
            double reach = caster.getAttributeValue(ForgeMod.ENTITY_REACH.get());
            CombatUtils.setHandCooldown(caster, InteractionHand.MAIN_HAND, 1f, false);
            //CombatUtils.enhancedSweep(caster, null, InteractionHand.MAIN_HAND, SweepAttack.SWEEPTYPE.CIRCLE, reach, reach, 0, null);
            FlyingWeaponData.getCap(caster).scheduleAction(InteractionHand.MAIN_HAND, CIRCLE, false);
            Vec3 starting = caster.position().add(caster.getLookAngle().x, 0, caster.getLookAngle().z);
            double offset = caster.getEyeHeight() / 2;
            //ParticleUtils.playSweepParticle(FootworkParticles.CIRCLE.get(), caster, starting, 0, 5, Color.WHITE, offset);
            CombatUtils.setHandCooldown(caster, InteractionHand.MAIN_HAND, 0, true);
        }
        return super.equippedTick(caster, stats);
    }

    @Override
    public void onProc(LivingEntity caster,
                       Event procPoint,
                       STATE state,
                       SkillData stats,
                       @Nullable LivingEntity target) {
        if (state != STATE.ACTIVE || procPoint.getPhase() != EventPriority.HIGHEST) return;
        if (procPoint instanceof MeleePostureEvent.Parry lae && lae.getEntity() == caster) {
            lae.setPostureConsumption(0);
            if (target != null)
                CombatData.getCap(lae.getAttacker()).consumePosture(caster, CombatUtils.getPostureAtk(caster, target, InteractionHand.MAIN_HAND, null, (float) caster.getAttributeValue(Attributes.ATTACK_DAMAGE), caster.getMainHandItem()));
            lae.setResult(Event.Result.ALLOW);
        }
        if (procPoint instanceof ProjectileDefendEvent.Parry lae && lae.getEntity() == caster) {
            lae.setPostureConsumption(0);
            if(lae.getProjectile().getOwner() instanceof LivingEntity le)
                CombatData.getCap(le).consumePosture(caster, CombatUtils.getPostureAtk(caster, target, InteractionHand.MAIN_HAND, null, (float) caster.getAttributeValue(Attributes.ATTACK_DAMAGE), caster.getMainHandItem()));
            lae.setResult(Event.Result.ALLOW);
        }
        if (procPoint instanceof GainAdrenalineEvent gme) {
            gme.setQuantity(0);
        }
        if (procPoint instanceof BasicSweepEvent s) {
            s.setColor(Color.GREEN);
        }
    }

    @Override
    public boolean onStateChange(LivingEntity caster, SkillData prev, STATE from, STATE to) {
        if (from == STATE.INACTIVE && to == STATE.HOLSTERED && cast(caster, 1)) {
            CasterData.getCap(caster).removeActiveTag(SkillTags.state);
            //SkillUtils.addAttribute(caster, Attributes.ATTACK_DAMAGE, bad);
            activate(caster, 5 * prev.getEffectiveness());
            CombatUtils.triggerSteveTime(caster, 20);
            return true;
        }
        if (from == STATE.ACTIVE && to == STATE.COOLING) {
            //SkillUtils.removeAttribute(caster, Attributes.ATTACK_DAMAGE, bad);
            prev.setState(STATE.INACTIVE);
            return true;
        }
        return instantCast(prev, from, to);
    }
}
