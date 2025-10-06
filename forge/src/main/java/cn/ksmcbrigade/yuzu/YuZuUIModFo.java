package cn.ksmcbrigade.yuzu;

import net.minecraftforge.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class YuZuUIModFo {

    public YuZuUIModFo() {

        // This method is invoked by the Forge mod loader when it is ready
        // to load your mod. You can access Forge and Common code in this
        // project.

        // Use Forge to bootstrap the Common mod.
        CommonClass.init();

    }
}