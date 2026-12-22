package net.minecraft.client.player;

import net.minecraft.world.item.ItemStack;

public class LocalPlayer
{
    public ItemStack mainHand = new ItemStack();
    public ItemStack offHand = new ItemStack();

    public ItemStack getMainHandItem()
    {
        return mainHand;
    }

    public ItemStack getOffhandItem()
    {
        return offHand;
    }
}
