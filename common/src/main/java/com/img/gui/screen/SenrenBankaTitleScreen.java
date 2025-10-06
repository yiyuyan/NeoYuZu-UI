package com.img.gui.screen;

import cn.ksmcbrigade.yuzu.platform.Services;
import com.img.constant.TextureConst;
import com.img.gui.Layer;
import com.img.gui.TitleScreenButton;
import com.img.gui.VirtualScreen;
import com.img.init.InitSounds;
import com.img.mixin.client.ScreenMixin;
import com.mojang.blaze3d.platform.Window;
import com.mojang.realmsclient.RealmsMainScreen;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.SafetyScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.texture.Tickable;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.NotNull;

public class SenrenBankaTitleScreen extends TitleScreen {
   private static VirtualScreen VIRTUAL_SCREEN = new VirtualScreen(1920, 1080);
   private long delay = 0L;
   private final List<Tickable> tickables = Lists.newArrayList();
   public static boolean isShowed = false;
   public static short passExitSound = -1;
   private static final ExecutorService executor = Executors.newFixedThreadPool(1);

   public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
      int screenWidth = this.width;
      int screenHeight = this.height;
      int currentWidth;
      int currentHeight;
      if (screenWidth * 9 > screenHeight * 16) {
         currentWidth = screenHeight * 16 / 9;
         currentHeight = screenHeight;
      } else {
         currentWidth = screenWidth;
         currentHeight = screenWidth * 9 / 16;
      }

      int currentX = (screenWidth - currentWidth) / 2;
      int currentY = (screenHeight - currentHeight) / 2;
      VIRTUAL_SCREEN.setPracticalWidth(currentWidth);
      VIRTUAL_SCREEN.setPracticalHeight(currentHeight);
      VIRTUAL_SCREEN.setCurrentX(currentX);
      VIRTUAL_SCREEN.setCurrentY(currentY);
      guiGraphics.fill(0, 0, screenWidth, screenHeight, -16777216);
      guiGraphics.enableScissor(currentX, currentY, currentWidth + currentX, currentHeight + currentY);
      /*RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionTexShader);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);*/

       for (Object o : ((ScreenMixin) this).getRenderables()) {
           Renderable renderable = (Renderable) o;
           renderable.render(guiGraphics, mouseX, mouseY, delta);
       }

