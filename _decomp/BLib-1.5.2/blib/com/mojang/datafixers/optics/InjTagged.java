// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.Objects;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.util.Pair;

public final class InjTagged<K, A, B> implements Prism<Pair<K, ?>, Pair<K, ?>, A, B>
{
    private final K key;
    
    public InjTagged(final K key) {
        this.key = key;
    }
    
    @Override
    public Either<Pair<K, ?>, A> match(final Pair<K, ?> pair) {
        return (Either<Pair<K, ?>, A>)(Objects.equals(this.key, pair.getFirst()) ? Either.right(pair.getSecond()) : Either.left(pair));
    }
    
    @Override
    public Pair<K, ?> build(final B b) {
        return Pair.of(this.key, (Object)b);
    }
    
    @Override
    public String toString() {
        return "inj[" + this.key;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof InjTagged && Objects.equals(((InjTagged)obj).key, this.key);
    }
    
    @Override
    public int hashCode() {
        return this.key.hashCode();
    }
}
