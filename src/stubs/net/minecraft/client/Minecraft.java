package net.minecraft.client;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.server.IntegratedServer;

public class Minecraft
{
    private static final Minecraft INSTANCE = new Minecraft();
    public LocalPlayer player;
    public IntegratedServer integratedServer;

    public static Minecraft getInstance()
    {
        return INSTANCE;
    }

    public IntegratedServer getSingleplayerServer()
    {
        return integratedServer;
    }
}
