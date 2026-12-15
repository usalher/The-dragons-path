/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedragonspath.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.thedragonspath.client.gui.RaceSelectionGUIScreen;

@EventBusSubscriber(Dist.CLIENT)
public class TheDragonsPathModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(TheDragonsPathModMenus.RACE_SELECTION_GUI.get(), RaceSelectionGUIScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}