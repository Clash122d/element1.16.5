// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import kotlin.properties.ReadOnlyProperty;

public final class NullableArrayMapAccessor<K, V, T extends V> extends AbstractArrayMapOwner.AbstractArrayMapAccessor<K, V, T> implements ReadOnlyProperty<AbstractArrayMapOwner<K, V>, V>
{
    public NullableArrayMapAccessor(final int id) {
        super(id);
    }
    
    @Nullable
    @Override
    public T getValue(@NotNull final AbstractArrayMapOwner<K, V> thisRef, @NotNull final KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return this.extractValue(thisRef);
    }
}
