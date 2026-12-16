// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;

public final class DefinitelyNotNullType extends DelegatingSimpleType implements CustomTypeParameter, DefinitelyNotNullTypeMarker
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final SimpleType original;
    private final boolean useCorrectedNullabilityForTypeParameters;
    
    private DefinitelyNotNullType(final SimpleType original, final boolean useCorrectedNullabilityForTypeParameters) {
        this.original = original;
        this.useCorrectedNullabilityForTypeParameters = useCorrectedNullabilityForTypeParameters;
    }
    
    @NotNull
    public final SimpleType getOriginal() {
        return this.original;
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.original;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return false;
    }
    
    @Override
    public boolean isTypeParameter() {
        return this.getDelegate().getConstructor() instanceof NewTypeVariableConstructor || this.getDelegate().getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor;
    }
    
    @NotNull
    @Override
    public KotlinType substitutionResult(@NotNull final KotlinType replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        return SpecialTypesKt.makeDefinitelyNotNullOrNotNull(replacement.unwrap(), this.useCorrectedNullabilityForTypeParameters);
    }
    
    @NotNull
    @Override
    public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new DefinitelyNotNullType(this.getDelegate().replaceAttributes(newAttributes), this.useCorrectedNullabilityForTypeParameters);
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return newNullability ? this.getDelegate().makeNullableAsSpecified(newNullability) : this;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getDelegate() + " & Any";
    }
    
    @NotNull
    @Override
    public DefinitelyNotNullType replaceDelegate(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new DefinitelyNotNullType(delegate, this.useCorrectedNullabilityForTypeParameters);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmOverloads
        @Nullable
        public final DefinitelyNotNullType makeDefinitelyNotNull(@NotNull final UnwrappedType type, final boolean useCorrectedNullabilityForTypeParameters, final boolean avoidCheckingActualTypeNullability) {
            Intrinsics.checkNotNullParameter(type, "type");
            DefinitelyNotNullType definitelyNotNullType;
            if (type instanceof DefinitelyNotNullType) {
                definitelyNotNullType = (DefinitelyNotNullType)type;
            }
            else if (avoidCheckingActualTypeNullability || this.makesSenseToBeDefinitelyNotNull(type, useCorrectedNullabilityForTypeParameters)) {
                if (type instanceof FlexibleType) {
                    final boolean equal = Intrinsics.areEqual(((FlexibleType)type).getLowerBound().getConstructor(), ((FlexibleType)type).getUpperBound().getConstructor());
                    if (_Assertions.ENABLED && !equal) {
                        final int n = 0;
                        throw new AssertionError((Object)("DefinitelyNotNullType for flexible type (" + type + ") can be created only from type variable with the same constructor for bounds"));
                    }
                }
                definitelyNotNullType = new DefinitelyNotNullType(FlexibleTypesKt.lowerIfFlexible(type).makeNullableAsSpecified(false), useCorrectedNullabilityForTypeParameters, null);
            }
            else {
                definitelyNotNullType = null;
            }
            return definitelyNotNullType;
        }
        
        private final boolean makesSenseToBeDefinitelyNotNull(final UnwrappedType type, final boolean useCorrectedNullabilityForFlexibleTypeParameters) {
            if (!this.canHaveUndefinedNullability(type)) {
                return false;
            }
            if (type instanceof StubTypeForBuilderInference) {
                return TypeUtils.isNullableType(type);
            }
            final ClassifierDescriptor declarationDescriptor = type.getConstructor().getDeclarationDescriptor();
            final TypeParameterDescriptorImpl typeParameterDescriptorImpl = (declarationDescriptor instanceof TypeParameterDescriptorImpl) ? ((TypeParameterDescriptorImpl)declarationDescriptor) : null;
            if (typeParameterDescriptorImpl != null && !typeParameterDescriptorImpl.isInitialized()) {
                return true;
            }
            if (useCorrectedNullabilityForFlexibleTypeParameters && type.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
                return TypeUtils.isNullableType(type);
            }
            return !NullabilityChecker.INSTANCE.isSubtypeOfAny(type);
        }
        
        private final boolean canHaveUndefinedNullability(final UnwrappedType $this$canHaveUndefinedNullability) {
            return $this$canHaveUndefinedNullability.getConstructor() instanceof NewTypeVariableConstructor || $this$canHaveUndefinedNullability.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor || $this$canHaveUndefinedNullability instanceof NewCapturedType || $this$canHaveUndefinedNullability instanceof StubTypeForBuilderInference;
        }
    }
}
