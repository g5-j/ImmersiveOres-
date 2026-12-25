package com.blocklegend001.immersiveores.item;

import com.blocklegend001.immersiveores.ImmersiveOres;
import com.blocklegend001.immersiveores.config.EnderiumConfig;
import com.blocklegend001.immersiveores.config.VibraniumConfig;
import com.blocklegend001.immersiveores.config.VulpusConfig;
import com.blocklegend001.immersiveores.item.custom.enderium.*;
import com.blocklegend001.immersiveores.item.custom.vibranium.*;
import com.blocklegend001.immersiveores.item.custom.vulpus.*;
import com.blocklegend001.immersiveores.util.color.ColoredItem;
import com.blocklegend001.immersiveores.util.ModTags;
import com.blocklegend001.immersiveores.util.tools.bow.BowTiers;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.function.Function;

public class ModItems {


    // New mineral materials
    public static final Item RAW_MYTHRIL = registerItem("raw_mythril", Item::new);
    public static final Item MYTHRIL_INGOT = registerItem("mythril_ingot", Item::new);
    public static final Item RAW_COBALT = registerItem("raw_cobalt", Item::new);
    public static final Item COBALT_INGOT = registerItem("cobalt_ingot", Item::new);
    public static final Item RAW_AETHERIUM = registerItem("raw_aetherium", Item::new);
    public static final Item AETHERIUM_INGOT = registerItem("aetherium_ingot", Item::new);
    public static final Item RAW_BLOODSTONE = registerItem("raw_bloodstone", Item::new);
    public static final Item BLOODSTONE_INGOT = registerItem("bloodstone_ingot", Item::new);


    public static final Item RAW_CELESTIUM = registerItem("raw_celestium", Item::new);
    public static final Item CELESTIUM_INGOT = registerItem("celestium_ingot", Item::new);

    //RAW
    public static final Item RAW_VIBRANIUM = registerItem("raw_vibranium",
            properties ->  new ColoredItem(properties.fireResistant(), ChatFormatting.LIGHT_PURPLE));

