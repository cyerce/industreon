package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.block.entity.ReverberatoryFurnaceControllerBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;

public class RabbleItem extends Item {
    public RabbleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.getBlockEntity(context.getClickedPos()) instanceof ReverberatoryFurnaceControllerBlockEntity be) {

            ItemStack heldItem = context.getItemInHand();

            Holder<Enchantment> efficiency = level.registryAccess()
                    .lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.EFFICIENCY);
            Holder<Enchantment> fortune = level.registryAccess()
                    .lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.FORTUNE);

            int efficiencyLevel = EnchantmentHelper.getItemEnchantmentLevel(efficiency, heldItem);
            int fortuneLevel = EnchantmentHelper.getItemEnchantmentLevel(fortune, heldItem);



            InteractionResult result = be.stir(fortuneLevel + 1);

            if (result == InteractionResult.SUCCESS) {
                int cooldown = 20 - (efficiencyLevel * 3);
                context.getPlayer().getCooldowns().addCooldown(heldItem.getItem(), cooldown);
                heldItem.hurtAndBreak(1, context.getPlayer(), EquipmentSlot.MAINHAND);
                return result;
            } else {
                return InteractionResult.PASS;
            }
        } else {
            return InteractionResult.PASS;
        }
    }
}
