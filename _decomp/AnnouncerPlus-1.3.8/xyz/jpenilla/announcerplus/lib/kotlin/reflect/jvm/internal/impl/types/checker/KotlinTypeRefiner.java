// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;

public abstract class KotlinTypeRefiner extends AbstractTypeRefiner
{
    @NotNull
    @Override
    public abstract KotlinType refineType(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    public abstract Collection<KotlinType> refineSupertypes(@NotNull final ClassDescriptor p0);
    
    @Nullable
    public abstract ClassifierDescriptor refineDescriptor(@NotNull final DeclarationDescriptor p0);
    
    @Nullable
    public abstract ClassDescriptor findClassAcrossModuleDependencies(@NotNull final ClassId p0);
    
    public abstract boolean isRefinementNeededForModule(@NotNull final ModuleDescriptor p0);
    
    public abstract boolean isRefinementNeededForTypeConstructor(@NotNull final TypeConstructor p0);
    
    @NotNull
    public abstract <S extends MemberScope> S getOrPutScopeForClass(@NotNull final ClassDescriptor p0, @NotNull final Function0<? extends S> p1);
    
    public static final class Default extends KotlinTypeRefiner
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        @NotNull
        @Override
        public KotlinType refineType(@NotNull final KotlinTypeMarker type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (KotlinType)type;
        }
        
        @NotNull
        @Override
        public Collection<KotlinType> refineSupertypes(@NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            final Collection<KotlinType> supertypes = classDescriptor.getTypeConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(supertypes, "getSupertypes(...)");
            return supertypes;
        }
        
        @Nullable
        @Override
        public ClassDescriptor refineDescriptor(@NotNull final DeclarationDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return null;
        }
        
        @Nullable
        @Override
        public ClassDescriptor findClassAcrossModuleDependencies(@NotNull final ClassId classId) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            return null;
        }
        
        @Override
        public boolean isRefinementNeededForModule(@NotNull final ModuleDescriptor moduleDescriptor) {
            Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
            return false;
        }
        
        @Override
        public boolean isRefinementNeededForTypeConstructor(@NotNull final TypeConstructor typeConstructor) {
            Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
            return false;
        }
        
        @NotNull
        @Override
        public <S extends MemberScope> S getOrPutScopeForClass(@NotNull final ClassDescriptor classDescriptor, @NotNull final Function0<? extends S> compute) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(compute, "compute");
            return (S)compute.invoke();
        }
        
        static {
            INSTANCE = new Default();
        }
    }
}
