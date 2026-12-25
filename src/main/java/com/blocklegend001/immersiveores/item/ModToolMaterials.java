package com.blocklegend001.immersiveores.item;

import com.blocklegend001.immersiveores.config.EnderiumConfig;
import com.blocklegend001.immersiveores.config.VibraniumConfig;
import com.blocklegend001.immersiveores.config.VulpusConfig;
import com.blocklegend001.immersiveores.util.ModTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolMaterials {

    public static final ToolMaterial VIBRANIUM = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_VIBRANIUM_TOOL, VibraniumConfig.durabilityVibranium, VibraniumConfig.speedVibraniumTier,
           VibraniumConfig.attackDamageBonusVibraniumTier, VibraniumConfig.enchantmentValueVibraniumTier, ModTags.Items.VIBRANIUM_REPAIRS);

    public static final ToolMaterial VULPUS = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_VULPUS_TOOL, VulpusConfig.durabilityVulpus, VulpusConfig.speedVulpusTier,
            VulpusConfig.attackDamageBonusVulpusTier, VulpusConfig.enchantmentValueVulpusTier, ModTags.Items.VULPUS_REPAIRS);

    public static final ToolMaterial ENDERIUM = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_ENDERIUM_TOOL, EnderiumConfig.durabilityEnderium, EnderiumConfig.speedEnderiumTier,
            EnderiumConfig.attackDamageBonusEnderiumTier, EnderiumConfig.enchantmentValueEnderiumTier, ModTags.Items.ENDERIUM_REPAIRS);

    public static final ToolMaterial MYTHRIL = new ToolMaterial(net.minecraft.tags.BlockTags.INCORRECT_FOR_IRON_TOOL, 900, 7.5f, 2.0f, 18, ModTags.Items.MYTHRIL_REPAIRS);
    public static final ToolMaterial COBALT = new ToolMaterial(net.minecraft.tags.BlockTags.INCORRECT_FOR_IRON_TOOL, 650, 9.0f, 1.0f, 18, ModTags.Items.COBALT_REPAIRS);
    public static final ToolMaterial AETHERIUM = new ToolMaterial(net.minecraft.tags.BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1800, 8.5f, 3.0f, 18, ModTags.Items.AETHERIUM_REPAIRS);
    public static final ToolMaterial BLOODSTONE = new ToolMaterial(net.minecraft.tags.BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1400, 7.0f, 3.0f, 18, ModTags.Items.BLOODSTONE_REPAIRS);
    public static final ToolMaterial CELESTIUM = new ToolMaterial(net.minecraft.tags.BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 2400, 10.0f, 3.0f, 25, ModTags.Items.CELESTIUM_REPAIRS);

}
