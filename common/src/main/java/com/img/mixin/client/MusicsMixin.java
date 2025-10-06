package com.img.mixin.client;

import com.img.YuZuUI;
import net.minecraft.core.Holder;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;


@Mixin({Musics.class})
public abstract class MusicsMixin {
   @Redirect(
      method = {"<clinit>"},
      at = @At(
   value = "NEW",
   target = "(Lnet/minecraft/core/Holder;IIZ)Lnet/minecraft/sounds/Music;"
)
   )
   private static Music redirectMenuMuisc(Holder eventHolder, int minDelay, int maxDelay, boolean replaceCurrentMusic) {
      return eventHolder.value() == SoundEvents.MUSIC_MENU.value() ? new Music(YuZuUI.YUZU_TITLE_MUSIC_HOLDER, 20, 20, true) : new Music(eventHolder, minDelay, maxDelay, replaceCurrentMusic);
   }
}
