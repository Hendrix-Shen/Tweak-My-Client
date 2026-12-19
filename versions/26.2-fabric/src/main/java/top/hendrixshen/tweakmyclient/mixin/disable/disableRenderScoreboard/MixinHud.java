package top.hendrixshen.tweakmyclient.mixin.disable.disableRenderScoreboard;

import top.hendrixshen.tweakmyclient.game.Configs;

import net.minecraft.client.gui.Hud;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// CHECKSTYLE.OFF: SummaryJavadoc
/**
 * <li>mc1.14 ~ mc26.1: subproject 1.16.5 (main project) [dummy]</li>
 * <li>mc26.2+        : subproject 26.2       &lt;--------</li>
 */
// CHECKSTYLE.ON: SummaryJavadoc
@Mixin(Hud.class)
public abstract class MixinHud {
    @Inject(method = "displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V", at = @At("HEAD"), cancellable = true)
    private void onRenderScoreboardSidebar(CallbackInfo ci) {
        if (Configs.disableScoreboardRender.getBooleanValue()) {
            ci.cancel();
        }
    }
}
