package fi.dy.masa.litematica.mixin.server;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

public class MixinContractTest
{
    public static void main(String[] args) throws ReflectiveOperationException
    {
        Class<?> atType = Inject.class.getMethod("at").getReturnType();
        if (!atType.isArray() || atType.getComponentType() != At.class)
        {
            throw new AssertionError("Mixin @Inject.at must be an At[]");
        }

        System.out.println("MixinContractTest passed");
    }
}
