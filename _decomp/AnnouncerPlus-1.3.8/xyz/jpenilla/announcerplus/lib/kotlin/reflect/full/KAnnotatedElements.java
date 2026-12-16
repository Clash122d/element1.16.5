// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import java.lang.reflect.Method;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalStdlibApi;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KAnnotatedElement;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\"\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b¢\u0006\u0002\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b\u001a*\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0007¨\u0006\u000b" }, d2 = { "findAnnotation", "T", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KAnnotatedElement;", "(Lkotlin/reflect/KAnnotatedElement;)Ljava/lang/annotation/Annotation;", "hasAnnotation", "", "findAnnotations", "", "klass", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@JvmName(name = "KAnnotatedElements")
@SourceDebugExtension({ "SMAP\nKAnnotatedElements.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KAnnotatedElements.kt\nkotlin/reflect/full/KAnnotatedElements\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n20#1:105\n295#2,2:103\n295#2,2:106\n295#2,2:108\n*S KotlinDebug\n*F\n+ 1 KAnnotatedElements.kt\nkotlin/reflect/full/KAnnotatedElements\n*L\n29#1:105\n20#1:103,2\n29#1:106,2\n62#1:108,2\n*E\n" })
public final class KAnnotatedElements
{
    @SinceKotlin(version = "1.7")
    @WasExperimental(markerClass = ExperimentalStdlibApi.class)
    @NotNull
    public static final <T extends Annotation> List<T> findAnnotations(@NotNull final KAnnotatedElement $this$findAnnotations, @NotNull final KClass<T> klass) {
        Intrinsics.checkNotNullParameter($this$findAnnotations, "<this>");
        Intrinsics.checkNotNullParameter(klass, "klass");
        final List filtered = CollectionsKt___CollectionsJvmKt.filterIsInstance($this$findAnnotations.getAnnotations(), (Class<Object>)JvmClassMappingKt.getJavaClass((KClass<R>)klass));
        if (!filtered.isEmpty()) {
            return filtered;
        }
        final Class containerClass = Java8RepeatableContainerLoader.INSTANCE.loadRepeatableContainer(JvmClassMappingKt.getJavaClass(klass));
        if (containerClass != null) {
            final Iterable $this$firstOrNull$iv = $this$findAnnotations.getAnnotations();
            final int $i$f$firstOrNull = 0;
            while (true) {
                for (final Object element$iv : $this$firstOrNull$iv) {
                    final Annotation it = (Annotation)element$iv;
                    final int n = 0;
                    if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it)), containerClass)) {
                        final Object o = element$iv;
                        final Annotation container = (Annotation)o;
                        if (container != null) {
                            final Method valueMethod = container.getClass().getMethod("value", (Class<?>[])new Class[0]);
                            final Object invoke = valueMethod.invoke(container, new Object[0]);
                            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.full.KAnnotatedElements.findAnnotations>");
                            return ArraysKt___ArraysJvmKt.asList((T[])invoke);
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                }
                final Object o = null;
                continue;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
