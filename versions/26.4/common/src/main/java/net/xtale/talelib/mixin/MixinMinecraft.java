package net.xtale.talelib.mixin;

import net.minecraft.client.Minecraft;
import net.xtale.talelib.utils.TaleUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MixinMinecraft {
    @Inject(method = "tick", at = @At("TAIL"))
    public void processKeybindings(CallbackInfo ci) {
        TaleUtils.getKeybindings().forEach((bind, action) -> {
            while (bind.consumeClick()) {
                action.accept(Minecraft.getInstance());
            }
        });
    }
}
