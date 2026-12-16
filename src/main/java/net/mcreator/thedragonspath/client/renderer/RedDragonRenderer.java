package net.mcreator.thedragonspath.client.renderer;

import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.util.context.ContextKey;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.AnimationDefinition;

import net.mcreator.thedragonspath.procedures.RedDragonPlaybackConditionProcedure;
import net.mcreator.thedragonspath.entity.RedDragonEntity;
import net.mcreator.thedragonspath.client.model.animations.DragonRojoAnimation;
import net.mcreator.thedragonspath.client.model.ModelDragonRojo;

import java.util.Map;

public class RedDragonRenderer extends MobRenderer<RedDragonEntity, LivingEntityRenderState, ModelDragonRojo> {
	private final Identifier entityTexture = Identifier.parse("the_dragons_path:textures/entities/dragon_rojo.png");

	public RedDragonRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelDragonRojo.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(RedDragonEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelDragonRojo {
		private final KeyframeAnimation keyframeAnimation0;
		private final KeyframeAnimation keyframeAnimation1;
		private final KeyframeAnimation keyframeAnimation2;
		private final KeyframeAnimation keyframeAnimation3;
		private final KeyframeAnimation keyframeAnimation4;
		private final KeyframeAnimation keyframeAnimation5;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = safeBake(DragonRojoAnimation.idle);
			this.keyframeAnimation1 = safeBake(DragonRojoAnimation.walk);
			this.keyframeAnimation2 = safeBake(DragonRojoAnimation.run);
			this.keyframeAnimation3 = safeBake(DragonRojoAnimation.vuelo);
			this.keyframeAnimation4 = safeBake(DragonRojoAnimation.despegar);
			this.keyframeAnimation5 = safeBake(DragonRojoAnimation.morder);
		}

		private KeyframeAnimation safeBake(AnimationDefinition source) {
			try {
				return source.bake(root);
			} catch (IllegalArgumentException e) {
				return new AnimationDefinition(0, false, Map.of()).bake(root);
			}
		}

		@Override
		public void setupAnim(LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			RedDragonEntity entity = state.getRenderData(ENTITY_KEY);
			this.keyframeAnimation0.apply(entity.animationState0, state.ageInTicks, 1f);
			this.keyframeAnimation1.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1f, 1f);
			if (RedDragonPlaybackConditionProcedure.execute(entity))
				this.keyframeAnimation2.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1f, 1f);
			this.keyframeAnimation3.apply(entity.animationState3, state.ageInTicks, 1f);
			this.keyframeAnimation4.apply(entity.animationState4, state.ageInTicks, 1f);
			this.keyframeAnimation5.apply(entity.animationState5, state.ageInTicks, 1f);
			super.setupAnim(state);
		}
	}

	public static final ContextKey<RedDragonEntity> ENTITY_KEY = new ContextKey<>(Identifier.parse("the_dragons_path:red_dragon_entity"));

	@EventBusSubscriber(Dist.CLIENT)
	public static class EntityStateAdder {
		@SubscribeEvent
		private static void registerRenderStateModifiersEvent(RegisterRenderStateModifiersEvent event) {
			event.registerEntityModifier(RedDragonRenderer.class, (entity, state) -> state.setRenderData(ENTITY_KEY, entity));
		}
	}
}