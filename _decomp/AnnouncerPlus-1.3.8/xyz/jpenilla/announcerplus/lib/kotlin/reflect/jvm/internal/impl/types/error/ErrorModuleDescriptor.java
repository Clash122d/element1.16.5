// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import java.util.Set;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class ErrorModuleDescriptor implements ModuleDescriptor
{
    @NotNull
    public static final ErrorModuleDescriptor INSTANCE;
    @NotNull
    private static final Name stableName;
    @NotNull
    private static final List<ModuleDescriptor> allDependencyModules;
    @NotNull
    private static final List<ModuleDescriptor> expectedByModules;
    @NotNull
    private static final Set<ModuleDescriptor> allExpectedByModules;
    @NotNull
    private static final Lazy builtIns$delegate;
    
    private ErrorModuleDescriptor() {
    }
    
    @NotNull
    public Name getStableName() {
        return ErrorModuleDescriptor.stableName;
    }
    
    @NotNull
    @Override
    public List<ModuleDescriptor> getExpectedByModules() {
        return ErrorModuleDescriptor.expectedByModules;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return Annotations.Companion.getEMPTY();
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        return ErrorModuleDescriptor.builtIns$delegate.getValue();
    }
    
    @Nullable
    @Override
    public <T> T getCapability(@NotNull final ModuleCapability<T> capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        return null;
    }
    
    @NotNull
    @Override
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Name getName() {
        return this.getStableName();
    }
    
    @NotNull
    @Override
    public PackageViewDescriptor getPackage(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getOriginal() {
        return this;
    }
    
    @Nullable
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        return null;
    }
    
    @Override
    public boolean shouldSeeInternalsOf(@NotNull final ModuleDescriptor targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        return false;
    }
    
    @Nullable
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return null;
    }
    
    private static final DefaultBuiltIns builtIns_delegate$lambda$0() {
        return DefaultBuiltIns.Companion.getInstance();
    }
    
    static {
        INSTANCE = new ErrorModuleDescriptor();
        final Name special = Name.special(ErrorEntity.ERROR_MODULE.getDebugText());
        Intrinsics.checkNotNullExpressionValue(special, "special(...)");
        stableName = special;
        allDependencyModules = CollectionsKt__CollectionsKt.emptyList();
        expectedByModules = CollectionsKt__CollectionsKt.emptyList();
        allExpectedByModules = SetsKt__SetsKt.emptySet();
        builtIns$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)ErrorModuleDescriptor$$Lambda$0.INSTANCE);
    }
}
