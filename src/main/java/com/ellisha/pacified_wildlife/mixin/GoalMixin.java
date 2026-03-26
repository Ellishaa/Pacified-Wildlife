package com.ellisha.pacified_wildlife.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.animal.Animal;

@Mixin(NearestAttackableTargetGoal.class)
public abstract class GoalMixin extends TargetGoal {
    @Shadow protected LivingEntity target;


    
    
    @Inject(method = "findTarget", at = @At(value = "RETURN"))
    protected void onFindTarget(CallbackInfo ci) {
        if (this.target instanceof Animal && this.mob instanceof Animal) this.target = null;
    }

    @Inject(method = "setTarget", at = @At(value = "RETURN"))
    protected void onSetTarget(CallbackInfo ci) {
        if (this.target instanceof Animal && this.mob instanceof Animal) this.target = null;
    } 
    
    
    public GoalMixin(Mob mob, boolean mustSee) {
        super(mob, mustSee);
    }
}