      //RenderSystem.disableBlend();
      guiGraphics.disableScissor();
      //RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public void tick() {
      super.tick();
      this.tickables.forEach(Tickable::tick);
   }

   protected void init() {
      this.initWidgets();
      if (!isShowed) {
         isShowed = true;
      }

   }


   public static int cal(boolean height, float f){
      Window window = Minecraft.getInstance().getWindow();
      int base = window.getGuiScaledWidth(),jz = 1920;
      if(height){
         base = window.getGuiScaledHeight();
         jz = 1080;
      }
      return (int) (f/jz*base);
   }


   public void initWidgets() {
      //this.clearWidgets();
      this.tickables.clear();
      final double a = 0.06D;
      this.delay = 1300L;
      if (isShowed) {
         this.delay = 100L;
      }

      Layer yoshino = new Layer(TextureConst.TITLE_YOSHINO, 517.0F, 50.0F,973.0F, 1058.0F, 1.0F, 0, 0, 256, 256, 256, 256, 0.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay);
            this.setDuration(590L);
            this.setYFunction((t, now) -> {
               return -28.0F * (float)((Math.pow(a, (double)t) - 1.0D) / (a - 1.0D)) + 50.0F;
            });
            this.setAlphaFunction((t, now) -> {
               return 1.0F * (float)((Math.pow(a, (double)t) - 1.0D) / (a - 1.0D)) + 0.0F;
            });
         }
      };
      Layer murasame = new Layer(TextureConst.TITLE_MURASAME, 221.0F, 86.0F, 1045.0F, 994.0F, 1.0F, 0, 0, 256, 256, 256, 256, 0.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 110L);
            this.setDuration(710L);
            this.setXFunction((t, now) -> {
               return -46.0F * (float)((Math.pow(a, (double)t) - 1.0D) / (a - 1.0D)) + 221.0F;
            });
            this.setAlphaFunction((t, now) -> {
               return 1.0F * (float)((Math.pow(a, (double)t) - 1.0D) / (a - 1.0D)) + 0.0F;
            });
         }
      };
      Layer mako = new Layer(TextureConst.TITLE_MAKO, 805.0F, 386.0F, 1118.0F, 694.0F, 1.0F, 0, 0, 256, 256, 256, 256, 0.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 280L);
            this.setDuration(680L);
            this.setXFunction((t, now) -> {
               return 101.0F * (float)((Math.pow(a, (double)t) - 1.0D) / (a - 1.0D)) + 805.0F;
            });
            this.setAlphaFunction((t, now) -> {
               return 1.0F * (float)((Math.pow(a, (double)t) - 1.0D) / (a - 1.0D)) + 0.0F;
            });
         }
      };
      Layer lena = new Layer(TextureConst.TITLE_LENA, 1002.0F, 149.0F, 876.0F, 1053.0F, 1.0F, 0, 0, 256, 256, 256, 256, 0.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 440L);
            this.setDuration(680L);
            this.setXFunction((t, now) -> {
               return (float)(72.0D * ((Math.pow(0.05D, (double)t) - 1.0D) / -0.95D) + 1002.0D);
            });
            this.setYFunction((t, now) -> {
               return (float)(-122.0D * ((Math.pow(0.05D, (double)t) - 1.0D) / -0.95D) + 149.0D);
            });
            this.setAlphaFunction((t, now) -> {
               return (float)(1.0D * ((Math.pow(0.05D, (double)t) - 1.0D) / -0.95D) + 0.0D);
            });
         }
      };
      Layer logo = new Layer(TextureConst.TITLE_LOGO, 17.0F, 57.0F, 442.0F, 188.0F, 1.067F, 0, 0, 256, 256, 256, 256, 0.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 300L);
            this.setDuration(570L);
            /*this.setXFunction((t, now) -> {
               return 19.0F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) + 17.0F;
            });
            this.setYFunction((t, now) -> {
               return 3.0F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) + 57.0F;
            });
            this.setAlphaFunction((t, now) -> {
               return 1.0F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) + 0.0F;
            });
            this.setScaleFunction((t, now) -> {
               return -0.06700003F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) + 1.067F;
            });*/
         }
      };
      Layer head = new Layer(TextureConst.TITLE_HEAD, 0.0F, 334.0F, 12.0F, 687.0F, 1.0F, 0, 0, 256, 256, 256, 256, 0.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1130L);
            this.setDuration(530L);
            this.setAlphaFunction((t, now) -> {
               float v = (float) ((Math.pow(0.1D, (double) t) - 1.0D) / -0.9D) + 0.0F;
               if(now instanceof Float) now = (float)now;
               if (v == 1.0F && (float)now != 1.0F) {
                  SenrenBankaTitleScreen.this.playSound(InitSounds.YUZU_TITLE_SENREN);
               }

               return v;
            });
         }
      };
      Layer background = new Layer(TextureConst.BACKGROUND_TEXTURE, -64.0F, -36.0F, 1920.0F, 1080.0F, 1.067F, 0, 0, 256, 256, 256, 256, 1.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay);
            this.setDuration(1120L);
            this.setXFunction((t, now) -> {
               return 64.0F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) - 64.0F;
            });
            this.setYFunction((t, now) -> {
               return 36.0F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) - 36.0F;
            });
            this.setScaleFunction((t, now) -> {
               return -0.06700003F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) + 1.067F;
            });
         }
      };
      Layer all = new Layer(TextureConst.TITLE_CHARALL, 0.0F, 0.0F, 1920.0F, 1080.0F, 1.0F, 0, 0, 256, 256, 256, 256, 0.0F, VIRTUAL_SCREEN) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1130L);
            this.setDuration(530L);
            this.setAlphaFunction((t, now) -> {
               return 1.0F * (float)((Math.pow(0.1D, (double)t) - 1.0D) / -0.9D) + 0.0F;
            });
         }
      };
      this.addChild(background);
      this.addChild(lena);
      this.addChild(mako);
      this.addChild(murasame);
      this.addChild(yoshino);
      this.addChild(all);
      this.addChild(logo);
      this.addChild(head);
      int y = 346;
      int dy = 100;
      TitleScreenButton newGameButton = getTitleScreenButton((float) y);
      TitleScreenButton selectWorldButton = getTitleScreenButton(y, dy);
      TitleScreenButton continueButton = getScreenButton(y, dy);
      TitleScreenButton realmsButton = getButton(y, dy);
      TitleScreenButton modListButton = getModListButton(y, dy);
      TitleScreenButton optionsButton = getOptionsButton(y, dy);
      TitleScreenButton quitGameButton = getQuitGameButton(y, dy);
      this.addChild(newGameButton);
      this.addWidget(newGameButton);
      this.addChild(selectWorldButton);
      this.addWidget(selectWorldButton);
      this.addChild(continueButton);
      this.addWidget(continueButton);
      this.addChild(realmsButton);
      this.addWidget(realmsButton);
      this.addChild(modListButton);
      this.addWidget(modListButton);
      this.addChild(optionsButton);
      this.addWidget(optionsButton);
      this.addChild(quitGameButton);
      this.addWidget(quitGameButton);
   }

   @Override
   public void resize(@NotNull Minecraft minecraft, int width, int height) {
      super.resize(minecraft, width, height);
      Consumer<Object> runnable = (object)->{
         if(object instanceof Layer layer){
            layer.setX(cal(false,layer.ox));
            layer.setY(cal(true,layer.oy));
            layer.setWidth(cal(false,layer.ow));
            layer.setHeight(cal(true,layer.oh));
         }
         if(object instanceof TitleScreenButton layer){
            layer.setX(cal(false,layer.ox));
            layer.setY(cal(true,layer.oy));
            layer.setWidth(cal(false,layer.ow));
            layer.setHeight(cal(true,layer.oh));
         }
      };
      ScreenMixin access = ((ScreenMixin) this);

      VIRTUAL_SCREEN = new VirtualScreen(1920, 1080);

      for (GuiEventListener child : access.getChildren()) {
         runnable.accept(child);
      }
      for (Renderable renderable : access.getRenderables()) {
         runnable.accept(renderable);
      }
      for (NarratableEntry narratableEntry : access.getNarratableEntries()) {
         runnable.accept(narratableEntry);
      }
   }

   private @NotNull TitleScreenButton getModListButton(int y, int dy) {
      TitleScreenButton modListButton = new TitleScreenButton(58.0F, (float)(y + dy * 4), 211.0F, 54.0F, TextureConst.TITLE_MOD_LIST_BUTTON_NORMAL, TextureConst.TITLE_MOD_LIST_BUTTON_ON, VIRTUAL_SCREEN, 0.0F, 4) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1670L);
            this.setDuration(570L);
            this.setAlphaFunction((t, now) -> t + 0.0F);
         }
      };
      modListButton.setOnClick((button) ->{
         this.playSound(InitSounds.YUZU_TITLE_BUTTON_MOD_LIST);
         Minecraft.getInstance().setScreen(Services.PLATFORM.getModListScreen(Minecraft.getInstance().screen));
      });
      return modListButton;
   }

   private @NotNull TitleScreenButton getQuitGameButton(int y, int dy) {
      TitleScreenButton quitGameButton = new TitleScreenButton(60.0F, (float)(y + dy * 6), 233.0F, 54.0F, TextureConst.TITLE_QUIT_GAME_BUTTON_NORMAL, TextureConst.TITLE_QUIT_GAME_BUTTON_ON, VIRTUAL_SCREEN, 0.0F, 6) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1670L);
            this.setDuration(570L);
            this.setAlphaFunction((t, now) -> {
               return 1.0F * t + 0.0F;
            });
         }
      };
      quitGameButton.setOnClick((button) -> {
         this.playSound(InitSounds.YUZU_TITLE_BUTTON_QUIT_GAME);
         if (passExitSound == -1) {
            passExitSound = 0;
         }

         CompletableFuture.completedFuture((Object)null).whenComplete((unused, e) -> {
            executor.execute(() -> {
               try {
                  for(int i = 0; i < 150; ++i) {
                     Thread.sleep(10L);
                     if (passExitSound == 2) {
                        break;
                     }
                  }
               } catch (InterruptedException var2) {
                  throw new RuntimeException(var2);
               }

               this.minecraft.stop();
            });
         });
      });
      return quitGameButton;
   }

   private @NotNull TitleScreenButton getOptionsButton(int y, int dy) {
      TitleScreenButton optionsButton = new TitleScreenButton(59.0F, (float)(y + dy * 5), 253.0F, 56.0F, TextureConst.TITLE_OPTIONS_BUTTON_NORMAL, TextureConst.TITLE_OPTIONS_BUTTON_ON, VIRTUAL_SCREEN, 0.0F, 5) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1670L);
            this.setDuration(570L);
            this.setAlphaFunction((t, now) -> {
               return 1.0F * t + 0.0F;
            });
         }
      };
      optionsButton.setOnClick((button) -> {
         this.playSound(InitSounds.YUZU_TITLE_BUTTON_OPTIONS);
         this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options));
      });
      return optionsButton;
   }

   private @NotNull TitleScreenButton getButton(int y, int dy) {
      TitleScreenButton realmsButton = new TitleScreenButton(66.0F, (float)(y + dy * 3), 164.0F, 54.0F, TextureConst.TITLE_REAMLS_BUTTON_NORMAL, TextureConst.TITLE_REAMLS_BUTTON_ON, VIRTUAL_SCREEN, 0.0F, 3) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1670L);
            this.setDuration(570L);
            this.setAlphaFunction((t, now) -> {
               return 1.0F * t + 0.0F;
            });
         }
      };
      realmsButton.setOnClick((button) -> {
         this.playSound(InitSounds.YUZU_TITLE_BUTTON_REALMS);
         this.minecraft.setScreen(new RealmsMainScreen(this));
      });
      return realmsButton;
   }

   private @NotNull TitleScreenButton getScreenButton(int y, int dy) {
      TitleScreenButton continueButton = new TitleScreenButton(66.0F, (float)(y + dy * 2), 313.0F, 56.0F, TextureConst.TITLE_CONTINUE_BUTTON_NORMAL, TextureConst.TITLE_CONTINUE_BUTTON_ON, VIRTUAL_SCREEN, 0.0F, 2) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1670L);
            this.setDuration(570L);
            this.setAlphaFunction((t, now) -> {
               return 1.0F * t + 0.0F;
            });
         }
      };
      continueButton.setOnClick((button) -> {
         Screen screen = this.minecraft.options.skipMultiplayerWarning ? new JoinMultiplayerScreen(this) : new SafetyScreen(this);
         this.minecraft.setScreen((Screen)screen);
      });
      return continueButton;
   }

   private @NotNull TitleScreenButton getTitleScreenButton(int y, int dy) {
      TitleScreenButton selectWorldButton = new TitleScreenButton(60.0F, (float)(y + dy), 206.0F, 55.0F, TextureConst.TITLE_SELECT_WORLD_BUTTON_NORMAL, TextureConst.TITLE_SELECT_WORLD_BUTTON_ON, VIRTUAL_SCREEN, 0.0F, 1) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1670L);
            this.setDuration(570L);
            this.setAlphaFunction((t, now) -> {
               return 1.0F * t + 0.0F;
            });
         }
      };
      selectWorldButton.setOnClick((button) -> {
         this.playSound(InitSounds.YUZU_TITLE_BUTTON_SELECT_WORLD);
         this.minecraft.setScreen(new SelectWorldScreen(this));
      });
      return selectWorldButton;
   }

   private @NotNull TitleScreenButton getTitleScreenButton(float y) {
      TitleScreenButton newGameButton = new TitleScreenButton(60.0F, y, 207.0F, 54.0F, TextureConst.TITLE_NEW_GAME_BUTTON_NORMAL, TextureConst.TITLE_NEW_GAME_BUTTON_ON, VIRTUAL_SCREEN, 0.0F, 0) {
         {
            this.setDelay(SenrenBankaTitleScreen.this.delay + 1670L);
            this.setDuration(570L);
            this.setAlphaFunction((t, now) -> {
               return 1.0F * t + 0.0F;
            });
         }
      };
      newGameButton.setOnClick((button) -> {
         CreateWorldScreen.openFresh(this.minecraft, ()->{});
      });
      return newGameButton;
   }

   public void addChild(Renderable child) {
      this.tickables.add((Tickable)child);
      this.addRenderableOnly(child);
   }

   protected void rebuildWidgets() {
   }

   @Override
   public boolean mouseClicked(@NotNull MouseButtonEvent p_446070_, boolean p_435005_) {
      if (passExitSound == 0) {
         passExitSound = 1;
      } else if (passExitSound == 1) {
         passExitSound = 2;
      }

      return super.mouseClicked(p_446070_,p_435005_);
   }

   public void playSound(SoundEvent sound) {
      Minecraft mc = Minecraft.getInstance();
      mc.getSoundManager().play(SimpleSoundInstance.forUI(sound, 1.0F, mc.options.getSoundSourceVolume(SoundSource.VOICE)));
   }
}
