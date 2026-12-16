// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm;

import java.util.Iterator;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KPackageImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.full.KClasses;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import java.util.Collection;
import java.lang.reflect.Modifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.TypesJVMKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KTypeImpl;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.Caller;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KCallableImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KFunction;
import java.lang.reflect.Method;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KPropertyImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.UtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u000e\u0010 \u001a\u0004\u0018\u00010!*\u00020\"H\u0002\u001a$\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0'2\u0006\u0010)\u001a\u00020\u0006H\u0002\u001a$\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0'2\u0006\u0010+\u001a\u00020\u0001H\u0002\"\u001b\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001b\u0010\t\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001b\u0010\r\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"/\u0010\u0011\u001a\n\u0012\u0004\u0012\u0002H\u0013\u0018\u00010\u0012\"\u0004\b\u0000\u0010\u0013*\b\u0012\u0004\u0012\u0002H\u00130\u000e8F¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u001b\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001b\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b$\u0010%\"-\u0010#\u001a\n\u0012\u0004\u0012\u0002H\u0013\u0018\u00010\u000e\"\b\b\u0000\u0010\u0013*\u00020,*\b\u0012\u0004\u0012\u0002H\u00130\u00128F¢\u0006\u0006\u001a\u0004\b$\u0010-¨\u0006." }, d2 = { "javaField", "Ljava/lang/reflect/Field;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;", "getJavaField", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;", "javaGetter", "Ljava/lang/reflect/Method;", "getJavaGetter", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Method;", "javaSetter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty;", "getJavaSetter", "(Lkotlin/reflect/KMutableProperty;)Ljava/lang/reflect/Method;", "javaMethod", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;", "getJavaMethod", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;", "javaConstructor", "Ljava/lang/reflect/Constructor;", "T", "getJavaConstructor$annotations", "(Lkotlin/reflect/KFunction;)V", "getJavaConstructor", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;", "javaType", "Ljava/lang/reflect/Type;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "xyz.jpenilla.announcerplus.lib.kotlinProperty", "getKotlinProperty", "(Ljava/lang/reflect/Field;)Lkotlin/reflect/KProperty;", "getKPackage", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KDeclarationContainer;", "Ljava/lang/reflect/Member;", "xyz.jpenilla.announcerplus.lib.kotlinFunction", "getKotlinFunction", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction;", "findKFunction", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable;", "method", "findKProperty", "field", "", "(Ljava/lang/reflect/Constructor;)Lkotlin/reflect/KFunction;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@JvmName(name = "ReflectJvmMapping")
@SourceDebugExtension({ "SMAP\nReflectJvmMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJvmMapping.kt\nkotlin/reflect/jvm/ReflectJvmMapping\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1#2:180\n295#3,2:181\n*S KotlinDebug\n*F\n+ 1 ReflectJvmMapping.kt\nkotlin/reflect/jvm/ReflectJvmMapping\n*L\n177#1:181,2\n*E\n" })
public final class ReflectJvmMapping
{
    @Nullable
    public static final Field getJavaField(@NotNull final KProperty<?> $this$javaField) {
        Intrinsics.checkNotNullParameter($this$javaField, "<this>");
        final KPropertyImpl<?> kPropertyImpl = UtilKt.asKPropertyImpl($this$javaField);
        return (kPropertyImpl != null) ? kPropertyImpl.getJavaField() : null;
    }
    
    @Nullable
    public static final Method getJavaGetter(@NotNull final KProperty<?> $this$javaGetter) {
        Intrinsics.checkNotNullParameter($this$javaGetter, "<this>");
        return getJavaMethod($this$javaGetter.getGetter());
    }
    
    @Nullable
    public static final Method getJavaSetter(@NotNull final KMutableProperty<?> $this$javaSetter) {
        Intrinsics.checkNotNullParameter($this$javaSetter, "<this>");
        return getJavaMethod($this$javaSetter.getSetter());
    }
    
    @Nullable
    public static final Method getJavaMethod(@NotNull final KFunction<?> $this$javaMethod) {
        Intrinsics.checkNotNullParameter($this$javaMethod, "<this>");
        final KCallableImpl<?> kCallableImpl = UtilKt.asKCallableImpl($this$javaMethod);
        Member member = null;
        Label_0031: {
            if (kCallableImpl != null) {
                final Caller caller = kCallableImpl.getCaller();
                if (caller != null) {
                    member = caller.getMember();
                    break Label_0031;
                }
            }
            member = null;
        }
        final Member member2 = member;
        return (member2 instanceof Method) ? ((Method)member2) : null;
    }
    
    @Nullable
    public static final <T> Constructor<T> getJavaConstructor(@NotNull final KFunction<? extends T> $this$javaConstructor) {
        Intrinsics.checkNotNullParameter($this$javaConstructor, "<this>");
        final KCallableImpl<?> kCallableImpl = UtilKt.asKCallableImpl($this$javaConstructor);
        Member member = null;
        Label_0031: {
            if (kCallableImpl != null) {
                final Caller caller = kCallableImpl.getCaller();
                if (caller != null) {
                    member = caller.getMember();
                    break Label_0031;
                }
            }
            member = null;
        }
        final Member member2 = member;
        return (member2 instanceof Constructor) ? ((Constructor<T>)member2) : null;
    }
    
    @NotNull
    public static final Type getJavaType(@NotNull final KType $this$javaType) {
        Intrinsics.checkNotNullParameter($this$javaType, "<this>");
        Type type;
        if ((type = ((KTypeImpl)$this$javaType).getJavaType()) == null) {
            type = TypesJVMKt.getJavaType($this$javaType);
        }
        return type;
    }
    
    @Nullable
    public static final KProperty<?> getKotlinProperty(@NotNull final Field $this$kotlinProperty) {
        Intrinsics.checkNotNullParameter($this$kotlinProperty, "<this>");
        if ($this$kotlinProperty.isSynthetic()) {
            return null;
        }
        if (Modifier.isStatic($this$kotlinProperty.getModifiers())) {
            final KDeclarationContainer kotlinPackage = getKPackage($this$kotlinProperty);
            if (kotlinPackage != null) {
                return findKProperty(kotlinPackage.getMembers(), $this$kotlinProperty);
            }
            final Class<?> declaringClass = $this$kotlinProperty.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            final KClass companionKClass = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(declaringClass));
            if (companionKClass != null) {
                final Class<?> declaringClass2 = $this$kotlinProperty.getDeclaringClass();
                Intrinsics.checkNotNullExpressionValue(declaringClass2, "getDeclaringClass(...)");
                final String name = $this$kotlinProperty.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                final Field companionField = UtilKt.getDeclaredFieldOrNull(declaringClass2, name);
                if (companionField != null) {
                    final KProperty<?> kProperty = findKProperty(KClasses.getMemberProperties((KClass<Object>)companionKClass), companionField);
                    if (kProperty != null) {
                        final KProperty it = kProperty;
                        final int n = 0;
                        return it;
                    }
                }
            }
        }
        final Class<?> declaringClass3 = $this$kotlinProperty.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass3, "getDeclaringClass(...)");
        return findKProperty(KClasses.getMemberProperties((KClass<Object>)JvmClassMappingKt.getKotlinClass(declaringClass3)), $this$kotlinProperty);
    }
    
    private static final KDeclarationContainer getKPackage(final Member $this$getKPackage) {
        final ReflectKotlinClass.Factory factory = ReflectKotlinClass.Factory;
        final Class<?> declaringClass = $this$getKPackage.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
        final ReflectKotlinClass create = factory.create(declaringClass);
        KotlinClassHeader.Kind kind2 = null;
        Label_0037: {
            if (create != null) {
                final KotlinClassHeader classHeader = create.getClassHeader();
                if (classHeader != null) {
                    final KotlinClassHeader.Kind kind = kind2 = classHeader.getKind();
                    break Label_0037;
                }
            }
            final KotlinClassHeader.Kind kind = kind2 = null;
        }
        KotlinClassHeader.Kind kind;
        return switch ((kind2 == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1,  2,  3 -> {
                final Class<?> declaringClass2 = $this$getKPackage.getDeclaringClass();
                Intrinsics.checkNotNullExpressionValue(declaringClass2, "getDeclaringClass(...)");
                yield new KPackageImpl(declaringClass2);
            }
            default -> null;
        };
    }
    
    @Nullable
    public static final KFunction<?> getKotlinFunction(@NotNull final Method $this$kotlinFunction) {
        Intrinsics.checkNotNullParameter($this$kotlinFunction, "<this>");
        if (Modifier.isStatic($this$kotlinFunction.getModifiers())) {
            final KDeclarationContainer kotlinPackage = getKPackage($this$kotlinFunction);
            if (kotlinPackage != null) {
                return findKFunction(kotlinPackage.getMembers(), $this$kotlinFunction);
            }
            final Class<?> declaringClass = $this$kotlinFunction.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            final KClass companionKClass = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(declaringClass));
            if (companionKClass != null) {
                final Class<Object> javaClass = JvmClassMappingKt.getJavaClass((KClass<Object>)companionKClass);
                final String name = $this$kotlinFunction.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                final Class<?>[] parameterTypes = $this$kotlinFunction.getParameterTypes();
                final Method companionMethod = UtilKt.getDeclaredMethodOrNull(javaClass, name, (Class<?>[])Arrays.copyOf(parameterTypes, parameterTypes.length));
                if (companionMethod != null) {
                    final KFunction<?> kFunction = findKFunction(KClasses.getFunctions(companionKClass), companionMethod);
                    if (kFunction != null) {
                        final KFunction it = kFunction;
                        final int n = 0;
                        return it;
                    }
                }
            }
        }
        final Class<?> declaringClass2 = $this$kotlinFunction.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass2, "getDeclaringClass(...)");
        return findKFunction(KClasses.getFunctions(JvmClassMappingKt.getKotlinClass(declaringClass2)), $this$kotlinFunction);
    }
    
    private static final KFunction<?> findKFunction(final Collection<? extends KCallable<?>> $this$findKFunction, final Method method) {
        for (final KCallable callable : $this$findKFunction) {
            if (callable instanceof KFunction && Intrinsics.areEqual(callable.getName(), method.getName()) && Intrinsics.areEqual(getJavaMethod((KFunction<?>)callable), method)) {
                return (KFunction)callable;
            }
        }
        for (final KCallable callable : $this$findKFunction) {
            if (callable instanceof KFunction && !Intrinsics.areEqual(callable.getName(), method.getName()) && Intrinsics.areEqual(getJavaMethod((KFunction<?>)callable), method)) {
                return (KFunction)callable;
            }
        }
        return null;
    }
    
    private static final KProperty<?> findKProperty(final Collection<? extends KCallable<?>> $this$findKProperty, final Field field) {
        for (final KCallable callable : $this$findKProperty) {
            if (callable instanceof KProperty && Intrinsics.areEqual(callable.getName(), field.getName()) && Intrinsics.areEqual(getJavaField((KProperty<?>)callable), field)) {
                return (KProperty)callable;
            }
        }
        for (final KCallable callable : $this$findKProperty) {
            if (callable instanceof KProperty && !Intrinsics.areEqual(callable.getName(), field.getName()) && Intrinsics.areEqual(getJavaField((KProperty<?>)callable), field)) {
                return (KProperty)callable;
            }
        }
        return null;
    }
    
    @Nullable
    public static final <T> KFunction<T> getKotlinFunction(@NotNull final Constructor<T> $this$kotlinFunction) {
        Intrinsics.checkNotNullParameter($this$kotlinFunction, "<this>");
        final Class<T> declaringClass = $this$kotlinFunction.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
        final Iterable $this$firstOrNull$iv = JvmClassMappingKt.getKotlinClass(declaringClass).getConstructors();
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final KFunction it = (KFunction)element$iv;
            final int n = 0;
            if (Intrinsics.areEqual(getJavaConstructor((KFunction<?>)it), $this$kotlinFunction)) {
                final Object o = element$iv;
                return (KFunction<T>)o;
            }
        }
        final Object o = null;
        return (KFunction<T>)o;
    }
}
