// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KTypeImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClassifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\"\"\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001c\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\t" }, d2 = { "jvmErasure", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "getJvmErasure$annotations", "(Lkotlin/reflect/KType;)V", "getJvmErasure", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClassifier;", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KClass;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@JvmName(name = "KTypesJvm")
@SourceDebugExtension({ "SMAP\nKTypesJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypesJvm.kt\nkotlin/reflect/jvm/KTypesJvm\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n295#2,2:53\n*S KotlinDebug\n*F\n+ 1 KTypesJvm.kt\nkotlin/reflect/jvm/KTypesJvm\n*L\n44#1:53,2\n*E\n" })
public final class KTypesJvm
{
    @NotNull
    public static final KClass<?> getJvmErasure(@NotNull final KType $this$jvmErasure) {
        Intrinsics.checkNotNullParameter($this$jvmErasure, "<this>");
        final KClassifier classifier = $this$jvmErasure.getClassifier();
        if (classifier != null) {
            final KClass<?> jvmErasure = getJvmErasure(classifier);
            if (jvmErasure != null) {
                return jvmErasure;
            }
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + $this$jvmErasure);
    }
    
    @NotNull
    public static final KClass<?> getJvmErasure(@NotNull final KClassifier $this$jvmErasure) {
        Intrinsics.checkNotNullParameter($this$jvmErasure, "<this>");
        KClass<?> kClass;
        if ($this$jvmErasure instanceof KClass) {
            kClass = (KClass)$this$jvmErasure;
        }
        else {
            if ($this$jvmErasure instanceof KTypeParameter) {
                final List bounds = ((KTypeParameter)$this$jvmErasure).getUpperBounds();
                final Iterable $this$firstOrNull$iv = bounds;
                final int $i$f$firstOrNull = 0;
                while (true) {
                    for (final Object element$iv : $this$firstOrNull$iv) {
                        final KType it = (KType)element$iv;
                        final int n = 0;
                        Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
                        final ClassifierDescriptor declarationDescriptor = ((KTypeImpl)it).getType().getConstructor().getDeclarationDescriptor();
                        final ClassDescriptor classDescriptor = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
                        if (classDescriptor != null && classDescriptor.getKind() != ClassKind.INTERFACE && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
                            final Object o = element$iv;
                            KType kType;
                            if ((kType = (KType)o) == null) {
                                kType = CollectionsKt___CollectionsKt.firstOrNull((List<? extends KType>)bounds);
                            }
                            final KType $this$jvmErasure2;
                            final KType representativeBound = $this$jvmErasure2 = kType;
                            if ($this$jvmErasure2 == null || (kClass = getJvmErasure($this$jvmErasure2)) == null) {
                                kClass = Reflection.getOrCreateKotlinClass(Object.class);
                                return kClass;
                            }
                            return kClass;
                        }
                    }
                    final Object o = null;
                    continue;
                }
            }
            throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + $this$jvmErasure);
        }
        return kClass;
    }
}
