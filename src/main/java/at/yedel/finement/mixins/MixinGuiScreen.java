package at.yedel.finement.mixins;



import java.util.List;

import at.yedel.finement.config.FinementConfig;
//? if v0 {
 //import org.polyfrost.oneconfig.api.platform.v1.Platform;
//?} else {
import com.llamalad7.mixinextras.sugar.Local;
import org.polyfrost.oneconfig.api.platform.v1.Platform;
//?}
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;



@Mixin(GuiScreen.class)
public abstract class MixinGuiScreen {
	@Inject(
		method = "renderToolTip",
		at = @At(
			value = "INVOKE_ASSIGN",
			target = "Lnet/minecraft/item/ItemStack;getTooltip(Lnet/minecraft/entity/player/EntityPlayer;Z)Ljava/util/List;"
		),
		cancellable = true
	)
	private void finement$dontRenderEmptyTooltip(ItemStack stack, int x, int y, CallbackInfo ci, @Local List<String> list) {
		if (FinementConfig.getInstance().enabled && FinementConfig.getInstance().dontRenderEmptyTooltips) {
			if (list.stream().map((string) -> Platform.i18n().getUnformattedText(string)).allMatch(string -> string.trim().isEmpty())) {
				ci.cancel();
			}
		}
	}
}
