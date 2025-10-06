package com.img.gui;

import static com.img.gui.screen.SenrenBankaTitleScreen.cal;

public class VirtualScreen {
   private int virtualWidth;
   private int virtualHeight;
   private int practicalWidth;
   private int practicalHeight;
   private int currentX;
   private int currentY;

   public VirtualScreen() {
   }

   public VirtualScreen(int virtualWidth, int virtualHeight) {
      this.virtualWidth = (int) cal(false,virtualWidth);
      this.virtualHeight = (int) cal(true,virtualHeight);
   }

   public float toPracticalX(float x) {
      return (float)this.currentX + x * (float)this.practicalWidth / (float)this.virtualWidth;
   }

   public float toPracticalY(float y) {
      return (float)this.currentY + y * (float)this.practicalHeight / (float)this.virtualHeight;
   }

   public float toPracticalWidth(float width) {
      return width * (float)this.practicalWidth / (float)this.virtualWidth;
   }

   public float toPracticalHeight(float height) {
      return height * (float)this.practicalHeight / (float)this.virtualHeight;
   }

   public float toVirtualX(float x) {
      return (x - (float)this.currentX) * (float)this.virtualWidth / (float)this.practicalWidth;
   }

   public float toVirtualY(float y) {
      return (y - (float)this.currentY) * (float)this.virtualHeight / (float)this.practicalHeight;
   }

   public int getVirtualWidth() {
      return this.virtualWidth;
   }

   public void setVirtualWidth(int virtualWidth) {
      this.virtualWidth = virtualWidth;
   }

   public int getVirtualHeight() {
      return this.virtualHeight;
   }

   public void setVirtualHeight(int virtualHeight) {
      this.virtualHeight = virtualHeight;
   }

   public int getPracticalWidth() {
      return this.practicalWidth;
   }

   public void setPracticalWidth(int practicalWidth) {
      this.practicalWidth = practicalWidth;
   }

   public int getPracticalHeight() {
      return this.practicalHeight;
   }

   public void setPracticalHeight(int practicalHeight) {
      this.practicalHeight = practicalHeight;
   }

   public int getCurrentX() {
      return this.currentX;
   }

   public void setCurrentX(int currentX) {
      this.currentX = currentX;
   }

   public int getCurrentY() {
      return this.currentY;
   }

   public void setCurrentY(int currentY) {
      this.currentY = currentY;
   }
}
