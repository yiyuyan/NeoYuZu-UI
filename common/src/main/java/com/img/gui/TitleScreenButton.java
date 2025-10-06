package com.img.gui;

import com.img.constant.TextureConst;
import com.img.function.AnimationFunction;
import com.img.gui.screen.SenrenBankaTitleScreen;
import com.img.init.InitSounds;
import com.img.utils.RenderUtils;
import com.mojang.blaze3d.systems.RenderSystem;

import java.awt.*;
import java.util.function.Consumer;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.navigation.ScreenDirection;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.Tickable;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static com.img.gui.screen.SenrenBankaTitleScreen.cal;


public class TitleScreenButton implements Renderable, GuiEventListener, LayoutElement, NarratableEntry, Tickable {

   public final float ox,oy,ow,oh;

   private float x;
   private float y;
   private float width;
   private float height;
   private float alpha;
   public boolean visible = true;
   private boolean isHovered = false;
   private boolean isFocused = false;
   private int index;
   private ResourceLocation texture;
   private ResourceLocation textureHover;
   private VirtualScreen virtualScreen;
   private Consumer onClick;
   private Long duration;
   private Long startTime = null;
   private Long delay;
   private AnimationFunction alphaFunction;

   public TitleScreenButton(float x, float y, float width, float height, ResourceLocation texture, ResourceLocation textureHover, VirtualScreen virtualScreen, float alpha, int index) {
      this.ox = x;
      this.oy = y;
      this.ow = width;
      this.oh = height;

      this.x = cal(false,x);
      this.y = cal(true,y);
      this.width = cal(false,width);
      this.height = cal(true,height);
      this.texture = texture;
      this.textureHover = textureHover;
      this.virtualScreen = virtualScreen;
      this.alpha = alpha;
      this.index = index;
   }

   public void renderButton(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
      if (this.visible) {
         if (this.isHovered()) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED,this.textureHover, (int) x, (int) y,0f,0f,(int)width,(int)height,(int)width,(int)height);
            //RenderSystem.setShaderTexture(0, RenderUtils.getTex(this.textureHover));
         } else {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED,this.texture, (int) x, (int) y,0f,0f,(int)width,(int)height,(int)width,(int)height);
            //RenderSystem.setShaderTexture(0, RenderUtils.getTex(this.texture));
         }

         RenderUtils.blit(this.virtualScreen.toPracticalX(this.x), this.virtualScreen.toPracticalY(this.y), this.virtualScreen.toPracticalWidth(this.width), this.virtualScreen.toPracticalHeight(this.height));
      }

   }

   public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
      if (this.visible) {
         if (!this.isHovered() && this.isMouseOver((double)mouseX, (double)mouseY)) {
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(InitSounds.YUZU_TITLE_BUTTON_ON, 1.0F, 1.0F));
         }

         this.isHovered = this.isMouseOver((double)mouseX, (double)mouseY);
         this.renderButton(guiGraphics, mouseX, mouseY, delta);
      }

   }

   @Override
   public void mouseMoved(double mouseX, double mouseY) {
      GuiEventListener.super.mouseMoved(mouseX, mouseY);
   }


   @Override
   public boolean mouseClicked(@NotNull MouseButtonEvent mouseButtonEvent, boolean p_434274_) {
      if (this.visible && this.isMouseOver(mouseButtonEvent.x(),mouseButtonEvent.y())) {

          SoundEvent sound = switch (this.index) {
              case 0, 1 -> InitSounds.YUZU_TITLE_BUTTON_SINGLEPLAYER;
              case 2 -> InitSounds.YUZU_TITLE_BUTTON_MUTIPLAYER;
              default -> InitSounds.YUZU_TITLE_BUTTON_CLICK;
          };

         Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(sound, 1.0F, 1.0F));
         if (this.onClick != null) {
            this.onClick.accept(this);
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean isMouseOver(double mouseX, double mouseY) {
      float virtualX = this.virtualScreen.toVirtualX((float)mouseX) - this.x;
      float virtualY = this.virtualScreen.toVirtualY((float)mouseY) - this.y;
      return virtualX >= 0.0F && virtualX < this.width && virtualY >= 0.0F && virtualY < this.height;
   }

   public void setFocused(boolean b) {
      this.isFocused = b;
   }

   public boolean isFocused() {
      return this.isFocused;
   }

   @Nullable
   @Override
   public ComponentPath getCurrentFocusPath() {
      return GuiEventListener.super.getCurrentFocusPath();
   }

   @Override
   public ScreenRectangle getRectangle() {
      return GuiEventListener.super.getRectangle();
   }

   @Override
   public ScreenRectangle getBorderForArrowNavigation(ScreenDirection direction) {
      return GuiEventListener.super.getBorderForArrowNavigation(direction);
   }

   /*@Nullable
   public ComponentPath getCurrentFocusPath() {
      return super.getCurrentFocusPath();
   }

   public ScreenRectangle getRectangle() {
      return super.getRectangle();
   }*/

   public NarrationPriority narrationPriority() {
      if (this.isFocused()) {
         return NarrationPriority.FOCUSED;
      } else {
         return this.isHovered ? NarrationPriority.HOVERED : NarrationPriority.NONE;
      }
   }

   public void setX(int i) {
      this.x = i;
   }

   public void setY(int i) {
      this.y = i;
   }

   public int getX() {
      return (int)this.x;
   }

   public int getY() {
      return (int)this.y;
   }

   public int getWidth() {
      return (int)this.width;
   }

   public int getHeight() {
      return (int)this.height;
   }

   public void setWidth(float width) {
      this.width = width;
   }

   public void setHeight(float height) {
      this.height = height;
   }

   public void visitWidgets(Consumer consumer) {
   }

   public void updateNarration(NarrationElementOutput narrationElementOutput) {
   }

   public boolean isHovered() {
      return this.isHovered;
   }

   public void setOnClick(Consumer onClick) {
      this.onClick = onClick;
   }

   public void setAlpha(float alpha) {
      this.alpha = alpha;
   }

   public float getAlpha() {
      return this.alpha;
   }

   public void setAlphaFunction(AnimationFunction alphaFunction) {
      this.alphaFunction = alphaFunction;
   }

   public void tick() {
      if (this.delay != null && this.duration != 0L) {
         long currentTime = Util.getEpochMillis();
         if (this.startTime == null) {
            this.startTime = currentTime;
         } else {
            long t = currentTime - this.startTime;
            if (t > this.delay) {
               float time = Math.min((float)(t - this.delay) / (float)this.duration, 1.0F);
               if (this.alphaFunction != null) {
                  this.alpha = (Float)this.alphaFunction.apply(time, this.alpha);
               }
            }
         }

      }
   }

   public void setDelay(Long delay) {
      this.delay = delay;
   }

   public void setDuration(Long duration) {
      this.duration = duration;
   }
}
