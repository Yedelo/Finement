package at.yedel.finement.mixins;



import at.yedel.finement.config.FinementConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiNewChat;
import org.polyfrost.oneconfig.api.platform.v1.Platform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.List;



@Mixin(GuiNewChat.class)
public abstract class MixinGuiNewChat {
	@ModifyArg(method = "printChatMessageWithOptionalDeletion", at = @At(value = "INVOKE", target = "Lorg/apache/logging/log4j/Logger;info(Ljava/lang/String;)V", remap = false))
	private String finement$unformatChatLogs(String message) {
		if (FinementConfig.getInstance().enabled && FinementConfig.getInstance().unformatChatLogs) return Platform.i18n().getUnformattedText(message);
		else return message;
	}

	@WrapOperation(method = "clearChatMessages", at = @At(value = "INVOKE", target = "Ljava/util/List;clear()V", ordinal = 2))
	private void finement$keepChatHistory(List instance, Operation<Void> original) {
        if (!(FinementConfig.getInstance().enabled && !FinementConfig.getInstance().keepChatHistoryOnChatClear)) {
            original.call(instance);
        }
    }
}
