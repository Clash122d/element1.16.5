// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamMaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

abstract class AbstractMaybeWithUpstream<T, R> extends Maybe<R> implements HasUpstreamMaybeSource<T>
{
    protected final MaybeSource<T> source;
    
    AbstractMaybeWithUpstream(final MaybeSource<T> source) {
        this.source = source;
    }
    
    @Override
    public final MaybeSource<T> source() {
        return this.source;
    }
}
