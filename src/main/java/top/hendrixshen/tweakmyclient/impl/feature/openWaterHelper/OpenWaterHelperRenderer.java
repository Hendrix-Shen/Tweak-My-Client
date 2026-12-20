package top.hendrixshen.tweakmyclient.impl.feature.openWaterHelper;

import lombok.Getter;
import lombok.NoArgsConstructor;
import top.hendrixshen.magiclib.api.event.minecraft.render.RenderLevelListener;
import top.hendrixshen.magiclib.api.render.context.LevelRenderContext;
import top.hendrixshen.magiclib.impl.malilib.config.option.MagicConfigColor;
import top.hendrixshen.tweakmyclient.game.Configs;
import top.hendrixshen.tweakmyclient.mixin.accessor.FishingHookAccessor;
import top.hendrixshen.tweakmyclient.util.AreaBox;
import top.hendrixshen.tweakmyclient.util.RenderGlobalCompat;
import top.hendrixshen.tweakmyclient.util.RenderUtil;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.projectile.FishingHook;

// CHECKSTYLE.OFF: SummaryJavadoc
/**
 * <li>mc1.14 ~ mc1.15: subproject 1.15.2 [dummy]</li>
 * <li>mc1.16+        : subproject 1.16.5 (main project)        &lt;--------</li>
 */
// CHECKSTYLE.ON: SummaryJavadoc
@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class OpenWaterHelperRenderer implements RenderLevelListener {
    @Getter(lazy = true)
    private static final OpenWaterHelperRenderer instance = new OpenWaterHelperRenderer();

    @Override
    public void preRenderLevel(ClientLevel level, LevelRenderContext renderContext) {
        // NO-OP
    }

    @Override
    public void postRenderLevel(ClientLevel level, LevelRenderContext renderContext) {
        if (!Configs.openWaterHelper.getBooleanValue()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        assert player != null;
        FishingHook fishHook = player.fishing;

        if (fishHook == null) {
            return;
        }

        BlockPos fishHookPos = fishHook.blockPosition();
        MagicConfigColor color = ((FishingHookAccessor) fishHook).tmc$invokeCalculateOpenWater(fishHook.blockPosition())
                ? Configs.openWaterColor
                : Configs.shallowWaterColor;
        AreaBox areaBox = new AreaBox(
                fishHookPos.getX() - 2, fishHookPos.getY() - 3, fishHookPos.getZ() - 2,
                fishHookPos.getX() + 2, fishHookPos.getY(), fishHookPos.getZ() + 2
        );
        RenderGlobalCompat.enableLineSmooth();

        try {
            RenderUtil.renderAreaOutline(areaBox, color.getColor(), false);
        } finally {
            RenderGlobalCompat.disableLineSmooth();
        }
    }
}
