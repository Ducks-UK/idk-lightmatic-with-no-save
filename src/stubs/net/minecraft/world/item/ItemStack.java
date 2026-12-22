package net.minecraft.world.item;

public class ItemStack
{
    public Item item;

    public boolean is(Item item)
    {
        return this.item == item;
    }
}
