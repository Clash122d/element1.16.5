// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.TuplesKt;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.Pair;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JvmAnnotationNamesKt
{
    @NotNull
    private static final FqName JSPECIFY_OLD_NULLABLE_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JSPECIFY_OLD_NULL_MARKED_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JSPECIFY_OLD_NULLNESS_UNSPECIFIED_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JSPECIFY_NON_NULL_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JSPECIFY_NULLABLE_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JSPECIFY_NULL_MARKED_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JSPECIFY_NULLNESS_UNSPECIFIED_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JSPECIFY_NULL_UNMARKED_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_TYPE_QUALIFIER_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_TYPE_QUALIFIER_NICKNAME_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_TYPE_QUALIFIER_DEFAULT_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_NONNULL_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_NULLABLE_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_CHECK_FOR_NULL_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_PARAMETERS_ARE_NONNULL_BY_DEFAULT_ANNOTATION_FQ_NAME;
    @NotNull
    private static final FqName JAVAX_PARAMETERS_ARE_NULLABLE_BY_DEFAULT_ANNOTATION_FQ_NAME;
    @NotNull
    private static final Set<FqName> BUILT_IN_TYPE_QUALIFIER_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> NOT_NULL_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> NULLABLE_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> FORCE_FLEXIBILITY_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> NULLABILITY_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> READ_ONLY_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> MUTABLE_ANNOTATIONS;
    @NotNull
    private static final Map<FqName, FqName> javaToKotlinNameMap;
    @NotNull
    private static final FqName UNDER_MIGRATION_ANNOTATION_FQ_NAME;
    
    @NotNull
    public static final FqName getJSPECIFY_OLD_NULL_MARKED_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JSPECIFY_OLD_NULL_MARKED_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_NULL_MARKED_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JSPECIFY_NULL_MARKED_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_NULL_UNMARKED_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JSPECIFY_NULL_UNMARKED_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJAVAX_TYPE_QUALIFIER_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JAVAX_TYPE_QUALIFIER_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJAVAX_TYPE_QUALIFIER_NICKNAME_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JAVAX_TYPE_QUALIFIER_NICKNAME_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJAVAX_TYPE_QUALIFIER_DEFAULT_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JAVAX_TYPE_QUALIFIER_DEFAULT_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJAVAX_NONNULL_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JAVAX_NONNULL_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJAVAX_PARAMETERS_ARE_NONNULL_BY_DEFAULT_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JAVAX_PARAMETERS_ARE_NONNULL_BY_DEFAULT_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final FqName getJAVAX_PARAMETERS_ARE_NULLABLE_BY_DEFAULT_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.JAVAX_PARAMETERS_ARE_NULLABLE_BY_DEFAULT_ANNOTATION_FQ_NAME;
    }
    
    @NotNull
    public static final Set<FqName> getBUILT_IN_TYPE_QUALIFIER_ANNOTATIONS() {
        return JvmAnnotationNamesKt.BUILT_IN_TYPE_QUALIFIER_ANNOTATIONS;
    }
    
    @NotNull
    public static final Set<FqName> getNOT_NULL_ANNOTATIONS() {
        return JvmAnnotationNamesKt.NOT_NULL_ANNOTATIONS;
    }
    
    @NotNull
    public static final Set<FqName> getNULLABLE_ANNOTATIONS() {
        return JvmAnnotationNamesKt.NULLABLE_ANNOTATIONS;
    }
    
    @NotNull
    public static final Set<FqName> getFORCE_FLEXIBILITY_ANNOTATIONS() {
        return JvmAnnotationNamesKt.FORCE_FLEXIBILITY_ANNOTATIONS;
    }
    
    @NotNull
    public static final Set<FqName> getREAD_ONLY_ANNOTATIONS() {
        return JvmAnnotationNamesKt.READ_ONLY_ANNOTATIONS;
    }
    
    @NotNull
    public static final Set<FqName> getMUTABLE_ANNOTATIONS() {
        return JvmAnnotationNamesKt.MUTABLE_ANNOTATIONS;
    }
    
    @NotNull
    public static final FqName getUNDER_MIGRATION_ANNOTATION_FQ_NAME() {
        return JvmAnnotationNamesKt.UNDER_MIGRATION_ANNOTATION_FQ_NAME;
    }
    
    static {
        JSPECIFY_OLD_NULLABLE_ANNOTATION_FQ_NAME = new FqName("org.jspecify.nullness.Nullable");
        JSPECIFY_OLD_NULL_MARKED_ANNOTATION_FQ_NAME = new FqName("org.jspecify.nullness.NullMarked");
        JSPECIFY_OLD_NULLNESS_UNSPECIFIED_ANNOTATION_FQ_NAME = new FqName("org.jspecify.nullness.NullnessUnspecified");
        JSPECIFY_NON_NULL_ANNOTATION_FQ_NAME = new FqName("org.jspecify.annotations.NonNull");
        JSPECIFY_NULLABLE_ANNOTATION_FQ_NAME = new FqName("org.jspecify.annotations.Nullable");
        JSPECIFY_NULL_MARKED_ANNOTATION_FQ_NAME = new FqName("org.jspecify.annotations.NullMarked");
        JSPECIFY_NULLNESS_UNSPECIFIED_ANNOTATION_FQ_NAME = new FqName("org.jspecify.annotations.NullnessUnspecified");
        JSPECIFY_NULL_UNMARKED_ANNOTATION_FQ_NAME = new FqName("org.jspecify.annotations.NullUnmarked");
        JAVAX_TYPE_QUALIFIER_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifier");
        JAVAX_TYPE_QUALIFIER_NICKNAME_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierNickname");
        JAVAX_TYPE_QUALIFIER_DEFAULT_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierDefault");
        JAVAX_NONNULL_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull");
        JAVAX_NULLABLE_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.Nullable");
        JAVAX_CHECK_FOR_NULL_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull");
        JAVAX_PARAMETERS_ARE_NONNULL_BY_DEFAULT_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.ParametersAreNonnullByDefault");
        JAVAX_PARAMETERS_ARE_NULLABLE_BY_DEFAULT_ANNOTATION_FQ_NAME = new FqName("ru.elementcraft.commons.__libraries__.javax.annotation.ParametersAreNullableByDefault");
        BUILT_IN_TYPE_QUALIFIER_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNamesKt.JAVAX_NONNULL_ANNOTATION_FQ_NAME, JvmAnnotationNamesKt.JAVAX_CHECK_FOR_NULL_ANNOTATION_FQ_NAME });
        NOT_NULL_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION, JvmAnnotationNamesKt.JSPECIFY_NON_NULL_ANNOTATION_FQ_NAME, new FqName("android.annotation.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("androidx.annotation.RecentlyNonNull"), new FqName("android.support.annotation.NonNull"), new FqName("com.android.annotations.NonNull"), new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new FqName("org.checkerframework.checker.nullness.qual.NonNull"), new FqName("edu.umd.cs.findbugs.annotations.NonNull"), new FqName("io.reactivex.annotations.NonNull"), new FqName("ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull"), new FqName("org.eclipse.jdt.annotation.NonNull"), new FqName("lombok.NonNull") });
        NULLABLE_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION, JvmAnnotationNamesKt.JSPECIFY_OLD_NULLABLE_ANNOTATION_FQ_NAME, JvmAnnotationNamesKt.JSPECIFY_NULLABLE_ANNOTATION_FQ_NAME, JvmAnnotationNamesKt.JAVAX_NULLABLE_ANNOTATION_FQ_NAME, JvmAnnotationNamesKt.JAVAX_CHECK_FOR_NULL_ANNOTATION_FQ_NAME, new FqName("android.annotation.Nullable"), new FqName("androidx.annotation.Nullable"), new FqName("androidx.annotation.RecentlyNullable"), new FqName("android.support.annotation.Nullable"), new FqName("com.android.annotations.Nullable"), new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new FqName("org.checkerframework.checker.nullness.qual.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"), new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"), new FqName("io.reactivex.annotations.Nullable"), new FqName("ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable"), new FqName("org.eclipse.jdt.annotation.Nullable") });
        FORCE_FLEXIBILITY_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNamesKt.JSPECIFY_OLD_NULLNESS_UNSPECIFIED_ANNOTATION_FQ_NAME, JvmAnnotationNamesKt.JSPECIFY_NULLNESS_UNSPECIFIED_ANNOTATION_FQ_NAME });
        NULLABILITY_ANNOTATIONS = SetsKt___SetsKt.plus((Set<? extends FqName>)SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends T>)new LinkedHashSet<Object>(), (Iterable<? extends T>)JvmAnnotationNamesKt.NOT_NULL_ANNOTATIONS), (Iterable<? extends T>)JvmAnnotationNamesKt.NULLABLE_ANNOTATIONS), (T)JvmAnnotationNamesKt.JAVAX_NONNULL_ANNOTATION_FQ_NAME), (T)JvmAnnotationNamesKt.JSPECIFY_OLD_NULL_MARKED_ANNOTATION_FQ_NAME), (T)JvmAnnotationNamesKt.JSPECIFY_NULL_MARKED_ANNOTATION_FQ_NAME), JvmAnnotationNamesKt.JSPECIFY_NULL_UNMARKED_ANNOTATION_FQ_NAME);
        READ_ONLY_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNames.JETBRAINS_READONLY_ANNOTATION, JvmAnnotationNames.READONLY_ANNOTATION });
        MUTABLE_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNames.JETBRAINS_MUTABLE_ANNOTATION, JvmAnnotationNames.MUTABLE_ANNOTATION });
        javaToKotlinNameMap = MapsKt__MapsKt.mapOf(TuplesKt.to(JvmAnnotationNames.TARGET_ANNOTATION, StandardNames.FqNames.target), TuplesKt.to(JvmAnnotationNames.RETENTION_ANNOTATION, StandardNames.FqNames.retention), TuplesKt.to(JvmAnnotationNames.DEPRECATED_ANNOTATION, StandardNames.FqNames.deprecated), TuplesKt.to(JvmAnnotationNames.DOCUMENTED_ANNOTATION, StandardNames.FqNames.mustBeDocumented));
        UNDER_MIGRATION_ANNOTATION_FQ_NAME = new FqName("kotlin.annotations.jvm.UnderMigration");
    }
}
