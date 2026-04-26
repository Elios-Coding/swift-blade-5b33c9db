package com.modforge.swift_blade;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class SwiftBladeItem extends SwordItem {

    public SwiftBladeItem(ToolMaterial toolMaterial, Settings settings) {
        super(toolMaterial, settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        
        if (!world.isClient) {
            // Apply Speed II (amplifier 1) for 5 seconds (100 ticks)
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 100, 1));
            
            // Damage the item for using its ability
            itemStack.damage(1, user, player -> player.sendToolBreakStatus(hand));

            // Add a cooldown of 5 seconds (100 ticks)
            user.getItemCooldownManager().set(this, 100);
        }

        return TypedActionResult.success(itemStack, world.isClient());
    }
}
