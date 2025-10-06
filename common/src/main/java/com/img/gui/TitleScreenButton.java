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
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.Tickable;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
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

   public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
      if (this.visible) {
         if (!this.isHovered() && this.isMouseOver((double)mouseX, (double)mouseY)) {
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(InitSounds.YUZU_TITLE_BUTTON_ON, 1.0F, 1.0F));
         }

         this.isHovered = this.isMouseOver((double)mouseX, (double)mouseY);
         this.renderButton(guiGraphics, mouseX, mouseY, delta);
      }

   }

   /*public void mouseMoved(double p_94758_, double p_94759_) {
      super.mouseMoved(p_94758_, p_94759_);
   }*/

   @Override
   public void mouseMoved(double mouseX, double mouseY) {
      GuiEventListener.super.mouseMoved(mouseX, mouseY);
   }

   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (this.visible && this.isMouseOver(mouseX, mouseY)) {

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

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return GuiEventListener.super.mouseReleased(mouseX, mouseY, button);
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
      return GuiEventListener.super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
      return GuiEventListener.super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
   }

   @Override
   public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
      return GuiEventListener.super.keyPressed(keyCode, scanCode, modifiers);
   }

   @Override
   public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
      return GuiEventListener.super.keyReleased(keyCode, scanCode, modifiers);
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return GuiEventListener.super.charTyped(codePoint, modifiers);
   }

   @Nullable
   @Override
   public ComponentPath nextFocusPath(FocusNavigationEvent event) {
      return GuiEventListener.super.nextFocusPath(event);
   }

   /*public boolean mouseReleased(double p_94753_, double p_94754_, int p_94755_) {
      return super.mouseReleased(p_94753_, p_94754_, p_94755_);
   }

   public boolean mouseDragged(double p_94740_, double p_94741_, int p_94742_, double p_94743_, double p_94744_) {
      return super.mouseDragged(p_94740_, p_94741_, p_94742_, p_94743_, p_94744_);
   }

   public boolean keyPressed(int p_94745_, int p_94746_, int p_94747_) {
      return super.keyPressed(p_94745_, p_94746_, p_94747_);
   }

   public boolean keyReleased(int p_94750_, int p_94751_, int p_94752_) {
      return super.keyReleased(p_94750_, p_94751_, p_94752_);
   }

   public boolean charTyped(char p_94732_, int p_94733_) {
      return super.charTyped(p_94732_, p_94733_);
   }

   @Nullable
   public ComponentPath nextFocusPath(FocusNavigationEvent p_265234_) {
      return super.nextFocusPath(p_265234_);
   }*/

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
