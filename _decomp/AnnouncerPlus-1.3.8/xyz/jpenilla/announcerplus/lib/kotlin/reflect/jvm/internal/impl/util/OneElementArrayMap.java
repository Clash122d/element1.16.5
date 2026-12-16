// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class OneElementArrayMap<T> extends ArrayMap<T>
{
    @NotNull
    private final T value;
    private final int index;
    
    public OneElementArrayMap(@NotNull final T value, final int index) {
        Intrinsics.checkNotNullParameter(value, "value");
        super(null);
        this.value = value;
        this.index = index;
    }
    
    @NotNull
    public final T getValue() {
        return this.value;
    }
    
    public final int getIndex() {
        return this.index;
    }
    
    @Override
    public int getSize() {
        return 1;
    }
    
    @Override
    public void set(final int index, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }
    
    @Nullable
    @Override
    public T get(final int index) {
        return (index == this.index) ? this.value : null;
    }
    
    @NotNull
    @Override
    public Iterator<T> iterator() {
        return (Iterator<T>)new OneElementArrayMap$iterator.OneElementArrayMap$iterator$1(this);
    }
}
