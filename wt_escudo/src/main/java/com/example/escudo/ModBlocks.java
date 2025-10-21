package com.example.escudo;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
// import文削除: Materialは不要
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, EscudoMod.MODID);

    public static final RegistryObject<Block> ESCUDO_BLOCK = BLOCKS.register("escudo_block", () -> new EscudoBlock(BlockBehaviour.Properties.of().strength(5.0F)));
}
