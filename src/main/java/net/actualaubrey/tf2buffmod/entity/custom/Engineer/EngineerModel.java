package net.actualaubrey.tf2buffmod.entity.custom.Engineer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class EngineerModel<T extends Entity> extends HierarchicalModel<T> {

	private final ModelPart controller;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart bone18;
	private final ModelPart torso;
	private final ModelPart left_arm;
	private final ModelPart bone13;
	private final ModelPart bone14;
	private final ModelPart left_hand;
	private final ModelPart fingers2;
	private final ModelPart bone6;
	private final ModelPart bone7;
	private final ModelPart bone8;
	private final ModelPart bone9;
	private final ModelPart bone10;
	private final ModelPart right_arm;
	private final ModelPart bone11;
	private final ModelPart bone12;
	private final ModelPart right_hand;
	private final ModelPart fingers;
	private final ModelPart bone;
	private final ModelPart bone2;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone17;
	private final ModelPart left_leg;
	private final ModelPart bone15;
	private final ModelPart right_leg;
	private final ModelPart bone16;

	public EngineerModel(ModelPart root) {
		this.controller = root.getChild("controller");
		this.body = this.controller.getChild("body");
		this.head = this.body.getChild("head");
		this.bone18 = this.body.getChild("bone18");
		this.torso = this.body.getChild("torso");
		this.left_arm = this.torso.getChild("left_arm");
		this.bone13 = this.left_arm.getChild("bone13");
		this.bone14 = this.left_arm.getChild("bone14");
		this.left_hand = this.bone14.getChild("left_hand");
		this.fingers2 = this.left_hand.getChild("fingers2");
		this.bone6 = this.fingers2.getChild("bone6");
		this.bone7 = this.fingers2.getChild("bone7");
		this.bone8 = this.fingers2.getChild("bone8");
		this.bone9 = this.fingers2.getChild("bone9");
		this.bone10 = this.fingers2.getChild("bone10");
		this.right_arm = this.torso.getChild("right_arm");
		this.bone11 = this.right_arm.getChild("bone11");
		this.bone12 = this.right_arm.getChild("bone12");
		this.right_hand = this.bone12.getChild("right_hand");
		this.fingers = this.right_hand.getChild("fingers");
		this.bone = this.fingers.getChild("bone");
		this.bone2 = this.fingers.getChild("bone2");
		this.bone3 = this.fingers.getChild("bone3");
		this.bone4 = this.fingers.getChild("bone4");
		this.bone5 = this.fingers.getChild("bone5");
		this.bone17 = this.torso.getChild("bone17");
		this.left_leg = this.body.getChild("left_leg");
		this.bone15 = this.left_leg.getChild("bone15");
		this.right_leg = this.body.getChild("right_leg");
		this.bone16 = this.right_leg.getChild("bone16");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition controller = partdefinition.addOrReplaceChild("controller", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5F, -18.4F, 3.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition body = controller.addOrReplaceChild("body", CubeListBuilder.create().texOffs(68, 21).addBox(-2.0F, -32.8F, -7.5F, 8.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(72, 107).addBox(-1.0F, -33.0F, -7.0F, 6.0F, 7.0F, 13.0F, new CubeDeformation(0.01F)), PartPose.offset(-0.5F, 49.4F, -23.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 121).addBox(-3.0F, -6.9F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0001F))
		.texOffs(118, 102).addBox(-1.0F, -4.9F, -3.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.0001F))
		.texOffs(116, 53).addBox(-3.6F, -4.9F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0001F))
		.texOffs(64, 121).addBox(4.0F, -5.35F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.01F))
		.texOffs(110, 107).addBox(-3.6F, -9.9F, -5.0F, 9.0F, 4.0F, 10.0F, new CubeDeformation(0.0001F))
		.texOffs(94, 136).addBox(-4.6F, -10.9F, -2.0F, 11.0F, 4.0F, 4.0F, new CubeDeformation(0.0001F))
		.texOffs(72, 93).addBox(-4.6F, -6.9F, -6.0F, 11.0F, 2.0F, 12.0F, new CubeDeformation(0.0001F))
		.texOffs(136, 102).addBox(-1.0F, -4.9F, 1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.0001F)), PartPose.offset(1.0F, -55.0F, 0.0F));

		PartDefinition bone18 = body.addOrReplaceChild("bone18", CubeListBuilder.create().texOffs(112, 21).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 5.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(148, 92).addBox(-0.55F, 0.1F, -5.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(148, 86).addBox(-0.55F, 0.1F, 0.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -36.8F, 0.0F));

		PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -4.0F, -13.0F, 9.0F, 13.0F, 25.0F, new CubeDeformation(0.0F))
		.texOffs(68, 0).addBox(-1.55F, 9.0F, -9.0F, 8.0F, 4.0F, 17.0F, new CubeDeformation(0.0F))
		.texOffs(148, 8).addBox(2.55F, 6.8F, 0.0F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(148, 80).addBox(2.55F, 6.8F, -5.0F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(148, 86).addBox(2.95F, 10.0F, 0.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(148, 92).addBox(2.95F, 10.0F, -5.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -49.8F, 0.0F));

		PartDefinition cube_r1 = torso.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(36, 93).addBox(-1.0F, -19.0F, -10.0F, 6.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6F, 11.1F, 10.2F, 0.0265F, 0.2618F, 0.0524F));

		PartDefinition cube_r2 = torso.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 93).addBox(-0.9F, -19.2F, -10.0F, 6.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6F, 11.4F, -3.6F, -0.0411F, -0.2618F, 0.0524F));

		PartDefinition left_arm = torso.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5F, -3.6F, 12.0F, -1.2217F, 0.0F, 0.0F));

		PartDefinition bone13 = left_arm.addOrReplaceChild("bone13", CubeListBuilder.create(), PartPose.offset(0.5F, -4.0344F, 0.9689F));

		PartDefinition cube_r3 = bone13.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(58, 38).addBox(-5.0F, -6.0F, -1.0F, 10.0F, 10.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition bone14 = left_arm.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offset(0.5F, -3.0344F, 18.9689F));

		PartDefinition cube_r4 = bone14.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(56, 67).addBox(-5.0F, -5.0F, 3.0F, 10.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4F, -4.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition left_hand = bone14.addOrReplaceChild("left_hand", CubeListBuilder.create().texOffs(112, 67).addBox(-25.4F, -64.1583F, -7.7084F, 8.0F, 7.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.3F, 63.2997F, 3.0879F, -2.8972F, 0.0F, 3.1416F));

		PartDefinition fingers2 = left_hand.addOrReplaceChild("fingers2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone6 = fingers2.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bone6.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(146, 64).addBox(-0.9115F, -1.5429F, -5.899F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.6F, -62.1583F, -3.4084F, 0.0208F, 0.6761F, -0.2176F));

		PartDefinition bone7 = fingers2.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offset(-23.0F, -62.0F, -4.0F));

		PartDefinition cube_r6 = bone7.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(84, 144).addBox(-1.3317F, -1.1176F, -7.9981F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, -1.0583F, -1.8084F, 0.1772F, 0.1719F, 0.0306F));

		PartDefinition bone8 = fingers2.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offset(-22.0F, -64.0F, -6.0F));

		PartDefinition cube_r7 = bone8.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(124, 136).addBox(-0.4608F, -1.1016F, -9.8872F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 0.8417F, 0.2916F, 0.1572F, 0.0431F, 0.0068F));

		PartDefinition bone9 = fingers2.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offset(-20.0F, -63.0F, -6.0F));

		PartDefinition cube_r8 = bone9.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(62, 141).addBox(-0.5812F, -1.1016F, -8.9499F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, -0.1583F, 0.2916F, 0.1577F, -0.0862F, -0.0137F));

		PartDefinition bone10 = fingers2.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offset(-18.0F, -63.0F, -5.0F));

		PartDefinition cube_r9 = bone10.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(94, 127).addBox(-0.6753F, -2.014F, -5.8485F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, 0.8417F, -0.7084F, 0.0F, -0.2182F, 0.0873F));

		PartDefinition right_arm = torso.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0F, -3.2F, -13.0F, 1.2217F, 0.0F, 0.0F));

		PartDefinition bone11 = right_arm.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offset(-1.0F, -4.1712F, -0.5931F));

		PartDefinition cube_r10 = bone11.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 38).addBox(-4.0F, -6.0F, -18.0F, 10.0F, 10.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition bone12 = right_arm.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offset(-1.0F, -2.5712F, -17.5931F));

		PartDefinition cube_r11 = bone12.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 67).addBox(-4.0F, -5.0F, -21.0F, 10.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition right_hand = bone12.addOrReplaceChild("right_hand", CubeListBuilder.create().texOffs(116, 37).addBox(-5.4F, -3.2605F, -8.7545F, 8.0F, 7.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, 5.2163F, -26.0616F, 2.8972F, 0.0F, 3.1416F));

		PartDefinition fingers = right_hand.addOrReplaceChild("fingers", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone = fingers.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r12 = bone.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(148, 0).addBox(-0.6666F, -1.5877F, 0.982F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1F, -1.2605F, -5.0545F, -0.0208F, -0.6761F, -0.2176F));

		PartDefinition bone2 = fingers.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r13 = bone2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(104, 144).addBox(-0.6683F, -1.2912F, 0.8811F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4F, -2.1605F, -2.6545F, -0.1772F, -0.1719F, 0.0306F));

		PartDefinition bone3 = fingers.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r14 = bone3.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 137).addBox(-0.9172F, -1.258F, 0.8957F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1F, -2.2605F, -2.7545F, -0.1572F, -0.0431F, 0.0068F));

		PartDefinition bone4 = fingers.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r15 = bone4.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(142, 121).addBox(-1.1654F, -1.258F, 0.8903F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -2.2605F, -2.7545F, -0.1577F, 0.0862F, -0.0137F));

		PartDefinition bone5 = fingers.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r16 = bone5.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(146, 72).addBox(-1.2929F, -0.9742F, 0.7358F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, -2.2605F, -2.7545F, 0.0F, 0.2182F, 0.0873F));

		PartDefinition bone17 = torso.addOrReplaceChild("bone17", CubeListBuilder.create(), PartPose.offset(4.6F, 8.0F, 7.0F));

		PartDefinition cube_r17 = bone17.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(118, 0).addBox(-1.7508F, -6.2063F, -5.7209F, 5.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, -4.7F, -12.2F, -0.0436F, -0.0262F, 0.0196F));

		PartDefinition cube_r18 = bone17.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(118, 83).addBox(-1.8161F, -5.8921F, -5.199F, 5.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -5.0F, -2.0F, 0.0436F, -0.0262F, 0.0262F));

		PartDefinition left_leg = body.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(2.0F, -25.9F, 4.0F));

		PartDefinition cube_r19 = left_leg.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(32, 136).addBox(-2.0F, -2.0F, 0.0F, 6.0F, 5.0F, 9.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-1.0F, -0.1F, 0.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition bone15 = left_leg.addOrReplaceChild("bone15", CubeListBuilder.create().texOffs(146, 19).addBox(3.0F, 7.1F, -2.0F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 8.9F, -1.0F));

		PartDefinition cube_r20 = bone15.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(32, 121).addBox(-2.0F, -11.0F, -8.0F, 6.0F, 5.0F, 10.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-1.0F, 8.0F, -8.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition right_leg = body.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(1.0F, -25.7F, -4.7F));

		PartDefinition cube_r21 = right_leg.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(64, 127).addBox(-2.0F, -11.0F, -4.0F, 6.0F, 5.0F, 9.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, 4.7F, 8.7F, 1.5708F, 0.0F, 0.0F));

		PartDefinition bone16 = right_leg.addOrReplaceChild("bone16", CubeListBuilder.create().texOffs(146, 27).addBox(4.0F, 7.1F, -2.3F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 8.7F, 0.0F));

		PartDefinition cube_r22 = bone16.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(110, 121).addBox(-2.0F, -12.0F, -8.0F, 6.0F, 5.0F, 10.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, 8.0F, -9.3F, -1.5708F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		if (!((EngineerEntity) entity).isAttacking()) {
			this.animate(((EngineerEntity) entity).idleAnimationState, EngineerAnimationDefinitions.idle, ageInTicks, 1f);
		}

		if (!((EngineerEntity) entity).isAttacking()) {
			this.animateWalk(EngineerAnimationDefinitions.walk, limbSwing, limbSwingAmount, 2f, 2.5f);
		}
		this.animate(((EngineerEntity) entity).attackAnimationState, EngineerAnimationDefinitions.slam, ageInTicks, 1f);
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