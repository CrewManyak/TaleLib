package net.xtale.talelib.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import lombok.extern.slf4j.Slf4j;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.xtale.talelib.config.impl.TalelibConfig;
import net.xtale.talelib.utils.PlatformTaleUtils;
import net.xtale.talelib.utils.TaleButtonRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Slf4j
@Mixin(TitleScreen.class)
public abstract class MixinTitleScreen extends Screen {
    @Shadow
    protected abstract int getHorizontalPosition(int currentButton, int numberOfButtons, int buttonWidth);

    @Unique
    private Button talelibButton = null;

    @Definition(id = "numberOfButtons", local = @Local(type = int.class, name = "numberOfButtons"))
    @Expression("numberOfButtons = ?")
    @Inject(method = "init", at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER))
    private void adjustAmountOfIconButtons(CallbackInfo ci, @Local(name = "numberOfButtons") LocalIntRef numberOfButtons) {
        if (!PlatformTaleUtils.INSTANCE.getConfigMods().isEmpty() && TalelibConfig.get().isButtonInOptions()) {
            numberOfButtons.set(numberOfButtons.get() + 1);
        }
    }

    @WrapOperation(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/TitleScreen;getHorizontalPosition(III)I"))
    private int fixButtonCount(TitleScreen instance, int currentButton, int wrongNb, int buttonWidth, Operation<Integer> original, @Local(name = "numberOfButtons") int actualNb) {
        return original.call(instance, currentButton, actualNb, buttonWidth);
    }

    @Inject(method = "init", at = @At(value = "INVOKE", shift = At.Shift.AFTER, ordinal = 1, target = "Lnet/minecraft/client/gui/components/SpriteIconButton;setPosition(II)V"))
    public void addTaleButton(CallbackInfo ci, @Local(name = "numberOfButtons") int numberOfButtons, @Local(name = "currentButton") LocalIntRef currentButton, @Local(name = "topPos") int topPos) {
        this.talelibButton = null;
        if (PlatformTaleUtils.INSTANCE.getConfigMods().isEmpty()) return;
        if (!TalelibConfig.get().isButtonInOptions()) return;

        currentButton.set(currentButton.get() + 1);

        this.talelibButton = this.addRenderableWidget(TaleButtonRenderer.fetchSkinAndBuild(this));
        this.talelibButton.setPosition(this.getHorizontalPosition(currentButton.get(), numberOfButtons, 20), topPos);
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci, @Local(name = "widgetFade") float widgetFade) {
        TaleButtonRenderer.extract(graphics, this.talelibButton, ARGB.white(widgetFade));
    }

    protected MixinTitleScreen(Component title) {
        super(title);
    }
}
