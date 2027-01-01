package at.yedel.finement.mixins;



import at.yedel.finement.config.FinementConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;



@Mixin(YggdrasilMinecraftSessionService.class)
public abstract class MixinYggdrasilMinecraftSessionService {
	@WrapOperation(method = "getTextures", at = @At(value = "INVOKE", target = "Lorg/apache/logging/log4j/Logger;error(Ljava/lang/String;)V", ordinal = 0), remap = false)
	private void finement$hideMissingSignatureErrors(Logger instance, String s, Operation<Void> original) {
        if (!(FinementConfig.getInstance().enabled && !FinementConfig.getInstance().hideMissingSignatureErrors)) {
            original.call(instance, s);
        }
    }
}
