// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.NotNull;

public final class LazyJavaResolverContext
{
    @NotNull
    private final JavaResolverComponents components;
    @NotNull
    private final TypeParameterResolver typeParameterResolver;
    @NotNull
    private final Lazy<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers;
    @NotNull
    private final Lazy defaultTypeQualifiers$delegate;
    @NotNull
    private final JavaTypeResolver typeResolver;
    
    public LazyJavaResolverContext(@NotNull final JavaResolverComponents components, @NotNull final TypeParameterResolver typeParameterResolver, @NotNull final Lazy<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers) {
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        Intrinsics.checkNotNullParameter(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.components = components;
        this.typeParameterResolver = typeParameterResolver;
        this.delegateForDefaultTypeQualifiers = delegateForDefaultTypeQualifiers;
        this.defaultTypeQualifiers$delegate = this.delegateForDefaultTypeQualifiers;
        this.typeResolver = new JavaTypeResolver(this, this.typeParameterResolver);
    }
    
    @NotNull
    public final JavaResolverComponents getComponents() {
        return this.components;
    }
    
    @NotNull
    public final TypeParameterResolver getTypeParameterResolver() {
        return this.typeParameterResolver;
    }
    
    @NotNull
    public final Lazy<JavaTypeQualifiersByElementType> getDelegateForDefaultTypeQualifiers$descriptors_jvm() {
        return this.delegateForDefaultTypeQualifiers;
    }
    
    @Nullable
    public final JavaTypeQualifiersByElementType getDefaultTypeQualifiers() {
        return this.defaultTypeQualifiers$delegate.getValue();
    }
    
    @NotNull
    public final JavaTypeResolver getTypeResolver() {
        return this.typeResolver;
    }
    
    @NotNull
    public final StorageManager getStorageManager() {
        return this.components.getStorageManager();
    }
    
    @NotNull
    public final ModuleDescriptor getModule() {
        return this.components.getModule();
    }
}
