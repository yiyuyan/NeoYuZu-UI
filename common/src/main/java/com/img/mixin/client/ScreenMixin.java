package com.img.mixin.client;

import java.util.List;

import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;


@Mixin({Screen.class})
public interface ScreenMixin {
   @Accessor("renderables")
   List<Renderable> getRenderables();

   @Accessor("children")
   List<GuiEventListener> getChildren();

   @Accessor("narratables")
   List<NarratableEntry> getNarratableEntries();
}
