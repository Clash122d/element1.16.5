// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public final class JavaAnnotationMapper
{
    @NotNull
    public static final JavaAnnotationMapper INSTANCE;
    @NotNull
    private static final Name DEPRECATED_ANNOTATION_MESSAGE;
    @NotNull
    private static final Name TARGET_ANNOTATION_ALLOWED_TARGETS;
    @NotNull
    private static final Name RETENTION_ANNOTATION_VALUE;
    @NotNull
    private static final Map<FqName, FqName> kotlinToJavaNameMap;
    
    private JavaAnnotationMapper() {
    }
    
    @NotNull
    public final Name getDEPRECATED_ANNOTATION_MESSAGE$descriptors_jvm() {
        return JavaAnnotationMapper.DEPRECATED_ANNOTATION_MESSAGE;
    }
    
    @NotNull
    public final Name getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm() {
        return JavaAnnotationMapper.TARGET_ANNOTATION_ALLOWED_TARGETS;
    }
    
    @NotNull
    public final Name getRETENTION_ANNOTATION_VALUE$descriptors_jvm() {
        return JavaAnnotationMapper.RETENTION_ANNOTATION_VALUE;
    }
    
    @Nullable
    public final AnnotationDescriptor mapOrResolveJavaAnnotation(@NotNull final JavaAnnotation annotation, @NotNull final LazyJavaResolverContext c, final boolean isFreshlySupportedAnnotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c, "c");
        final ClassId classId2;
        final ClassId classId = classId2 = annotation.getClassId();
        final ClassId.Companion companion = ClassId.Companion;
        final FqName target_ANNOTATION = JvmAnnotationNames.TARGET_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(target_ANNOTATION, "TARGET_ANNOTATION");
        AnnotationDescriptor annotationDescriptor;
        if (Intrinsics.areEqual(classId2, companion.topLevel(target_ANNOTATION))) {
            annotationDescriptor = new JavaTargetAnnotationDescriptor(annotation, c);
        }
        else {
            final ClassId first = classId;
            final ClassId.Companion companion2 = ClassId.Companion;
            final FqName retention_ANNOTATION = JvmAnnotationNames.RETENTION_ANNOTATION;
            Intrinsics.checkNotNullExpressionValue(retention_ANNOTATION, "RETENTION_ANNOTATION");
            if (Intrinsics.areEqual(first, companion2.topLevel(retention_ANNOTATION))) {
                annotationDescriptor = new JavaRetentionAnnotationDescriptor(annotation, c);
            }
            else {
                final ClassId first2 = classId;
                final ClassId.Companion companion3 = ClassId.Companion;
                final FqName documented_ANNOTATION = JvmAnnotationNames.DOCUMENTED_ANNOTATION;
                Intrinsics.checkNotNullExpressionValue(documented_ANNOTATION, "DOCUMENTED_ANNOTATION");
                if (Intrinsics.areEqual(first2, companion3.topLevel(documented_ANNOTATION))) {
                    annotationDescriptor = new JavaAnnotationDescriptor(c, annotation, StandardNames.FqNames.mustBeDocumented);
                }
                else {
                    final ClassId first3 = classId;
                    final ClassId.Companion companion4 = ClassId.Companion;
                    final FqName deprecated_ANNOTATION = JvmAnnotationNames.DEPRECATED_ANNOTATION;
                    Intrinsics.checkNotNullExpressionValue(deprecated_ANNOTATION, "DEPRECATED_ANNOTATION");
                    annotationDescriptor = (Intrinsics.areEqual(first3, companion4.topLevel(deprecated_ANNOTATION)) ? null : ((AnnotationDescriptor)new LazyJavaAnnotationDescriptor(c, annotation, isFreshlySupportedAnnotation)));
                }
            }
        }
        return annotationDescriptor;
    }
    
    public static /* synthetic */ AnnotationDescriptor mapOrResolveJavaAnnotation$default(final JavaAnnotationMapper javaAnnotationMapper, final JavaAnnotation annotation, final LazyJavaResolverContext c, boolean isFreshlySupportedAnnotation, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            isFreshlySupportedAnnotation = false;
        }
        return javaAnnotationMapper.mapOrResolveJavaAnnotation(annotation, c, isFreshlySupportedAnnotation);
    }
    
    @Nullable
    public final AnnotationDescriptor findMappedJavaAnnotation(@NotNull final FqName kotlinName, @NotNull final JavaAnnotationOwner annotationOwner, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkNotNullParameter(kotlinName, "xyz.jpenilla.announcerplus.lib.kotlinName");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        Intrinsics.checkNotNullParameter(c, "c");
        if (Intrinsics.areEqual(kotlinName, StandardNames.FqNames.deprecated)) {
            final FqName deprecated_ANNOTATION = JvmAnnotationNames.DEPRECATED_ANNOTATION;
            Intrinsics.checkNotNullExpressionValue(deprecated_ANNOTATION, "DEPRECATED_ANNOTATION");
            final JavaAnnotation javaAnnotation = annotationOwner.findAnnotation(deprecated_ANNOTATION);
            if (javaAnnotation != null || annotationOwner.isDeprecatedInJavaDoc()) {
                return new JavaDeprecatedAnnotationDescriptor(javaAnnotation, c);
            }
        }
        final FqName fqName = JavaAnnotationMapper.kotlinToJavaNameMap.get(kotlinName);
        AnnotationDescriptor mapOrResolveJavaAnnotation$default;
        if (fqName != null) {
            final FqName javaName = fqName;
            final int n = 0;
            final JavaAnnotation annotation2 = annotationOwner.findAnnotation(javaName);
            if (annotation2 != null) {
                final JavaAnnotation annotation = annotation2;
                final int n2 = 0;
                mapOrResolveJavaAnnotation$default = mapOrResolveJavaAnnotation$default(JavaAnnotationMapper.INSTANCE, annotation, c, false, 4, null);
            }
            else {
                mapOrResolveJavaAnnotation$default = null;
            }
        }
        else {
            mapOrResolveJavaAnnotation$default = null;
        }
        return mapOrResolveJavaAnnotation$default;
    }
    
    static {
        INSTANCE = new JavaAnnotationMapper();
        final Name identifier = Name.identifier("message");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        DEPRECATED_ANNOTATION_MESSAGE = identifier;
        final Name identifier2 = Name.identifier("allowedTargets");
        Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
        TARGET_ANNOTATION_ALLOWED_TARGETS = identifier2;
        final Name identifier3 = Name.identifier("value");
        Intrinsics.checkNotNullExpressionValue(identifier3, "identifier(...)");
        RETENTION_ANNOTATION_VALUE = identifier3;
        kotlinToJavaNameMap = MapsKt__MapsKt.mapOf(TuplesKt.to(StandardNames.FqNames.target, JvmAnnotationNames.TARGET_ANNOTATION), TuplesKt.to(StandardNames.FqNames.retention, JvmAnnotationNames.RETENTION_ANNOTATION), TuplesKt.to(StandardNames.FqNames.mustBeDocumented, JvmAnnotationNames.DOCUMENTED_ANNOTATION));
    }
}
