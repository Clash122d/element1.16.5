// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.instance;

import xyz.jpenilla.announcerplus.lib.org.koin.core.error.NoBeanDefFoundException;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTimeTools;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.org.koin.ext.KClassExtKt;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Level;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinReflectAPI;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000,\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\f\u001a1\u0010\r\u001a\u0002H\u000e\"\b\b\u0000\u0010\u000e*\u00020\u0001*\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\u0012\u001a(\u0010\r\u001a\u0002H\u000e\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u0001*\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u000bH\u0087\b¢\u0006\u0002\u0010\u0014¨\u0006\u0015" }, d2 = { "createInstance", "", "args", "", "constructor", "Ljava/lang/reflect/Constructor;", "([Ljava/lang/Object;Ljava/lang/reflect/Constructor;)Ljava/lang/Object;", "getArguments", "scope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "parameters", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "(Ljava/lang/reflect/Constructor;Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)[Ljava/lang/Object;", "newInstance", "T", "kClass", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "params", "(Lorg/koin/core/scope/Scope;Lkotlin/reflect/KClass;Lorg/koin/core/parameter/ParametersHolder;)Ljava/lang/Object;", "defParams", "(Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)Ljava/lang/Object;", "koin-core" })
@SourceDebugExtension({ "SMAP\nInstanceBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstanceBuilder.kt\norg/koin/core/instance/InstanceBuilderKt\n+ 2 Measure.kt\norg/koin/core/time/MeasureKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,84:1\n42#2,9:85\n42#2,9:94\n26#3:103\n*S KotlinDebug\n*F\n+ 1 InstanceBuilder.kt\norg/koin/core/instance/InstanceBuilderKt\n*L\n38#1:85,9\n48#1:94,9\n73#1:103\n*E\n" })
public final class InstanceBuilderKt
{
    @KoinReflectAPI
    @Deprecated(message = "Koin Reflection API is deprecated")
    @NotNull
    @java.lang.Deprecated
    public static final <T> T newInstance(@NotNull final Scope $this$newInstance, @NotNull final KClass<T> kClass, @NotNull final ParametersHolder params) {
        Intrinsics.checkNotNullParameter($this$newInstance, "<this>");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(params, "params");
        Object instance = null;
        if ($this$newInstance.getLogger().getLevel() == Level.DEBUG) {
            $this$newInstance.getLogger().debug("|- creating new instance - " + KClassExtKt.getFullName(kClass));
        }
        final Constructor<?>[] constructors = JvmClassMappingKt.getJavaClass(kClass).getConstructors();
        Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
        final Constructor constructor2 = ArraysKt___ArraysKt.firstOrNull(constructors);
        if (constructor2 == null) {
            throw new IllegalStateException(("No constructor found for class '" + KClassExtKt.getFullName(kClass) + '\'').toString());
        }
        final Constructor constructor = constructor2;
        Object[] arguments;
        if ($this$newInstance.getLogger().getLevel() == Level.DEBUG) {
            final int $i$f$measureDurationForResult = 0;
            final int $i$f$measureTimedValue = 0;
            final long start$iv$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final int n = 0;
            final Object value$iv$iv = getArguments(constructor, $this$newInstance, params);
            final long stop$iv$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final Pair pair = new Pair((A)value$iv$iv, (B)((stop$iv$iv - start$iv$iv) / 1000000.0));
            final Object value$iv = pair.component1();
            final double duration$iv = ((Number)pair.component2()).doubleValue();
            final Pair pair2 = new Pair((A)value$iv, (B)duration$iv);
            final Object[] _args = (Object[])pair2.component1();
            final double duration = ((Number)pair2.component2()).doubleValue();
            $this$newInstance.getLogger().debug("|- got arguments in " + duration + " ms");
            arguments = _args;
        }
        else {
            arguments = getArguments(constructor, $this$newInstance, params);
        }
        final Object[] args = arguments;
        Object instance2;
        if ($this$newInstance.getLogger().getLevel() == Level.DEBUG) {
            final int $i$f$measureDurationForResult = 0;
            final int $i$f$measureTimedValue = 0;
            final long start$iv$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final int n2 = 0;
            final Object value$iv$iv2 = createInstance(args, constructor);
            final long stop$iv$iv2 = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final Pair pair3 = new Pair(value$iv$iv2, (stop$iv$iv2 - start$iv$iv) / 1000000.0);
            final Object value$iv = pair3.component1();
            final double duration$iv = ((Number)pair3.component2()).doubleValue();
            final Pair pair4 = new Pair(value$iv, duration$iv);
            final Object _instance = pair4.component1();
            final double duration = ((Number)pair4.component2()).doubleValue();
            $this$newInstance.getLogger().debug("|- created instance in " + duration + " ms");
            instance2 = _instance;
        }
        else {
            instance2 = createInstance(args, constructor);
        }
        instance = instance2;
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type T of org.koin.core.instance.InstanceBuilderKt.newInstance");
        return (T)instance;
    }
    
    private static final Object createInstance(final Object[] args, final Constructor<?> constructor) {
        final Object object = (args.length == 0) ? constructor.newInstance(new Object[0]) : constructor.newInstance(Arrays.copyOf(args, args.length));
        Intrinsics.checkNotNull(object);
        return object;
    }
    
    private static final Object[] getArguments(final Constructor<?> constructor, final Scope scope, final ParametersHolder parameters) {
        final int length = constructor.getParameterTypes().length;
        Object[] array;
        if (length == 0) {
            final int $i$f$emptyArray = 0;
            array = new Object[0];
        }
        else {
            int j = 0;
            final Object[] array2 = new Object[length];
            while (j < length) {
                array2[j] = Unit.INSTANCE;
                ++j;
            }
            final Object[] result = array2;
            for (int i = 0; i < length; ++i) {
                final Class p = constructor.getParameterTypes()[i];
                Intrinsics.checkNotNull(p);
                final KClass parameterClass = JvmClassMappingKt.getKotlinClass((Class<Object>)p);
                final Object[] array3 = result;
                final int n = i;
                Object o;
                if ((o = scope.getOrNull(parameterClass, null, (Function0<? extends ParametersHolder>)new InstanceBuilderKt$getArguments.InstanceBuilderKt$getArguments$1(parameters))) == null && (o = parameters.getOrNull(parameterClass)) == null) {
                    throw new NoBeanDefFoundException("No definition found for class '" + parameterClass + '\'');
                }
                array3[n] = o;
            }
            array = result;
        }
        return array;
    }
}
