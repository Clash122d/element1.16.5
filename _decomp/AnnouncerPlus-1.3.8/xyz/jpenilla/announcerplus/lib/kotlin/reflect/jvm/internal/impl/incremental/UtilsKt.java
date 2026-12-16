// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LocationInfo;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;

public final class UtilsKt
{
    public static final void record(@NotNull final LookupTracker $this$record, @NotNull final LookupLocation from, @NotNull final ClassDescriptor scopeOwner, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter($this$record, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        if ($this$record == LookupTracker.DO_NOTHING.INSTANCE) {
            return;
        }
        final LocationInfo location2 = from.getLocation();
        if (location2 == null) {
            return;
        }
        final LocationInfo location = location2;
        final Position position = $this$record.getRequiresPosition() ? location.getPosition() : Position.Companion.getNO_POSITION();
        final String filePath = location.getFilePath();
        final Position position2 = position;
        final String string = DescriptorUtils.getFqName(scopeOwner).asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final ScopeKind classifier = ScopeKind.CLASSIFIER;
        final String string2 = name.asString();
        Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
        $this$record.record(filePath, position2, string, classifier, string2);
    }
    
    public static final void record(@NotNull final LookupTracker $this$record, @NotNull final LookupLocation from, @NotNull final PackageFragmentDescriptor scopeOwner, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter($this$record, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        final String string = scopeOwner.getFqName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String string2 = name.asString();
        Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
        recordPackageLookup($this$record, from, string, string2);
    }
    
    public static final void recordPackageLookup(@NotNull final LookupTracker $this$recordPackageLookup, @NotNull final LookupLocation from, @NotNull final String packageFqName, @NotNull final String name) {
        Intrinsics.checkNotNullParameter($this$recordPackageLookup, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        if ($this$recordPackageLookup == LookupTracker.DO_NOTHING.INSTANCE) {
            return;
        }
        final LocationInfo location2 = from.getLocation();
        if (location2 == null) {
            return;
        }
        final LocationInfo location = location2;
        final Position position = $this$recordPackageLookup.getRequiresPosition() ? location.getPosition() : Position.Companion.getNO_POSITION();
        $this$recordPackageLookup.record(location.getFilePath(), position, packageFqName, ScopeKind.PACKAGE, name);
    }
}
