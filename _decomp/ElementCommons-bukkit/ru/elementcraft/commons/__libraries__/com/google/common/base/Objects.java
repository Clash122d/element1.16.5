// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Objects extends ExtraObjectsMethodsForWeb
{
    private Objects() {
    }
    
    public static boolean equal(@CheckForNull final Object a, @CheckForNull final Object b) {
        return a == b || (a != null && a.equals(b));
    }
    
    public static int hashCode(@CheckForNull final Object... objects) {
        return Arrays.hashCode(objects);
    }
}
