package fi.dy.masa.litematica.mixin.server;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

public class MixinContractTest
{
    public static void main(String[] args) throws ReflectiveOperationException
    {
        Retention mixinRetention = Mixin.class.getAnnotation(Retention.class);
        if (mixinRetention == null || mixinRetention.value() != RetentionPolicy.CLASS)
        {
            throw new AssertionError("Mixin @Mixin must be retained in classfile annotations");
        }

        Class<?> atType = Inject.class.getMethod("at").getReturnType();
        if (!atType.isArray() || atType.getComponentType() != At.class)
        {
            throw new AssertionError("Mixin @Inject.at must be an At[]");
        }

        System.out.println("MixinContractTest passed");
    }
}
