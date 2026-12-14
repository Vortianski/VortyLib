package xox.labvorty.vortylib.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.vortylib.VortyLibMod;
import xox.labvorty.vortylib.entity.SeatEntity;

public class VortyLibEntities {
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, VortyLibMod.MOD_ID);
    private static final DeferredHolder<EntityType<?>, EntityType<SeatEntity>> SEAT_ENTITY = ENTITIES.register(
            "seat_entity",
            () -> EntityType.Builder.<SeatEntity>of(
                    SeatEntity::new,
                    MobCategory.MISC
            ).noSummon()
                    .sized(0, 0)
                    .build("seat_entity")
    );

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
        xox.labvorty.vortylib.init.VortyLibEntities.SEAT_ENTITY = SEAT_ENTITY;
    }
}
