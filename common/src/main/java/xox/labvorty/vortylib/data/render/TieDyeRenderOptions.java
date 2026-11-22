package xox.labvorty.vortylib.data.render;

import net.minecraft.resources.ResourceLocation;
import org.joml.Vector3f;

public record TieDyeRenderOptions(ResourceLocation resourceLocation, int size, Vector3f colorOne, Vector3f colorTwo, Vector3f colorThree, Vector3f colorFour, Vector3f colorFive, Vector3f colorSix, Vector3f colorSeven, Vector3f colorEight) {}