package com.img.gui;

import com.img.function.AnimationFunction;
import com.img.utils.RenderUtils;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.Tickable;
import net.minecraft.resources.ResourceLocation;

import java.awt.*;

import static com.img.gui.screen.SenrenBankaTitleScreen.cal;


public class Layer implements Renderable, Tickable {
   private ResourceLocation texture;

   public final float ox,oy,ow,oh;

   private float x;
   private float y;
   private float width;
   private float height;
   private float scale;
   private int u;
   private int v;
   private int regionWidth;
   private int regionHeight;
   private int textureWidth;
   private int textureHeight;
   private float alpha;
   private VirtualScreen virtualScreen;
   private Long duration;
   private Long startTime = null;
   private Long delay;
   private AnimationFunction xFunction;
   private AnimationFunction yFunction;
   private AnimationFunction alphaFunction;
   private AnimationFunction scaleFunction;

   public Layer(ResourceLocation texture, float x, float y, float width, float height, float scale, int u, int v, int regionWidth, int regionHeight, int textureWidth, int textureHeight, float alpha, VirtualScreen virtualScreen) {
      this.ox = x;
      this.oy = y;
      this.ow = width;
      this.oh = height;

      this.texture = texture;
      this.x = cal(false,x);
      this.y = cal(true,y);
      this.width = cal(false,width);
      this.height = cal(true,height);
      this.scale = scale;
      this.u = u;
      this.v = v;
      this.regionWidth = regionWidth;
      this.regionHeight = regionHeight;
      this.textureWidth = textureWidth;
      this.textureHeight = textureHeight;
      this.alpha = alpha;
      this.virtualScreen = virtualScreen;
   }

   public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
      if (this.duration == null || this.duration == 0L) {
         //RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, this.alpha);
         //RenderSystem.setShaderTexture(0, RenderUtils.getTex(this.texture));
         guiGraphics.blit(RenderPipelines.GUI_TEXTURED,this.texture,(int)x,(int)y,0f,0f,(int)width,(int)height,(int)width,(int)height);
         //guiGraphics.renderOutline((int)this.x,(int)this.y,(int)this.textureWidth,(int)this.textureHeight, Color.RED.getRGB());
         RenderUtils.blit(this.virtualScreen.toPracticalX(this.x), this.virtualScreen.toPracticalY(this.y), this.virtualScreen.toPracticalWidth(this.width * this.scale), this.virtualScreen.toPracticalHeight(this.height * this.scale));
      }

      long currentTime = Util.getEpochMillis();
      if (this.startTime == null) {
         this.startTime = currentTime;
      } else {
         float elapsed = (float)(currentTime - this.startTime);
         if (elapsed > (float)this.delay) {
            float time = Math.min((elapsed - (float)this.delay) / (float)this.duration, 1.0F);
            if (this.xFunction != null) {
               this.x = (Float)this.xFunction.apply(time, this.x);
            }

            if (this.yFunction != null) {
               this.y = (Float)this.yFunction.apply(time, this.y);
            }

            if (this.alphaFunction != null) {
               this.alpha = (Float)this.alphaFunction.apply(time, this.alpha);
            }

            if (this.scaleFunction != null) {
               this.scale = (Float)this.scaleFunction.apply(time, this.scale);
            }
         }
      }

      //RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, this.alpha);
      guiGraphics.blit(RenderPipelines.GUI_TEXTURED,this.texture,(int)x,(int)y,0f,0f,(int)width,(int)height,(int)width,(int)height);
      //RenderSystem.setShaderTexture(0, RenderUtils.getTex(this.texture));
      RenderUtils.blit(this.virtualScreen.toPracticalX(this.x), this.virtualScreen.toPracticalY(this.y), this.virtualScreen.toPracticalWidth(this.width * this.scale), this.virtualScreen.toPracticalHeight(this.height * this.scale));
   }

   public ResourceLocation getTexture() {
      return this.texture;
   }

   public void setTexture(ResourceLocation texture) {
      this.texture = texture;
   }

   public float getX() {
      return this.x;
   }

   public void setX(float x) {
      this.x = x;
   }

   public float getY() {
      return this.y;
   }

   public void setY(float y) {
      this.y = y;
   }

   public float getWidth() {
      return this.width;
   }

   public void setWidth(float width) {
      this.width = width;
   }

   public float getHeight() {
      return this.height;
   }

   public void setHeight(float height) {
      this.height = height;
   }

   public float getScale() {
      return this.scale;
   }

   public void setScale(float scale) {
      this.scale = scale;
   }

   public int getU() {
      return this.u;
   }

   public void setU(int u) {
      this.u = u;
   }

   public int getV() {
      return this.v;
   }

   public void setV(int v) {
      this.v = v;
   }

   public int getRegionWidth() {
      return this.regionWidth;
   }

   public void setRegionWidth(int regionWidth) {
      this.regionWidth = regionWidth;
   }

   public int getRegionHeight() {
      return this.regionHeight;
   }

   public void setRegionHeight(int regionHeight) {
      this.regionHeight = regionHeight;
   }

   public int getTextureWidth() {
      return this.textureWidth;
   }

   public void setTextureWidth(int textureWidth) {
      this.textureWidth = textureWidth;
   }

   public int getTextureHeight() {
      return this.textureHeight;
   }

   public void setTextureHeight(int textureHeight) {
      this.textureHeight = textureHeight;
   }

   public float getAlpha() {
      return this.alpha;
   }

   public void setAlpha(float alpha) {
      this.alpha = alpha;
   }

   public VirtualScreen getVirtualScreen() {
      return this.virtualScreen;
   }

   public void setVirtualScreen(VirtualScreen virtualScreen) {
      this.virtualScreen = virtualScreen;
   }

   public void tick() {
   }

   public Long getDuration() {
      return this.duration;
   }

   public void setDuration(Long duration) {
      this.duration = duration;
   }

   public Long getStartTime() {
      return this.startTime;
   }

   public void setStartTime(Long startTime) {
      this.startTime = startTime;
   }

   public Long getDelay() {
      return this.delay;
   }

   public void setDelay(Long delay) {
      this.delay = delay;
   }

   public AnimationFunction getXFunction() {
      return this.xFunction;
   }

   public void setXFunction(AnimationFunction xFunction) {
      this.xFunction = xFunction;
   }

   public AnimationFunction getYyFunction() {
      return this.yFunction;
   }

   public void setYFunction(AnimationFunction yFunction) {
      this.yFunction = yFunction;
   }

   public AnimationFunction getAlphaFunction() {
      return this.alphaFunction;
   }

   public void setAlphaFunction(AnimationFunction alphaFunction) {
      this.alphaFunction = alphaFunction;
   }

   public AnimationFunction getScaleFunction() {
      return this.scaleFunction;
   }

   public void setScaleFunction(AnimationFunction scaleFunction) {
      this.scaleFunction = scaleFunction;
   }
}
