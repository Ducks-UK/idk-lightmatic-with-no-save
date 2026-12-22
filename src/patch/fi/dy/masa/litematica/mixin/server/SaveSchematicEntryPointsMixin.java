package fi.dy.masa.litematica.mixin.server;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "fi.dy.masa.litematica.util.SchematicUtils")
public abstract class SaveSchematicEntryPointsMixin
{
    @Inject(method = "saveSchematic", at = @At("HEAD"), cancellable = true)
    private static void litematica$blockSchematicSave(boolean fromSchematicWorld,
                                                       CallbackInfoReturnable<Boolean> callback)
    {
        if (SaveRestriction.isBlocked())
        {
            callback.setReturnValue(false);
        }
    }

    @Inject(method = "saveAreaSelectionToSchematic", at = @At("HEAD"), cancellable = true)
    private static void litematica$blockAreaSave(CallbackInfoReturnable<Boolean> callback)
    {
        if (SaveRestriction.isBlocked())
        {
            callback.setReturnValue(false);
        }
    }
}
