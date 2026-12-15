package net.mcreator.thedragonspath.client.gui;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.thedragonspath.world.inventory.RaceSelectionGUIMenu;
import net.mcreator.thedragonspath.network.RaceSelectionGUIButtonMessage;
import net.mcreator.thedragonspath.init.TheDragonsPathModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class RaceSelectionGUIScreen extends AbstractContainerScreen<RaceSelectionGUIMenu> implements TheDragonsPathModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_drakonido;
	private ImageButton imagebutton_fatum;
	private ImageButton imagebutton_felidae;
	private ImageButton imagebutton_humano;
	private ImageButton imagebutton_scarlatum;
	private ImageButton imagebutton_tauruk_kapro;
	private static final Identifier BACKGROUND = Identifier.parse("the_dragons_path:textures/screens/race_selection_gui.png");
	private static final Identifier IMAGE_0 = Identifier.parse("the_dragons_path:textures/screens/fondo_eleccion_de_raza.png");

	public RaceSelectionGUIScreen(RaceSelectionGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text, 0, 0);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + -213, this.topPos + -120, 0, 0, 426, 240, 426, 240);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
	}

	@Override
	public void init() {
		super.init();
		imagebutton_drakonido = new ImageButton(this.leftPos + -120, this.topPos + -71, 64, 64,
				new WidgetSprites(Identifier.parse("the_dragons_path:textures/screens/drakonido.png"), Identifier.parse("the_dragons_path:textures/screens/drakonido.png")), e -> {
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_drakonido);
		imagebutton_fatum = new ImageButton(this.leftPos + -120, this.topPos + 12, 64, 64, new WidgetSprites(Identifier.parse("the_dragons_path:textures/screens/fatum.png"), Identifier.parse("the_dragons_path:textures/screens/fatum.png")), e -> {
			int x = RaceSelectionGUIScreen.this.x;
			int y = RaceSelectionGUIScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RaceSelectionGUIButtonMessage(1, x, y, z));
				RaceSelectionGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_fatum);
		imagebutton_felidae = new ImageButton(this.leftPos + 52, this.topPos + -70, 64, 64, new WidgetSprites(Identifier.parse("the_dragons_path:textures/screens/felidae.png"), Identifier.parse("the_dragons_path:textures/screens/felidae.png")),
				e -> {
					int x = RaceSelectionGUIScreen.this.x;
					int y = RaceSelectionGUIScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new RaceSelectionGUIButtonMessage(2, x, y, z));
						RaceSelectionGUIButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_felidae);
		imagebutton_humano = new ImageButton(this.leftPos + 52, this.topPos + 12, 64, 64, new WidgetSprites(Identifier.parse("the_dragons_path:textures/screens/humano.png"), Identifier.parse("the_dragons_path:textures/screens/humano.png")), e -> {
		}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_humano);
		imagebutton_scarlatum = new ImageButton(this.leftPos + -32, this.topPos + -70, 64, 64,
				new WidgetSprites(Identifier.parse("the_dragons_path:textures/screens/scarlatum.png"), Identifier.parse("the_dragons_path:textures/screens/scarlatum.png")), e -> {
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_scarlatum);
		imagebutton_tauruk_kapro = new ImageButton(this.leftPos + -33, this.topPos + 12, 64, 64,
				new WidgetSprites(Identifier.parse("the_dragons_path:textures/screens/tauruk_kapro.png"), Identifier.parse("the_dragons_path:textures/screens/tauruk_kapro.png")), e -> {
					int x = RaceSelectionGUIScreen.this.x;
					int y = RaceSelectionGUIScreen.this.y;
					if (true) {
						ClientPacketDistributor.sendToServer(new RaceSelectionGUIButtonMessage(5, x, y, z));
						RaceSelectionGUIButtonMessage.handleButtonAction(entity, 5, x, y, z);
					}
				}) {
			@Override
			public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(RenderPipelines.GUI_TEXTURED, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_tauruk_kapro);
	}
}