package net.actualaubrey.tf2buffmod.entity.custom.BottleProjectile;

import net.actualaubrey.tf2buffmod.config.Tf2BuffModCommonConfigs;
import net.actualaubrey.tf2buffmod.entity.ModEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class BottleProjectileEntity extends ThrowableProjectile {
    public BottleProjectileEntity(EntityType<? extends BottleProjectileEntity> entityType, Level level) {
        super(entityType, level);
    }

    public BottleProjectileEntity(Level level, LivingEntity shooter) {
        super(ModEntities.BOTTLE_PROJECTILE.get(), shooter, level);
    }


    @Override
    protected void updateRotation() {
        super.updateRotation();
    }

    @Override
    protected void defineSynchedData() {

    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {

    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);

        Entity entity = result.getEntity();

        if (entity != this.getOwner()) {
            entity.hurt(this.damageSources().thrown(this, this.getOwner()), Tf2BuffModCommonConfigs.BOTTLEPROJECTILE_DAMAGE.get().floatValue());
        }
    }


    public void shootAtTarget(LivingEntity target, float velocity) {
        double x = target.getX() - this.getX();
        double y = target.getEyeY() - this.getY();
        double z = target.getZ() - this.getZ();

        this.shoot(x, y, z, velocity, 1.0F);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);

        this.playSound(SoundEvents.GLASS_BREAK, 1.0F, 1.0F);

        this.discard();
    }

    @Override
    public void tick() {
        super.tick();

    }
    @Override
    protected float getGravity() {
        return 0.03F;
    }
}