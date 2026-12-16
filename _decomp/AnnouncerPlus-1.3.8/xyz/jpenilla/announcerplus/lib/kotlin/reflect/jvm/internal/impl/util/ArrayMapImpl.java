// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nArrayMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayMap.kt\norg/jetbrains/kotlin/util/ArrayMapImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n11282#2,11:146\n13411#2,2:157\n13413#2:160\n11293#2:161\n1#3:159\n*S KotlinDebug\n*F\n+ 1 ArrayMap.kt\norg/jetbrains/kotlin/util/ArrayMapImpl\n*L\n140#1:146,11\n140#1:157,2\n140#1:160\n140#1:161\n140#1:159\n*E\n" })
public final class ArrayMapImpl<T> extends ArrayMap<T>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private Object[] data;
    private int size;
    
    private ArrayMapImpl(final Object[] data, final int initialSize) {
        super(null);
        this.data = data;
        this.size = initialSize;
    }
    
    public ArrayMapImpl() {
        this(new Object[20], 0);
    }
    
    @Override
    public int getSize() {
        return this.size;
    }
    
    private final void ensureCapacity(final int index) {
        if (this.data.length > index) {
            return;
        }
        int newSize = this.data.length;
        do {
            newSize *= 2;
        } while (newSize <= index);
        final Object[] copy = Arrays.copyOf(this.data, newSize);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
        this.data = copy;
    }
    
    @Override
    public void set(final int index, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.ensureCapacity(index);
        if (this.data[index] == null) {
            this.size = this.getSize() + 1;
        }
        this.data[index] = value;
    }
    
    @Nullable
    @Override
    public T get(final int index) {
        return ArraysKt___ArraysKt.getOrNull(this.data, index);
    }
    
    @NotNull
    @Override
    public Iterator<T> iterator() {
        return (Iterator<T>)new ArrayMapImpl$iterator.ArrayMapImpl$iterator$1(this);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
