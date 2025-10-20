package com.example.escudo;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;

public class EscudoBlock extends Block {
    public EscudoBlock() {
        super(BlockBehaviour.Properties.of(Material.STONE).strength(20.0F).noOcclusion());
    }
}