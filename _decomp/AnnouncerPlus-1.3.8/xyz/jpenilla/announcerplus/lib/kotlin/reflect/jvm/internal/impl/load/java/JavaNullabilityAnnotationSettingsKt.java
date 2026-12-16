// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinVersion;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJavaNullabilityAnnotationSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaNullabilityAnnotationSettings.kt\norg/jetbrains/kotlin/load/java/JavaNullabilityAnnotationSettingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n" })
public final class JavaNullabilityAnnotationSettingsKt
{
    @NotNull
    private static final FqName JSPECIFY_OLD_ANNOTATIONS_PACKAGE;
    @NotNull
    private static final FqName JSPECIFY_ANNOTATIONS_PACKAGE;
    @NotNull
    private static final FqName RXJAVA3_ANNOTATIONS_PACKAGE;
    @NotNull
    private static final FqName CHECKER_FRAMEWORK_COMPATQUAL_ANNOTATIONS_PACKAGE;
    @NotNull
    private static final String RXJAVA3_ANNOTATIONS_PACKAGE_NAME;
    @NotNull
    private static final FqName[] RXJAVA3_ANNOTATIONS;
    @NotNull
    private static final NullabilityAnnotationStates<JavaNullabilityAnnotationsStatus> NULLABILITY_ANNOTATION_SETTINGS;
    @NotNull
    private static final JavaNullabilityAnnotationsStatus JSR_305_DEFAULT_SETTINGS;
    
    @NotNull
    public static final FqName getJSPECIFY_ANNOTATIONS_PACKAGE() {
        return JavaNullabilityAnnotationSettingsKt.JSPECIFY_ANNOTATIONS_PACKAGE;
    }
    
    @NotNull
    public static final FqName[] getRXJAVA3_ANNOTATIONS() {
        return JavaNullabilityAnnotationSettingsKt.RXJAVA3_ANNOTATIONS;
    }
    
    @NotNull
    public static final Jsr305Settings getDefaultJsr305Settings(@NotNull final KotlinVersion configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        final ReportLevel globalReportLevel = (JavaNullabilityAnnotationSettingsKt.JSR_305_DEFAULT_SETTINGS.getSinceVersion() != null && JavaNullabilityAnnotationSettingsKt.JSR_305_DEFAULT_SETTINGS.getSinceVersion().compareTo(configuredKotlinVersion) <= 0) ? JavaNullabilityAnnotationSettingsKt.JSR_305_DEFAULT_SETTINGS.getReportLevelAfter() : JavaNullabilityAnnotationSettingsKt.JSR_305_DEFAULT_SETTINGS.getReportLevelBefore();
        final ReportLevel migrationLevel = getDefaultMigrationJsr305ReportLevelForGivenGlobal(globalReportLevel);
        return new Jsr305Settings(globalReportLevel, migrationLevel, null, 4, null);
    }
    
    @Nullable
    public static final ReportLevel getDefaultMigrationJsr305ReportLevelForGivenGlobal(@NotNull final ReportLevel globalReportLevel) {
        Intrinsics.checkNotNullParameter(globalReportLevel, "globalReportLevel");
        return (globalReportLevel == ReportLevel.WARN) ? null : globalReportLevel;
    }
    
    @NotNull
    public static final ReportLevel getDefaultReportLevelForAnnotation(@NotNull final FqName annotationFqName) {
        Intrinsics.checkNotNullParameter(annotationFqName, "annotationFqName");
        return getReportLevelForAnnotation$default(annotationFqName, NullabilityAnnotationStates.Companion.getEMPTY(), null, 4, null);
    }
    
