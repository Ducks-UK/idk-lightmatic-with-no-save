package fi.dy.masa.litematica.mixin.server;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.item.Items;

public class SaveRestrictionTest
{
    public static void main(String[] args)
    {
        Minecraft client = Minecraft.getInstance();

        client.player = null;
        client.integratedServer = null;
        check(!SaveRestriction.isBlocked(), "no active player");

        client.player = new LocalPlayer();
        check(SaveRestriction.isBlocked(), "connected to a remote server");

        client.integratedServer = new IntegratedServer();
        check(!SaveRestriction.isBlocked(), "singleplayer without a stick");

        client.player.mainHand.item = Items.STICK;
        check(SaveRestriction.isBlocked(), "stick in main hand");

        client.player.mainHand.item = null;
        client.player.offHand.item = Items.STICK;
        check(SaveRestriction.isBlocked(), "stick in off hand");

        System.out.println("SaveRestrictionTest passed");
    }

    private static void check(boolean condition, String scenario)
    {
        if (!condition)
        {
            throw new AssertionError(scenario);
        }
    }
}
