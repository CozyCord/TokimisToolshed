package net.cozystudios.tokimistoolshed.mixin;

import net.minecraft.entity.passive.SheepEntity;
import org.spongepowered.asm.mixin.Mixin;
//? if <1.21 {
import net.cozystudios.tokimistoolshed.item.ClippersItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.event.GameEvent;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//?}

// 1.20.1 sheep hardcodes `isOf(Items.SHEARS)` in interactMob. 1.21+ switched to the
// minecraft:tools/shears item tag (which our data pack entry already covers), so this
// mixin only fires on 1.20.1 to accept ClippersItem as a shearing tool.
@Mixin(SheepEntity.class)
public class SheepClippersMixin {

    //? if <1.21 {
    @Inject(method = "interactMob", at = @At("HEAD"), cancellable = true)
    private void tokimistoolshed$clippersShear(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        ItemStack stack = player.getStackInHand(hand);
        if (!(stack.getItem() instanceof ClippersItem)) return;
        SheepEntity sheep = (SheepEntity) (Object) this;
        if (!sheep.isShearable()) return;
        if (sheep.getWorld().isClient) {
            cir.setReturnValue(ActionResult.SUCCESS);
            return;
        }
        sheep.sheared(SoundCategory.PLAYERS);
        sheep.emitGameEvent(GameEvent.SHEAR, player);
        stack.damage(1, player, p -> p.sendToolBreakStatus(hand));
        cir.setReturnValue(ActionResult.CONSUME);
    }
    //?}
}
