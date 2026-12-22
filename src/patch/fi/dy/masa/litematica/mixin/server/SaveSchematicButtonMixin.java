package fi.dy.masa.litematica.mixin.server;

import fi.dy.masa.litematica.gui.GuiSchematicSaveBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "fi.dy.masa.litematica.gui.GuiSchematicSaveBase")
public abstract class SaveSchematicButtonMixin
{
    @Inject(method = "createButton", at = @At("HEAD"), cancellable = true)
    private void litematica$hideSaveButton(int x, int y, GuiSchematicSaveBase.ButtonType type,
                                          CallbackInfoReturnable<Integer> callback)
    {
        if (type == GuiSchematicSaveBase.ButtonType.SAVE && SaveRestriction.isBlocked())
        {
            callback.setReturnValue(x);
        }
    }
}
