package dev.ghostbuilds.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.ghostbuilds.ghost.GhostRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.memory.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Grabs the exact view matrix (incl. view bobbing), culling projection and camera position of each frame. */
@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void ghostbuilds$captureCamera(ObjectAllocator allocator, RenderTickCounter tickCounter, boolean renderBlockOutline,
                                           Camera camera, Matrix4f viewMatrix, Matrix4f projectionMatrix,
                                           Matrix4f cullProjectionMatrix, GpuBufferSlice fog, Vector4f fogColor,
                                           boolean renderSky, CallbackInfo ci) {
        GhostRenderer.captureCamera(viewMatrix, cullProjectionMatrix, ((CameraAccessor) camera).ghostbuilds$getPos());
    }
}
