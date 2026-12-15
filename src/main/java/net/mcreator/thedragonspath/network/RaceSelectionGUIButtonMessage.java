package net.mcreator.thedragonspath.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.mcreator.thedragonspath.procedures.TaurukKaproSelectionProcedureProcedure;
import net.mcreator.thedragonspath.procedures.FelidaeSelectionProcedureProcedure;
import net.mcreator.thedragonspath.procedures.FantumSelectionProcedureProcedure;
import net.mcreator.thedragonspath.TheDragonsPathMod;

@EventBusSubscriber
public record RaceSelectionGUIButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<RaceSelectionGUIButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(TheDragonsPathMod.MODID, "race_selection_gui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, RaceSelectionGUIButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, RaceSelectionGUIButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new RaceSelectionGUIButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<RaceSelectionGUIButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final RaceSelectionGUIButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (buttonID == 1) {

			FantumSelectionProcedureProcedure.execute(entity);
		}
		if (buttonID == 2) {

			FelidaeSelectionProcedureProcedure.execute(entity);
		}
		if (buttonID == 5) {

			TaurukKaproSelectionProcedureProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		TheDragonsPathMod.addNetworkMessage(RaceSelectionGUIButtonMessage.TYPE, RaceSelectionGUIButtonMessage.STREAM_CODEC, RaceSelectionGUIButtonMessage::handleData);
	}
}