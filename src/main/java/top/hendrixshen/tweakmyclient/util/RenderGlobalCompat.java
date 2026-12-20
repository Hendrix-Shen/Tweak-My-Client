package top.hendrixshen.tweakmyclient.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.lwjgl.opengl.GL11;
import top.hendrixshen.magiclib.api.render.RenderBackend;

// CHECKSTYLE.OFF: ImportOrder
//#if MC >= 26.4
//$$ import com.mojang.blaze3d.systems.RenderSystem;
//$$ import top.hendrixshen.magiclib.mixin.minecraft.accessor.FrontendGpuDeviceAccessor;
//$$ import top.hendrixshen.magiclib.mixin.minecraft.accessor.GlDeviceAccessor;
//$$ import java.util.function.Consumer;
//#endif

//#if MC >= 26.3
//$$ import com.mojang.renderpearl.backend.opengl.GlStateManager;
//#elseif MC >= 12105
//$$ import com.mojang.blaze3d.opengl.GlStateManager;
//#elseif MC > 11404
import com.mojang.blaze3d.systems.RenderSystem;
//#else
//$$ import com.mojang.blaze3d.platform.GlStateManager;
//#endif
// CHECKSTYLE.ON: ImportOrder

/** Temporary compatibility methods for state not exposed by MagicLib's RenderGlobal. */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RenderGlobalCompat {
    //#if MC >= 26.4
    //$$ private static void withGlStateManager(Consumer<GlStateManager> action) {
    //$$     if (RenderSystem.tryGetDevice() instanceof FrontendGpuDeviceAccessor frontend
    //$$             && frontend.magiclib$getBackend() instanceof GlDeviceAccessor glDevice) {
    //$$         action.accept(glDevice.magiclib$getStateManager());
    //$$     }
    //$$ }
    //#endif

    public static void enableCull() {
        if (RenderBackend.getCurrent().supportsImmediateState()) {
            //#if MC >= 26.4
            //$$ RenderGlobalCompat.withGlStateManager(GlStateManager::_enableCull);
            //#elseif MC >= 12105
            //$$ GlStateManager._enableCull();
            //#elseif MC > 11404
            RenderSystem.enableCull();
            //#else
            //$$ GlStateManager.enableCull();
            //#endif
        }
    }

    public static void disableCull() {
        if (RenderBackend.getCurrent().supportsImmediateState()) {
            //#if MC >= 26.4
            //$$ RenderGlobalCompat.withGlStateManager(GlStateManager::_disableCull);
            //#elseif MC >= 12105
            //$$ GlStateManager._disableCull();
            //#elseif MC > 11404
            RenderSystem.disableCull();
            //#else
            //$$ GlStateManager.disableCull();
            //#endif
        }
    }

    public static void enableLineSmooth() {
        if (RenderBackend.getCurrent().supportsImmediateState()) {
            GL11.glEnable(GL11.GL_LINE_SMOOTH);
        }
    }

    public static void disableLineSmooth() {
        if (RenderBackend.getCurrent().supportsImmediateState()) {
            GL11.glDisable(GL11.GL_LINE_SMOOTH);
        }
    }

    public static void enablePolygonOffset(float factor, float units) {
        if (RenderBackend.getCurrent().supportsImmediateState()) {
            // Keep the existing direct offset: modern zero-bias pipelines can disable a tracked offset on bind.
            GL11.glEnable(GL11.GL_POLYGON_OFFSET_FILL);
            GL11.glPolygonOffset(factor, units);
        }
    }

    public static void disablePolygonOffset() {
        if (RenderBackend.getCurrent().supportsImmediateState()) {
            GL11.glDisable(GL11.GL_POLYGON_OFFSET_FILL);
        }
    }
}