    @NotNull
    public static final ReportLevel getReportLevelForAnnotation(@NotNull final FqName annotation, @NotNull final NullabilityAnnotationStates<? extends ReportLevel> configuredReportLevels, @NotNull final KotlinVersion configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(configuredReportLevels, "configuredReportLevels");
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        final ReportLevel reportLevel = (ReportLevel)configuredReportLevels.get(annotation);
        if (reportLevel != null) {
            final ReportLevel it = reportLevel;
            final int n = 0;
            return it;
        }
        final JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = JavaNullabilityAnnotationSettingsKt.NULLABILITY_ANNOTATION_SETTINGS.get(annotation);
        if (javaNullabilityAnnotationsStatus == null) {
            return ReportLevel.IGNORE;
        }
        final JavaNullabilityAnnotationsStatus defaultStatus = javaNullabilityAnnotationsStatus;
        return (defaultStatus.getSinceVersion() != null && defaultStatus.getSinceVersion().compareTo(configuredKotlinVersion) <= 0) ? defaultStatus.getReportLevelAfter() : defaultStatus.getReportLevelBefore();
    }
    
    public static /* synthetic */ ReportLevel getReportLevelForAnnotation$default(final FqName annotation, final NullabilityAnnotationStates configuredReportLevels, KotlinVersion configuredKotlinVersion, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            configuredKotlinVersion = new KotlinVersion(1, 7, 20);
        }
        return getReportLevelForAnnotation(annotation, configuredReportLevels, configuredKotlinVersion);
    }
    
    static {
        JSPECIFY_OLD_ANNOTATIONS_PACKAGE = new FqName("org.jspecify.nullness");
        JSPECIFY_ANNOTATIONS_PACKAGE = new FqName("org.jspecify.annotations");
        RXJAVA3_ANNOTATIONS_PACKAGE = new FqName("io.reactivex.rxjava3.annotations");
        CHECKER_FRAMEWORK_COMPATQUAL_ANNOTATIONS_PACKAGE = new FqName("org.checkerframework.checker.nullness.compatqual");
        final String string = JavaNullabilityAnnotationSettingsKt.RXJAVA3_ANNOTATIONS_PACKAGE.asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        RXJAVA3_ANNOTATIONS_PACKAGE_NAME = string;
        RXJAVA3_ANNOTATIONS = new FqName[] { new FqName(JavaNullabilityAnnotationSettingsKt.RXJAVA3_ANNOTATIONS_PACKAGE_NAME + ".Nullable"), new FqName(JavaNullabilityAnnotationSettingsKt.RXJAVA3_ANNOTATIONS_PACKAGE_NAME + ".NonNull") };
        NULLABILITY_ANNOTATION_SETTINGS = new NullabilityAnnotationStatesImpl<JavaNullabilityAnnotationsStatus>(MapsKt__MapsKt.mapOf(TuplesKt.to(new FqName("org.jetbrains.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("androidx.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("android.support.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("android.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("com.android.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("org.eclipse.jdt.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("org.checkerframework.checker.nullness.qual"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(JavaNullabilityAnnotationSettingsKt.CHECKER_FRAMEWORK_COMPATQUAL_ANNOTATIONS_PACKAGE, JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("javax.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("edu.umd.cs.findbugs.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("io.reactivex.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("androidx.annotation.RecentlyNullable"), new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, null, null, 4, null)), TuplesKt.to(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, null, null, 4, null)), TuplesKt.to(new FqName("lombok"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(JavaNullabilityAnnotationSettingsKt.JSPECIFY_OLD_ANNOTATIONS_PACKAGE, new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, new KotlinVersion(2, 1), ReportLevel.STRICT)), TuplesKt.to(JavaNullabilityAnnotationSettingsKt.JSPECIFY_ANNOTATIONS_PACKAGE, new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, new KotlinVersion(2, 1), ReportLevel.STRICT)), TuplesKt.to(JavaNullabilityAnnotationSettingsKt.RXJAVA3_ANNOTATIONS_PACKAGE, new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, new KotlinVersion(1, 8), ReportLevel.STRICT))));
        JSR_305_DEFAULT_SETTINGS = new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, null, null, 4, null);
    }
}
