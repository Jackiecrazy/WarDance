package jackiecrazy.wardance.config.weapon.interactions;

import jackiecrazy.footwork.entity.flyingweapon.FlyingWeaponEffect;
import jackiecrazy.footwork.move.motionframe.*;
import jackiecrazy.footwork.utils.EasingFunctionEnum;
import jackiecrazy.wardance.utils.SweepAnimationBuilder;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class Animation extends WeaponInteractions.WeaponInteraction {
    public static final WeaponInteractions.InteractionGroup CIRCLE = new Animation().setAction(SweepAnimationBuilder.managerFromBasic(10, SweepAttack.SWEEPTYPE.CIRCLE, 3, HitInfo.BREACH, 5)).asGroup();
    private static final List<MotionFrame> UPSWING = List.of(
            new MotionFrame(new Vec3(0, -1, 1), new Vec3(0, 0, -0.5), 180),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1.5),180)
    );
    private static final List<MotionFrame> STAB = List.of(
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, -0.5)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1.5)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1.5))
    );
    private static final List<MotionFrame> STAB_BREACH = List.of(
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, -0.5)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1.5)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1.5))
    );
    private static final List<MotionFrame> STAB_SHADOW = List.of(
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, -0.5)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1.5)),
            new MotionFrame(new Vec3(0, 0, 1), new Vec3(0, 0, 1.5))
    );
    public static final WeaponInteractions.InteractionGroup FLURRY_BREACH = new Animation().setAction(
            new MotionManagers.DefinitionMM(new MotionGroup(STAB_SHADOW, EasingFunctionEnum.OUT_CUBIC, 3, new FrameEffects().setEffects(FlyingWeaponEffect.WEAPON, FlyingWeaponEffect.TRAIL, FlyingWeaponEffect.BIG_SHADOW).setHit(HitInfo.THROWN))),
            new MotionManagers.DefinitionMM(new MotionGroup(STAB_SHADOW, EasingFunctionEnum.OUT_CUBIC, 3)),
            new MotionManagers.DefinitionMM(new MotionGroup(STAB_SHADOW, EasingFunctionEnum.OUT_CUBIC, 3)),
            new MotionManagers.DefinitionMM(new MotionGroup(STAB_BREACH, EasingFunctionEnum.OUT_CUBIC, 10, new FrameEffects().setEffects(FlyingWeaponEffect.WEAPON, FlyingWeaponEffect.TRAIL, FlyingWeaponEffect.BIG_SHADOW).copyWithHit(HitInfo.BREACH)))
    ).asGroup();
    public static final WeaponInteractions.InteractionGroup FLURRY = new Animation().setAction(
            new MotionManagers.DefinitionMM(new MotionGroup(STAB, EasingFunctionEnum.OUT_CUBIC, 3, new FrameEffects().setEffects(FlyingWeaponEffect.WEAPON, FlyingWeaponEffect.TRAIL).setHit(HitInfo.THROWN))),
            new MotionManagers.DefinitionMM(new MotionGroup(STAB, EasingFunctionEnum.OUT_CUBIC, 3, new FrameEffects().setEffects(FlyingWeaponEffect.WEAPON, FlyingWeaponEffect.TRAIL).setHit(HitInfo.THROWN))),
            new MotionManagers.DefinitionMM(new MotionGroup(STAB, EasingFunctionEnum.OUT_CUBIC, 3, new FrameEffects().setEffects(FlyingWeaponEffect.WEAPON, FlyingWeaponEffect.TRAIL).setHit(HitInfo.THROWN)))
            ).asGroup().addOverride(new WeaponInteractions.InteractionOverride(WeaponInteractions.BREACH_CONDITION, FLURRY_BREACH));

    public static final WeaponInteractions.InteractionGroup UPPERCUT = new Animation().setAction(
            new MotionManagers.DefinitionMM(new MotionGroup(UPSWING, EasingFunctionEnum.IN_OUT_SINE, 8, new FrameEffects()
                    .setEffects(FlyingWeaponEffect.WEAPON, FlyingWeaponEffect.TRAIL)
                    .setHit(new HitInfo(1,1,1,true,false,1.5)
                                    .withKBDir(new Vec3(0,1,0)).setSpirit_multiplier(1.2).withHitEffects(
                                            new HitEffects().setStall(20), false, true))))
            ).asGroup();

    public List<MotionManager> getAnimations() {
        return animations;
    }

    List<MotionManager> animations = null;

    public Animation() {
        super();
    }

    @Override
    public InteractionType getInteractionType() {
        return InteractionType.ANIMATE;
    }

    public Animation setAnimations(List<MotionManager> animations) {
        this.animations = animations;
        return this;
    }

    public Animation setAction(MotionManager... action){
        this.animations =List.of(action);
        return this;
    }

    @Override
    public WeaponInteractions.WeaponInteraction clone() {
        Animation clone=new Animation();
        clone.animations =this.animations;
        return clone;
    }
}
