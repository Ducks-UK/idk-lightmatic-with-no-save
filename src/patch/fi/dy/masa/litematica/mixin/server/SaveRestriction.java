package fi.dy.masa.litematica.mixin.server;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;

final class SaveRestriction
{
    private SaveRestriction()
    {
    }

    static boolean isBlocked()
    {
        Minecraft client = Minecraft.getInstance();

        if (client.player == null)
        {
            return false;
        }

        if (client.getSingleplayerServer() == null)
        {
            return true;
        }

        return client.player.getMainHandItem().is(Items.STICK)
                || client.player.getOffhandItem().is(Items.STICK);
    }
}
