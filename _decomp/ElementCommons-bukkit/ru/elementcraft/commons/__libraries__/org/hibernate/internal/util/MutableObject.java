// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.util.function.Supplier;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class MutableObject<T>
{
    private T reference;
    
    public T get() {
        return this.reference;
    }
    
    public boolean isSet() {
        return this.reference != null;
    }
    
    public boolean isNotSet() {
        return this.reference == null;
    }
    
    public void set(final T reference) {
        this.reference = reference;
    }
    
    public void set(final T reference, final Consumer<T> existingConsumer) {
        if (this.reference != null) {
            existingConsumer.accept(this.reference);
        }
        this.reference = reference;
    }
    
    public void set(final T reference, final BiConsumer<T, T> existingConsumer) {
        if (this.reference != null) {
            existingConsumer.accept(reference, this.reference);
        }
        this.reference = reference;
    }
    
    public void setIfNot(final T reference) {
        if (this.reference == null) {
            this.reference = reference;
        }
    }
    
    public void setIfNot(final T reference, final Supplier<RuntimeException> overwriteHandler) {
        if (this.reference == null) {
            this.reference = reference;
            return;
        }
        throw overwriteHandler.get();
    }
    
    public void setIfNot(final Supplier<T> referenceSupplier) {
        if (this.reference == null) {
            this.reference = referenceSupplier.get();
        }
    }
    
    public void setIfNot(final Supplier<T> referenceSupplier, final Supplier<RuntimeException> overwriteHandler) {
        if (this.reference == null) {
            this.reference = referenceSupplier.get();
            return;
        }
        throw overwriteHandler.get();
    }
}
