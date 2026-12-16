// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;

public abstract class DeserializedPackageFragment extends PackageFragmentDescriptorImpl
{
    @NotNull
    private final StorageManager storageManager;
    
    public DeserializedPackageFragment(@NotNull final FqName fqName, @NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        super(module, fqName);
        this.storageManager = storageManager;
    }
    
    public abstract void initialize(@NotNull final DeserializationComponents p0);
    
    @NotNull
    public abstract ClassDataFinder getClassDataFinder();
    
    public boolean hasTopLevelClass(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final MemberScope scope = this.getMemberScope();
        return scope instanceof DeserializedMemberScope && ((DeserializedMemberScope)scope).getClassNames$deserialization().contains(name);
    }
}
