package com.img.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

public class RenderUtils {
   public static void blit(float x, float y, float width, float height) {
      Matrix4f matrix = RenderSystem.getTextureMatrix();
      MultiBufferSource.BufferSource vcp = Minecraft.getInstance().renderBuffers().bufferSource();

      VertexConsumer buf = vcp.getBuffer(RenderType.debugQuads());
      buf.addVertex(matrix, x, y, 0.0F).setUv(0.0F, 0.0F).setColor(1f,1f,1f,1f);
      buf.addVertex(matrix, x, y + height, 0.0F).setUv(0.0F, 1.0F).setColor(1f,1f,1f,1f);
      buf.addVertex(matrix, x + width, y + height, 0.0F).setUv(1.0F, 1.0F).setColor(1f,1f,1f,1f);
      buf.addVertex(matrix, x + width, y, 0.0F).setUv(1.0F, 0.0F).setColor(1f,1f,1f,1f);

      vcp.endBatch(RenderType.debugQuads());
      //BufferUploader.drawWithShader(buf.buildOrThrow());
   }

   public static GpuTextureView getTex(ResourceLocation resourceLocation){
      return Minecraft.getInstance().getTextureManager().getTexture(resourceLocation).getTextureView();
   }
}