    public static final Item RAW_VULPUS = registerItem("raw_vulpus",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.RED));

    public static final Item RAW_ENDERIUM = registerItem("raw_enderium",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.DARK_AQUA));

    //INGOT
    public static final Item VIBRANIUM_INGOT = registerItem("vibranium_ingot",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.LIGHT_PURPLE));

    public static final Item VULPUS_INGOT = registerItem("vulpus_ingot",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.RED));

    public static final Item ENDERIUM_INGOT = registerItem("enderium_ingot",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.DARK_AQUA));

    //NUGGET
    public static final Item VIBRANIUM_NUGGET = registerItem("vibranium_nugget",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.LIGHT_PURPLE));

    public static final Item VULPUS_NUGGET = registerItem("vulpus_nugget",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.RED));

    public static final Item ENDERIUM_NUGGET = registerItem("enderium_nugget",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.DARK_AQUA));

    //STICK
    public static final Item VIBRANIUM_STICK = registerItem("vibranium_stick",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.LIGHT_PURPLE));

    public static final Item VULPUS_STICK = registerItem("vulpus_stick",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.RED));

    public static final Item ENDERIUM_STICK = registerItem("enderium_stick",
            properties -> new ColoredItem(properties.fireResistant(), ChatFormatting.DARK_AQUA));

    //VIBRANIUM
    public static final Item VIBRANIUM_PICKAXE = registerItem("vibranium_pickaxe",
            properties -> new VibraniumPickaxe(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumPickaxe, (float) VibraniumConfig.attackSpeedVibraniumPickaxe,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_SHOVEL = registerItem("vibranium_shovel",
            properties -> new VibraniumShovel(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumShovel, (float) VibraniumConfig.attackSpeedVibraniumShovel,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_AXE = registerItem("vibranium_axe",
            properties -> new VibraniumAxe(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumAxe, (float) VibraniumConfig.attackSpeedVibraniumAxe,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_SWORD = registerItem("vibranium_sword",
            properties -> new VibraniumSword(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumSword, (float) VibraniumConfig.attackSpeedVibraniumSword,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_BOW = registerItem("vibranium_bow",
            properties -> new VibraniumBow(BowTiers.VIBRANIUM, (properties.fireResistant())));

    public static final Item VIBRANIUM_HOE = registerItem("vibranium_hoe",
            properties -> new VibraniumHoe(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumHoe, (float) VibraniumConfig.attackSpeedVibraniumHoe,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_PAXEL = registerItem("vibranium_paxel",
            properties -> new VibraniumPaxel(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumPaxel, (float) VibraniumConfig.attackSpeedVibraniumPaxel,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_HAMMER = registerItem("vibranium_hammer",
            properties -> new VibraniumHammer(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumHammer, (float) VibraniumConfig.attackSpeedVibraniumHammer,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_EXCAVATOR = registerItem("vibranium_excavator",
            properties -> new VibraniumExcavator(ModToolMaterials.VIBRANIUM, VibraniumConfig.attackDamageVibraniumExcavator, (float) VibraniumConfig.attackSpeedVibraniumExcavator,
                    properties.fireResistant()));

    public static final Item VIBRANIUM_HELMET = registerItem("vibranium_helmet",
            properties -> new VibraniumArmor(ModArmorMaterials.VIBRANIUM, ArmorType.HELMET,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VIBRANIUM_CHESTPLATE = registerItem("vibranium_chestplate",
            properties -> new VibraniumArmor(ModArmorMaterials.VIBRANIUM, ArmorType.CHESTPLATE,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VIBRANIUM_LEGGINGS = registerItem("vibranium_leggings",
            properties -> new VibraniumArmor(ModArmorMaterials.VIBRANIUM, ArmorType.LEGGINGS,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VIBRANIUM_BOOTS = registerItem("vibranium_boots",
            properties -> new VibraniumArmor(ModArmorMaterials.VIBRANIUM, ArmorType.BOOTS,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VIBRANIUM_HORSE_ARMOR = registerItem("vibranium_horse_armor",
            properties -> new Item(properties.fireResistant().horseArmor(ModArmorMaterials.VIBRANIUM).stacksTo(1)) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.LIGHT_PURPLE);
                }
            });

    //VULPUS
    public static final Item VULPUS_PICKAXE = registerItem("vulpus_pickaxe",
            properties -> new VulpusPickaxe(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusPickaxe, (float) VulpusConfig.attackSpeedVulpusPickaxe,
                    properties.fireResistant()));

    public static final Item VULPUS_SHOVEL = registerItem("vulpus_shovel",
            properties -> new VulpusShovel(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusShovel, (float) VulpusConfig.attackSpeedVulpusShovel,
                    properties.fireResistant()));

    public static final Item VULPUS_AXE = registerItem("vulpus_axe",
            properties -> new VulpusAxe(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusAxe, (float) VulpusConfig.attackSpeedVulpusAxe,
                    properties.fireResistant()));

    public static final Item VULPUS_SWORD = registerItem("vulpus_sword",
            properties -> new VulpusSword(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusSword, (float) VulpusConfig.attackSpeedVulpusSword,
                    properties.fireResistant()));

    public static final Item VULPUS_BOW = registerItem("vulpus_bow",
            properties -> new VulpusBow(BowTiers.VULPUS, (properties.fireResistant())));

    public static final Item VULPUS_HOE = registerItem("vulpus_hoe",
            properties -> new VulpusHoe(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusHoe, (float) VulpusConfig.attackSpeedVulpusHoe,
                    properties.fireResistant()));

    public static final Item VULPUS_PAXEL = registerItem("vulpus_paxel",
            properties -> new VulpusPaxel(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusPaxel, (float) VulpusConfig.attackSpeedVulpusPaxel,
                    properties.fireResistant()));

    public static final Item VULPUS_HAMMER = registerItem("vulpus_hammer",
            properties -> new VulpusHammer(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusHammer, (float) VulpusConfig.attackSpeedVulpusHammer,
                    properties.fireResistant()));

    public static final Item VULPUS_EXCAVATOR = registerItem("vulpus_excavator",
            properties -> new VulpusExcavator(ModToolMaterials.VULPUS, VulpusConfig.attackDamageVulpusExcavator, (float) VulpusConfig.attackSpeedVulpusExcavator,
                    properties.fireResistant()));

    public static final Item VULPUS_HELMET = registerItem("vulpus_helmet",
            properties -> new VulpusArmor(ModArmorMaterials.VULPUS, ArmorType.HELMET,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VULPUS_CHESTPLATE = registerItem("vulpus_chestplate",
            properties -> new VulpusArmor(ModArmorMaterials.VULPUS, ArmorType.CHESTPLATE,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VULPUS_LEGGINGS = registerItem("vulpus_leggings",
            properties -> new VulpusArmor(ModArmorMaterials.VULPUS, ArmorType.LEGGINGS,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VULPUS_BOOTS = registerItem("vulpus_boots",
            properties -> new VulpusArmor(ModArmorMaterials.VULPUS, ArmorType.BOOTS,
                    properties.fireResistant().stacksTo(1)));

    public static final Item VULPUS_HORSE_ARMOR = registerItem("vulpus_horse_armor",
            properties -> new Item(properties.fireResistant().horseArmor(ModArmorMaterials.VULPUS).stacksTo(1)) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.RED);
                }
            });

    //ENDERIUM
    public static final Item ENDERIUM_PICKAXE = registerItem("enderium_pickaxe",
            properties -> new EnderiumPickaxe(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumPickaxe, (float) EnderiumConfig.attackSpeedEnderiumPickaxe,
                    properties.fireResistant()));

    public static final Item ENDERIUM_SHOVEL = registerItem("enderium_shovel",
            properties -> new EnderiumShovel(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumShovel, (float) EnderiumConfig.attackSpeedEnderiumShovel,
                    properties.fireResistant()));

    public static final Item ENDERIUM_AXE = registerItem("enderium_axe",
            properties -> new EnderiumAxe(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumAxe, (float) EnderiumConfig.attackSpeedEnderiumAxe,
                    properties.fireResistant()));

    public static final Item ENDERIUM_SWORD = registerItem("enderium_sword",
            properties -> new EnderiumSword(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumSword, (float) EnderiumConfig.attackSpeedEnderiumSword,
                    properties.fireResistant()));

    public static final Item ENDERIUM_BOW = registerItem("enderium_bow",
            properties -> new EnderiumBow(BowTiers.ENDERIUM, (properties.fireResistant())));

    public static final Item ENDERIUM_HOE = registerItem("enderium_hoe",
            properties -> new EnderiumHoe(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumHoe, (float) EnderiumConfig.attackSpeedEnderiumHoe,
                    properties.fireResistant()));

    public static final Item ENDERIUM_PAXEL = registerItem("enderium_paxel",
            properties -> new EnderiumPaxel(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumPaxel, (float) EnderiumConfig.attackSpeedEnderiumPaxel,
                    properties.fireResistant()));

    public static final Item ENDERIUM_HAMMER = registerItem("enderium_hammer",
            properties -> new EnderiumHammer(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumHammer, (float) EnderiumConfig.attackSpeedEnderiumHammer,
                    properties.fireResistant()));

    public static final Item ENDERIUM_EXCAVATOR = registerItem("enderium_excavator",
            properties -> new EnderiumExcavator(ModToolMaterials.ENDERIUM, EnderiumConfig.attackDamageEnderiumExcavator, (float) EnderiumConfig.attackSpeedEnderiumExcavator,
                    properties.fireResistant()));

    public static final Item ENDERIUM_HELMET = registerItem("enderium_helmet",
            properties -> new EnderiumArmor(ModArmorMaterials.ENDERIUM, ArmorType.HELMET,
                    properties.fireResistant().stacksTo(1)));

    public static final Item ENDERIUM_CHESTPLATE = registerItem("enderium_chestplate",
            properties -> new EnderiumArmor(ModArmorMaterials.ENDERIUM, ArmorType.CHESTPLATE,
                    properties.fireResistant().stacksTo(1)));

    public static final Item ENDERIUM_LEGGINGS = registerItem("enderium_leggings",
            properties -> new EnderiumArmor(ModArmorMaterials.ENDERIUM, ArmorType.LEGGINGS,
                    properties.fireResistant().stacksTo(1)));

    public static final Item ENDERIUM_BOOTS = registerItem("enderium_boots",
            properties -> new EnderiumArmor(ModArmorMaterials.ENDERIUM, ArmorType.BOOTS,
                    properties.fireResistant().stacksTo(1)));

    public static final Item ENDERIUM_HORSE_ARMOR = registerItem("enderium_horse_armor",
            properties -> new Item(properties.fireResistant().horseArmor(ModArmorMaterials.ENDERIUM).stacksTo(1)) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.DARK_AQUA);
                }
            });


    public static final Item MYTHRIL_SWORD = registerItem("mythril_sword", properties -> new Item(properties.sword(ModToolMaterials.MYTHRIL, 3.0f, -2.4f)));
    public static final Item MYTHRIL_PICKAXE = registerItem("mythril_pickaxe", properties -> new Item(properties.pickaxe(ModToolMaterials.MYTHRIL, 1.0f, -2.8f)));
    public static final Item MYTHRIL_AXE = registerItem("mythril_axe", properties -> new Item(properties.axe(ModToolMaterials.MYTHRIL, 5.0f, -3.0f)));
    public static final Item MYTHRIL_SHOVEL = registerItem("mythril_shovel", properties -> new Item(properties.shovel(ModToolMaterials.MYTHRIL, 1.5f, -3.0f)));
    public static final Item MYTHRIL_HOE = registerItem("mythril_hoe", properties -> new Item(properties.hoe(ModToolMaterials.MYTHRIL, -2.0f, 0.0f)));
    public static final Item MYTHRIL_HELMET = registerItem("mythril_helmet", properties -> new Item(armorProperties(properties, ModArmorMaterials.MYTHRIL, ArmorType.HELMET)));
    public static final Item MYTHRIL_CHESTPLATE = registerItem("mythril_chestplate", properties -> new Item(armorProperties(properties, ModArmorMaterials.MYTHRIL, ArmorType.CHESTPLATE)));
    public static final Item MYTHRIL_LEGGINGS = registerItem("mythril_leggings", properties -> new Item(armorProperties(properties, ModArmorMaterials.MYTHRIL, ArmorType.LEGGINGS)));
    public static final Item MYTHRIL_BOOTS = registerItem("mythril_boots", properties -> new Item(armorProperties(properties, ModArmorMaterials.MYTHRIL, ArmorType.BOOTS)));

    public static final Item COBALT_SWORD = registerItem("cobalt_sword", properties -> new Item(properties.sword(ModToolMaterials.COBALT, 3.0f, -2.4f)));
    public static final Item COBALT_PICKAXE = registerItem("cobalt_pickaxe", properties -> new Item(properties.pickaxe(ModToolMaterials.COBALT, 1.0f, -2.8f)));
    public static final Item COBALT_AXE = registerItem("cobalt_axe", properties -> new Item(properties.axe(ModToolMaterials.COBALT, 5.0f, -3.0f)));
    public static final Item COBALT_SHOVEL = registerItem("cobalt_shovel", properties -> new Item(properties.shovel(ModToolMaterials.COBALT, 1.5f, -3.0f)));
    public static final Item COBALT_HOE = registerItem("cobalt_hoe", properties -> new Item(properties.hoe(ModToolMaterials.COBALT, -2.0f, 0.0f)));
    public static final Item COBALT_HELMET = registerItem("cobalt_helmet", properties -> new Item(armorProperties(properties, ModArmorMaterials.COBALT, ArmorType.HELMET)));
    public static final Item COBALT_CHESTPLATE = registerItem("cobalt_chestplate", properties -> new Item(armorProperties(properties, ModArmorMaterials.COBALT, ArmorType.CHESTPLATE)));
    public static final Item COBALT_LEGGINGS = registerItem("cobalt_leggings", properties -> new Item(armorProperties(properties, ModArmorMaterials.COBALT, ArmorType.LEGGINGS)));
    public static final Item COBALT_BOOTS = registerItem("cobalt_boots", properties -> new Item(armorProperties(properties, ModArmorMaterials.COBALT, ArmorType.BOOTS)));

    public static final Item AETHERIUM_SWORD = registerItem("aetherium_sword", properties -> new Item(properties.sword(ModToolMaterials.AETHERIUM, 3.0f, -2.4f)));
    public static final Item AETHERIUM_PICKAXE = registerItem("aetherium_pickaxe", properties -> new Item(properties.pickaxe(ModToolMaterials.AETHERIUM, 1.0f, -2.8f)));
    public static final Item AETHERIUM_AXE = registerItem("aetherium_axe", properties -> new Item(properties.axe(ModToolMaterials.AETHERIUM, 5.0f, -3.0f)));
    public static final Item AETHERIUM_SHOVEL = registerItem("aetherium_shovel", properties -> new Item(properties.shovel(ModToolMaterials.AETHERIUM, 1.5f, -3.0f)));
    public static final Item AETHERIUM_HOE = registerItem("aetherium_hoe", properties -> new Item(properties.hoe(ModToolMaterials.AETHERIUM, -2.0f, 0.0f)));
    public static final Item AETHERIUM_HELMET = registerItem("aetherium_helmet", properties -> new com.blocklegend001.immersiveores.item.custom.AetheriumArmor(ModArmorMaterials.AETHERIUM, ArmorType.HELMET, armorProperties(properties, ModArmorMaterials.AETHERIUM, ArmorType.HELMET)));
    public static final Item AETHERIUM_CHESTPLATE = registerItem("aetherium_chestplate", properties -> new com.blocklegend001.immersiveores.item.custom.AetheriumArmor(ModArmorMaterials.AETHERIUM, ArmorType.CHESTPLATE, armorProperties(properties, ModArmorMaterials.AETHERIUM, ArmorType.CHESTPLATE)));
    public static final Item AETHERIUM_LEGGINGS = registerItem("aetherium_leggings", properties -> new com.blocklegend001.immersiveores.item.custom.AetheriumArmor(ModArmorMaterials.AETHERIUM, ArmorType.LEGGINGS, armorProperties(properties, ModArmorMaterials.AETHERIUM, ArmorType.LEGGINGS)));
    public static final Item AETHERIUM_BOOTS = registerItem("aetherium_boots", properties -> new com.blocklegend001.immersiveores.item.custom.AetheriumArmor(ModArmorMaterials.AETHERIUM, ArmorType.BOOTS, armorProperties(properties, ModArmorMaterials.AETHERIUM, ArmorType.BOOTS)));

    public static final Item BLOODSTONE_SWORD = registerItem("bloodstone_sword", properties -> new Item(properties.fireResistant().sword(ModToolMaterials.BLOODSTONE, 3.0f, -2.4f)));
    public static final Item BLOODSTONE_PICKAXE = registerItem("bloodstone_pickaxe", properties -> new Item(properties.fireResistant().pickaxe(ModToolMaterials.BLOODSTONE, 1.0f, -2.8f)));
    public static final Item BLOODSTONE_AXE = registerItem("bloodstone_axe", properties -> new Item(properties.fireResistant().axe(ModToolMaterials.BLOODSTONE, 5.0f, -3.0f)));
    public static final Item BLOODSTONE_SHOVEL = registerItem("bloodstone_shovel", properties -> new Item(properties.fireResistant().shovel(ModToolMaterials.BLOODSTONE, 1.5f, -3.0f)));
    public static final Item BLOODSTONE_HOE = registerItem("bloodstone_hoe", properties -> new Item(properties.fireResistant().hoe(ModToolMaterials.BLOODSTONE, -2.0f, 0.0f)));
    public static final Item BLOODSTONE_HELMET = registerItem("bloodstone_helmet", properties -> new com.blocklegend001.immersiveores.item.custom.BloodstoneArmor(ModArmorMaterials.BLOODSTONE, ArmorType.HELMET, armorProperties(properties.fireResistant(), ModArmorMaterials.BLOODSTONE, ArmorType.HELMET)));
    public static final Item BLOODSTONE_CHESTPLATE = registerItem("bloodstone_chestplate", properties -> new com.blocklegend001.immersiveores.item.custom.BloodstoneArmor(ModArmorMaterials.BLOODSTONE, ArmorType.CHESTPLATE, armorProperties(properties.fireResistant(), ModArmorMaterials.BLOODSTONE, ArmorType.CHESTPLATE)));
    public static final Item BLOODSTONE_LEGGINGS = registerItem("bloodstone_leggings", properties -> new com.blocklegend001.immersiveores.item.custom.BloodstoneArmor(ModArmorMaterials.BLOODSTONE, ArmorType.LEGGINGS, armorProperties(properties.fireResistant(), ModArmorMaterials.BLOODSTONE, ArmorType.LEGGINGS)));
    public static final Item BLOODSTONE_BOOTS = registerItem("bloodstone_boots", properties -> new com.blocklegend001.immersiveores.item.custom.BloodstoneArmor(ModArmorMaterials.BLOODSTONE, ArmorType.BOOTS, armorProperties(properties.fireResistant(), ModArmorMaterials.BLOODSTONE, ArmorType.BOOTS)));

    public static final Item CELESTIUM_SWORD = registerItem("celestium_sword", properties -> new Item(properties.sword(ModToolMaterials.CELESTIUM, 3.0f, -2.4f)));
    public static final Item CELESTIUM_PICKAXE = registerItem("celestium_pickaxe", properties -> new Item(properties.pickaxe(ModToolMaterials.CELESTIUM, 1.0f, -2.8f)));
    public static final Item CELESTIUM_AXE = registerItem("celestium_axe", properties -> new Item(properties.axe(ModToolMaterials.CELESTIUM, 5.0f, -3.0f)));
    public static final Item CELESTIUM_SHOVEL = registerItem("celestium_shovel", properties -> new Item(properties.shovel(ModToolMaterials.CELESTIUM, 1.5f, -3.0f)));
    public static final Item CELESTIUM_HOE = registerItem("celestium_hoe", properties -> new Item(properties.hoe(ModToolMaterials.CELESTIUM, -2.0f, 0.0f)));
    public static final Item CELESTIUM_HELMET = registerItem("celestium_helmet", properties -> new Item(armorProperties(properties, ModArmorMaterials.CELESTIUM, ArmorType.HELMET)));
    public static final Item CELESTIUM_CHESTPLATE = registerItem("celestium_chestplate", properties -> new Item(armorProperties(properties, ModArmorMaterials.CELESTIUM, ArmorType.CHESTPLATE)));
    public static final Item CELESTIUM_LEGGINGS = registerItem("celestium_leggings", properties -> new Item(armorProperties(properties, ModArmorMaterials.CELESTIUM, ArmorType.LEGGINGS)));
    public static final Item CELESTIUM_BOOTS = registerItem("celestium_boots", properties -> new Item(armorProperties(properties, ModArmorMaterials.CELESTIUM, ArmorType.BOOTS)));


    public static final Item MYTHRIL_HAMMER = registerItem("mythril_hammer", properties -> new com.blocklegend001.immersiveores.item.custom.base.Hammer(ModToolMaterials.MYTHRIL, 5.0f, -3.0f, properties));
    public static final Item MYTHRIL_EXCAVATOR = registerItem("mythril_excavator", properties -> new com.blocklegend001.immersiveores.item.custom.base.Excavator(ModToolMaterials.MYTHRIL, 1.5f, -3.0f, properties));
    public static final Item MYTHRIL_PAXEL = registerItem("mythril_paxel", properties -> new com.blocklegend001.immersiveores.item.custom.base.Paxel(ModToolMaterials.MYTHRIL, ModTags.Blocks.MYTHRIL_PAXEL_MINEABLE, 5.0f, -3.0f, properties));

    public static final Item COBALT_HAMMER = registerItem("cobalt_hammer", properties -> new com.blocklegend001.immersiveores.item.custom.base.Hammer(ModToolMaterials.COBALT, 5.0f, -3.0f, properties));
    public static final Item COBALT_EXCAVATOR = registerItem("cobalt_excavator", properties -> new com.blocklegend001.immersiveores.item.custom.base.Excavator(ModToolMaterials.COBALT, 1.5f, -3.0f, properties));
    public static final Item COBALT_PAXEL = registerItem("cobalt_paxel", properties -> new com.blocklegend001.immersiveores.item.custom.base.Paxel(ModToolMaterials.COBALT, ModTags.Blocks.COBALT_PAXEL_MINEABLE, 5.0f, -3.0f, properties));

    public static final Item AETHERIUM_HAMMER = registerItem("aetherium_hammer", properties -> new com.blocklegend001.immersiveores.item.custom.base.Hammer(ModToolMaterials.AETHERIUM, 5.0f, -3.0f, properties));
    public static final Item AETHERIUM_EXCAVATOR = registerItem("aetherium_excavator", properties -> new com.blocklegend001.immersiveores.item.custom.base.Excavator(ModToolMaterials.AETHERIUM, 1.5f, -3.0f, properties));
    public static final Item AETHERIUM_PAXEL = registerItem("aetherium_paxel", properties -> new com.blocklegend001.immersiveores.item.custom.base.Paxel(ModToolMaterials.AETHERIUM, ModTags.Blocks.AETHERIUM_PAXEL_MINEABLE, 5.0f, -3.0f, properties));

    public static final Item BLOODSTONE_HAMMER = registerItem("bloodstone_hammer", properties -> new com.blocklegend001.immersiveores.item.custom.base.Hammer(ModToolMaterials.BLOODSTONE, 5.0f, -3.0f, properties.fireResistant()));
    public static final Item BLOODSTONE_EXCAVATOR = registerItem("bloodstone_excavator", properties -> new com.blocklegend001.immersiveores.item.custom.base.Excavator(ModToolMaterials.BLOODSTONE, 1.5f, -3.0f, properties.fireResistant()));
    public static final Item BLOODSTONE_PAXEL = registerItem("bloodstone_paxel", properties -> new com.blocklegend001.immersiveores.item.custom.base.Paxel(ModToolMaterials.BLOODSTONE, ModTags.Blocks.BLOODSTONE_PAXEL_MINEABLE, 5.0f, -3.0f, properties.fireResistant()));

    public static final Item CELESTIUM_HAMMER = registerItem("celestium_hammer", properties -> new com.blocklegend001.immersiveores.item.custom.base.Hammer(ModToolMaterials.CELESTIUM, 5.0f, -3.0f, properties));
    public static final Item CELESTIUM_EXCAVATOR = registerItem("celestium_excavator", properties -> new com.blocklegend001.immersiveores.item.custom.base.Excavator(ModToolMaterials.CELESTIUM, 1.5f, -3.0f, properties));
    public static final Item CELESTIUM_PAXEL = registerItem("celestium_paxel", properties -> new com.blocklegend001.immersiveores.item.custom.base.Paxel(ModToolMaterials.CELESTIUM, ModTags.Blocks.CELESTIUM_PAXEL_MINEABLE, 5.0f, -3.0f, properties));

    private static Item.Properties armorProperties(Item.Properties properties, net.minecraft.world.item.equipment.ArmorMaterial material, ArmorType type) {
        return properties.humanoidArmor(material, ArmorType.BODY)
                .attributes(material.createAttributes(type))
                .enchantable(material.enchantmentValue())
                .component(net.minecraft.core.component.DataComponents.EQUIPPABLE,
                        net.minecraft.world.item.equipment.Equippable.builder(type.getSlot())
                                .setEquipSound(material.equipSound())
                                .setAsset(material.assetId())
                                .build())
                .durability(material.durability())
                .stacksTo(1);
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, name)))));
    }

    public static void registerModItems() {
        ImmersiveOres.LOGGER.info("Registering Mod Items for " + ImmersiveOres.MOD_ID);
    }
}
