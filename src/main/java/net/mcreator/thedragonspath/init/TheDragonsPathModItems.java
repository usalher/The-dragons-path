/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedragonspath.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;

import net.mcreator.thedragonspath.TheDragonsPathMod;

import java.util.function.Function;

public class TheDragonsPathModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TheDragonsPathMod.MODID);
	public static final DeferredItem<Item> RED_DRAGON_SPAWN_EGG;
	static {
		RED_DRAGON_SPAWN_EGG = register("red_dragon_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(TheDragonsPathModEntities.RED_DRAGON.get())));
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}
}