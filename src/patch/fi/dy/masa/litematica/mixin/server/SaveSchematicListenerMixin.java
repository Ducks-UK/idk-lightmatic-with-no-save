package fi.dy.masa.litematica.mixin.server;

import fi.dy.masa.malilib.gui.button.ButtonBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "fi.dy.masa.litematica.gui.GuiSchematicSave$ButtonListener")
public abstract class SaveSchematicListenerMixin
{
    @Inject(method = "actionPerformedWithButton", at = @At("HEAD"), cancellable = true)
    private void litematica$blockSaveButton(ButtonBase button, int mouseButton, CallbackInfo callback)
    {
        if (SaveRestriction.isBlocked())
        {
            callback.cancel();
        }
    }
}
