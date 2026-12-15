// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelDragonRojo<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "dragonrojo"), "main");
	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart neck0;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart arm_left;
	private final ModelPart lower_arm_left;
	private final ModelPart foot_arm_left;
	private final ModelPart leg_left;
	private final ModelPart lower_leg_left;
	private final ModelPart foot_leg_left;
	private final ModelPart wing_left;
	private final ModelPart wing_tip_left;
	private final ModelPart arm_right;
	private final ModelPart lower_arm_right;
	private final ModelPart foot_arm_right;
	private final ModelPart leg_right;
	private final ModelPart lower_leg_right;
	private final ModelPart foot_leg_right;
	private final ModelPart wing_right;
	private final ModelPart wing_tip_right;
	private final ModelPart tail_0;
	private final ModelPart tail_1;
	private final ModelPart tail_2;
	private final ModelPart tail_3;
	private final ModelPart tail_4;
	private final ModelPart tail_5;
	private final ModelPart tail_6;
	private final ModelPart tail_7;
	private final ModelPart tail_8;

	public ModelDragonRojo(ModelPart root) {
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.neck0 = this.body.getChild("neck0");
		this.neck1 = this.neck0.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.head = this.neck2.getChild("head");
		this.jaw = this.head.getChild("jaw");
		this.arm_left = this.body.getChild("arm_left");
		this.lower_arm_left = this.arm_left.getChild("lower_arm_left");
		this.foot_arm_left = this.lower_arm_left.getChild("foot_arm_left");
		this.leg_left = this.body.getChild("leg_left");
		this.lower_leg_left = this.leg_left.getChild("lower_leg_left");
		this.foot_leg_left = this.lower_leg_left.getChild("foot_leg_left");
		this.wing_left = this.body.getChild("wing_left");
		this.wing_tip_left = this.wing_left.getChild("wing_tip_left");
		this.arm_right = this.body.getChild("arm_right");
		this.lower_arm_right = this.arm_right.getChild("lower_arm_right");
		this.foot_arm_right = this.lower_arm_right.getChild("foot_arm_right");
		this.leg_right = this.body.getChild("leg_right");
		this.lower_leg_right = this.leg_right.getChild("lower_leg_right");
		this.foot_leg_right = this.lower_leg_right.getChild("foot_leg_right");
		this.wing_right = this.body.getChild("wing_right");
		this.wing_tip_right = this.wing_right.getChild("wing_tip_right");
		this.tail_0 = this.body.getChild("tail_0");
		this.tail_1 = this.tail_0.getChild("tail_1");
		this.tail_2 = this.tail_1.getChild("tail_2");
		this.tail_3 = this.tail_2.getChild("tail_3");
		this.tail_4 = this.tail_3.getChild("tail_4");
		this.tail_5 = this.tail_4.getChild("tail_5");
		this.tail_6 = this.tail_5.getChild("tail_6");
		this.tail_7 = this.tail_6.getChild("tail_7");
		this.tail_8 = this.tail_7.getChild("tail_8");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition body = root.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-12.0F, -11.0F, -18.0F, 24.0F, 20.0F, 36.0F, new CubeDeformation(0.0F)).texOffs(121, 0)
						.addBox(-13.0F, -6.5F, -18.0F, 26.0F, 17.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(202, 0)
						.addBox(-8.0F, 7.0F, -16.5F, 16.0F, 5.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(297, 0)
						.addBox(-10.0F, -9.0F, 12.0F, 20.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(362, 0)
						.addBox(-1.5F, -15.0F, 3.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(377, 0)
						.addBox(-1.5F, -14.0F, 8.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(392, 0)
						.addBox(-1.5F, -13.0F, 13.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(407, 0)
						.addBox(-1.5F, -12.0F, 18.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -27.0F, 5.0F));

		PartDefinition neck0 = body.addOrReplaceChild("neck0",
				CubeListBuilder.create().texOffs(422, 0)
						.addBox(-9.0F, -11.5F, -10.0F, 18.0F, 17.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(483, 0)
						.addBox(-6.5F, 4.0F, -10.5F, 13.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(532, 0)
						.addBox(-1.5F, -16.5F, -4.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(547, 0)
						.addBox(-1.0F, -17.5F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -2.0F, -17.0F));

		PartDefinition neck1 = neck0.addOrReplaceChild("neck1",
				CubeListBuilder.create().texOffs(556, 0)
						.addBox(-7.5F, -11.0F, -9.5F, 15.0F, 16.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(609, 0)
						.addBox(-5.0F, 3.5F, -10.0F, 10.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(650, 0)
						.addBox(-1.5F, -16.0F, -4.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(665, 0)
						.addBox(-1.0F, -17.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -5.0F, -8.0F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2",
				CubeListBuilder.create().texOffs(674, 0)
						.addBox(-6.5F, -10.0F, -9.5F, 13.0F, 14.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(723, 0)
						.addBox(-4.0F, 2.5F, -10.0F, 8.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(760, 0)
						.addBox(-1.5F, -15.0F, -4.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(775, 0)
						.addBox(-1.0F, -16.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -5.0F, -8.0F));

		PartDefinition head = neck2.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(784, 0)
						.addBox(-9.0F, -9.5F, -15.0F, 18.0F, 15.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(853, 0)
						.addBox(-7.0F, -4.0F, -25.0F, 14.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(906, 0)
						.addBox(-7.5F, -3.5F, -27.0F, 15.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(53, 57)
						.addBox(6.0F, -4.5F, -16.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(70, 57)
						.addBox(6.3F, -3.5F, -16.6F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(87, 57)
						.addBox(9.5F, -3.5F, -17.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(98, 57)
						.addBox(4.5F, -6.5F, -17.5F, 7.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(131, 57)
						.addBox(8.0F, -3.0F, -10.5F, 4.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(162, 57)
						.addBox(10.5F, -3.5F, -3.0F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(185, 57)
						.addBox(3.5F, -4.5F, -26.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(198, 57)
						.addBox(5.4F, 3.0F, -23.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(207, 57)
						.addBox(5.4F, 2.5F, -18.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(216, 57)
						.addBox(3.15F, -11.5F, -7.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(241, 57)
						.addBox(4.65F, -13.5F, -4.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(264, 57)
						.addBox(6.15F, -15.0F, -1.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(285, 57)
						.addBox(7.65F, -17.0F, 2.0F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(304, 57)
						.addBox(9.15F, -18.5F, 5.0F, 2.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(707, 137)
						.addBox(-10.0F, -4.5F, -16.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(724, 137)
						.addBox(-10.3F, -3.5F, -16.6F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(741, 137)
						.addBox(-10.5F, -3.5F, -17.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(752, 137)
						.addBox(-11.5F, -6.5F, -17.5F, 7.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(785, 137)
						.addBox(-12.0F, -3.0F, -10.5F, 4.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(816, 137)
						.addBox(-13.5F, -3.5F, -3.0F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(839, 137)
						.addBox(-6.5F, -4.5F, -26.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(852, 137)
						.addBox(-7.4F, 3.0F, -23.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(861, 137)
						.addBox(-7.4F, 2.5F, -18.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(870, 137)
						.addBox(-9.15F, -11.5F, -7.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(895, 137)
						.addBox(-9.65F, -13.5F, -4.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(918, 137)
						.addBox(-10.15F, -15.0F, -1.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(939, 137)
						.addBox(-10.65F, -17.0F, 2.0F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(958, 137)
						.addBox(-11.15F, -18.5F, 5.0F, 2.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -5.0F, -8.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw",
				CubeListBuilder.create().texOffs(945, 0)
						.addBox(-7.0F, 0.0F, -18.5F, 14.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(0, 57)
						.addBox(-5.0F, 3.0F, -17.0F, 10.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 4.0F, -8.0F));

		PartDefinition arm_left = body.addOrReplaceChild("arm_left",
				CubeListBuilder.create().texOffs(321, 57)
						.addBox(-4.5F, -2.5F, -5.5F, 9.0F, 17.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(362, 57)
						.addBox(0.8F, -0.5F, -5.0F, 5.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offset(12.0F, -1.0F, -12.0F));

		PartDefinition lower_arm_left = arm_left.addOrReplaceChild("lower_arm_left",
				CubeListBuilder.create().texOffs(393, 57)
						.addBox(-3.5F, -2.0F, -4.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(424, 57)
						.addBox(-3.5F, 3.5F, -5.5F, 7.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 12.0F, 3.0F));

		PartDefinition foot_arm_left = lower_arm_left.addOrReplaceChild("foot_arm_left",
				CubeListBuilder.create().texOffs(453, 57)
						.addBox(-5.0F, -1.0F, -8.0F, 10.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(498, 57)
						.addBox(2.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(513, 57)
						.addBox(-1.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(528, 57)
						.addBox(-4.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 11.0F, -3.0F));

		PartDefinition leg_left = body.addOrReplaceChild("leg_left",
				CubeListBuilder.create().texOffs(543, 57)
						.addBox(-5.5F, -2.5F, -7.0F, 11.0F, 17.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(594, 57)
						.addBox(0.8F, -0.5F, -5.0F, 5.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offset(13.0F, -1.0F, 14.0F));

		PartDefinition lower_leg_left = leg_left.addOrReplaceChild("lower_leg_left",
				CubeListBuilder.create().texOffs(625, 57)
						.addBox(-3.5F, -2.0F, -4.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(656, 57)
						.addBox(-3.5F, 3.5F, -5.5F, 7.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 12.0F, 3.0F));

		PartDefinition foot_leg_left = lower_leg_left.addOrReplaceChild("foot_leg_left",
				CubeListBuilder.create().texOffs(685, 57)
						.addBox(-5.0F, -1.0F, -8.0F, 10.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(730, 57)
						.addBox(2.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(745, 57)
						.addBox(-1.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(760, 57)
						.addBox(-4.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 11.0F, -3.0F));

		PartDefinition wing_left = body.addOrReplaceChild("wing_left",
				CubeListBuilder.create().texOffs(775, 57)
						.addBox(0.0F, -5.0F, -3.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(802, 57)
						.addBox(0.5F, -3.4F, 1.5F, 5.0F, 5.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(863, 57)
						.addBox(2.0F, -4.62F, 0.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(914, 57)
						.addBox(5.0F, -9.0F, -5.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(941, 57)
						.addBox(5.5F, -7.4F, -1.5F, 5.0F, 5.0F, 27.0F, new CubeDeformation(0.0F)).texOffs(0, 90)
						.addBox(7.0F, -8.62F, -1.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(51, 90)
						.addBox(10.0F, -13.0F, -7.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(78, 90)
						.addBox(10.5F, -11.4F, -4.5F, 5.0F, 5.0F, 29.0F, new CubeDeformation(0.0F)).texOffs(147, 90)
						.addBox(12.0F, -12.62F, -3.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(198, 90)
						.addBox(15.0F, -17.0F, -9.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(225, 90)
						.addBox(15.5F, -15.4F, -7.5F, 5.0F, 5.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(298, 90)
						.addBox(17.0F, -16.62F, -5.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(349, 90)
						.addBox(20.0F, -21.0F, -11.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(376, 90)
						.addBox(20.5F, -19.4F, -10.5F, 5.0F, 5.0F, 33.0F, new CubeDeformation(0.0F)).texOffs(453, 90)
						.addBox(22.0F, -20.62F, -7.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offset(10.0F, -7.0F, -4.0F));

		PartDefinition wing_tip_left = wing_left.addOrReplaceChild("wing_tip_left",
				CubeListBuilder.create().texOffs(504, 90)
						.addBox(-2.0F, -6.5F, -4.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(523, 90)
						.addBox(-1.0F, -10.0F, -4.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(534, 90)
						.addBox(0.0F, -3.5F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(559, 90)
						.addBox(0.5F, -1.9F, 0.0F, 5.0F, 4.0F, 39.0F, new CubeDeformation(0.0F)).texOffs(648, 90)
						.addBox(2.0F, -3.12F, -1.5F, 2.0F, 4.0F, 42.0F, new CubeDeformation(0.0F)).texOffs(737, 90)
						.addBox(5.0F, -4.5F, 0.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(762, 90)
						.addBox(5.5F, -2.9F, 3.0F, 5.0F, 4.0F, 34.0F, new CubeDeformation(0.0F)).texOffs(841, 90)
						.addBox(10.0F, -5.5F, 3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(866, 90)
						.addBox(10.5F, -3.9F, 6.0F, 5.0F, 4.0F, 29.0F, new CubeDeformation(0.0F)).texOffs(935, 90)
						.addBox(15.0F, -6.5F, 6.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(960, 90)
						.addBox(15.5F, -4.9F, 9.0F, 5.0F, 4.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(0, 137)
						.addBox(20.0F, -4.5F, 9.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(25, 137)
						.addBox(20.5F, -2.9F, 12.0F, 5.0F, 4.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(98, 137)
						.addBox(22.0F, -4.12F, 10.5F, 2.0F, 4.0F, 34.0F, new CubeDeformation(0.0F)).texOffs(171, 137)
						.addBox(25.0F, -2.5F, 12.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(196, 137)
						.addBox(25.5F, -0.9F, 15.0F, 5.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(259, 137)
						.addBox(30.0F, -0.5F, 15.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(284, 137)
						.addBox(30.5F, 1.1F, 18.0F, 5.0F, 4.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(337, 137)
						.addBox(35.0F, 1.5F, 18.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(362, 137)
						.addBox(35.5F, 3.1F, 21.0F, 5.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(405, 137)
						.addBox(40.0F, 3.5F, 21.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(430, 137)
						.addBox(40.5F, 5.1F, 24.0F, 5.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(487, 137)
						.addBox(42.0F, 3.88F, 22.5F, 2.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(544, 137)
						.addBox(45.0F, 5.5F, 24.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(569, 137)
						.addBox(45.5F, 7.1F, 27.0F, 5.0F, 4.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(616, 137)
						.addBox(50.0F, 7.5F, 27.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(641, 137)
						.addBox(50.5F, 9.1F, 30.0F, 5.0F, 4.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(678, 137)
						.addBox(55.5F, 9.5F, 28.5F, 5.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offset(25.0F, -18.0F, -8.0F));

		PartDefinition arm_right = body.addOrReplaceChild("arm_right",
				CubeListBuilder.create().texOffs(975, 137)
						.addBox(-4.5F, -2.5F, -5.5F, 9.0F, 17.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(0, 176)
						.addBox(-5.8F, -0.5F, -5.0F, 5.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-12.0F, -1.0F, -12.0F));

		PartDefinition lower_arm_right = arm_right.addOrReplaceChild("lower_arm_right",
				CubeListBuilder.create().texOffs(31, 176)
						.addBox(-3.5F, -2.0F, -4.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(62, 176)
						.addBox(-3.5F, 3.5F, -5.5F, 7.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 12.0F, 3.0F));

		PartDefinition foot_arm_right = lower_arm_right.addOrReplaceChild("foot_arm_right",
				CubeListBuilder.create().texOffs(91, 176)
						.addBox(-5.0F, -1.0F, -8.0F, 10.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(136, 176)
						.addBox(2.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(151, 176)
						.addBox(-1.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(166, 176)
						.addBox(-4.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 11.0F, -3.0F));

		PartDefinition leg_right = body.addOrReplaceChild("leg_right",
				CubeListBuilder.create().texOffs(181, 176)
						.addBox(-5.5F, -2.5F, -7.0F, 11.0F, 17.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(232, 176)
						.addBox(-5.8F, -0.5F, -5.0F, 5.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-13.0F, -1.0F, 14.0F));

		PartDefinition lower_leg_right = leg_right.addOrReplaceChild("lower_leg_right",
				CubeListBuilder.create().texOffs(263, 176)
						.addBox(-3.5F, -2.0F, -4.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(294, 176)
						.addBox(-3.5F, 3.5F, -5.5F, 7.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 12.0F, 3.0F));

		PartDefinition foot_leg_right = lower_leg_right.addOrReplaceChild("foot_leg_right",
				CubeListBuilder.create().texOffs(323, 176)
						.addBox(-5.0F, -1.0F, -8.0F, 10.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(368, 176)
						.addBox(2.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(383, 176)
						.addBox(-1.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(398, 176)
						.addBox(-4.0F, 2.0F, -11.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 11.0F, -3.0F));

		PartDefinition wing_right = body.addOrReplaceChild("wing_right",
				CubeListBuilder.create().texOffs(413, 176)
						.addBox(-6.0F, -5.0F, -3.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(440, 176)
						.addBox(-5.5F, -3.4F, 1.5F, 5.0F, 5.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(501, 176)
						.addBox(-4.0F, -4.62F, 0.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(552, 176)
						.addBox(-11.0F, -9.0F, -5.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(579, 176)
						.addBox(-10.5F, -7.4F, -1.5F, 5.0F, 5.0F, 27.0F, new CubeDeformation(0.0F)).texOffs(644, 176)
						.addBox(-9.0F, -8.62F, -1.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(695, 176)
						.addBox(-16.0F, -13.0F, -7.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(722, 176)
						.addBox(-15.5F, -11.4F, -4.5F, 5.0F, 5.0F, 29.0F, new CubeDeformation(0.0F)).texOffs(791, 176)
						.addBox(-14.0F, -12.62F, -3.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(842, 176)
						.addBox(-21.0F, -17.0F, -9.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(869, 176)
						.addBox(-20.5F, -15.4F, -7.5F, 5.0F, 5.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(942, 176)
						.addBox(-19.0F, -16.62F, -5.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(993, 176)
						.addBox(-26.0F, -21.0F, -11.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(0, 213)
						.addBox(-25.5F, -19.4F, -10.5F, 5.0F, 5.0F, 33.0F, new CubeDeformation(0.0F)).texOffs(77, 213)
						.addBox(-24.0F, -20.62F, -7.5F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-10.0F, -7.0F, -4.0F));

		PartDefinition wing_tip_right = wing_right.addOrReplaceChild("wing_tip_right",
				CubeListBuilder.create().texOffs(128, 213)
						.addBox(-2.0F, -6.5F, -4.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(147, 213)
						.addBox(-1.0F, -10.0F, -4.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(158, 213)
						.addBox(-6.0F, -3.5F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(183, 213)
						.addBox(-5.5F, -1.9F, 0.0F, 5.0F, 4.0F, 39.0F, new CubeDeformation(0.0F)).texOffs(272, 213)
						.addBox(-4.0F, -3.12F, -1.5F, 2.0F, 4.0F, 42.0F, new CubeDeformation(0.0F)).texOffs(361, 213)
						.addBox(-11.0F, -4.5F, 0.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(386, 213)
						.addBox(-10.5F, -2.9F, 3.0F, 5.0F, 4.0F, 34.0F, new CubeDeformation(0.0F)).texOffs(465, 213)
						.addBox(-16.0F, -5.5F, 3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(490, 213)
						.addBox(-15.5F, -3.9F, 6.0F, 5.0F, 4.0F, 29.0F, new CubeDeformation(0.0F)).texOffs(559, 213)
						.addBox(-21.0F, -6.5F, 6.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(584, 213)
						.addBox(-20.5F, -4.9F, 9.0F, 5.0F, 4.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(643, 213)
						.addBox(-26.0F, -4.5F, 9.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(668, 213)
						.addBox(-25.5F, -2.9F, 12.0F, 5.0F, 4.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(741, 213)
						.addBox(-24.0F, -4.12F, 10.5F, 2.0F, 4.0F, 34.0F, new CubeDeformation(0.0F)).texOffs(814, 213)
						.addBox(-31.0F, -2.5F, 12.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(839, 213)
						.addBox(-30.5F, -0.9F, 15.0F, 5.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(902, 213)
						.addBox(-36.0F, -0.5F, 15.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(927, 213)
						.addBox(-35.5F, 1.1F, 18.0F, 5.0F, 4.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(980, 213)
						.addBox(-41.0F, 1.5F, 18.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 260)
						.addBox(-40.5F, 3.1F, 21.0F, 5.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(43, 260)
						.addBox(-46.0F, 3.5F, 21.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(68, 260)
						.addBox(-45.5F, 5.1F, 24.0F, 5.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(125, 260)
						.addBox(-44.0F, 3.88F, 22.5F, 2.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(182, 260)
						.addBox(-51.0F, 5.5F, 24.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(207, 260)
						.addBox(-50.5F, 7.1F, 27.0F, 5.0F, 4.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(254, 260)
						.addBox(-56.0F, 7.5F, 27.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(279, 260)
						.addBox(-55.5F, 9.1F, 30.0F, 5.0F, 4.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(316, 260)
						.addBox(-60.5F, 9.5F, 28.5F, 5.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-25.0F, -18.0F, -8.0F));

		PartDefinition tail_0 = body.addOrReplaceChild("tail_0",
				CubeListBuilder.create().texOffs(345, 260)
						.addBox(-8.0F, -8.0F, 0.0F, 16.0F, 16.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(394, 260)
						.addBox(-1.0F, -11.0F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(407, 260)
						.addBox(-7.0F, 7.0F, 0.0F, 14.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 20.0F));

		PartDefinition tail_1 = tail_0.addOrReplaceChild("tail_1",
				CubeListBuilder.create().texOffs(452, 260)
						.addBox(-7.0F, -7.0F, 0.0F, 14.0F, 14.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(497, 260)
						.addBox(-1.0F, -10.0F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(510, 260)
						.addBox(-6.0F, 6.0F, 0.0F, 12.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 2.0F, 8.0F));

		PartDefinition tail_2 = tail_1.addOrReplaceChild("tail_2",
				CubeListBuilder.create().texOffs(551, 260)
						.addBox(-6.0F, -6.0F, 0.0F, 12.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(592, 260)
						.addBox(-1.0F, -9.0F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(605, 260)
						.addBox(-5.0F, 5.0F, 0.0F, 10.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 2.0F, 8.0F));

		PartDefinition tail_3 = tail_2.addOrReplaceChild("tail_3",
				CubeListBuilder.create().texOffs(642, 260)
						.addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(679, 260)
						.addBox(-1.0F, -8.0F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(692, 260)
						.addBox(-4.0F, 4.0F, 0.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 2.0F, 8.0F));

		PartDefinition tail_4 = tail_3.addOrReplaceChild("tail_4",
				CubeListBuilder.create().texOffs(725, 260)
						.addBox(-4.5F, -4.5F, 0.0F, 9.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(760, 260)
						.addBox(-1.0F, -7.5F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(773, 260)
						.addBox(-3.5F, 3.5F, 0.0F, 7.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 1.0F, 8.0F));

		PartDefinition tail_5 = tail_4.addOrReplaceChild("tail_5",
				CubeListBuilder.create().texOffs(804, 260)
						.addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(837, 260)
						.addBox(-1.0F, -7.0F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(850, 260)
						.addBox(-3.0F, 3.0F, 0.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 8.0F));

		PartDefinition tail_6 = tail_5.addOrReplaceChild("tail_6",
				CubeListBuilder.create().texOffs(879, 260)
						.addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(908, 260)
						.addBox(-1.0F, -6.0F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(921, 260)
						.addBox(-2.0F, 2.0F, 0.0F, 4.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -1.0F, 8.0F));

		PartDefinition tail_7 = tail_6.addOrReplaceChild("tail_7",
				CubeListBuilder.create().texOffs(946, 260)
						.addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(973, 260)
						.addBox(-1.0F, -5.5F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(986, 260)
						.addBox(-1.5F, 1.5F, 0.0F, 3.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -2.0F, 8.0F));

		PartDefinition tail_8 = tail_7.addOrReplaceChild("tail_8",
				CubeListBuilder.create().texOffs(0, 291)
						.addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(25, 291)
						.addBox(-1.0F, -5.0F, 2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(38, 291)
						.addBox(-1.0F, 1.0F, 0.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(59, 291)
						.addBox(-1.5F, -4.5F, 2.0F, 3.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(74, 291)
						.addBox(-1.0F, -2.5F, 6.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -2.0F, 8.0F));

		return LayerDefinition.create(meshdefinition, 1024, 512);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}