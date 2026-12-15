package net.mcreator.thedragonspath.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.thedragonspath.network.TheDragonsPathModVariables;

public class TaurukKaproSelectionProcedureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			TheDragonsPathModVariables.PlayerVariables _vars = entity.getData(TheDragonsPathModVariables.PLAYER_VARIABLES);
			_vars.selected_race = "Tauruk-kapro";
			_vars.has_chosen_race = true;
			_vars.markSyncDirty();
		}
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
			_livingEntity0.getAttribute(Attributes.MAX_HEALTH).setBaseValue(26);
		if (entity instanceof LivingEntity _entity)
			_entity.setHealth(26);
		{
			TheDragonsPathModVariables.PlayerVariables _vars = entity.getData(TheDragonsPathModVariables.PLAYER_VARIABLES);
			_vars.Strenth = 15;
			_vars.Magic_power = 0.6;
			_vars.markSyncDirty();
		}
	}
}