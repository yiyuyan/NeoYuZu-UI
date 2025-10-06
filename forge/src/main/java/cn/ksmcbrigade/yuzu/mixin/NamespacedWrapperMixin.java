package cn.ksmcbrigade.yuzu.mixin;

import cn.ksmcbrigade.yuzu.CommonClass;
import net.minecraft.core.Registry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraftforge.registries.NamespacedWrapper;

/**
 * &#064;Author: KSmc_brigade
 * &#064;Date: 2025/10/6 上午10:25
 */
@Mixin(value = NamespacedWrapper.class,remap = false)
public class NamespacedWrapperMixin {
        @Inject(method = "freeze",at = @At("HEAD"), cancellable = true)
        public <T> void fix(CallbackInfoReturnable<Registry<T>> cir){
            if(!CommonClass.loaded)cir.setReturnValue((NamespacedWrapper<T>)(Object)this);
        }

        @Inject(method = "lock",at = @At("HEAD"), cancellable = true)
        public void fix(CallbackInfo ci){
            ci.cancel();
        }
}
