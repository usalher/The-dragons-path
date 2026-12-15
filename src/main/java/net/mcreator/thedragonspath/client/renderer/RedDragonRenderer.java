package net.mcreator.thedragonspath.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedragonspath.entity.RedDragonEntity;
import net.mcreator.thedragonspath.client.model.ModelDragonRojo;

public class RedDragonRenderer extends MobRenderer<RedDragonEntity, LivingEntityRenderState, ModelDragonRojo> {
	private final Identifier entityTexture = Identifier.parse("the_dragons_path:textures/entities/dragon_rojo.png");

	public RedDragonRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelDragonRojo(context.bakeLayer(ModelDragonRojo.LAYER_LOCATION)), 0.5f);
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
}