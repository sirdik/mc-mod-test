package com.example.mcmodtest;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block RUBY_BLOCK = register(
            "ruby_block",
            AbstractBlock.Settings.create().strength(5.0f, 6.0f).requiresTool()
    );

    public static final Block RUBY_ORE = register(
            "ruby_ore",
            AbstractBlock.Settings.create().strength(3.0f, 3.0f).requiresTool()
    );

    private static Block register(String name, AbstractBlock.Settings settings) {
        Identifier id = Identifier.of(McModTest.MOD_ID, name);
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);

        Block block = Registry.register(Registries.BLOCK, blockKey,
                new Block(settings.registryKey(blockKey)));

        Registry.register(Registries.ITEM, itemKey,
                new BlockItem(block, new Item.Settings().registryKey(itemKey)));

        return block;
    }

    public static void initialize() {
    }
}
