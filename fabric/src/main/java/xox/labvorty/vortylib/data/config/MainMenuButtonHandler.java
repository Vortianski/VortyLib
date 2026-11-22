package xox.labvorty.vortylib.data.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import xox.labvorty.vortylib.configs.ClientConfig;
import xox.labvorty.vortylib.gui.screen.ModListScreen;
import xox.labvorty.vortylib.gui.widget.ThemedButton;

public class MainMenuButtonHandler {
    private static final int SIZE = 20;

    public static void register() {
        ScreenEvents.AFTER_INIT.register((minecraft, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof TitleScreen && ClientConfig.MENU_BUTTON.get()) {
                Screens.getButtons(screen).add(buildButton(screen.width / 2 + 104, screen.height / 4 + 56));
            } else if (screen instanceof PauseScreen && ClientConfig.PAUSE_BUTTON.get()) {
                Screens.getButtons(screen).add(buildButton(screen.width / 2 + 111, screen.height / 4 + 50));
            }
        });
    }

    private static ThemedButton buildButton(int x, int y) {
        return ThemedButton.builder(Component.literal("V"), b -> {
            Minecraft minecraft = Minecraft.getInstance();

            minecraft.setScreen(new ModListScreen(minecraft.screen));
        }).bounds(x, y, SIZE, SIZE).build();
    }
}