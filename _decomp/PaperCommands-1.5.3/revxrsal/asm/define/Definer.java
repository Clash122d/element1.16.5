// 
// Decompiled by Procyon v0.6.0
// 

package revxrsal.asm.define;

import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

public final class Definer
{
    private static final ClassDefiner DEFINER;
    
    public static Class<?> defineClass(@NotNull final ClassLoader classLoader, @NotNull final String name, final byte[] data) {
        return Definer.DEFINER.defineClass(classLoader, name, data);
    }
    
    public static boolean supportsPackagePrivate() {
        return Definer.DEFINER instanceof ReflectionDefiner;
    }
    
    public static boolean isPackagePrivate(final Method method) {
        final int mods = method.getModifiers();
        return !Modifier.isPrivate(mods) && !Modifier.isProtected(mods) && !Modifier.isPublic(mods);
    }
    
    static {
        if (ReflectionDefiner.isSupported()) {
            DEFINER = new ReflectionDefiner();
        }
        else {
            DEFINER = new GeneratedDefiner();
        }
    }
}
