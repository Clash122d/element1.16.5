// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType;

public final class NotNullTypeParameterImpl extends DelegatingSimpleType implements NotNullTypeParameter
{
    @NotNull
    private final SimpleType delegate;
    
    public NotNullTypeParameterImpl(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    @Override
    public boolean isTypeParameter() {
        return true;
    }
    
    @NotNull
    @Override
    public KotlinType substitutionResult(@NotNull final KotlinType replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        final UnwrappedType unwrappedType = replacement.unwrap();
        if (!TypeUtilsKt.isTypeParameter(unwrappedType) && !TypeUtils.isNullableType(unwrappedType)) {
            return unwrappedType;
        }
        final UnwrappedType unwrappedType2 = unwrappedType;
        KotlinType kotlinType;
        if (unwrappedType2 instanceof SimpleType) {
            kotlinType = this.prepareReplacement((SimpleType)unwrappedType);
        }
        else {
            if (!(unwrappedType2 instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            kotlinType = TypeWithEnhancementKt.wrapEnhancement(KotlinTypeFactory.flexibleType(this.prepareReplacement(((FlexibleType)unwrappedType).getLowerBound()), this.prepareReplacement(((FlexibleType)unwrappedType).getUpperBound())), TypeWithEnhancementKt.getEnhancement(unwrappedType));
        }
        return kotlinType;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return false;
    }
    
    private final SimpleType prepareReplacement(final SimpleType $this$prepareReplacement) {
        final SimpleType result = $this$prepareReplacement.makeNullableAsSpecified(false);
        if (!TypeUtilsKt.isTypeParameter($this$prepareReplacement)) {
            return result;
        }
        return new NotNullTypeParameterImpl(result);
    }
    
    @NotNull
    @Override
    public NotNullTypeParameterImpl replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new NotNullTypeParameterImpl(this.getDelegate().replaceAttributes(newAttributes));
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return newNullability ? this.getDelegate().makeNullableAsSpecified(true) : this;
    }
    
    @NotNull
    @Override
    public NotNullTypeParameterImpl replaceDelegate(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new NotNullTypeParameterImpl(delegate);
    }
}
