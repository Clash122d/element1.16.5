// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

public interface ModuleDescriptor extends DeclarationDescriptor
{
    @NotNull
    KotlinBuiltIns getBuiltIns();
    
    boolean shouldSeeInternalsOf(@NotNull final ModuleDescriptor p0);
    
    @NotNull
    PackageViewDescriptor getPackage(@NotNull final FqName p0);
    
    @NotNull
    Collection<FqName> getSubPackagesOf(@NotNull final FqName p0, @NotNull final Function1<? super Name, Boolean> p1);
    
    @NotNull
    List<ModuleDescriptor> getExpectedByModules();
    
    @Nullable
     <T> T getCapability(@NotNull final ModuleCapability<T> p0);
    
    public static final class DefaultImpls
    {
        @Nullable
        public static DeclarationDescriptor getContainingDeclaration(@NotNull final ModuleDescriptor $this) {
            return null;
        }
        
        @Nullable
        public static <R, D> R accept(@NotNull final ModuleDescriptor $this, @NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
            Intrinsics.checkNotNullParameter(visitor, "visitor");
            return visitor.visitModuleDeclaration($this, data);
        }
    }
}
