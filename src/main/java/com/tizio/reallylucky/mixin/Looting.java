package com.tizio.reallylucky.mixin;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.function.LootingEnchantLootFunction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LootingEnchantLootFunction.class)
public class Looting {

    @Final @Shadow int limit;

    @Inject(method="process",at= @At(value = "HEAD"), cancellable = true)
    private void increase(ItemStack stack, LootContext context, CallbackInfoReturnable<ItemStack> cir){
        Entity entity = (Entity)context.get(LootContextParameters.KILLER_ENTITY);
        if (entity instanceof LivingEntity livingEntity) {
            int i = EnchantmentHelper.getLooting(livingEntity);
            if (i > 0) {
                stack.increment(i);
                if (this.limit > 0 && stack.getCount() > this.limit) {
                    stack.setCount(this.limit);
                }
                cir.setReturnValue(stack);
            }
        }
    }
}