// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.jvm.functions.Function1;
import java.util.Iterator;
import java.util.Arrays;
import java.util.Collection;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import kotlin.jvm.functions.Function0;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u00004\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001aI\u0010\u000b\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\tX\u008a\u0084\u0002" }, d2 = { "transformKotlinToJvm", "", "expectedType", "Ljava/lang/Class;", "throwIllegalArgumentType", "", "index", "", "name", "", "expectedJvmType", "createAnnotationInstance", "T", "annotationClass", "values", "", "methods", "", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "kotlin-reflection", "hashCode", "toString" })
@SourceDebugExtension({ "SMAP\nAnnotationConstructorCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n11158#2:182\n11493#2,3:183\n37#3:186\n36#3,3:187\n18#3:197\n1557#4:190\n1628#4,3:191\n1734#4,3:194\n*S KotlinDebug\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt\n*L\n75#1:182\n75#1:183,3\n75#1:186\n75#1:187,3\n173#1:197\n102#1:190\n102#1:191,3\n106#1:194,3\n*E\n" })
public final class AnnotationConstructorCallerKt
{
    private static final Object transformKotlinToJvm(final Object $this$transformKotlinToJvm, final Class<?> expectedType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3       
        //     2: aload_3        
        //     3: instanceof      Ljava/lang/Class;
        //     6: ifeq            11
        //     9: aconst_null    
        //    10: areturn        
        //    11: aload_3        
        //    12: instanceof      Lkotlin/reflect/KClass;
        //    15: ifeq            28
        //    18: aload_0         /* $this$transformKotlinToJvm */
        //    19: checkcast       Lkotlin/reflect/KClass;
        //    22: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //    25: goto            188
        //    28: aload_3        
        //    29: instanceof      [Ljava/lang/Object;
        //    32: ifeq            187
        //    35: aload_0         /* $this$transformKotlinToJvm */
        //    36: checkcast       [Ljava/lang/Object;
        //    39: instanceof      [Ljava/lang/Class;
        //    42: ifeq            47
        //    45: aconst_null    
        //    46: areturn        
        //    47: aload_0         /* $this$transformKotlinToJvm */
        //    48: checkcast       [Ljava/lang/Object;
        //    51: instanceof      [Lkotlin/reflect/KClass;
        //    54: ifeq            180
        //    57: aload_0         /* $this$transformKotlinToJvm */
        //    58: dup            
        //    59: ldc             "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>"
        //    61: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    64: checkcast       [Lkotlin/reflect/KClass;
        //    67: astore          $this$map$iv
        //    69: iconst_0       
        //    70: istore          $i$f$map
        //    72: aload           $this$map$iv
        //    74: astore          6
        //    76: new             Ljava/util/ArrayList;
        //    79: dup            
        //    80: aload           $this$map$iv
        //    82: arraylength    
        //    83: invokespecial   java/util/ArrayList.<init>:(I)V
        //    86: checkcast       Ljava/util/Collection;
        //    89: astore          destination$iv$iv
        //    91: iconst_0       
        //    92: istore          $i$f$mapTo
        //    94: iconst_0       
        //    95: istore          9
        //    97: aload           $this$mapTo$iv$iv
        //    99: arraylength    
        //   100: istore          10
        //   102: iload           9
        //   104: iload           10
        //   106: if_icmpge       147
        //   109: aload           $this$mapTo$iv$iv
        //   111: iload           9
        //   113: aaload         
        //   114: astore          item$iv$iv
        //   116: aload           destination$iv$iv
        //   118: aload           item$iv$iv
        //   120: astore          12
        //   122: astore          14
        //   124: iconst_0       
        //   125: istore          $i$a$-map-AnnotationConstructorCallerKt$transformKotlinToJvm$result$1
        //   127: aload           p0
        //   129: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //   132: aload           14
        //   134: swap           
        //   135: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   140: pop            
        //   141: iinc            9, 1
        //   144: goto            102
        //   147: aload           destination$iv$iv
        //   149: checkcast       Ljava/util/List;
        //   152: nop            
        //   153: checkcast       Ljava/util/Collection;
        //   156: astore          4
        //   158: nop            
        //   159: iconst_0       
        //   160: istore          $i$f$toTypedArray
        //   162: aload           $this$toTypedArray$iv
        //   164: astore          thisCollection$iv
        //   166: aload           thisCollection$iv
        //   168: iconst_0       
        //   169: anewarray       Ljava/lang/Class;
        //   172: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   177: goto            188
        //   180: aload_0         /* $this$transformKotlinToJvm */
        //   181: checkcast       [Ljava/lang/Object;
        //   184: goto            188
        //   187: aload_0         /* $this$transformKotlinToJvm */
        //   188: astore_2        /* result */
        //   189: aload_1         /* expectedType */
        //   190: aload_2         /* result */
        //   191: invokevirtual   java/lang/Class.isInstance:(Ljava/lang/Object;)Z
        //   194: ifeq            201
        //   197: aload_2         /* result */
        //   198: goto            202
        //   201: aconst_null    
        //   202: areturn        
        //    Signature:
        //  (Ljava/lang/Object;Ljava/lang/Class<*>;)Ljava/lang/Object;
        //    StackMapTable: 00 0A FD 00 0B 00 07 00 04 10 F9 00 12 FF 00 36 00 0B 00 07 00 2E 00 00 00 00 07 00 3C 07 00 4C 00 01 01 00 00 FF 00 2C 00 08 00 07 00 2E 00 00 00 00 00 07 00 4C 00 00 FF 00 20 00 02 07 00 04 07 00 2E 00 00 06 FF 00 00 00 02 00 07 00 2E 00 01 07 00 04 F9 00 0C 40 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Void throwIllegalArgumentType(final int index, final String name, final Class<?> expectedJvmType) {
        final KClass kotlinClass = Intrinsics.areEqual(expectedJvmType, Class.class) ? Reflection.getOrCreateKotlinClass(KClass.class) : ((expectedJvmType.isArray() && Intrinsics.areEqual(expectedJvmType.getComponentType(), Class.class)) ? Reflection.getOrCreateKotlinClass(KClass[].class) : JvmClassMappingKt.getKotlinClass(expectedJvmType));
        String s;
        if (Intrinsics.areEqual(kotlinClass.getQualifiedName(), Reflection.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
            final StringBuilder append = new StringBuilder().append(kotlinClass.getQualifiedName()).append('<');
            final Class<?> componentType = JvmClassMappingKt.getJavaClass((KClass<Object>)kotlinClass).getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            s = append.append(JvmClassMappingKt.getKotlinClass(componentType).getQualifiedName()).append('>').toString();
        }
        else {
            s = kotlinClass.getQualifiedName();
        }
        final String typeString = s;
        throw new IllegalArgumentException("Argument #" + index + ' ' + name + " is not of the required type " + typeString);
    }
    
    @NotNull
    public static final <T> T createAnnotationInstance(@NotNull final Class<T> annotationClass, @NotNull final Map<String, ?> values, @NotNull final List<Method> methods) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(methods, "methods");
        final Lazy hashCode$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new AnnotationConstructorCallerKt$$Lambda$0(values));
        final Lazy toString$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new AnnotationConstructorCallerKt$$Lambda$1(annotationClass, values));
        final Object result = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[] { annotationClass }, new AnnotationConstructorCallerKt$$Lambda$2(annotationClass, values, toString$delegate, hashCode$delegate, methods));
        Intrinsics.checkNotNull(result, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return (T)result;
    }
    
    private static final <T> boolean createAnnotationInstance$equals(final Class<T> $annotationClass, final List<Method> $methods, final Map<String, ?> $values, final Object other) {
        final Annotation $this$annotationClass = (other instanceof Annotation) ? ((Annotation)other) : null;
        Object javaClass = null;
        Label_0034: {
            if ($this$annotationClass != null) {
                final KClass<? extends Annotation> annotationClass = JvmClassMappingKt.getAnnotationClass($this$annotationClass);
                if (annotationClass != null) {
                    javaClass = JvmClassMappingKt.getJavaClass((KClass<Object>)annotationClass);
                    break Label_0034;
                }
            }
            javaClass = null;
        }
        if (Intrinsics.areEqual(javaClass, $annotationClass)) {
            final Iterable $this$all$iv = $methods;
            final int $i$f$all = 0;
            boolean b = false;
            Label_0446: {
                if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                    b = true;
                }
                else {
                    for (final Object element$iv : $this$all$iv) {
                        final Method method = (Method)element$iv;
                        final int n = 0;
                        final Object ours = $values.get(method.getName());
                        final Object theirs = method.invoke(other, new Object[0]);
                        final Object o = ours;
                        boolean b2;
                        if (o instanceof boolean[]) {
                            final boolean[] a = (boolean[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.BooleanArray");
                            b2 = Arrays.equals(a, (boolean[])theirs);
                        }
                        else if (o instanceof char[]) {
                            final char[] a2 = (char[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.CharArray");
                            b2 = Arrays.equals(a2, (char[])theirs);
                        }
                        else if (o instanceof byte[]) {
                            final byte[] a3 = (byte[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.ByteArray");
                            b2 = Arrays.equals(a3, (byte[])theirs);
                        }
                        else if (o instanceof short[]) {
                            final short[] a4 = (short[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.ShortArray");
                            b2 = Arrays.equals(a4, (short[])theirs);
                        }
                        else if (o instanceof int[]) {
                            final int[] a5 = (int[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.IntArray");
                            b2 = Arrays.equals(a5, (int[])theirs);
                        }
                        else if (o instanceof float[]) {
                            final float[] a6 = (float[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.FloatArray");
                            b2 = Arrays.equals(a6, (float[])theirs);
                        }
                        else if (o instanceof long[]) {
                            final long[] a7 = (long[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.LongArray");
                            b2 = Arrays.equals(a7, (long[])theirs);
                        }
                        else if (o instanceof double[]) {
                            final double[] a8 = (double[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.DoubleArray");
                            b2 = Arrays.equals(a8, (double[])theirs);
                        }
                        else if (o instanceof Object[]) {
                            final Object[] a9 = (Object[])ours;
                            Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.Array<*>");
                            b2 = Arrays.equals(a9, (Object[])theirs);
                        }
                        else {
                            b2 = Intrinsics.areEqual(ours, theirs);
                        }
                        if (!b2) {
                            b = false;
                            break Label_0446;
                        }
                    }
                    b = true;
                }
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    private static final int createAnnotationInstance$lambda$3(final Map $values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //     6: checkcast       Ljava/lang/Iterable;
        //     9: astore_1       
        //    10: iconst_0       
        //    11: istore_2       
        //    12: aload_1        
        //    13: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    18: astore_3       
        //    19: aload_3        
        //    20: invokeinterface java/util/Iterator.hasNext:()Z
        //    25: ifeq            274
        //    28: aload_3        
        //    29: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    34: astore          4
        //    36: iload_2        
        //    37: aload           4
        //    39: checkcast       Ljava/util/Map$Entry;
        //    42: astore          5
        //    44: istore          11
        //    46: iconst_0       
        //    47: istore          $i$a$-sumOfInt-AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2$1
        //    49: aload           entry
        //    51: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    56: checkcast       Ljava/lang/String;
        //    59: astore          key
        //    61: aload           entry
        //    63: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    68: astore          value
        //    70: aload           value
        //    72: astore          9
        //    74: aload           9
        //    76: instanceof      [Z
        //    79: ifeq            93
        //    82: aload           value
        //    84: checkcast       [Z
        //    87: invokestatic    java/util/Arrays.hashCode:([Z)I
        //    90: goto            250
        //    93: aload           9
        //    95: instanceof      [C
        //    98: ifeq            112
        //   101: aload           value
        //   103: checkcast       [C
        //   106: invokestatic    java/util/Arrays.hashCode:([C)I
        //   109: goto            250
        //   112: aload           9
        //   114: instanceof      [B
        //   117: ifeq            131
        //   120: aload           value
        //   122: checkcast       [B
        //   125: invokestatic    java/util/Arrays.hashCode:([B)I
        //   128: goto            250
        //   131: aload           9
        //   133: instanceof      [S
        //   136: ifeq            150
        //   139: aload           value
        //   141: checkcast       [S
        //   144: invokestatic    java/util/Arrays.hashCode:([S)I
        //   147: goto            250
        //   150: aload           9
        //   152: instanceof      [I
        //   155: ifeq            169
        //   158: aload           value
        //   160: checkcast       [I
        //   163: invokestatic    java/util/Arrays.hashCode:([I)I
        //   166: goto            250
        //   169: aload           9
        //   171: instanceof      [F
        //   174: ifeq            188
        //   177: aload           value
        //   179: checkcast       [F
        //   182: invokestatic    java/util/Arrays.hashCode:([F)I
        //   185: goto            250
        //   188: aload           9
        //   190: instanceof      [J
        //   193: ifeq            207
        //   196: aload           value
        //   198: checkcast       [J
        //   201: invokestatic    java/util/Arrays.hashCode:([J)I
        //   204: goto            250
        //   207: aload           9
        //   209: instanceof      [D
        //   212: ifeq            226
        //   215: aload           value
        //   217: checkcast       [D
        //   220: invokestatic    java/util/Arrays.hashCode:([D)I
        //   223: goto            250
        //   226: aload           9
        //   228: instanceof      [Ljava/lang/Object;
        //   231: ifeq            245
        //   234: aload           value
        //   236: checkcast       [Ljava/lang/Object;
        //   239: invokestatic    java/util/Arrays.hashCode:([Ljava/lang/Object;)I
        //   242: goto            250
        //   245: aload           value
        //   247: invokevirtual   java/lang/Object.hashCode:()I
        //   250: istore          valueHash
        //   252: bipush          127
        //   254: aload           key
        //   256: invokevirtual   java/lang/String.hashCode:()I
        //   259: imul           
        //   260: iload           valueHash
        //   262: ixor           
        //   263: istore          12
        //   265: iload           11
        //   267: iload           12
        //   269: iadd           
        //   270: istore_2       
        //   271: goto            19
        //   274: iload_2        
        //   275: ireturn        
        //    StackMapTable: 00 0C FF 00 13 00 04 00 00 01 07 00 EB 00 00 FF 00 49 00 0C 00 00 00 07 00 EB 00 00 00 07 00 83 07 00 04 07 00 04 00 01 00 00 12 12 12 12 12 12 12 FF 00 12 00 0C 00 00 00 07 00 EB 00 00 00 07 00 83 07 00 04 00 00 01 00 00 FF 00 04 00 0C 00 00 00 07 00 EB 00 00 00 07 00 83 00 00 00 01 00 01 01 FF 00 17 00 03 00 00 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final int createAnnotationInstance$lambda$4(final Lazy<Integer> $hashCode$delegate) {
        return $hashCode$delegate.getValue().intValue();
    }
    
    private static final CharSequence createAnnotationInstance$lambda$7$lambda$6$lambda$5(final Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        final String key = entry.getKey();
        final Object value2;
        final Object value = value2 = entry.getValue();
        String s;
        if (value2 instanceof boolean[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((boolean[])value), "toString(...)");
        }
        else if (value2 instanceof char[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((char[])value), "toString(...)");
        }
        else if (value2 instanceof byte[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((byte[])value), "toString(...)");
        }
        else if (value2 instanceof short[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((short[])value), "toString(...)");
        }
        else if (value2 instanceof int[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((int[])value), "toString(...)");
        }
        else if (value2 instanceof float[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((float[])value), "toString(...)");
        }
        else if (value2 instanceof long[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((long[])value), "toString(...)");
        }
        else if (value2 instanceof double[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((double[])value), "toString(...)");
        }
        else if (value2 instanceof Object[]) {
            Intrinsics.checkNotNullExpressionValue(s = Arrays.toString((Object[])value), "toString(...)");
        }
        else {
            s = value.toString();
        }
        final String valueString = s;
        return key + '=' + valueString;
    }
    
    private static final String createAnnotationInstance$lambda$7(final Class $annotationClass, final Map $values) {
        final StringBuilder $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246;
        final StringBuilder sb = $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246 = new StringBuilder();
        final int n = 0;
        $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246.append('@');
        $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246.append($annotationClass.getCanonicalName());
        CollectionsKt___CollectionsKt.joinTo$default($values.entrySet(), $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246, ", ", "(", ")", 0, null, AnnotationConstructorCallerKt$$Lambda$3.INSTANCE, 48, null);
        return sb.toString();
    }
    
    private static final String createAnnotationInstance$lambda$8(final Lazy<String> $toString$delegate) {
        return $toString$delegate.getValue();
    }
    
    private static final Object createAnnotationInstance$lambda$9(final Class $annotationClass, final Map $values, final Lazy $toString$delegate, final Lazy $hashCode$delegate, final List $methods, final Object o, final Method method, final Object[] args) {
        final String name = method.getName();
        if (name != null) {
            switch (name) {
                case "hashCode": {
                    return createAnnotationInstance$lambda$4($hashCode$delegate);
                }
                case "annotationType": {
                    return $annotationClass;
                }
                case "toString": {
                    return createAnnotationInstance$lambda$8($toString$delegate);
                }
                default:
                    break;
            }
        }
        Object o2;
        if (Intrinsics.areEqual(name, "equals") && (args != null && args.length == 1)) {
            o2 = createAnnotationInstance$equals((Class<Object>)$annotationClass, $methods, $values, ArraysKt___ArraysKt.single(args));
        }
        else {
            if (!$values.containsKey(name)) {
                final StringBuilder append = new StringBuilder().append("Method is not supported: ").append(method).append(" (args: ");
                final Object[] $this$orEmpty$iv = args;
                final int $i$f$orEmpty = 0;
                Object[] $this$toList;
                if (($this$toList = $this$orEmpty$iv) == null) {
                    $this$toList = new Object[0];
                }
                throw new KotlinReflectionInternalError(append.append(ArraysKt___ArraysKt.toList($this$toList)).append(')').toString());
            }
            o2 = $values.get(name);
        }
        return o2;
    }
}
