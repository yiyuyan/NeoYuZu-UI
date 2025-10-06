package com.img.mixin.client;

import com.img.gui.screen.SenrenBankaTitleScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({Minecraft.class})
public abstract class MinecraftMixin {
   @ModifyVariable(
      method = {"setScreen"},
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true
   )
   private Screen setScreen(Screen screen) {
      return (Screen)(screen instanceof TitleScreen && !(screen instanceof SenrenBankaTitleScreen) ? new SenrenBankaTitleScreen() : screen);
   }

   @Redirect(
      method = {"setScreen"},
      at = @At(
   value = "NEW",
   target = "net/minecraft/client/gui/screens/TitleScreen"
)
   )
   private TitleScreen redirectTitleScreen() {
      return new SenrenBankaTitleScreen();
   }
}
