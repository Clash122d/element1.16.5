// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.Polymorphic;
import kotlinx.serialization.Serializable;
import java.lang.reflect.Field;
import kotlinx.serialization.PolymorphicSerializer;
import java.util.Arrays;
import kotlinx.serialization.SerializationException;
import kotlin.KotlinNothingValueException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.KSerializer;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000N\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a&\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080\b¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\u0000\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0080\b\u001a\u001c\u0010\b\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\nH\u0000\u001a$\u0010\u000b\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\nH\u0000\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0002\"\b\b\u0000\u0010\u0001*\u00020\t\"\n\b\u0001\u0010\u000e*\u0004\u0018\u0001H\u0001*\u0012\u0012\u0004\u0012\u0002H\u000e0\u0010j\b\u0012\u0004\u0012\u0002H\u000e`\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00010\nH\u0000¢\u0006\u0002\u0010\u0012\u001a\u0010\u0010\u0013\u001a\u00020\u0014*\u0006\u0012\u0002\b\u00030\nH\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u0014*\u0006\u0012\u0002\b\u00030\u0016H\u0000\u001aM\u0010\u0017\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\n2\"\u0010\u0018\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f0\u0002\"\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0000¢\u0006\u0002\u0010\u0019\u001aM\u0010\u0017\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\u00162\"\u0010\u0018\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f0\u0002\"\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0000¢\u0006\u0002\u0010\u001a\u001aM\u0010\u001b\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\u00162\"\u0010\u0018\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f0\u0002\"\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0002¢\u0006\u0002\u0010\u001a\u001a\u001e\u0010\u001c\u001a\u0004\u0018\u00010\t\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\u0016H\u0002\u001a\u001c\u0010\u001d\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\u0016H\u0002\u001a\u001c\u0010\u001e\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\u0016H\u0002\u001aO\u0010\u001f\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u00162\"\u0010\u0018\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f0\u0002\"\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0002¢\u0006\u0002\u0010\u001a\u001aK\u0010!\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t2\u0006\u0010\"\u001a\u00020\t2\"\u0010\u0018\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f0\u0002\"\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0002¢\u0006\u0002\u0010#\u001a\u001a\u0010$\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010%\u001a\u00020&H\u0002\u001a\"\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\u0016H\u0002\u001a$\u0010(\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\f\"\b\b\u0000\u0010\u0001*\u00020\t*\b\u0012\u0004\u0012\u0002H\u00010\u0016H\u0002\u001a\u0016\u0010)\u001a\u00020\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\nH\u0000¨\u0006+" }, d2 = { "getChecked", "T", "", "index", "", "([Ljava/lang/Object;I)Ljava/lang/Object;", "", "", "isInterface", "", "Lkotlin/reflect/KClass;", "compiledSerializerImpl", "Lkotlinx/serialization/KSerializer;", "toNativeArrayImpl", "E", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "eClass", "(Ljava/util/ArrayList;Lkotlin/reflect/KClass;)[Ljava/lang/Object;", "platformSpecificSerializerNotRegistered", "", "serializerNotRegistered", "Ljava/lang/Class;", "constructSerializerForGivenTypeArgs", "args", "(Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "(Ljava/lang/Class;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "findInNamedCompanion", "findNamedCompanionByAnnotation", "isNotAnnotated", "isPolymorphicSerializer", "invokeSerializerOnDefaultCompanion", "jClass", "invokeSerializerOnCompanion", "companion", "(Ljava/lang/Object;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "companionOrNull", "companionName", "", "createEnumSerializer", "findObjectSerializer", "isReferenceArray", "rootClass", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,161:1\n1#2:162\n3170#3,11:163\n1310#3,2:174\n3170#3,11:176\n3170#3,11:187\n*S KotlinDebug\n*F\n+ 1 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n*L\n70#1:163,11\n78#1:174,2\n148#1:176,11\n153#1:187,11\n*E\n" })
public final class PlatformKt
{
    public static final <T> T getChecked(@NotNull final T[] $this$getChecked, final int index) {
        Intrinsics.checkNotNullParameter($this$getChecked, "<this>");
        final int $i$f$getChecked = 0;
        return $this$getChecked[index];
    }
    
    public static final boolean getChecked(@NotNull final boolean[] $this$getChecked, final int index) {
        Intrinsics.checkNotNullParameter($this$getChecked, "<this>");
        final int $i$f$getChecked = 0;
        return $this$getChecked[index];
    }
    
    public static final <T> boolean isInterface(@NotNull final KClass<T> $this$isInterface) {
        Intrinsics.checkNotNullParameter($this$isInterface, "<this>");
        return JvmClassMappingKt.getJavaClass($this$isInterface).isInterface();
    }
    
