package net.actualaubrey.tf2buffmod.entity.custom.Soldier;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.actualaubrey.tf2buffmod.entity.custom.Engineer.EngineerAnimationDefinitions;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class SoldierModel<T extends Entity> extends HierarchicalModel<T> {

	private final ModelPart controller;
	private final ModelPart torso;
	private final ModelPart head;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart bottle;
	private final ModelPart waist;
	private final ModelPart left_leg;
	private final ModelPart left_foot;
	private final ModelPart right_leg;
	private final ModelPart right_foot;

	public SoldierModel(ModelPart root) {
		this.controller = root.getChild("controller");
		this.torso = this.controller.getChild("torso");
		this.head = this.torso.getChild("head");
		this.left_arm = this.torso.getChild("left_arm");
		this.right_arm = this.torso.getChild("right_arm");
		this.bottle = this.right_arm.getChild("bottle");
		this.waist = this.controller.getChild("waist");
		this.left_leg = this.waist.getChild("left_leg");
		this.left_foot = this.left_leg.getChild("left_foot");
		this.right_leg = this.waist.getChild("right_leg");
		this.right_foot = this.right_leg.getChild("right_foot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition controller = partdefinition.addOrReplaceChild("controller", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition torso = controller.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -12.0F, -3.0F, 12.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(36, 12).addBox(0.9F, -7.0F, -3.3F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 12).addBox(-3.8F, -6.9F, -3.3F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 12).addBox(-3.8F, -5.8F, -3.3F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 12).addBox(0.9F, -5.8F, -3.3F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -11.0F, 0.0F));

		PartDefinition cube_r1 = torso.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(26, 37).addBox(-3.0F, -2.0F, -1.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3F, -9.0F, -3.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r2 = torso.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(14, 37).addBox(-2.0F, -2.0F, -1.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3F, -9.0F, -3.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create().texOffs(34, 20).addBox(-2.5F, -9.0F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 30).addBox(-3.0F, -10.5F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(36, 0).addBox(2.7F, -9.5F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(36, 0).addBox(-3.7F, -9.5F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(27, 32).addBox(-2.0F, -11.15F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(8, 48).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, -5.6F, 0.3F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(8, 48).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8F, -5.5F, 0.3F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r5 = head.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 37).addBox(2.0F, -1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, 5.6F, 0.0F, 1.5708F, 0.0F));

		PartDefinition cube_r6 = head.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 37).addBox(2.0F, -1.0F, -4.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -8.5F, -0.6F, 0.0F, 1.5708F, 0.0F));

		PartDefinition left_arm = torso.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(6.0F, -11.0F, 0.0F));

		PartDefinition cube_r7 = left_arm.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 14).addBox(-1.0F, -4.0F, -2.0F, 13.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

		PartDefinition right_arm = torso.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-6.0F, -11.0F, 0.0F));

		PartDefinition cube_r8 = right_arm.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 22).addBox(-12.0F, -3.0F, -2.0F, 13.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition bottle = right_arm.addOrReplaceChild("bottle", CubeListBuilder.create().texOffs(38, 37).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(8, 45).addBox(-1.0F, -4.0F, 0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(46, 47).addBox(-1.0F, -5.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1F, 11.45F, 0.2F, 1.5708F, 0.0F, -3.1416F));

		PartDefinition waist = controller.addOrReplaceChild("waist", CubeListBuilder.create().texOffs(36, 8).addBox(-3.0F, -6.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(34, 14).addBox(-4.0F, -8.0F, -2.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(36, 12).addBox(0.9F, -8.2F, -2.7F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 12).addBox(-3.8F, -8.2F, -2.7F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));

		PartDefinition left_leg = waist.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(14, 42).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -4.0F, 0.0F));

		PartDefinition left_foot = left_leg.addOrReplaceChild("left_foot", CubeListBuilder.create().texOffs(38, 43).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 45).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 0.0F));

		PartDefinition right_leg = waist.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(22, 42).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -4.0F, 0.0F));

		PartDefinition right_foot = right_leg.addOrReplaceChild("right_foot", CubeListBuilder.create().texOffs(46, 43).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(30, 42).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		if (!((SoldierEntity) entity).isAttacking()) {
			this.animate(((SoldierEntity) entity).idleAnimationState, EngineerAnimationDefinitions.idle, ageInTicks, 1f);
		}

		if (!((SoldierEntity) entity).isAttacking()) {
			this.animateWalk(SoldierAnimationDefinitions.walk, limbSwing, limbSwingAmount, 2f, 2.5f);
		}
		this.animate(((SoldierEntity) entity).attackAnimationState, SoldierAnimationDefinitions.bottlethrow, ageInTicks, 1f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		controller.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

@Override
public ModelPart root() {
	return controller;
}
}