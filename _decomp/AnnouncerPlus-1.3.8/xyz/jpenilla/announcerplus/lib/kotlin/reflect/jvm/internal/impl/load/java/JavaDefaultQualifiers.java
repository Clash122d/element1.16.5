// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;

public final class JavaDefaultQualifiers
{
    @NotNull
    private final NullabilityQualifierWithMigrationStatus nullabilityQualifier;
    @NotNull
    private final Collection<AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes;
    private final boolean definitelyNotNull;
    
    public JavaDefaultQualifiers(@NotNull final NullabilityQualifierWithMigrationStatus nullabilityQualifier, @NotNull final Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, final boolean definitelyNotNull) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.nullabilityQualifier = nullabilityQualifier;
        this.qualifierApplicabilityTypes = (Collection<AnnotationQualifierApplicabilityType>)qualifierApplicabilityTypes;
        this.definitelyNotNull = definitelyNotNull;
    }
    
    @NotNull
    public final NullabilityQualifierWithMigrationStatus getNullabilityQualifier() {
        return this.nullabilityQualifier;
    }
    
    @NotNull
    public final Collection<AnnotationQualifierApplicabilityType> getQualifierApplicabilityTypes() {
        return this.qualifierApplicabilityTypes;
    }
    
    public final boolean getDefinitelyNotNull() {
        return this.definitelyNotNull;
    }
    
    @NotNull
    public final JavaDefaultQualifiers copy(@NotNull final NullabilityQualifierWithMigrationStatus nullabilityQualifier, @NotNull final Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, final boolean definitelyNotNull) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new JavaDefaultQualifiers(nullabilityQualifier, qualifierApplicabilityTypes, definitelyNotNull);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.nullabilityQualifier + ", qualifierApplicabilityTypes=" + this.qualifierApplicabilityTypes + ", definitelyNotNull=" + this.definitelyNotNull + ')';
    }
    
    @Override
    public int hashCode() {
        int result = this.nullabilityQualifier.hashCode();
        result = result * 31 + this.qualifierApplicabilityTypes.hashCode();
        result = result * 31 + Boolean.hashCode(this.definitelyNotNull);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JavaDefaultQualifiers)) {
            return false;
        }
        final JavaDefaultQualifiers javaDefaultQualifiers = (JavaDefaultQualifiers)other;
        return Intrinsics.areEqual(this.nullabilityQualifier, javaDefaultQualifiers.nullabilityQualifier) && Intrinsics.areEqual(this.qualifierApplicabilityTypes, javaDefaultQualifiers.qualifierApplicabilityTypes) && this.definitelyNotNull == javaDefaultQualifiers.definitelyNotNull;
    }
}
