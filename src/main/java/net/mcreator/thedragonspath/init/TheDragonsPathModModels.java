/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedragonspath.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.thedragonspath.client.model.ModelDragonRojo;

@EventBusSubscriber(Dist.CLIENT)
public class TheDragonsPathModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ModelDragonRojo.LAYER_LOCATION, ModelDragonRojo::createBodyLayer);
	}
}