// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;

public final class LazyJavaTypeParameterResolver implements TypeParameterResolver
{
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final DeclarationDescriptor containingDeclaration;
    private final int typeParametersIndexOffset;
    @NotNull
    private final Map<JavaTypeParameter, Integer> typeParameters;
    @NotNull
    private final MemoizedFunctionToNullable<JavaTypeParameter, LazyJavaTypeParameterDescriptor> resolve;
    
    public LazyJavaTypeParameterResolver(@NotNull final LazyJavaResolverContext c, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        this.c = c;
        this.containingDeclaration = containingDeclaration;
        this.typeParametersIndexOffset = typeParametersIndexOffset;
        this.typeParameters = CollectionsKt.mapToIndex((Iterable<? extends JavaTypeParameter>)typeParameterOwner.getTypeParameters());
        this.resolve = this.c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super JavaTypeParameter, ? extends LazyJavaTypeParameterDescriptor>)new LazyJavaTypeParameterResolver$$Lambda$0(this));
    }
    
    @Nullable
    @Override
    public TypeParameterDescriptor resolveTypeParameter(@NotNull final JavaTypeParameter javaTypeParameter) {
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        final LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptor = this.resolve.invoke(javaTypeParameter);
        return (lazyJavaTypeParameterDescriptor != null) ? lazyJavaTypeParameterDescriptor : this.c.getTypeParameterResolver().resolveTypeParameter(javaTypeParameter);
    }
    
    private static final LazyJavaTypeParameterDescriptor resolve$lambda$1(final LazyJavaTypeParameterResolver this$0, final JavaTypeParameter typeParameter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        final Integer n = this$0.typeParameters.get(typeParameter);
        LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptor;
        if (n != null) {
            final int index = n.intValue();
            final int n2 = 0;
            lazyJavaTypeParameterDescriptor = new LazyJavaTypeParameterDescriptor(ContextKt.copyWithNewDefaultTypeQualifiers(ContextKt.child(this$0.c, this$0), this$0.containingDeclaration.getAnnotations()), typeParameter, this$0.typeParametersIndexOffset + index, this$0.containingDeclaration);
        }
        else {
            lazyJavaTypeParameterDescriptor = null;
        }
        return lazyJavaTypeParameterDescriptor;
    }
}
