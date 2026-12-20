package top.hendrixshen.tweakmyclient.mixin.patch.forcePistonWithoutAffectByTool;

import top.hendrixshen.magiclib.api.preprocess.DummyClass;

import org.spongepowered.asm.mixin.Mixin;

// CHECKSTYLE.OFF: SummaryJavadoc
/**
 * <li>mc1.14 ~ mc1.20.4: subproject 1.16.5 (main project)</li>
 * <li>mc1.20.5+        : subproject 1.20.6 [dummy]        &lt;--------</li>
 */
// CHECKSTYLE.ON: SummaryJavadoc
@Mixin(DummyClass.class)
public abstract class MixinMiningToolItem {
}
