// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class NullableSimpleType extends DelegatingSimpleTypeImpl
{
    public NullableSimpleType(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        super(delegate);
    }
    
    @Override
    public boolean isMarkedNullable() {
        return true;
    }
    
    @NotNull
    @Override
    public NullableSimpleType replaceDelegate(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new NullableSimpleType(delegate);
    }
}
