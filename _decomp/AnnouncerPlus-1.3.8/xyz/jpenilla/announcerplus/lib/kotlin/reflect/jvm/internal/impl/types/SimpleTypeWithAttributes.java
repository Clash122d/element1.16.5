// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class SimpleTypeWithAttributes extends DelegatingSimpleTypeImpl
{
    @NotNull
    private final TypeAttributes attributes;
    
    public SimpleTypeWithAttributes(@NotNull final SimpleType delegate, @NotNull final TypeAttributes attributes) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        super(delegate);
        this.attributes = attributes;
    }
    
    @NotNull
    @Override
    public TypeAttributes getAttributes() {
        return this.attributes;
    }
    
    @NotNull
    @Override
    public SimpleTypeWithAttributes replaceDelegate(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new SimpleTypeWithAttributes(delegate, this.getAttributes());
    }
}
