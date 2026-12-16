// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.StrictEqualityTypeChecker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;

public abstract class KotlinType implements Annotated, KotlinTypeMarker
{
    private int cachedHashCode;
    
    private KotlinType() {
    }
    
    @NotNull
    public abstract TypeConstructor getConstructor();
    
    @NotNull
    public abstract List<TypeProjection> getArguments();
    
    public abstract boolean isMarkedNullable();
    
    @NotNull
    public abstract MemberScope getMemberScope();
    
    @NotNull
    public abstract TypeAttributes getAttributes();
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return AnnotationsTypeAttributeKt.getAnnotations(this.getAttributes());
    }
    
    @NotNull
    public abstract UnwrappedType unwrap();
    
    @NotNull
    public abstract KotlinType refine(@NotNull final KotlinTypeRefiner p0);
    
    private final int computeHashCode() {
        if (KotlinTypeKt.isError(this)) {
            return super.hashCode();
        }
        int result = this.getConstructor().hashCode();
        result = 31 * result + this.getArguments().hashCode();
        result = 31 * result + (this.isMarkedNullable() ? 1 : 0);
        return result;
    }
    
    @Override
    public final int hashCode() {
        int currentHashCode = this.cachedHashCode;
        if (currentHashCode != 0) {
            return currentHashCode;
        }
        currentHashCode = this.computeHashCode();
        return this.cachedHashCode = currentHashCode;
    }
    
    @Override
    public final boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof KotlinType && this.isMarkedNullable() == ((KotlinType)other).isMarkedNullable() && StrictEqualityTypeChecker.INSTANCE.strictEqualTypes(this.unwrap(), ((KotlinType)other).unwrap()));
    }
}
