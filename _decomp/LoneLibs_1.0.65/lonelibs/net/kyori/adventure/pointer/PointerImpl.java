// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.pointer;

import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.net.kyori.examination.Examinable;
import lonelibs.net.kyori.adventure.internal.Internals;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.key.Key;

final class PointerImpl<T> implements Pointer<T>
{
    private final Class<T> type;
    private final Key key;
    
    PointerImpl(final Class<T> type, final Key key) {
        this.type = type;
        this.key = key;
    }
    
    @NotNull
    @Override
    public Class<T> type() {
        return this.type;
    }
    
    @NotNull
    @Override
    public Key key() {
        return this.key;
    }
    
    @Override
    public String toString() {
        return Internals.toString(this);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final PointerImpl<?> that = (PointerImpl<?>)other;
        return this.type.equals(that.type) && this.key.equals(that.key);
    }
    
    @Override
    public int hashCode() {
        int result = this.type.hashCode();
        result = 31 * result + this.key.hashCode();
        return result;
    }
}
