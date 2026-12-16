// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive;

import org.jetbrains.annotations.NotNull;
import org.checkerframework.dataflow.qual.SideEffectFree;
import lombok.NonNull;
import java.util.Collection;
import java.util.function.Predicate;
import java.util.Set;

public class PrimitiveSetBuilder<P, L extends Set<P>, F extends Predicate<P>>
{
    private final PrimitiveSetFactory<P, L, F> factory;
    private int size;
    private boolean threadsafe;
    private boolean unmodifiable;
    private Collection<P> content;
    
    public PrimitiveSetBuilder<P, L, F> size(final int size) {
        this.size = size;
        return this;
    }
    
    public PrimitiveSetBuilder<P, L, F> threadsafe(final boolean threadsafe) {
        this.threadsafe = threadsafe;
        return this;
    }
    
    public PrimitiveSetBuilder<P, L, F> unmodifiable(final boolean unmodifiable) {
        this.unmodifiable = unmodifiable;
        return this;
    }
    
    public PrimitiveSetBuilder<P, L, F> threadsafe() {
        return this.threadsafe(true);
    }
    
    public PrimitiveSetBuilder<P, L, F> unmodifiable() {
        return this.unmodifiable(true);
    }
    
    public PrimitiveSetBuilder<P, L, F> content(@NonNull final Collection<P> source) {
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        this.setContent(this.factory.of(source));
        return this;
    }
    
    @SafeVarargs
    public final PrimitiveSetBuilder<P, L, F> content(@NonNull final P... source) {
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        this.setContent(this.factory.forArray(source));
        return this;
    }
    
    private void setContent(final Collection<P> content) {
        if (this.content != null) {
            throw new IllegalStateException("Content already specified");
        }
        this.content = content;
    }
    
    @SideEffectFree
    @NotNull
    public L build() {
        L result;
        if (this.size != -1) {
            result = this.factory.create();
            if (this.content != null) {
                result.addAll((Collection<? extends P>)this.content);
            }
        }
        else if (this.content != null) {
            result = this.factory.of(this.content);
        }
        else {
            result = this.factory.create();
        }
        if (this.threadsafe) {
            result = this.factory.synchronize(result);
        }
        if (this.unmodifiable) {
            result = this.factory.unmodifiable(result);
        }
        return result;
    }
    
    public PrimitiveSetBuilder(final PrimitiveSetFactory<P, L, F> factory) {
        this.size = -1;
        this.factory = factory;
    }
}
