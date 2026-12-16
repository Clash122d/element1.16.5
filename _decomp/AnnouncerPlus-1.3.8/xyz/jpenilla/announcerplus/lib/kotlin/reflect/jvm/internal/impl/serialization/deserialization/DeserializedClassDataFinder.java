// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDeserializedClassDataFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/DeserializedClassDataFinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n" })
public final class DeserializedClassDataFinder implements ClassDataFinder
{
    @NotNull
    private final PackageFragmentProvider packageFragmentProvider;
    
    public DeserializedClassDataFinder(@NotNull final PackageFragmentProvider packageFragmentProvider) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        this.packageFragmentProvider = packageFragmentProvider;
    }
    
    @Nullable
    @Override
    public ClassData findClassData(@NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        final List packageFragments = PackageFragmentProviderKt.packageFragments(this.packageFragmentProvider, classId.getPackageFqName());
        for (final PackageFragmentDescriptor fragment : packageFragments) {
            if (fragment instanceof DeserializedPackageFragment) {
                final ClassData classData = ((DeserializedPackageFragment)fragment).getClassDataFinder().findClassData(classId);
                if (classData != null) {
                    final ClassData it = classData;
                    final int n = 0;
                    return it;
                }
                continue;
            }
        }
        return null;
    }
}
