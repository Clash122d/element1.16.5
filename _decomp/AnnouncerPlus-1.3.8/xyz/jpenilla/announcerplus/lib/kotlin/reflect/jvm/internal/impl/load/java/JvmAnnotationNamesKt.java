// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JvmAnnotationNamesKt
{
    @NotNull
    private static final FqName JSPECIFY_OLD_NULLABLE;
    @NotNull
    private static final FqName JSPECIFY_OLD_NULLNESS_UNKNOWN;
    @NotNull
    private static final FqName JSPECIFY_OLD_NULL_MARKED;
    @NotNull
    private static final FqName JSPECIFY_NULLABLE;
    @NotNull
    private static final FqName JSPECIFY_NULLNESS_UNKNOWN;
    @NotNull
    private static final FqName JSPECIFY_NULL_MARKED;
    @NotNull
    private static final FqName JSPECIFY_NON_NULL;
    @NotNull
    private static final List<FqName> NULLABLE_ANNOTATIONS;
    @NotNull
    private static final FqName JAVAX_NONNULL_ANNOTATION;
    @NotNull
    private static final FqName JAVAX_CHECKFORNULL_ANNOTATION;
    @NotNull
    private static final List<FqName> NOT_NULL_ANNOTATIONS;
    @NotNull
    private static final FqName COMPATQUAL_NULLABLE_ANNOTATION;
    @NotNull
    private static final FqName COMPATQUAL_NONNULL_ANNOTATION;
    @NotNull
    private static final FqName ANDROIDX_RECENTLY_NULLABLE_ANNOTATION;
    @NotNull
    private static final FqName ANDROIDX_RECENTLY_NON_NULL_ANNOTATION;
    @NotNull
    private static final Set<FqName> NULLABILITY_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> READ_ONLY_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> MUTABLE_ANNOTATIONS;
    @NotNull
    private static final Map<FqName, FqName> javaToKotlinNameMap;
    
    @NotNull
    public static final FqName getJSPECIFY_OLD_NULLABLE() {
        return JvmAnnotationNamesKt.JSPECIFY_OLD_NULLABLE;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_OLD_NULLNESS_UNKNOWN() {
        return JvmAnnotationNamesKt.JSPECIFY_OLD_NULLNESS_UNKNOWN;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_OLD_NULL_MARKED() {
        return JvmAnnotationNamesKt.JSPECIFY_OLD_NULL_MARKED;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_NULLABLE() {
        return JvmAnnotationNamesKt.JSPECIFY_NULLABLE;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_NULLNESS_UNKNOWN() {
        return JvmAnnotationNamesKt.JSPECIFY_NULLNESS_UNKNOWN;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_NULL_MARKED() {
        return JvmAnnotationNamesKt.JSPECIFY_NULL_MARKED;
    }
    
    @NotNull
    public static final FqName getJSPECIFY_NON_NULL() {
        return JvmAnnotationNamesKt.JSPECIFY_NON_NULL;
    }
    
    @NotNull
    public static final List<FqName> getNULLABLE_ANNOTATIONS() {
        return JvmAnnotationNamesKt.NULLABLE_ANNOTATIONS;
    }
    
    @NotNull
    public static final FqName getJAVAX_NONNULL_ANNOTATION() {
        return JvmAnnotationNamesKt.JAVAX_NONNULL_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getJAVAX_CHECKFORNULL_ANNOTATION() {
        return JvmAnnotationNamesKt.JAVAX_CHECKFORNULL_ANNOTATION;
    }
    
    @NotNull
    public static final List<FqName> getNOT_NULL_ANNOTATIONS() {
        return JvmAnnotationNamesKt.NOT_NULL_ANNOTATIONS;
    }
    
    @NotNull
    public static final FqName getCOMPATQUAL_NULLABLE_ANNOTATION() {
        return JvmAnnotationNamesKt.COMPATQUAL_NULLABLE_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getCOMPATQUAL_NONNULL_ANNOTATION() {
        return JvmAnnotationNamesKt.COMPATQUAL_NONNULL_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getANDROIDX_RECENTLY_NULLABLE_ANNOTATION() {
        return JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NULLABLE_ANNOTATION;
    }
    
    @NotNull
    public static final FqName getANDROIDX_RECENTLY_NON_NULL_ANNOTATION() {
        return JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NON_NULL_ANNOTATION;
    }
    
    @NotNull
    public static final Set<FqName> getREAD_ONLY_ANNOTATIONS() {
        return JvmAnnotationNamesKt.READ_ONLY_ANNOTATIONS;
    }
    
    @NotNull
    public static final Set<FqName> getMUTABLE_ANNOTATIONS() {
        return JvmAnnotationNamesKt.MUTABLE_ANNOTATIONS;
    }
    
    static {
        JSPECIFY_OLD_NULLABLE = new FqName("org.jspecify.nullness.Nullable");
        JSPECIFY_OLD_NULLNESS_UNKNOWN = new FqName("org.jspecify.nullness.NullnessUnspecified");
        JSPECIFY_OLD_NULL_MARKED = new FqName("org.jspecify.nullness.NullMarked");
        JSPECIFY_NULLABLE = new FqName("org.jspecify.annotations.Nullable");
        JSPECIFY_NULLNESS_UNKNOWN = new FqName("org.jspecify.annotations.NullnessUnspecified");
        JSPECIFY_NULL_MARKED = new FqName("org.jspecify.annotations.NullMarked");
        JSPECIFY_NON_NULL = new FqName("org.jspecify.annotations.NonNull");
        NULLABLE_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[] { JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION, new FqName("androidx.annotation.Nullable"), new FqName("android.support.annotation.Nullable"), new FqName("android.annotation.Nullable"), new FqName("com.android.annotations.Nullable"), new FqName("org.eclipse.jdt.annotation.Nullable"), new FqName("org.checkerframework.checker.nullness.qual.Nullable"), new FqName("javax.annotation.Nullable"), new FqName("javax.annotation.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"), new FqName("io.reactivex.annotations.Nullable"), new FqName("io.reactivex.rxjava3.annotations.Nullable") });
        JAVAX_NONNULL_ANNOTATION = new FqName("javax.annotation.Nonnull");
        JAVAX_CHECKFORNULL_ANNOTATION = new FqName("javax.annotation.CheckForNull");
        NOT_NULL_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[] { JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION, new FqName("edu.umd.cs.findbugs.annotations.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("android.support.annotation.NonNull"), new FqName("android.annotation.NonNull"), new FqName("com.android.annotations.NonNull"), new FqName("org.eclipse.jdt.annotation.NonNull"), new FqName("org.checkerframework.checker.nullness.qual.NonNull"), new FqName("lombok.NonNull"), new FqName("io.reactivex.annotations.NonNull"), new FqName("io.reactivex.rxjava3.annotations.NonNull") });
        COMPATQUAL_NULLABLE_ANNOTATION = new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl");
        COMPATQUAL_NONNULL_ANNOTATION = new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
        ANDROIDX_RECENTLY_NULLABLE_ANNOTATION = new FqName("androidx.annotation.RecentlyNullable");
        ANDROIDX_RECENTLY_NON_NULL_ANNOTATION = new FqName("androidx.annotation.RecentlyNonNull");
        NULLABILITY_ANNOTATIONS = SetsKt___SetsKt.plus((Set<? extends FqName>)SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends T>)SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set<? extends T>)new LinkedHashSet<Object>(), (Iterable<? extends T>)JvmAnnotationNamesKt.NULLABLE_ANNOTATIONS), (T)JvmAnnotationNamesKt.JAVAX_NONNULL_ANNOTATION), (Iterable<? extends T>)JvmAnnotationNamesKt.NOT_NULL_ANNOTATIONS), (T)JvmAnnotationNamesKt.COMPATQUAL_NULLABLE_ANNOTATION), (T)JvmAnnotationNamesKt.COMPATQUAL_NONNULL_ANNOTATION), (T)JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NULLABLE_ANNOTATION), (T)JvmAnnotationNamesKt.ANDROIDX_RECENTLY_NON_NULL_ANNOTATION), (T)JvmAnnotationNamesKt.JSPECIFY_OLD_NULLABLE), (T)JvmAnnotationNamesKt.JSPECIFY_OLD_NULL_MARKED), (T)JvmAnnotationNamesKt.JSPECIFY_NULLABLE), JvmAnnotationNamesKt.JSPECIFY_NULL_MARKED);
        READ_ONLY_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNames.JETBRAINS_READONLY_ANNOTATION, JvmAnnotationNames.READONLY_ANNOTATION });
        MUTABLE_ANNOTATIONS = SetsKt__SetsKt.setOf(new FqName[] { JvmAnnotationNames.JETBRAINS_MUTABLE_ANNOTATION, JvmAnnotationNames.MUTABLE_ANNOTATION });
        javaToKotlinNameMap = MapsKt__MapsKt.mapOf(TuplesKt.to(JvmAnnotationNames.TARGET_ANNOTATION, StandardNames.FqNames.target), TuplesKt.to(JvmAnnotationNames.RETENTION_ANNOTATION, StandardNames.FqNames.retention), TuplesKt.to(JvmAnnotationNames.DEPRECATED_ANNOTATION, StandardNames.FqNames.deprecated), TuplesKt.to(JvmAnnotationNames.DOCUMENTED_ANNOTATION, StandardNames.FqNames.mustBeDocumented));
    }
}
