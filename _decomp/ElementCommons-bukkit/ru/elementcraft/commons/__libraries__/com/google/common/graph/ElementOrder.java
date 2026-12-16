// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Ordering;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.Immutable;

@Immutable
@ElementTypesAreNonnullByDefault
@Beta
public final class ElementOrder<T>
{
    private final Type type;
    @CheckForNull
    private final Comparator<T> comparator;
    
    private ElementOrder(final Type type, @CheckForNull final Comparator<T> comparator) {
        this.type = Preconditions.checkNotNull(type);
        this.comparator = comparator;
        Preconditions.checkState(type == Type.SORTED == (comparator != null));
    }
    
    public static <S> ElementOrder<S> unordered() {
        return new ElementOrder<S>(Type.UNORDERED, null);
    }
    
    public static <S> ElementOrder<S> stable() {
        return new ElementOrder<S>(Type.STABLE, null);
    }
    
    public static <S> ElementOrder<S> insertion() {
        return new ElementOrder<S>(Type.INSERTION, null);
    }
    
    public static <S extends Comparable<? super S>> ElementOrder<S> natural() {
        return new ElementOrder<S>(Type.SORTED, (Comparator<S>)Ordering.natural());
    }
    
    public static <S> ElementOrder<S> sorted(final Comparator<S> comparator) {
        return new ElementOrder<S>(Type.SORTED, Preconditions.checkNotNull(comparator));
    }
    
    public Type type() {
        return this.type;
    }
    
    public Comparator<T> comparator() {
        if (this.comparator != null) {
            return this.comparator;
        }
        throw new UnsupportedOperationException("This ordering does not define a comparator.");
    }
    
    @Override
    public boolean equals(@CheckForNull final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElementOrder)) {
            return false;
        }
        final ElementOrder<?> other = (ElementOrder<?>)obj;
        return this.type == other.type && Objects.equal(this.comparator, other.comparator);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.type, this.comparator);
    }
    
    @Override
    public String toString() {
        final MoreObjects.ToStringHelper helper = MoreObjects.toStringHelper(this).add("type", this.type);
        if (this.comparator != null) {
            helper.add("comparator", this.comparator);
        }
        return helper.toString();
    }
    
     <K extends T, V> Map<K, V> createMap(final int expectedSize) {
        switch (this.type) {
            case UNORDERED: {
                return (Map<K, V>)Maps.newHashMapWithExpectedSize(expectedSize);
            }
            case INSERTION:
            case STABLE: {
                return (Map<K, V>)Maps.newLinkedHashMapWithExpectedSize(expectedSize);
            }
            case SORTED: {
                return (Map<K, V>)Maps.newTreeMap(this.comparator());
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
     <T1 extends T> ElementOrder<T1> cast() {
        return (ElementOrder<T1>)this;
    }
    
    public enum Type
    {
        UNORDERED, 
        STABLE, 
        INSERTION, 
        SORTED;
    }
}
