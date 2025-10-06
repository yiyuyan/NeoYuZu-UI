package cn.ksmcbrigade.yuzu.mixin;

import cn.ksmcbrigade.yuzu.CommonClass;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * &#064;Author: KSmc_brigade
 * &#064;Date: 2025/10/6 上午10:27
 */
@Mixin(MappedRegistry.class)
public class MappedRegistryMixin {
    @Inject(method = "freeze",at = @At("HEAD"), cancellable = true)
    public <T> void fix(CallbackInfoReturnable<Registry<T>> cir){
        if(!CommonClass.loaded)cir.setReturnValue((MappedRegistry<T>)(Object)this);
    }
}
