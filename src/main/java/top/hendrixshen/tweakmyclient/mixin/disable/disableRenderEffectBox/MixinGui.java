package top.hendrixshen.tweakmyclient.mixin.disable.disableRenderEffectBox;

import top.hendrixshen.tweakmyclient.game.Configs;

import net.minecraft.client.gui.Gui;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// CHECKSTYLE.OFF: SummaryJavadoc
/**
 * <li>mc1.14 ~ mc26.1: subproject 1.16.5 (main project)        &lt;--------</li>
 * <li>mc26.2+        : subproject 26.2 [dummy]</li>
 */
// CHECKSTYLE.ON: SummaryJavadoc
@Mixin(Gui.class)
public abstract class MixinGui {
    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true)
    private void onRender(CallbackInfo ci) {
        if (Configs.disableEffectBoxRender.getBooleanValue()) {
            ci.cancel();
        }
    }
}
