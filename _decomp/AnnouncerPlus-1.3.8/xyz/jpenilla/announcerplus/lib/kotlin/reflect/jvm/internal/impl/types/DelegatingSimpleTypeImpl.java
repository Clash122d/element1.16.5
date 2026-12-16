// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class DelegatingSimpleTypeImpl extends DelegatingSimpleType
{
    @NotNull
    private final SimpleType delegate;
    
    public DelegatingSimpleTypeImpl(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    @NotNull
    @Override
    public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return (newAttributes != this.getAttributes()) ? new SimpleTypeWithAttributes(this, newAttributes) : ((SimpleType)this);
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        if (newNullability == this.isMarkedNullable()) {
            return this;
        }
        return this.getDelegate().makeNullableAsSpecified(newNullability).replaceAttributes(this.getAttributes());
    }
}
