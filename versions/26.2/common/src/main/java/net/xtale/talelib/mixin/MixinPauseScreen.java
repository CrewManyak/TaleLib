package net.xtale.talelib.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.xtale.talelib.config.impl.TalelibConfig;
import net.xtale.talelib.utils.PlatformTaleUtils;
import net.xtale.talelib.utils.TaleButtonRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PauseScreen.class)
public class MixinPauseScreen extends Screen {
    @Unique
    private Button talelibButton = null;

    @Inject(method = "createPauseMenu", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getSingleplayerServer()Lnet/minecraft/client/server/IntegratedServer;"))
    public void addTaleButton(CallbackInfo ci, @Local(name = "iconButtonRow") LinearLayout iconButtonRow) {
        this.talelibButton = null;
        if (PlatformTaleUtils.INSTANCE.getConfigMods().isEmpty()) return;
        if (!TalelibConfig.get().isButtonInOptions()) return;

        this.talelibButton = TaleButtonRenderer.fetchSkinAndBuild(this);
        iconButtonRow.addChild(talelibButton);
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        TaleButtonRenderer.extract(graphics, this.talelibButton);
    }

    protected MixinPauseScreen(Component title) {
        super(title);
    }
}
