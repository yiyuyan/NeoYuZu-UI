package cn.ksmcbrigade.yuzu.platform;

import cn.ksmcbrigade.yuzu.Constants;
import cn.ksmcbrigade.yuzu.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screens.Screen;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {

        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public Screen getModListScreen(Screen parent) {
        if(isModLoaded("modmenu")){
            try {
                Class<?> clazz = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
                return (Screen) clazz.getConstructor(Screen.class).newInstance(parent);
            }
            catch (Throwable e){
                Constants.LOG.error("Can't find the mod list screen.",e);
            }
        }
        return parent;
    }
}
