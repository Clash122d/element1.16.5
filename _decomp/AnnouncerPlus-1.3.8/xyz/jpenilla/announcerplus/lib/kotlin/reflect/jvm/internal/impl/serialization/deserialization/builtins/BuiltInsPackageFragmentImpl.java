// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.builtins.ReadPackageFragmentKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.io.InputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsBinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;

public final class BuiltInsPackageFragmentImpl extends DeserializedPackageFragmentImpl implements BuiltInsPackageFragment
{
    @NotNull
    public static final Companion Companion;
    private final boolean isFallback;
    
    private BuiltInsPackageFragmentImpl(final FqName fqName, final StorageManager storageManager, final ModuleDescriptor module, final ProtoBuf.PackageFragment proto, final BuiltInsBinaryVersion metadataVersion, final boolean isFallback) {
        super(fqName, storageManager, module, proto, metadataVersion, null);
        this.isFallback = isFallback;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "builtins package fragment for " + this.getFqName() + " from " + DescriptorUtilsKt.getModule(this);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final BuiltInsPackageFragmentImpl create(@NotNull final FqName fqName, @NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module, @NotNull final InputStream inputStream, final boolean isFallback) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            final Pair<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> builtinsPackageFragment = ReadPackageFragmentKt.readBuiltinsPackageFragment(inputStream);
            final ProtoBuf.PackageFragment proto = builtinsPackageFragment.component1();
            final BuiltInsBinaryVersion version = builtinsPackageFragment.component2();
            if (proto == null) {
                throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + BuiltInsBinaryVersion.INSTANCE + ", actual " + version + ". Please update Kotlin");
            }
            return new BuiltInsPackageFragmentImpl(fqName, storageManager, module, proto, version, isFallback, null);
        }
    }
}
