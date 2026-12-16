// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class DeprecationInfo implements Comparable<DeprecationInfo>
{
    @NotNull
    public abstract DeprecationLevelValue getDeprecationLevel();
    
    public abstract boolean getPropagatesToOverrides();
    
    @Override
    public int compareTo(@NotNull final DeprecationInfo other) {
        Intrinsics.checkNotNullParameter(other, "other");
        final int lr = this.getDeprecationLevel().compareTo((DeprecationLevelValue)other.getDeprecationLevel());
        return (lr == 0 && !this.getPropagatesToOverrides() && other.getPropagatesToOverrides()) ? 1 : lr;
    }
}
