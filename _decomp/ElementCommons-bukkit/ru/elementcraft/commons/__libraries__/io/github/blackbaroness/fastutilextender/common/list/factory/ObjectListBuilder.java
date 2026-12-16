// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory;

import org.jetbrains.annotations.NotNull;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectList;
import lombok.NonNull;
import java.util.Collection;

public class ObjectListBuilder<T>
{
    private final ObjectListFactory factory;
    private int size;
    private boolean threadsafe;
    private boolean unmodifiable;
    private Collection<T> content;
    
    public ObjectListBuilder<T> size(final int size) {
        this.size = size;
        return this;
    }
    
    public ObjectListBuilder<T> threadsafe(final boolean threadsafe) {
        this.threadsafe = threadsafe;
        return this;
    }
    
    public ObjectListBuilder<T> unmodifiable(final boolean unmodifiable) {
        this.unmodifiable = unmodifiable;
        return this;
    }
    
    public ObjectListBuilder<T> threadsafe() {
        return this.threadsafe(true);
    }
    
    public ObjectListBuilder<T> unmodifiable() {
        return this.unmodifiable(true);
    }
    
    public ObjectListBuilder<T> content(@NonNull final Collection<T> source) {
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        this.setContent(this.factory.of(source));
        return this;
    }
    
    @SafeVarargs
    public final ObjectListBuilder<T> content(@NonNull final T... source) {
        if (source == null) {
            throw new NullPointerException("source is marked non-null but is null");
        }
        this.setContent(this.factory.of(source));
        return this;
    }
    
    private void setContent(final Collection<T> content) {
        if (this.content != null) {
            throw new IllegalStateException("Content already specified");
        }
        this.content = content;
    }
    
    @SideEffectFree
    @NotNull
    public ObjectList<T> build() {
        ObjectList<T> result;
        if (this.size != -1) {
            result = this.factory.create();
            if (this.content != null) {
                result.addAll((Collection<?>)this.content);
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
    
    public ObjectListBuilder(final ObjectListFactory factory) {
        this.size = -1;
        this.factory = factory;
    }
}
