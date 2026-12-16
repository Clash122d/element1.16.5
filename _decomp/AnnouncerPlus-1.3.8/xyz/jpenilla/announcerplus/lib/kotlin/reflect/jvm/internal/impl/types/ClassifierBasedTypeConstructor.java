// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nClassifierBasedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassifierBasedTypeConstructor.kt\norg/jetbrains/kotlin/types/ClassifierBasedTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n" })
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor
{
    private int hashCode;
    
    @NotNull
    @Override
    public abstract ClassifierDescriptor getDeclarationDescriptor();
    
    @Override
    public int hashCode() {
        final int cachedHashCode = this.hashCode;
        if (cachedHashCode != 0) {
            return cachedHashCode;
        }
        final ClassifierDescriptor descriptor = this.getDeclarationDescriptor();
        final int it;
        final int computedHashCode = it = (this.hasMeaningfulFqName(descriptor) ? DescriptorUtils.getFqName(descriptor).hashCode() : System.identityHashCode(this));
        final int n = 0;
        return this.hashCode = it;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeConstructor)) {
            return false;
        }
        if (other.hashCode() != this.hashCode()) {
            return false;
        }
        if (((TypeConstructor)other).getParameters().size() != this.getParameters().size()) {
            return false;
        }
        final ClassifierDescriptor myDescriptor = this.getDeclarationDescriptor();
        final ClassifierDescriptor declarationDescriptor = ((TypeConstructor)other).getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            return false;
        }
        final ClassifierDescriptor otherDescriptor = declarationDescriptor;
        return this.hasMeaningfulFqName(myDescriptor) && this.hasMeaningfulFqName(otherDescriptor) && this.isSameClassifier(otherDescriptor);
    }
    
    protected abstract boolean isSameClassifier(@NotNull final ClassifierDescriptor p0);
    
    protected final boolean areFqNamesEqual(@NotNull final ClassifierDescriptor first, @NotNull final ClassifierDescriptor second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (!Intrinsics.areEqual(first.getName(), second.getName())) {
            return false;
        }
        for (DeclarationDescriptor a = first.getContainingDeclaration(), b = second.getContainingDeclaration(); a != null && b != null; a = a.getContainingDeclaration(), b = b.getContainingDeclaration()) {
            if (a instanceof ModuleDescriptor) {
                return b instanceof ModuleDescriptor;
            }
            if (b instanceof ModuleDescriptor) {
                return false;
            }
            if (a instanceof PackageFragmentDescriptor) {
                return b instanceof PackageFragmentDescriptor && Intrinsics.areEqual(((PackageFragmentDescriptor)a).getFqName(), ((PackageFragmentDescriptor)b).getFqName());
            }
            if (b instanceof PackageFragmentDescriptor) {
                return false;
            }
            if (!Intrinsics.areEqual(a.getName(), b.getName())) {
                return false;
            }
        }
        return true;
    }
    
    private final boolean hasMeaningfulFqName(final ClassifierDescriptor descriptor) {
        return !ErrorUtils.isError(descriptor) && !DescriptorUtils.isLocal(descriptor);
    }
}
