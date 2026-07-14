package net.actualaubrey.tf2buffmod.entity.custom.Soldier;

import net.actualaubrey.tf2buffmod.config.Tf2BuffModCommonConfigs;
import net.actualaubrey.tf2buffmod.entity.custom.BottleProjectile.BottleProjectileEntity;
import net.actualaubrey.tf2buffmod.sounds.ModSounds;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.entity.LivingEntity;

    public class SoldierEntity extends Monster {
        private static final EntityDataAccessor<Boolean> ATTACKING =
                SynchedEntityData.defineId(SoldierEntity.class, EntityDataSerializers.BOOLEAN);

    public SoldierEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);

                if (!this.level().isClientSide()) {

                    this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(Tf2BuffModCommonConfigs.SOLDIER_HEALTH.get());

                    this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(Tf2BuffModCommonConfigs.SOLDIER_SPEED.get());

                    this.setHealth(this.getMaxHealth());
                }
            }

        public final AnimationState idleAnimationState = new AnimationState();
        private int idleAnimationTimeout = 0;

        public final AnimationState attackAnimationState = new AnimationState();
        public int attackAnimationTimeout = 0;
        private int attackTicks = 0;

        @Nullable
        private LivingEntity attackTarget;

        @Override
        public void tick() {
            super.tick();

            if (this.level().isClientSide()) {
                setupAnimationsStates();
            }

            if (attackTicks > 0) {
                attackTicks--;

                if (attackTicks == 30) {
                    throwBottle();
                }

                if (attackTicks == 0) {
                    setAttacking(false);
                    attackAnimationState.stop();
                    attackTarget = null;
                }
                    if (isAttacking()) {
                        this.getNavigation().stop();
                }
            }
        }

        private void setupAnimationsStates() {
            if (this.idleAnimationTimeout <= 0) {
                this.idleAnimationTimeout = this.random.nextInt(40) + 80;
                this.idleAnimationState.start(this.tickCount);
            } else {
                --this.idleAnimationTimeout;
            }

                if (this.isAttacking() && attackAnimationTimeout <= 0) {
                    attackAnimationTimeout = 40;
                    attackAnimationState.start(this.tickCount);

                } else {
                    --this.attackAnimationTimeout;
                }

                if(!this.isAttacking()) {
                    attackAnimationState.stop();
                }
            }

        @Override
        protected void updateWalkAnimation(float pPartialTick) {
            float f;
            if(this.getPose() == Pose.STANDING) {
                f = Math.min(pPartialTick * 6F, 1f);
            } else {
                f = 0f;
            }

            this.walkAnimation.update(f, 0.2f);
        }

        public void setAttacking(boolean attacking) {
            this.entityData.set(ATTACKING, attacking);
        }
        public boolean isAttacking() {
            return this.entityData.get(ATTACKING);

        }

        @Override
        protected void defineSynchedData() {
            super.defineSynchedData();
            this.entityData.define(ATTACKING, false);
        }
        public void startAttackAnimation() {
            attackTarget = this.getTarget();

            attackTicks = 40;

            setAttacking(true);

            attackAnimationState.start(this.tickCount);
        }
        private void throwBottle() {
            if (attackTarget == null) {
                return;
            }

            BottleProjectileEntity bottle = new BottleProjectileEntity(level(), this);

            double xOffset = -Math.sin(Math.toRadians(getYRot())) * 0.6D;
            double zOffset =  Math.cos(Math.toRadians(getYRot())) * 0.6D;

            bottle.setPos(
                    getX() + xOffset,
                    getEyeY() - 0.2D,
                    getZ() + zOffset
            );

            bottle.shootAtTarget(attackTarget, 1.2F);

            level().addFreshEntity(bottle);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(0, new FloatGoal(this));

            this.goalSelector.addGoal(1, new SoldierAttackGoal(this, 1.0D, true));

            this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 3f));
            this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
            this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0D));

            this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));

        }
        public static AttributeSupplier.Builder createAttributes() {
            return Monster.createMonsterAttributes()
                    .add(Attributes.MAX_HEALTH, 200)
                    .add(Attributes.MOVEMENT_SPEED, 0.5)
                    .add(Attributes.FOLLOW_RANGE, 64.0);
        }

        @Nullable
        @Override
        protected SoundEvent getAmbientSound() {
          return ModSounds.SOLDIERIDLESOUND.get();
        }
        @Nullable
        @Override
        protected SoundEvent getHurtSound(DamageSource pDamageSource) {
            return super.getHurtSound(pDamageSource);
        }
        @Nullable
        @Override
        protected SoundEvent getDeathSound() {
            return ModSounds.SOLDIERDEATHSOUND.get();
        }
    }
