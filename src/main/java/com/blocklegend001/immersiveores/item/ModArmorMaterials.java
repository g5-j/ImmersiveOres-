package com.blocklegend001.immersiveores.item;

import com.blocklegend001.immersiveores.ImmersiveOres;
import com.blocklegend001.immersiveores.config.EnderiumConfig;
import com.blocklegend001.immersiveores.config.VibraniumConfig;
import com.blocklegend001.immersiveores.config.VulpusConfig;
import com.blocklegend001.immersiveores.util.ModTags;
import com.google.common.collect.Maps;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.Map;

public class ModArmorMaterials {
    static ResourceKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY = ResourceKey.createRegistryKey(Identifier.parse("equipment_asset"));
    public static final ResourceKey<EquipmentAsset> VIBRANIUM_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "vibranium"));
    public static final ResourceKey<EquipmentAsset> VULPUS_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "vulpus"));
    public static final ResourceKey<EquipmentAsset> ENDERIUM_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "enderium"));

    public static final ResourceKey<EquipmentAsset> MYTHRIL_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "mythril"));
    public static final ResourceKey<EquipmentAsset> COBALT_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "cobalt"));
    public static final ResourceKey<EquipmentAsset> AETHERIUM_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "aetherium"));
    public static final ResourceKey<EquipmentAsset> BLOODSTONE_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "bloodstone"));
    public static final ResourceKey<EquipmentAsset> CELESTIUM_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(ImmersiveOres.MOD_ID, "celestium"));

    public static final ArmorMaterial VIBRANIUM = new ArmorMaterial(VibraniumConfig.durabilityVibranium,
        makeDefense(VibraniumConfig.protectionValueVibraniumBoots, VibraniumConfig.protectionValueVibraniumLeggings, VibraniumConfig.protectionValueVibraniumChestplate, VibraniumConfig.protectionValueVibraniumHelmet, 40),
        VibraniumConfig.enchantmentValueVibraniumArmor, SoundEvents.ARMOR_EQUIP_NETHERITE, VibraniumConfig.toughnessValueVibraniumArmor, (float) VibraniumConfig.knockbackResistanceValueVibraniumArmor,
            ModTags.Items.VIBRANIUM_REPAIRS, VIBRANIUM_KEY);

    public static final ArmorMaterial VULPUS = new ArmorMaterial(VibraniumConfig.durabilityVibranium,
            makeDefense(VulpusConfig.protectionValueVulpusBoots, VulpusConfig.protectionValueVulpusLeggings, VulpusConfig.protectionValueVulpusChestplate, VulpusConfig.protectionValueVulpusHelmet, 50),
            VulpusConfig.enchantmentValueVulpusArmor, SoundEvents.ARMOR_EQUIP_NETHERITE, VulpusConfig.toughnessValueVulpusArmor, (float) VulpusConfig.knockbackResistanceValueVulpusArmor,
            ModTags.Items.VULPUS_REPAIRS, VULPUS_KEY);

    public static final ArmorMaterial ENDERIUM = new ArmorMaterial(VibraniumConfig.durabilityVibranium,
            makeDefense(EnderiumConfig.protectionValueEnderiumBoots, EnderiumConfig.protectionValueEnderiumLeggings, EnderiumConfig.protectionValueEnderiumChestplate, EnderiumConfig.protectionValueEnderiumHelmet, 60),
            EnderiumConfig.enchantmentValueEnderiumArmor, SoundEvents.ARMOR_EQUIP_NETHERITE, EnderiumConfig.toughnessValueEnderiumArmor, (float) EnderiumConfig.knockbackResistanceValueEnderiumArmor,
            ModTags.Items.ENDERIUM_REPAIRS, ENDERIUM_KEY);

    public static final ArmorMaterial MYTHRIL = new ArmorMaterial(28, makeDefense(3, 6, 8, 3, 11), 18, SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0f, 0.1f, ModTags.Items.MYTHRIL_REPAIRS, MYTHRIL_KEY);
    public static final ArmorMaterial COBALT = new ArmorMaterial(18, makeDefense(2, 5, 7, 2, 10), 22, SoundEvents.ARMOR_EQUIP_DIAMOND, 1.5f, 0.1f, ModTags.Items.COBALT_REPAIRS, COBALT_KEY);
    public static final ArmorMaterial AETHERIUM = new ArmorMaterial(38, makeDefense(3, 7, 9, 4, 12), 18, SoundEvents.ARMOR_EQUIP_DIAMOND, 3.0f, 0.1f, ModTags.Items.AETHERIUM_REPAIRS, AETHERIUM_KEY);
    public static final ArmorMaterial BLOODSTONE = new ArmorMaterial(34, makeDefense(3, 6, 8, 3, 11), 18, SoundEvents.ARMOR_EQUIP_DIAMOND, 2.5f, 0.1f, ModTags.Items.BLOODSTONE_REPAIRS, BLOODSTONE_KEY);
    public static final ArmorMaterial CELESTIUM = new ArmorMaterial(48, makeDefense(4, 8, 10, 4, 14), 25, SoundEvents.ARMOR_EQUIP_DIAMOND, 3.5f, 0.1f, ModTags.Items.CELESTIUM_REPAIRS, CELESTIUM_KEY);

    static Map<ArmorType, Integer> makeDefense(final int boots, final int legs, final int chest, final int helm, final int body) {
        return Maps.newEnumMap(Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body));
    }
}