// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T>
{
    @NotNull
    private ArrayMap<T> arrayMap;
    
    protected AttributeArrayOwner(@NotNull final ArrayMap<T> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.arrayMap = arrayMap;
    }
    
    @NotNull
    @Override
    protected final ArrayMap<T> getArrayMap() {
        return this.arrayMap;
    }
    
    public AttributeArrayOwner() {
        final EmptyArrayMap instance = EmptyArrayMap.INSTANCE;
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(instance);
    }
    
    @Override
    protected final void registerComponent(@NotNull final String keyQualifiedName, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        Intrinsics.checkNotNullParameter(value, "value");
        final int id = this.getTypeRegistry().getId(keyQualifiedName);
        switch (this.arrayMap.getSize()) {
            case 0: {
                this.arrayMap = new OneElementArrayMap<T>(value, id);
                return;
            }
            case 1: {
                final ArrayMap<T> arrayMap = this.arrayMap;
                Intrinsics.checkNotNull(arrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                final OneElementArrayMap map = (OneElementArrayMap)arrayMap;
                if (map.getIndex() == id) {
                    this.arrayMap = new OneElementArrayMap<T>(value, id);
                    return;
                }
                (this.arrayMap = new ArrayMapImpl<T>()).set(map.getIndex(), map.getValue());
                break;
            }
        }
        this.arrayMap.set(id, value);
    }
}
