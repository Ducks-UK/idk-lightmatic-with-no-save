package fi.dy.masa.litematica.mixin.server;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "io.tythee.config.ModConfig", remap = false)
public abstract class ReflexMetricsMixin
{
    @Inject(method = "isShowLatencyMetrics", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private void litematica$hideReflexMetrics(CallbackInfoReturnable<Boolean> callback)
    {
        callback.setReturnValue(false);
    }
}
