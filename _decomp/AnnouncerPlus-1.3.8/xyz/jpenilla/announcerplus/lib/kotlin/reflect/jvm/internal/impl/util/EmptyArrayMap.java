// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class EmptyArrayMap extends ArrayMap
{
    @NotNull
    public static final EmptyArrayMap INSTANCE;
    
    private EmptyArrayMap() {
        super(null);
    }
    
    @Override
    public int getSize() {
        return 0;
    }
    
    public void set(final int index, @NotNull final Void value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }
    
    @Nullable
    @Override
    public Void get(final int index) {
        return null;
    }
    
    @NotNull
    @Override
    public Iterator iterator() {
        return (Iterator)new EmptyArrayMap$iterator.EmptyArrayMap$iterator$1();
    }
    
    static {
        INSTANCE = new EmptyArrayMap();
    }
}
