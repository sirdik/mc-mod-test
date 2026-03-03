package com.example.mcmodtest;

import net.minecraft.item.*;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.function.Function;

public class ModItems {

    public static final ToolMaterial RUBY_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            800, 7.0f, 2.5f, 12,
            TagKey.of(RegistryKeys.ITEM, Identifier.of(McModTest.MOD_ID, "repairs_ruby_tools"))
    );

    // RUBY must be declared before RUBY_ARMOR_MATERIAL to avoid a forward reference
    public static final Item RUBY = register("ruby", settings -> new Item(settings));

    private static final TagKey<Item> REPAIRS_RUBY_ARMOR =
            TagKey.of(RegistryKeys.ITEM, Identifier.of(McModTest.MOD_ID, "repairs_ruby_armor"));

    private static final RegistryKey<EquipmentAsset> RUBY_EQUIPMENT_ASSET =
            RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(McModTest.MOD_ID, "ruby"));

    public static final ArmorMaterial RUBY_ARMOR_MATERIAL = new ArmorMaterial(
            15,   // base durability (iron = 15, diamond = 33)
            Map.of(
                    EquipmentType.HELMET,     3,
                    EquipmentType.CHESTPLATE, 7,
                    EquipmentType.LEGGINGS,   5,
                    EquipmentType.BOOTS,      3
            ),
            12,                              // enchantability
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            1.0f,                            // toughness
            0.0f,                            // knockback resistance
            REPAIRS_RUBY_ARMOR,
            RUBY_EQUIPMENT_ASSET
    );

    // --- Weapons & Tools ---
    public static final Item RUBY_SWORD   = register("ruby_sword",   settings -> new SwordItem(RUBY_MATERIAL, 3.0f, -2.4f, settings));
    public static final Item RUBY_PICKAXE = register("ruby_pickaxe", settings -> new PickaxeItem(RUBY_MATERIAL, 1.0f, -2.8f, settings));
    public static final Item RUBY_AXE     = register("ruby_axe",     settings -> new AxeItem(RUBY_MATERIAL, 6.0f, -3.1f, settings));
    public static final Item RUBY_SHOVEL  = register("ruby_shovel",  settings -> new ShovelItem(RUBY_MATERIAL, 1.5f, -3.0f, settings));
    public static final Item RUBY_HOE     = register("ruby_hoe",     settings -> new HoeItem(RUBY_MATERIAL, -2.0f, -1.0f, settings));

    // --- Armor ---
    public static final Item RUBY_HELMET     = register("ruby_helmet",     settings ->
            new ArmorItem(RUBY_ARMOR_MATERIAL, EquipmentType.HELMET,
                    settings.maxDamage(EquipmentType.HELMET.getMaxDamage(RUBY_ARMOR_MATERIAL.durability()))));
    public static final Item RUBY_CHESTPLATE = register("ruby_chestplate", settings ->
            new ArmorItem(RUBY_ARMOR_MATERIAL, EquipmentType.CHESTPLATE,
                    settings.maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(RUBY_ARMOR_MATERIAL.durability()))));
    public static final Item RUBY_LEGGINGS   = register("ruby_leggings",   settings ->
            new ArmorItem(RUBY_ARMOR_MATERIAL, EquipmentType.LEGGINGS,
                    settings.maxDamage(EquipmentType.LEGGINGS.getMaxDamage(RUBY_ARMOR_MATERIAL.durability()))));
    public static final Item RUBY_BOOTS      = register("ruby_boots",      settings ->
            new ArmorItem(RUBY_ARMOR_MATERIAL, EquipmentType.BOOTS,
                    settings.maxDamage(EquipmentType.BOOTS.getMaxDamage(RUBY_ARMOR_MATERIAL.durability()))));

    private static Item register(String name, Function<Item.Settings, Item> factory) {
        Identifier id = Identifier.of(McModTest.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        Item item = factory.apply(new Item.Settings().registryKey(key));
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void initialize() {
    }
}
