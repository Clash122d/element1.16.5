// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;

public abstract class PropertyReference extends CallableReference implements KProperty
{
    private final boolean syntheticJavaProperty;
    
    public PropertyReference() {
        this.syntheticJavaProperty = false;
    }
    
    @SinceKotlin(version = "1.1")
    public PropertyReference(final Object receiver) {
        super(receiver);
        this.syntheticJavaProperty = false;
    }
    
    @SinceKotlin(version = "1.4")
    public PropertyReference(final Object receiver, final Class owner, final String name, final String signature, final int flags) {
        super(receiver, owner, name, signature, (flags & 0x1) == 0x1);
        this.syntheticJavaProperty = ((flags & 0x2) == 0x2);
    }
    
    @SinceKotlin(version = "1.1")
    @Override
    protected KProperty getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        return (KProperty)super.getReflected();
    }
    
    @Override
    public KCallable compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }
    
    @SinceKotlin(version = "1.1")
    @Override
    public boolean isLateinit() {
        return this.getReflected().isLateinit();
    }
    
    @SinceKotlin(version = "1.1")
    @Override
    public boolean isConst() {
        return this.getReflected().isConst();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            final PropertyReference other = (PropertyReference)obj;
            return this.getOwner().equals(other.getOwner()) && this.getName().equals(other.getName()) && this.getSignature().equals(other.getSignature()) && Intrinsics.areEqual(this.getBoundReceiver(), other.getBoundReceiver());
        }
        return obj instanceof KProperty && obj.equals(this.compute());
    }
    
    @Override
    public int hashCode() {
        return (this.getOwner().hashCode() * 31 + this.getName().hashCode()) * 31 + this.getSignature().hashCode();
    }
    
    @Override
    public String toString() {
        final KCallable reflected = this.compute();
        if (reflected != this) {
            return reflected.toString();
        }
        return "property " + this.getName() + " (Kotlin reflection is not available)";
    }
}
