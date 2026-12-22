package nomace.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// $2 and $3 are the grindstone's two input slots.
@Mixin(targets = {
		"net.minecraft.world.inventory.GrindstoneMenu$2",
		"net.minecraft.world.inventory.GrindstoneMenu$3"
})
public class MaceGrindstoneMixin {
	@Inject(method = "mayPlace", at = @At("HEAD"), cancellable = true)
	private void nomace$block(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
		if (stack.is(Items.MACE)) {
			cir.setReturnValue(false);
		}
	}
}
