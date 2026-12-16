// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class AbbreviatedType extends DelegatingSimpleType
{
    @NotNull
    private final SimpleType delegate;
    @NotNull
    private final SimpleType abbreviation;
    
    public AbbreviatedType(@NotNull final SimpleType delegate, @NotNull final SimpleType abbreviation) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(abbreviation, "abbreviation");
        this.delegate = delegate;
        this.abbreviation = abbreviation;
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    @NotNull
    public final SimpleType getAbbreviation() {
        return this.abbreviation;
    }
    
    @NotNull
    public final SimpleType getExpandedType() {
        return this.getDelegate();
    }
    
    @NotNull
    @Override
    public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new AbbreviatedType(this.getDelegate().replaceAttributes(newAttributes), this.abbreviation);
    }
    
    @NotNull
    @Override
    public AbbreviatedType makeNullableAsSpecified(final boolean newNullability) {
        return new AbbreviatedType(this.getDelegate().makeNullableAsSpecified(newNullability), this.abbreviation.makeNullableAsSpecified(newNullability));
    }
    
    @NotNull
    @Override
    public AbbreviatedType replaceDelegate(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new AbbreviatedType(delegate, this.abbreviation);
    }
    
    @NotNull
    @Override
    public AbbreviatedType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final KotlinType refineType = kotlinTypeRefiner.refineType(this.getDelegate());
        Intrinsics.checkNotNull(refineType, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        final SimpleType delegate = (SimpleType)refineType;
        final KotlinType refineType2 = kotlinTypeRefiner.refineType(this.abbreviation);
        Intrinsics.checkNotNull(refineType2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new AbbreviatedType(delegate, (SimpleType)refineType2);
    }
}
