// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Collection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/IndexedParametersSubstitution\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,207:1\n37#2,2:208\n*S KotlinDebug\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/IndexedParametersSubstitution\n*L\n127#1:208,2\n*E\n" })
public final class IndexedParametersSubstitution extends TypeSubstitution
{
    @NotNull
    private final TypeParameterDescriptor[] parameters;
    @NotNull
    private final TypeProjection[] arguments;
    private final boolean approximateContravariantCapturedTypes;
    
    public IndexedParametersSubstitution(@NotNull final TypeParameterDescriptor[] parameters, @NotNull final TypeProjection[] arguments, final boolean approximateContravariantCapturedTypes) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.parameters = parameters;
        this.arguments = arguments;
        this.approximateContravariantCapturedTypes = approximateContravariantCapturedTypes;
        final boolean b = this.parameters.length <= this.arguments.length;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Number of arguments should not be less than number of parameters, but: parameters=" + this.parameters.length + ", args=" + this.arguments.length));
        }
    }
    
    @NotNull
    public final TypeParameterDescriptor[] getParameters() {
        return this.parameters;
    }
    
    @NotNull
    public final TypeProjection[] getArguments() {
        return this.arguments;
    }
    
    public IndexedParametersSubstitution(@NotNull final List<? extends TypeParameterDescriptor> parameters, @NotNull final List<? extends TypeProjection> argumentsList) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(argumentsList, "argumentsList");
        Collection $this$toTypedArray$iv = parameters;
        int $i$f$toTypedArray = 0;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        final TypeParameterDescriptor[] array = thisCollection$iv.toArray(new TypeParameterDescriptor[0]);
        $this$toTypedArray$iv = argumentsList;
        $i$f$toTypedArray = 0;
        thisCollection$iv = $this$toTypedArray$iv;
        this(array, thisCollection$iv.toArray(new TypeProjection[0]), false, 4, null);
    }
    
    @Override
    public boolean isEmpty() {
        return this.arguments.length == 0;
    }
    
    @Override
    public boolean approximateContravariantCapturedTypes() {
        return this.approximateContravariantCapturedTypes;
    }
    
    @Nullable
    @Override
    public TypeProjection get(@NotNull final KotlinType key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final ClassifierDescriptor declarationDescriptor = key.getConstructor().getDeclarationDescriptor();
        final TypeParameterDescriptor typeParameterDescriptor = (declarationDescriptor instanceof TypeParameterDescriptor) ? ((TypeParameterDescriptor)declarationDescriptor) : null;
        if (typeParameterDescriptor == null) {
            return null;
        }
        final TypeParameterDescriptor parameter = typeParameterDescriptor;
        final int index = parameter.getIndex();
        if (index < this.parameters.length && Intrinsics.areEqual(this.parameters[index].getTypeConstructor(), parameter.getTypeConstructor())) {
            return this.arguments[index];
        }
        return null;
    }
}
