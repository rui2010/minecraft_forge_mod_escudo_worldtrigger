package com.example.escudo;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, EscudoMod.MODID);

    public static final RegistryObject<Item> ESCUDO_BLOCK_ITEM = ITEMS.register("escudo_block", () -> new BlockItem(ModBlocks.ESCUDO_BLOCK.get(), new Properties().stacksTo(64)));

    public static final RegistryObject<Item> ESCUDO_ITEM = ITEMS.register("escudo_item", () -> new EscudoItem(new Item.Properties().stacksTo(1)));
}
