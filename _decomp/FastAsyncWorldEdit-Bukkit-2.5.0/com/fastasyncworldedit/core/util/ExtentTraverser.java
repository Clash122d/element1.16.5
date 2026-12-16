// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.lang.reflect.Field;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.extent.Extent;

public class ExtentTraverser<T extends Extent>
{
    private final T root;
    private final ExtentTraverser<T> parent;
    
    public ExtentTraverser(@Nonnull final T root) {
        this(root, null);
    }
    
    public ExtentTraverser(@Nonnull final T root, final ExtentTraverser<T> parent) {
        this.root = root;
        this.parent = parent;
    }
    
    public boolean exists() {
        return this.root != null;
    }
    
    public T get() {
        return this.root;
    }
    
    public boolean setNext(final T next) {
        try {
            final Field field = AbstractDelegateExtent.class.getDeclaredField("extent");
            ReflectionUtils.setFailsafeFieldValue(field, this.root, next);
            return true;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ExtentTraverser<T> last() {
        ExtentTraverser<T> last = this;
        for (ExtentTraverser<T> traverser = this; traverser != null && traverser.get() instanceof AbstractDelegateExtent; traverser = traverser.next()) {
            last = traverser;
        }
        return last;
    }
    
    public <U> U findAndGet(final Class<U> clazz) {
        final ExtentTraverser<Extent> traverser = this.find((Object)clazz);
        return (U)((traverser != null) ? traverser.get() : null);
    }
    
    public <U extends Extent> ExtentTraverser<U> find(final Class<U> clazz) {
        try {
            for (ExtentTraverser<T> value = this; value != null; value = value.next()) {
                if (clazz.isAssignableFrom(value.root.getClass())) {
                    return (ExtentTraverser<U>)value;
                }
            }
            return null;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public <U extends Extent> ExtentTraverser<U> find(final Object object) {
        try {
            for (ExtentTraverser<T> value = this; value != null; value = value.next()) {
                if (value.root == object) {
                    return (ExtentTraverser<U>)value;
                }
            }
            return null;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public ExtentTraverser<T> previous() {
        return this.parent;
    }
    
    public ExtentTraverser<T> next() {
        try {
            if (!(this.root instanceof AbstractDelegateExtent)) {
                return null;
            }
            final AbstractDelegateExtent root = (AbstractDelegateExtent)this.root;
            final T value = (T)root.getExtent();
            if (value == null) {
                return null;
            }
            return new ExtentTraverser<T>(value, this);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
}
