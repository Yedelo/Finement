package at.yedel.finement.mixins;



import at.yedel.finement.config.DontObfuscateText;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.FontRenderer;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;



@Mixin(FontRenderer.class)
public abstract class MixinFontRenderer {
    @ModifyExpressionValue(method = "renderStringAtPos", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/FontRenderer;randomStyle:Z", opcode = Opcodes.GETFIELD))
    private boolean finement$dontObfuscateText(boolean original) {
        if (DontObfuscateText.isEnabled()) {
            return false;
        }
        return original;
    }
}
