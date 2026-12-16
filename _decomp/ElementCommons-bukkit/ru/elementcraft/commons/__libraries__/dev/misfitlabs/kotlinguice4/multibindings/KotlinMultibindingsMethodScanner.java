// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MapKey;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KAnnotatedElement;
import java.lang.reflect.Member;
import kotlin.NoWhenBranchMatchedException;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.ProvidesIntoOptional;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.ProvidesIntoMap;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.ProvidesIntoSet;
import java.lang.annotation.Annotation;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ModuleAnnotatedMethodScanner;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J:\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMultibindingsMethodScanner;", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/ModuleAnnotatedMethodScanner;", "()V", "annotationClasses", "", "Ljava/lang/Class;", "", "findMapKeyAnnotation", "method", "Ljava/lang/reflect/Method;", "prepareMethod", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "T", "binder", "Lru/elementcraft/commons/__libraries__/com/google/inject/Binder;", "annotation", "key", "injectionPoint", "Lru/elementcraft/commons/__libraries__/com/google/inject/spi/InjectionPoint;", "Companion", "kotlin-guice" })
final class KotlinMultibindingsMethodScanner extends ModuleAnnotatedMethodScanner
{
    @NotNull
    private static final Lazy INSTANCE$delegate;
    @NotNull
    public static final Companion Companion;
    
    @NotNull
    @Override
    public Set<? extends Class<? extends Annotation>> annotationClasses() {
        final ImmutableSet<Class<ProvidesIntoSet>> of = ImmutableSet.of(ProvidesIntoSet.class, (Class<ProvidesIntoSet>)ProvidesIntoMap.class, (Class<ProvidesIntoSet>)ProvidesIntoOptional.class);
        Intrinsics.checkNotNullExpressionValue(of, "ImmutableSet.of(\n       \u2026IntoOptional::class.java)");
        return of;
    }
    
    @NotNull
    @Override
    public <T> Key<T> prepareMethod(@NotNull final Binder binder, @NotNull final Annotation annotation, @NotNull final Key<T> key, @NotNull final InjectionPoint injectionPoint) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(injectionPoint, "injectionPoint");
        final Member member = injectionPoint.getMember();
        if (member == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Method");
        }
        final Method method = (Method)member;
        final Annotation mapKeyAnnotation = this.findMapKeyAnnotation(method);
        if (annotation instanceof ProvidesIntoSet) {
            return KotlinMultibinder.Companion.newRealSetBinder(binder, key).getKeyForNewItem();
        }
        if (annotation instanceof ProvidesIntoMap) {
            if (mapKeyAnnotation == null) {
                return key;
            }
            final TypeAndValue typeAndValueOfMapKey = MapKeys.typeAndValueOfMapKey(mapKeyAnnotation);
            Intrinsics.checkNotNullExpressionValue(typeAndValueOfMapKey, "MapKeys\n                \u2026fMapKey(mapKeyAnnotation)");
            final TypeAndValue typeAndValue = typeAndValueOfMapKey;
            final TypeLiteral keyType = typeAndValue.getType();
            return KotlinMapBinder.Companion.newRealMapBinder$kotlin_guice(binder, (TypeLiteral<Object>)keyType, key).getKeyForNewValue(typeAndValue.getValue());
        }
        else {
            if (annotation instanceof ProvidesIntoOptional) {
                return switch (KotlinMultibindingsMethodScanner$WhenMappings.$EnumSwitchMapping$0[((ProvidesIntoOptional)annotation).value().ordinal()]) {
                    case 1 -> KotlinOptionalBinder.Companion.newRealOptionalBinder(binder, key).getKeyForDefaultBinding();
                    case 2 -> KotlinOptionalBinder.Companion.newRealOptionalBinder(binder, key).getKeyForActualBinding();
                    default -> throw new NoWhenBranchMatchedException();
                };
            }
            throw new IllegalStateException("Invalid annotation: " + annotation);
        }
    }
    
    private final Annotation findMapKeyAnnotation(final Method method) {
        Annotation foundAnnotation = null;
        final Annotation[] annotations = method.getAnnotations();
        final int length = annotations.length;
        int i = 0;
    Label_0019:
        while (i < length) {
            final Annotation annotation = annotations[i];
            final KAnnotatedElement $this$findAnnotation$iv = JvmClassMappingKt.getAnnotationClass(annotation);
            final int $i$f$findAnnotation = 0;
            final Iterable $this$firstOrNull$iv$iv = $this$findAnnotation$iv.getAnnotations();
            final int $i$f$firstOrNull = 0;
            while (true) {
                for (final Object element$iv$iv : $this$firstOrNull$iv$iv) {
                    final Annotation it$iv = (Annotation)element$iv$iv;
                    final int n = 0;
                    if (it$iv instanceof MapKey) {
                        final Object o = element$iv$iv;
                        final MapKey mapKey = (MapKey)o;
                        if (mapKey != null) {
                            if (foundAnnotation != null) {
                                return null;
                            }
                            if (mapKey.unwrapValue()) {
                                try {
                                    final Method declaredMethod;
                                    final Method valueMethod = declaredMethod = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation)).getDeclaredMethod("value", (Class<?>[])new Class[0]);
                                    Intrinsics.checkNotNullExpressionValue(declaredMethod, "valueMethod");
                                    final Class<?> returnType = declaredMethod.getReturnType();
                                    Intrinsics.checkNotNullExpressionValue(returnType, "valueMethod.returnType");
                                    if (returnType.isArray()) {
                                        return null;
                                    }
                                }
                                catch (final NoSuchMethodException invalid) {
                                    return null;
                                }
                            }
                            foundAnnotation = annotation;
                        }
                        ++i;
                        continue Label_0019;
                    }
                }
                final Object o = null;
                continue;
            }
        }
        return foundAnnotation;
    }
    
    public KotlinMultibindingsMethodScanner() {
    }
    
    static {
        Companion = new Companion(null);
        INSTANCE$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)KotlinMultibindingsMethodScanner$Companion$INSTANCE.KotlinMultibindingsMethodScanner$Companion$INSTANCE$2.INSTANCE);
    }
    
    public static final /* synthetic */ Lazy access$getINSTANCE$cp() {
        return KotlinMultibindingsMethodScanner.INSTANCE$delegate;
    }
    
    @Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMultibindingsMethodScanner$Companion;", "", "()V", "INSTANCE", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMultibindingsMethodScanner;", "getINSTANCE", "()Ldev/misfitlabs/kotlinguice4/multibindings/KotlinMultibindingsMethodScanner;", "INSTANCE$delegate", "Lkotlin/Lazy;", "kotlin-guice" })
    public static final class Companion
    {
        @NotNull
        public final KotlinMultibindingsMethodScanner getINSTANCE() {
            final Lazy access$getINSTANCE$cp = KotlinMultibindingsMethodScanner.access$getINSTANCE$cp();
            final Companion companion = KotlinMultibindingsMethodScanner.Companion;
            return (KotlinMultibindingsMethodScanner)access$getINSTANCE$cp.getValue();
        }
        
        private Companion() {
        }
    }
}
