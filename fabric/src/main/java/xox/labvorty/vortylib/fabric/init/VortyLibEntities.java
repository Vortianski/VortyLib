package xox.labvorty.vortylib.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import xox.labvorty.vortylib.VortyLibMod;
import xox.labvorty.vortylib.entity.SeatEntity;

public class VortyLibEntities {
    private static final EntityType<SeatEntity> SEAT_ENTITY = register(
            "seat_entity",
            EntityType.Builder.<SeatEntity>of(SeatEntity::new, MobCategory.MISC)
                    .noSummon()
                    .noSave()
                    .sized(0.1F, 0.1F)
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, name);

        return Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                id,
                builder.build(id.toString())
        );
    }

    public static void register() {
        xox.labvorty.vortylib.init.VortyLibEntities.SEAT_ENTITY = () -> SEAT_ENTITY;
    }
}