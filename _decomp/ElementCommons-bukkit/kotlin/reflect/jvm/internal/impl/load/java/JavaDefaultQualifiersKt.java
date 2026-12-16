// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.TuplesKt;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class JavaDefaultQualifiersKt
{
    @NotNull
    private static final List<AnnotationQualifierApplicabilityType> APPLICABILITY_OF_JSPECIFY_DEFAULTS;
    @NotNull
    private static final List<AnnotationQualifierApplicabilityType> APPLICABILITY_OF_JAVAX_DEFAULTS;
    @NotNull
    private static final Map<FqName, JavaDefaultQualifiers> JSPECIFY_DEFAULT_ANNOTATIONS;
    @NotNull
    private static final Map<FqName, JavaDefaultQualifiers> JAVAX_DEFAULT_ANNOTATIONS;
    @NotNull
    private static final Map<FqName, JavaDefaultQualifiers> BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS;
    
    @NotNull
    public static final Map<FqName, JavaDefaultQualifiers> getJSPECIFY_DEFAULT_ANNOTATIONS() {
        return JavaDefaultQualifiersKt.JSPECIFY_DEFAULT_ANNOTATIONS;
    }
    
    @NotNull
    public static final Map<FqName, JavaDefaultQualifiers> getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS() {
        return JavaDefaultQualifiersKt.BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS;
    }
    
    static {
        APPLICABILITY_OF_JSPECIFY_DEFAULTS = CollectionsKt__CollectionsKt.listOf(new AnnotationQualifierApplicabilityType[] { AnnotationQualifierApplicabilityType.FIELD, AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE });
        APPLICABILITY_OF_JAVAX_DEFAULTS = CollectionsKt__CollectionsJVMKt.listOf(AnnotationQualifierApplicabilityType.VALUE_PARAMETER);
        JSPECIFY_DEFAULT_ANNOTATIONS = MapsKt__MapsKt.mapOf(TuplesKt.to(JvmAnnotationNamesKt.getJSPECIFY_OLD_NULL_MARKED_ANNOTATION_FQ_NAME(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null), JavaDefaultQualifiersKt.APPLICABILITY_OF_JSPECIFY_DEFAULTS, false)), TuplesKt.to(JvmAnnotationNamesKt.getJSPECIFY_NULL_MARKED_ANNOTATION_FQ_NAME(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null), JavaDefaultQualifiersKt.APPLICABILITY_OF_JSPECIFY_DEFAULTS, false)), TuplesKt.to(JvmAnnotationNamesKt.getJSPECIFY_NULL_UNMARKED_ANNOTATION_FQ_NAME(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null), JavaDefaultQualifiersKt.APPLICABILITY_OF_JSPECIFY_DEFAULTS, false, 4, null)));
        JAVAX_DEFAULT_ANNOTATIONS = MapsKt__MapsKt.mapOf(TuplesKt.to(JvmAnnotationNamesKt.getJAVAX_PARAMETERS_ARE_NONNULL_BY_DEFAULT_ANNOTATION_FQ_NAME(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null), JavaDefaultQualifiersKt.APPLICABILITY_OF_JAVAX_DEFAULTS, false, 4, null)), TuplesKt.to(JvmAnnotationNamesKt.getJAVAX_PARAMETERS_ARE_NULLABLE_BY_DEFAULT_ANNOTATION_FQ_NAME(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null), JavaDefaultQualifiersKt.APPLICABILITY_OF_JAVAX_DEFAULTS, false, 4, null)));
        BUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS = MapsKt__MapsKt.plus((Map<? extends FqName, ? extends JavaDefaultQualifiers>)JavaDefaultQualifiersKt.JSPECIFY_DEFAULT_ANNOTATIONS, (Map<? extends FqName, ? extends JavaDefaultQualifiers>)JavaDefaultQualifiersKt.JAVAX_DEFAULT_ANNOTATIONS);
    }
}
