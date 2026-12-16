// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NullabilityQualifierWithMigrationStatus
{
    @NotNull
    private final NullabilityQualifier qualifier;
    private final boolean isForWarningOnly;
    
    public NullabilityQualifierWithMigrationStatus(@NotNull final NullabilityQualifier qualifier, final boolean isForWarningOnly) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this.qualifier = qualifier;
        this.isForWarningOnly = isForWarningOnly;
    }
    
    @NotNull
    public final NullabilityQualifier getQualifier() {
        return this.qualifier;
    }
    
    public final boolean isForWarningOnly() {
        return this.isForWarningOnly;
    }
    
    @NotNull
    public final NullabilityQualifierWithMigrationStatus copy(@NotNull final NullabilityQualifier qualifier, final boolean isForWarningOnly) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(qualifier, isForWarningOnly);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.qualifier + ", isForWarningOnly=" + this.isForWarningOnly + ')';
    }
    
    @Override
    public int hashCode() {
        int result = this.qualifier.hashCode();
        result = result * 31 + Boolean.hashCode(this.isForWarningOnly);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NullabilityQualifierWithMigrationStatus)) {
            return false;
        }
        final NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = (NullabilityQualifierWithMigrationStatus)other;
        return this.qualifier == nullabilityQualifierWithMigrationStatus.qualifier && this.isForWarningOnly == nullabilityQualifierWithMigrationStatus.isForWarningOnly;
    }
}
