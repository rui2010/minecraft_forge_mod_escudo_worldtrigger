package com.example.escudo;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModTileEntities {
    public static final DeferredRegister<BlockEntityType<?>> TILE_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, EscudoMod.MODID);

    public static final RegistryObject<BlockEntityType<EscudoTileEntity>> ESCUDO_TILE_ENTITY = TILE_ENTITIES.register("escudo_tile_entity",
            () -> BlockEntityType.Builder.of(EscudoTileEntity::new, ModBlocks.ESCUDO_BLOCK.get()).build(null));
}
