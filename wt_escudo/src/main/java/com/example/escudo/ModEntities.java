package com.example.escudo;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "escudo");

    public static final RegistryObject<EntityType<EscudoEntity>> ESCUDO_ENTITY =
        ENTITIES.register("escudo_entity", () ->
            EntityType.Builder.<EscudoEntity>of(EscudoEntity::new, MobCategory.MISC)
                .sized(1.0F, 1.0F)
                .build("escudo_entity"));
}