    @Nullable
    public static final <T> KSerializer<T> compiledSerializerImpl(@NotNull final KClass<T> $this$compiledSerializerImpl) {
        Intrinsics.checkNotNullParameter($this$compiledSerializerImpl, "<this>");
        return constructSerializerForGivenTypeArgs($this$compiledSerializerImpl, (KSerializer<Object>[])new KSerializer[0]);
    }
    
    @NotNull
    public static final <T, E extends T> E[] toNativeArrayImpl(@NotNull final ArrayList<E> $this$toNativeArrayImpl, @NotNull final KClass<T> eClass) {
        Intrinsics.checkNotNullParameter($this$toNativeArrayImpl, "<this>");
        Intrinsics.checkNotNullParameter(eClass, "eClass");
        final Object instance = Array.newInstance(JvmClassMappingKt.getJavaClass(eClass), $this$toNativeArrayImpl.size());
        Intrinsics.checkNotNull(instance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        final E[] array = $this$toNativeArrayImpl.toArray((E[])instance);
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        return array;
    }
    
    @NotNull
    public static final Void platformSpecificSerializerNotRegistered(@NotNull final KClass<?> $this$platformSpecificSerializerNotRegistered) {
        Intrinsics.checkNotNullParameter($this$platformSpecificSerializerNotRegistered, "<this>");
        Platform_commonKt.serializerNotRegistered($this$platformSpecificSerializerNotRegistered);
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    public static final Void serializerNotRegistered(@NotNull final Class<?> $this$serializerNotRegistered) {
        Intrinsics.checkNotNullParameter($this$serializerNotRegistered, "<this>");
        throw new SerializationException(Platform_commonKt.notRegisteredMessage(JvmClassMappingKt.getKotlinClass($this$serializerNotRegistered)));
    }
    
    @Nullable
    public static final <T> KSerializer<T> constructSerializerForGivenTypeArgs(@NotNull final KClass<T> $this$constructSerializerForGivenTypeArgs, @NotNull final KSerializer<Object>... args) {
        Intrinsics.checkNotNullParameter($this$constructSerializerForGivenTypeArgs, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        return constructSerializerForGivenTypeArgs((Class<T>)JvmClassMappingKt.getJavaClass((KClass<T>)$this$constructSerializerForGivenTypeArgs), (KSerializer<Object>[])Arrays.copyOf(args, args.length));
    }
    
    @Nullable
    public static final <T> KSerializer<T> constructSerializerForGivenTypeArgs(@NotNull final Class<T> $this$constructSerializerForGivenTypeArgs, @NotNull final KSerializer<Object>... args) {
        Intrinsics.checkNotNullParameter($this$constructSerializerForGivenTypeArgs, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        if ($this$constructSerializerForGivenTypeArgs.isEnum() && isNotAnnotated($this$constructSerializerForGivenTypeArgs)) {
            return createEnumSerializer($this$constructSerializerForGivenTypeArgs);
        }
        final KSerializer<Object> invokeSerializerOnDefaultCompanion;
        final KSerializer serializer = invokeSerializerOnDefaultCompanion = invokeSerializerOnDefaultCompanion($this$constructSerializerForGivenTypeArgs, (KSerializer<Object>[])Arrays.copyOf(args, args.length));
        if (invokeSerializerOnDefaultCompanion != null) {
            return (KSerializer<T>)invokeSerializerOnDefaultCompanion;
        }
        final KSerializer<T> objectSerializer = findObjectSerializer($this$constructSerializerForGivenTypeArgs);
        if (objectSerializer != null) {
            final KSerializer it = objectSerializer;
            final int n = 0;
            return it;
        }
        final KSerializer<Object> inNamedCompanion;
        final KSerializer fromNamedCompanion = inNamedCompanion = findInNamedCompanion((Class<Object>)$this$constructSerializerForGivenTypeArgs, (KSerializer<Object>[])Arrays.copyOf(args, args.length));
        if (inNamedCompanion != null) {
            return (KSerializer<T>)inNamedCompanion;
        }
        return isPolymorphicSerializer($this$constructSerializerForGivenTypeArgs) ? ((KSerializer)new PolymorphicSerializer<T>(JvmClassMappingKt.getKotlinClass($this$constructSerializerForGivenTypeArgs))) : null;
    }
    
    private static final <T> KSerializer<T> findInNamedCompanion(final Class<T> $this$findInNamedCompanion, final KSerializer<Object>... args) {
        final Object namedCompanion = findNamedCompanionByAnnotation($this$findInNamedCompanion);
        if (namedCompanion != null) {
            final KSerializer<Object> invokeSerializerOnCompanion = invokeSerializerOnCompanion(namedCompanion, (KSerializer<Object>[])Arrays.copyOf(args, args.length));
            if (invokeSerializerOnCompanion != null) {
                final KSerializer it = invokeSerializerOnCompanion;
                final int n = 0;
                return it;
            }
        }
        KSerializer kSerializer;
        try {
            final Class[] declaredClasses = $this$findInNamedCompanion.getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
            final Object[] $this$singleOrNull$iv = declaredClasses;
            final int $i$f$singleOrNull = 0;
            Object single$iv = null;
            boolean found$iv = false;
            while (true) {
                for (int i = 0; i < $this$singleOrNull$iv.length; ++i) {
                    final Object element$iv = $this$singleOrNull$iv[i];
                    final Class it2 = (Class)element$iv;
                    final int n2 = 0;
                    if (Intrinsics.areEqual(it2.getSimpleName(), "$serializer")) {
                        if (found$iv) {
                            final Object o = null;
                            final Class clazz = (Class)o;
                            Object value = null;
                            Label_0173: {
                                if (clazz != null) {
                                    final Field field = clazz.getField("INSTANCE");
                                    if (field != null) {
                                        value = field.get(null);
                                        break Label_0173;
                                    }
                                }
                                value = null;
                            }
                            final Object o2 = value;
                            kSerializer = ((o2 instanceof KSerializer) ? ((KSerializer)o2) : null);
                            return kSerializer;
                        }
                        single$iv = element$iv;
                        found$iv = true;
                    }
                }
                final Object o = found$iv ? single$iv : null;
                continue;
            }
        }
        catch (final NoSuchFieldException e) {
            kSerializer = null;
        }
        return kSerializer;
    }
    
    private static final <T> Object findNamedCompanionByAnnotation(final Class<T> $this$findNamedCompanionByAnnotation) {
        final Class[] declaredClasses = $this$findNamedCompanionByAnnotation.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        final Object[] $this$firstOrNull$iv = declaredClasses;
        final int $i$f$firstOrNull = 0;
        int i = 0;
        while (true) {
            while (i < $this$firstOrNull$iv.length) {
                final Object element$iv = $this$firstOrNull$iv[i];
                final Class clazz = (Class)element$iv;
                final int n = 0;
                if (clazz.getAnnotation(NamedCompanion.class) != null) {
                    final Object o = element$iv;
                    final Class clazz2 = (Class)o;
                    if (clazz2 == null) {
                        return null;
                    }
                    final Class companionClass = clazz2;
                    final String simpleName = companionClass.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    return companionOrNull($this$findNamedCompanionByAnnotation, simpleName);
                }
                else {
                    ++i;
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    private static final <T> boolean isNotAnnotated(final Class<T> $this$isNotAnnotated) {
        return $this$isNotAnnotated.getAnnotation(Serializable.class) == null && $this$isNotAnnotated.getAnnotation(Polymorphic.class) == null;
    }
    
    private static final <T> boolean isPolymorphicSerializer(final Class<T> $this$isPolymorphicSerializer) {
        if ($this$isPolymorphicSerializer.getAnnotation(Polymorphic.class) != null) {
            return true;
        }
        final Serializable serializable = $this$isPolymorphicSerializer.getAnnotation(Serializable.class);
        return serializable != null && Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(serializable.with()), Reflection.getOrCreateKotlinClass(PolymorphicSerializer.class));
    }
    
    private static final <T> KSerializer<T> invokeSerializerOnDefaultCompanion(final Class<?> jClass, final KSerializer<Object>... args) {
        final Object companionOrNull = companionOrNull(jClass, "Companion");
        if (companionOrNull == null) {
            return null;
        }
        final Object companion = companionOrNull;
        return invokeSerializerOnCompanion(companion, (KSerializer<Object>[])Arrays.copyOf(args, args.length));
    }
    
    private static final <T> KSerializer<T> invokeSerializerOnCompanion(final Object companion, final KSerializer<Object>... args) {
        KSerializer kSerializer;
        try {
            Class[] array;
            if (args.length == 0) {
                array = new Class[0];
            }
            else {
                int i = 0;
                final int length = args.length;
                final Class[] array2 = new Class[length];
                while (i < length) {
                    array2[i] = KSerializer.class;
                    ++i;
                }
                array = array2;
            }
            final Class[] types = array;
            final Object invoke = companion.getClass().getDeclaredMethod("serializer", (Class<?>[])Arrays.copyOf(types, types.length)).invoke(companion, (Object[])Arrays.copyOf(args, args.length));
            kSerializer = ((invoke instanceof KSerializer) ? ((KSerializer)invoke) : null);
        }
        catch (final NoSuchMethodException e) {
            kSerializer = null;
        }
        catch (final InvocationTargetException e2) {
            final Throwable cause2 = e2.getCause();
            if (cause2 == null) {
                throw e2;
            }
            final Throwable target;
            final Throwable cause = target = cause2;
            String s;
            if ((s = cause.getMessage()) == null) {
                s = e2.getMessage();
            }
            throw new InvocationTargetException(target, s);
        }
        return kSerializer;
    }
    
    private static final Object companionOrNull(final Class<?> $this$companionOrNull, final String companionName) {
        Object value;
        try {
            final Field companion = $this$companionOrNull.getDeclaredField(companionName);
            companion.setAccessible(true);
            value = companion.get(null);
        }
        catch (final Throwable e) {
            value = null;
        }
        return value;
    }
    
    private static final <T> KSerializer<T> createEnumSerializer(final Class<T> $this$createEnumSerializer) {
        final Object[] constants = $this$createEnumSerializer.getEnumConstants();
        final String canonicalName = $this$createEnumSerializer.getCanonicalName();
        Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
        Intrinsics.checkNotNull(constants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new EnumSerializer<T>(canonicalName, (Enum[])constants);
    }
    
    private static final <T> KSerializer<T> findObjectSerializer(final Class<T> $this$findObjectSerializer) {
        final String canonicalName = $this$findObjectSerializer.getCanonicalName();
        boolean b;
        if (canonicalName != null) {
            final String it = canonicalName;
            final int n = 0;
            b = (!StringsKt__StringsJVMKt.startsWith$default(it, "java.", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(it, "kotlin.", false, 2, null));
        }
        else {
            b = false;
        }
        if (!b) {
            return null;
        }
        final Field[] declaredFields = $this$findObjectSerializer.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        final Object[] $this$singleOrNull$iv = declaredFields;
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        while (true) {
            for (int i = 0; i < $this$singleOrNull$iv.length; ++i) {
                final Object element$iv = $this$singleOrNull$iv[i];
                final Field it2 = (Field)element$iv;
                final int n2 = 0;
                if (Intrinsics.areEqual(it2.getName(), "INSTANCE") && Intrinsics.areEqual(it2.getType(), $this$findObjectSerializer) && Modifier.isStatic(it2.getModifiers())) {
                    if (found$iv) {
                        final Object o = null;
                        final Field field2 = (Field)o;
                        if (field2 == null) {
                            return null;
                        }
                        final Field field = field2;
                        final Object instance = field.get(null);
                        final Method[] methods = $this$findObjectSerializer.getMethods();
                        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                        final Object[] $this$singleOrNull$iv2 = methods;
                        final int $i$f$singleOrNull2 = 0;
                        Object single$iv2 = null;
                        boolean found$iv2 = false;
                        while (true) {
                            for (int j = 0; j < $this$singleOrNull$iv2.length; ++j) {
                                final Object element$iv2 = $this$singleOrNull$iv2[j];
                                final Method it3 = (Method)element$iv2;
                                final int n3 = 0;
                                boolean b2 = false;
                                Label_0326: {
                                    if (Intrinsics.areEqual(it3.getName(), "serializer")) {
                                        final Class<?>[] parameterTypes = it3.getParameterTypes();
                                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                                        if (parameterTypes.length == 0 && Intrinsics.areEqual(it3.getReturnType(), KSerializer.class)) {
                                            b2 = true;
                                            break Label_0326;
                                        }
                                    }
                                    b2 = false;
                                }
                                if (b2) {
                                    if (found$iv2) {
                                        final Object o2 = null;
                                        final Method method2 = (Method)o2;
                                        if (method2 == null) {
                                            return null;
                                        }
                                        final Method method = method2;
                                        final Object result = method.invoke(instance, new Object[0]);
                                        return (result instanceof KSerializer) ? ((KSerializer)result) : null;
                                    }
                                    else {
                                        single$iv2 = element$iv2;
                                        found$iv2 = true;
                                    }
                                }
                            }
                            final Object o2 = found$iv2 ? single$iv2 : null;
                            continue;
                        }
                    }
                    else {
                        single$iv = element$iv;
                        found$iv = true;
                    }
                }
            }
            final Object o = found$iv ? single$iv : null;
            continue;
        }
    }
    
    public static final boolean isReferenceArray(@NotNull final KClass<Object> rootClass) {
        Intrinsics.checkNotNullParameter(rootClass, "rootClass");
        return JvmClassMappingKt.getJavaClass(rootClass).isArray();
    }
}
