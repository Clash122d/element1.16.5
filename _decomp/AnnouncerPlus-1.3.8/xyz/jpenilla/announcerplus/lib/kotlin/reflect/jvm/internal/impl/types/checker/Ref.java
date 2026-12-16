// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;

public final class Ref<T>
{
    @NotNull
    private T value;
    
    @NotNull
    public final T getValue() {
        return this.value;
    }
}
