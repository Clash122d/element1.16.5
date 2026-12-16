// 
// Decompiled by Procyon v0.6.0
// 

package revxrsal.asm.define;

import org.jetbrains.annotations.NotNull;

public interface ClassDefiner
{
    @NotNull
    Class<?> defineClass(@NotNull final ClassLoader p0, @NotNull final String p1, final byte[] p2);
}
