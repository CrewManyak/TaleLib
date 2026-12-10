package net.xtale.talelib.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.xtale.talelib.config.impl.TalelibConfig;
import net.xtale.talelib.utils.PlatformTaleUtils;
import net.xtale.talelib.utils.TaleButton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PauseScreen.class)
public class MixinPauseScreen extends Screen {
    @Inject(method = "createPauseMenu", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getSingleplayerServer()Lnet/minecraft/client/server/IntegratedServer;"))
    public void addTaleButton(CallbackInfo ci, @Local(name = "iconButtonRow") LinearLayout iconButtonRow) {
        if (PlatformTaleUtils.INSTANCE.getConfigMods().isEmpty()) return;
        if (!TalelibConfig.get().isButtonInOptions()) return;

        iconButtonRow.addChild(new TaleButton(this));
    }

    protected MixinPauseScreen(Component title) {
        super(title);
    }
}
