// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.util;

public final class Parameters
{
    private Parameters() {
    }
    
    public static Class<?>[] typesFrom(final Object... args) {
        final Class<?>[] result = new Class[args.length];
        for (int i = 0; i < args.length; ++i) {
            final Object current = args[i];
            if (current != null) {
                result[i] = current.getClass();
            }
        }
        return result;
    }
}
