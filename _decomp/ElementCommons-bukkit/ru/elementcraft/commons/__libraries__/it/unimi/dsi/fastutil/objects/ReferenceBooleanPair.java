// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ReferenceBooleanPair<K> extends Pair<K, Boolean>
{
    boolean rightBoolean();
    
    @Deprecated
    default Boolean right() {
        return this.rightBoolean();
    }
    
    default ReferenceBooleanPair<K> right(final boolean r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ReferenceBooleanPair<K> right(final Boolean l) {
        return this.right((boolean)l);
    }
    
    default boolean secondBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean second() {
        return this.secondBoolean();
    }
    
    default ReferenceBooleanPair<K> second(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default ReferenceBooleanPair<K> second(final Boolean l) {
        return this.second((boolean)l);
    }
    
    default boolean valueBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean value() {
        return this.valueBoolean();
    }
    
    default ReferenceBooleanPair<K> value(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default ReferenceBooleanPair<K> value(final Boolean l) {
        return this.value((boolean)l);
    }
    
    default <K> ReferenceBooleanPair<K> of(final K left, final boolean right) {
        return new ReferenceBooleanImmutablePair<K>(left, right);
    }
}
