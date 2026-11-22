package xox.labvorty.vortylib.configs;

import xox.labvorty.vortylib.data.config.fabric.ModConfigSpec;

public class ClientConfig {
    public static final xox.labvorty.vortylib.data.config.fabric.ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<Integer> UI_THEME = BUILDER
            .comment("Determines the theme of buttons in config screens")
            .defineInRange("uiTheme", 0, 0, 2);

    public static final ModConfigSpec.ConfigValue<Integer> PANORAMA_THEME = BUILDER
            .comment("Determines the theme of panorama in config screens")
            .defineInRange("panoramaTheme", 0, 0, 2);

    public static final ModConfigSpec.ConfigValue<Boolean> MENU_BUTTON = BUILDER
            .comment("Whether config button is rendered in main menu")
            .define("menuConfigButton", true);

    public static final ModConfigSpec.ConfigValue<Boolean> PAUSE_BUTTON = BUILDER
            .comment("Whether config button is rendered in pause menu")
            .define("pauseConfigButton", true);

    public static final ModConfigSpec SPEC = BUILDER.build("vortylib", "vortylib-client.toml");
}