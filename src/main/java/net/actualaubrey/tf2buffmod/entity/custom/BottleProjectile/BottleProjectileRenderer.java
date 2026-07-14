package net.actualaubrey.tf2buffmod.entity.custom.BottleProjectile;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.actualaubrey.tf2buffmod.entity.client.ModModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import com.mojang.blaze3d.vertex.PoseStack;
import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

 public class BottleProjectileRenderer extends EntityRenderer<BottleProjectileEntity> {

     private final BottleProjectileModel<BottleProjectileEntity> model;

     public BottleProjectileRenderer(EntityRendererProvider.Context context) {
         super(context);
         this.model = new BottleProjectileModel<>(context.bakeLayer(ModModelLayers.BOTTLE_LAYER));
     }

     @Override
     public ResourceLocation getTextureLocation(BottleProjectileEntity pEntity) {
         return new ResourceLocation(Tf2buffmod.MOD_ID, "textures/entity/bottletexture.png");
     }

     @Override
     public void render(BottleProjectileEntity entity, float entityYaw, float partialTicks,
                        PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

         poseStack.pushPose();

         VertexConsumer vertexconsumer = buffer.getBuffer(
                 RenderType.entityCutout(getTextureLocation(entity))
         );

         model.renderToBuffer(
                 poseStack,
                 vertexconsumer,
                 packedLight,
                 OverlayTexture.NO_OVERLAY,
                 1.0F,
                 1.0F,
                 1.0F,
                 1.0F
         );

         poseStack.popPose();

         super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
     }
 }