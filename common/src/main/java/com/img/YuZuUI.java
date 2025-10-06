package com.img;

import cn.ksmcbrigade.yuzu.Constants;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import org.slf4j.Logger;

public class YuZuUI{
   public static final String MOD_ID = Constants.MOD_ID;
   public static final Logger LOGGER = Constants.LOG;
   public static final ResourceLocation YUZU_TITLE_MUSIC_ID = ResourceLocation.fromNamespaceAndPath(MOD_ID, "yuzu_title_music");
   public static final SoundEvent YUZU_TITLE_MUSIC;
   public static final Holder YUZU_TITLE_MUSIC_HOLDER;

   public static void runYuZuUI() {
      LOGGER.info("YuZuUILoaded.");
   }

   static {
      YUZU_TITLE_MUSIC = SoundEvent.createVariableRangeEvent(YUZU_TITLE_MUSIC_ID);
      YUZU_TITLE_MUSIC_HOLDER = Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, YUZU_TITLE_MUSIC_ID, YUZU_TITLE_MUSIC);
   }
}
