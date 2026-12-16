package net.mcreator.thedragonspath.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class RedDragonAnimationFlightConditionProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		return Blocks.AIR == (world.getBlockState(BlockPos.containing(x, y - 3, z))).getBlock();
	}
}