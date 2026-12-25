package com.blocklegend001.immersiveores.item.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class BloodstoneArmor extends Item {
    public BloodstoneArmor(net.minecraft.world.item.equipment.ArmorMaterial material,
                           net.minecraft.world.item.equipment.ArmorType type,
                           Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, @Nullable EquipmentSlot slot) {
        super.inventoryTick(stack, level, entity, slot);
        if (!(entity instanceof Player player)) {
            return;
        }

        boolean wearingBloodstone =
                player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof BloodstoneArmor
                || player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof BloodstoneArmor
                || player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof BloodstoneArmor
                || player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof BloodstoneArmor;
        if (wearingBloodstone) {
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 240, 0, false, false));
        }
    }
}
