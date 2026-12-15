package net.mcreator.thedragonspath.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.thedragonspath.network.TheDragonsPathModVariables;

public class FantumSelectionProcedureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			TheDragonsPathModVariables.PlayerVariables _vars = entity.getData(TheDragonsPathModVariables.PLAYER_VARIABLES);
			_vars.selected_race = "Fantum";
			_vars.has_chosen_race = true;
			_vars.markSyncDirty();
		}
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
			_livingEntity0.getAttribute(Attributes.MAX_HEALTH).setBaseValue(16);
		if (entity instanceof LivingEntity _entity)
			_entity.setHealth(16);
		{
			TheDragonsPathModVariables.PlayerVariables _vars = entity.getData(TheDragonsPathModVariables.PLAYER_VARIABLES);
			_vars.Strenth = 7;
			_vars.Magic_power = 1.5;
			_vars.markSyncDirty();
		}
	}
}