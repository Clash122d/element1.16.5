// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

public final class BuiltInAnnotationDescriptor implements AnnotationDescriptor
{
    @NotNull
    private final KotlinBuiltIns builtIns;
    @NotNull
    private final FqName fqName;
    @NotNull
    private final Map<Name, ConstantValue<?>> allValueArguments;
    private final boolean forcePropagationDeprecationToOverrides;
    @NotNull
    private final Lazy type$delegate;
    
    public BuiltInAnnotationDescriptor(@NotNull final KotlinBuiltIns builtIns, @NotNull final FqName fqName, @NotNull final Map<Name, ? extends ConstantValue<?>> allValueArguments, final boolean forcePropagationDeprecationToOverrides) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(allValueArguments, "allValueArguments");
        this.builtIns = builtIns;
        this.fqName = fqName;
        this.allValueArguments = (Map<Name, ConstantValue<?>>)allValueArguments;
        this.forcePropagationDeprecationToOverrides = forcePropagationDeprecationToOverrides;
        this.type$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new BuiltInAnnotationDescriptor$$Lambda$0(this));
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        return this.fqName;
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return this.allValueArguments;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType value = this.type$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkNotNullExpressionValue(no_SOURCE, "NO_SOURCE");
        return no_SOURCE;
    }
    
    private static final SimpleType type_delegate$lambda$0(final BuiltInAnnotationDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.builtIns.getBuiltInClassByFqName(this$0.getFqName()).getDefaultType();
    }
}
