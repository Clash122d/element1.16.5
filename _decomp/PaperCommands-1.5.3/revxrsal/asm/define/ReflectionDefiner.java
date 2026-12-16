// 
// Decompiled by Procyon v0.6.0
// 

package revxrsal.asm.define;

import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import org.jetbrains.annotations.NotNull;
import java.lang.invoke.MethodHandle;

final class ReflectionDefiner implements ClassDefiner
{
    private static MethodHandle define;
    
    @NotNull
    @Override
    public Class<?> defineClass(@NotNull final ClassLoader classLoader, @NotNull final String name, final byte[] data) {
        try {
            return ReflectionDefiner.define.invoke(classLoader, name, data, 0, data.length);
        }
        catch (final Throwable e) {
            throw new IllegalStateException(e);
        }
    }
    
    public static boolean isSupported() {
        return ReflectionDefiner.define != null;
    }
    
    static {
        try {
            final MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(ClassLoader.class, MethodHandles.lookup());
            ReflectionDefiner.define = lookup.findVirtual(ClassLoader.class, "defineClass", MethodType.methodType(Class.class, String.class, byte[].class, Integer.TYPE, Integer.TYPE));
        }
        catch (final Throwable t) {}
    }
}
