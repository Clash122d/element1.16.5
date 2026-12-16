// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.Set;
import java.util.Map;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public final class AnnotationQualifiersFqNamesKt
{
    @NotNull
    private static final FqName TYPE_QUALIFIER_NICKNAME_FQNAME;
    @NotNull
    private static final FqName TYPE_QUALIFIER_FQNAME;
    @NotNull
    private static final FqName TYPE_QUALIFIER_DEFAULT_FQNAME;
    @NotNull
    private static final FqName MIGRATION_ANNOTATION_FQNAME;
    @NotNull
    private static final List<AnnotationQualifierApplicabilityType> DEFAULT_JSPECIFY_APPLICABILITY;
    @NotNull
    private static final Map<FqName, JavaDefaultQualifiers> JSPECIFY_DEFAULT_ANNOTATIONS;
    @NotNull
    private static final Map<FqName, JavaDefaultQualifiers> BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> BUILT_IN_TYPE_QUALIFIER_FQ_NAMES;
    
    @NotNull
    public static final FqName getTYPE_QUALIFIER_NICKNAME_FQNAME() {
        return AnnotationQualifiersFqNamesKt.TYPE_QUALIFIER_NICKNAME_FQNAME;
    }
    
    @NotNull
    public static final FqName getTYPE_QUALIFIER_FQNAME() {
        return AnnotationQualifiersFqNamesKt.TYPE_QUALIFIER_FQNAME;
    }
    
    @NotNull
    public static final FqName getTYPE_QUALIFIER_DEFAULT_FQNAME() {
        return AnnotationQualifiersFqNamesKt.TYPE_QUALIFIER_DEFAULT_FQNAME;
    }
    
    @NotNull
    public static final FqName getMIGRATION_ANNOTATION_FQNAME() {
        return AnnotationQualifiersFqNamesKt.MIGRATION_ANNOTATION_FQNAME;
    }
    
    @NotNull
    public static final Map<FqName, JavaDefaultQualifiers> getJSPECIFY_DEFAULT_ANNOTATIONS() {
        return AnnotationQualifiersFqNamesKt.JSPECIFY_DEFAULT_ANNOTATIONS;
    }
    
    @NotNull
    public static final Map<FqName, JavaDefaultQualifiers> getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS() {
        return AnnotationQualifiersFqNamesKt.BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS;
    }
    
    @NotNull
    public static final Set<FqName> getBUILT_IN_TYPE_QUALIFIER_FQ_NAMES() {
        return AnnotationQualifiersFqNamesKt.BUILT_IN_TYPE_QUALIFIER_FQ_NAMES;
    }
    
    static {
        TYPE_QUALIFIER_NICKNAME_FQNAME = new FqName("javax.annotation.meta.TypeQualifierNickname");
        TYPE_QUALIFIER_FQNAME = new FqName("javax.annotation.meta.TypeQualifier");
        TYPE_QUALIFIER_DEFAULT_FQNAME = new FqName("javax.annotation.meta.TypeQualifierDefault");
        MIGRATION_ANNOTATION_FQNAME = new FqName("xyz.jpenilla.announcerplus.lib.kotlin.annotations.jvm.UnderMigration");
        DEFAULT_JSPECIFY_APPLICABILITY = CollectionsKt__CollectionsKt.listOf(new AnnotationQualifierApplicabilityType[] { AnnotationQualifierApplicabilityType.FIELD, AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE });
        JSPECIFY_DEFAULT_ANNOTATIONS = MapsKt__MapsKt.mapOf(TuplesKt.to(JvmAnnotationNamesKt.getJSPECIFY_OLD_NULL_MARKED(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null), AnnotationQualifiersFqNamesKt.DEFAULT_JSPECIFY_APPLICABILITY, false)), TuplesKt.to(JvmAnnotationNamesKt.getJSPECIFY_NULL_MARKED(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null), AnnotationQualifiersFqNamesKt.DEFAULT_JSPECIFY_APPLICABILITY, false)));
        BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS = MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(TuplesKt.to(new FqName("javax.annotation.ParametersAreNullableByDefault"), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null), CollectionsKt__CollectionsJVMKt.listOf(AnnotationQualifierApplicabilityType.VALUE_PARAMETER), false, 4, null)), TuplesKt.to(new FqName("javax.annotation.ParametersAreNonnullByDefault"), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null), CollectionsKt__CollectionsJVMKt.listOf(AnnotationQualifierApplicabilityType.VALUE_PARAMETER), false, 4, null))), (Map<? extends FqName, ? extends JavaDefaultQualifiers>)AnnotationQualifiersFqNamesKt.JSPECIFY_DEFAULT_ANNOTATIONS);
        BUILT_IN_TYPE_QUALIFIER_FQ_NAMES = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION(), JvmAnnotationNamesKt.getJAVAX_CHECKFORNULL_ANNOTATION() });
    }
}
