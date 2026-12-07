package net.cozystudios.tokimistoolshed.mixin;

import net.minecraft.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
//? if <1.21 {
import net.cozystudios.tokimistoolshed.item.ClippersItem;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//?}

// 1.20.1 has no tag-based enchantable system (that came in 1.20.5). For 1.20.5+ the
// enchantable/mining and enchantable/durability tag entries cover this; this mixin
// only fires on 1.20.1 to make vanilla Efficiency/Fortune/SilkTouch accept ClippersItem.
// Unbreaking/Mending already work on 1.20.1 via stack.isDamageable().
@Mixin(Enchantment.class)
public class ClippersEnchantmentMixin {

    //? if <1.21 {
    @Inject(method = "isAcceptableItem", at = @At("HEAD"), cancellable = true)
    private void tokimistoolshed$acceptClippers(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!(stack.getItem() instanceof ClippersItem)) return;
        Enchantment self = (Enchantment) (Object) this;
        if (self == Enchantments.EFFICIENCY
                || self == Enchantments.SILK_TOUCH
                || self == Enchantments.FORTUNE) {
            cir.setReturnValue(true);
        }
    }
    //?}
}
