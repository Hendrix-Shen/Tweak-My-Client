package top.hendrixshen.tweakmyclient.mixin.disable.disableGuiShadowLayer;

import top.hendrixshen.magiclib.api.preprocess.DummyClass;

import org.spongepowered.asm.mixin.Mixin;

// CHECKSTYLE.OFF: SummaryJavadoc
/**
 * <li>mc1.14 ~ mc1.20.4    : subproject 1.16.5 (main project)</li>
 * <li>mc1.20.5+            : subproject 1.20.6 [dummy]        &lt;--------</li>
 * <li>mc1.21.10 ~ mc1.21.11: subproject 1.20.10</li>
 * <li>mc26.1+              : subproject 26.1.2</li>
 */
// CHECKSTYLE.ON: SummaryJavadoc
@Mixin(DummyClass.class)
public abstract class MixinScreen {
}
