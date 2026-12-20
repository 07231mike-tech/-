package com.example.bawanmod.entity;

import com.example.bawanmod.registry.ModItems;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BawanEntity extends PathfinderMob {
    private static final EntityDataAccessor<Float> BAWAN_SIZE =
            SynchedEntityData.defineId(BawanEntity.class, EntityDataSerializers.FLOAT);

    private static final float MIN_SIZE = 0.3f;
    private static final float MAX_SIZE = 3.0f;

    public BawanEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.SCALE, 1.0D);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(BAWAN_SIZE, 1.0f);
    }

    public float getBawanSize() {
        return this.entityData.get(BAWAN_SIZE);
    }

    public void setBawanSize(float size) {
        float clamped = Mth.clamp(size, MIN_SIZE, MAX_SIZE);
        this.entityData.set(BAWAN_SIZE, clamped);
        if (this.getAttribute(Attributes.SCALE) != null) {
            this.getAttribute(Attributes.SCALE).setBaseValue(clamped);
        }
        this.refreshDimensions();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (stack.is(ModItems.BAWAN_BALL)) {
            if (!this.level().isClientSide()) {
                if (getBawanSize() < MAX_SIZE) {
                    setBawanSize(getBawanSize() + 0.25f);
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                    this.playSound(SoundEvents.GENERIC_EAT.value(), 1.0f, 1.0f);
                }
            }
            return InteractionResult.SUCCESS;
        }

        if (player.isShiftKeyDown() && stack.isEmpty()) {
            if (!this.level().isClientSide()) {
                player.getFoodData().eat(3, 0.3f);
                this.playSound(SoundEvents.PLAYER_BURP, 1.0f, 1.0f);

                float nextSize = getBawanSize() - 0.25f;
                if (nextSize <= MIN_SIZE) {
                    this.discard();
                } else {
                    setBawanSize(nextSize);
                }
            }
            return InteractionResult.SUCCESS;
        }

        if (!this.isVehicle() && getBawanSize() >= 0.8f) {
            if (!this.level().isClientSide()) {
                player.startRiding(this);
            }
            return InteractionResult.SUCCESS;
        }

        return super.mobInteract(player, hand);
    }

    @Override
    protected void tickRidden(Player player, Vec3 travelVector) {
        super.tickRidden(player, travelVector);
        this.setRot(player.getYRot(), player.getXRot() * 0.5F);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 travelVector) {
        float forward = player.zza;
        float strafe = player.xxa * 0.5F;
        if (forward <= 0.0F) {
            forward *= 0.25F;
        }
        return new Vec3(strafe, 0.0D, forward);
    }

    @Override
    protected float getRiddenSpeed(Player player) {
        return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return this.getFirstPassenger() instanceof Player player ? player : null;
    }
}

