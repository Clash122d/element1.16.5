// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Function;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nreflectClassUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1557#2:100\n1628#2,3:101\n1557#2:104\n1628#2,3:105\n1567#2:108\n1598#2,4:109\n*S KotlinDebug\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n*L\n34#1:100\n34#1:101,3\n35#1:104\n35#1:105,3\n50#1:108\n50#1:109,4\n*E\n" })
public final class ReflectClassUtilKt
{
    @NotNull
    private static final List<KClass<?>> PRIMITIVE_CLASSES;
    @NotNull
    private static final Map<Class<?>, Class<?>> WRAPPER_TO_PRIMITIVE;
    @NotNull
    private static final Map<Class<?>, Class<?>> PRIMITIVE_TO_WRAPPER;
    @NotNull
    private static final Map<Class<? extends Function<?>>, Integer> FUNCTION_CLASSES;
    
    @NotNull
    public static final ClassLoader getSafeClassLoader(@NotNull final Class<?> $this$safeClassLoader) {
        Intrinsics.checkNotNullParameter($this$safeClassLoader, "<this>");
        ClassLoader classLoader;
        if ((classLoader = $this$safeClassLoader.getClassLoader()) == null) {
            Intrinsics.checkNotNullExpressionValue(classLoader = ClassLoader.getSystemClassLoader(), "getSystemClassLoader(...)");
        }
        return classLoader;
    }
    
    public static final boolean isEnumClassOrSpecializedEnumEntryClass(@NotNull final Class<?> $this$isEnumClassOrSpecializedEnumEntryClass) {
        Intrinsics.checkNotNullParameter($this$isEnumClassOrSpecializedEnumEntryClass, "<this>");
        return Enum.class.isAssignableFrom($this$isEnumClassOrSpecializedEnumEntryClass);
    }
    
    @Nullable
    public static final Class<?> getPrimitiveByWrapper(@NotNull final Class<?> $this$primitiveByWrapper) {
        Intrinsics.checkNotNullParameter($this$primitiveByWrapper, "<this>");
        return ReflectClassUtilKt.WRAPPER_TO_PRIMITIVE.get($this$primitiveByWrapper);
    }
    
    @Nullable
    public static final Class<?> getWrapperByPrimitive(@NotNull final Class<?> $this$wrapperByPrimitive) {
        Intrinsics.checkNotNullParameter($this$wrapperByPrimitive, "<this>");
        return ReflectClassUtilKt.PRIMITIVE_TO_WRAPPER.get($this$wrapperByPrimitive);
    }
    
    @Nullable
    public static final Integer getFunctionClassArity(@NotNull final Class<?> $this$functionClassArity) {
        Intrinsics.checkNotNullParameter($this$functionClassArity, "<this>");
        return ReflectClassUtilKt.FUNCTION_CLASSES.get($this$functionClassArity);
    }
    
    @NotNull
    public static final ClassId getClassId(@NotNull final Class<?> $this$classId) {
        Intrinsics.checkNotNullParameter($this$classId, "<this>");
        if ($this$classId.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + $this$classId);
        }
        if ($this$classId.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + $this$classId);
        }
        if ($this$classId.getEnclosingMethod() == null && $this$classId.getEnclosingConstructor() == null) {
            final String simpleName = $this$classId.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                final Class declaringClass = $this$classId.getDeclaringClass();
                if (declaringClass != null) {
                    final ClassId classId = getClassId(declaringClass);
                    if (classId != null) {
                        final Name identifier = Name.identifier($this$classId.getSimpleName());
                        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
                        final ClassId classId2;
                        if ((classId2 = classId.createNestedClassId(identifier)) != null) {
                            return classId2;
                        }
                    }
                }
                return ClassId.Companion.topLevel(new FqName($this$classId.getName()));
            }
        }
        final FqName fqName = new FqName($this$classId.getName());
        final FqName parent;
        final FqName topLevel;
        ClassId classId2 = new ClassId(parent, topLevel, true);
        parent = fqName.parent();
        Intrinsics.checkNotNullExpressionValue(parent, "parent(...)");
        topLevel = FqName.topLevel(fqName.shortName());
        Intrinsics.checkNotNullExpressionValue(topLevel, "topLevel(...)");
        return classId2;
    }
    
    @NotNull
    public static final String getDesc(@NotNull final Class<?> $this$desc) {
        Intrinsics.checkNotNullParameter($this$desc, "<this>");
        if ($this$desc.isPrimitive()) {
            final String name = $this$desc.getName();
            if (name != null) {
                switch (name) {
                    case "boolean": {
                        return "Z";
                    }
                    case "void": {
                        return "V";
                    }
                    case "byte": {
                        return "B";
                    }
                    case "double": {
                        return "D";
                    }
                    case "char": {
                        return "C";
                    }
                    case "short": {
                        return "S";
                    }
                    case "float": {
                        return "F";
                    }
                    case "int": {
                        return "I";
                    }
                    case "long": {
                        return "J";
                    }
                    default:
                        break;
                }
            }
            throw new IllegalArgumentException("Unsupported primitive type: " + $this$desc);
        }
        String s;
        if ($this$desc.isArray()) {
            final String name2 = $this$desc.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            s = StringsKt__StringsJVMKt.replace$default(name2, '.', '/', false, 4, null);
        }
        else {
            final StringBuilder append = new StringBuilder().append('L');
            final String name3 = $this$desc.getName();
            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
            s = append.append(StringsKt__StringsJVMKt.replace$default(name3, '.', '/', false, 4, null)).append(';').toString();
        }
        return s;
    }
    
    @NotNull
    public static final List<Type> getParameterizedTypeArguments(@NotNull final Type $this$parameterizedTypeArguments) {
        Intrinsics.checkNotNullParameter($this$parameterizedTypeArguments, "<this>");
        if (!($this$parameterizedTypeArguments instanceof ParameterizedType)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (((ParameterizedType)$this$parameterizedTypeArguments).getOwnerType() == null) {
            final Type[] actualTypeArguments = ((ParameterizedType)$this$parameterizedTypeArguments).getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
            return ArraysKt___ArraysKt.toList(actualTypeArguments);
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMap((Sequence<?>)SequencesKt__SequencesKt.generateSequence($this$parameterizedTypeArguments, ReflectClassUtilKt$$Lambda$0.INSTANCE), (Function1<? super Object, ? extends Sequence<? extends Type>>)ReflectClassUtilKt$$Lambda$1.INSTANCE));
    }
    
    private static final ParameterizedType _get_parameterizedTypeArguments_$lambda$3(final ParameterizedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final Type ownerType = it.getOwnerType();
        return (ownerType instanceof ParameterizedType) ? ((ParameterizedType)ownerType) : null;
    }
    
    private static final Sequence _get_parameterizedTypeArguments_$lambda$4(final ParameterizedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final Type[] actualTypeArguments = it.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return ArraysKt___ArraysKt.asSequence((Object[])actualTypeArguments);
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //     5: astore_0       
        //     6: aload_0        
        //     7: iconst_0       
        //     8: getstatic       java/lang/Boolean.TYPE:Ljava/lang/Class;
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    14: aastore        
        //    15: aload_0        
        //    16: iconst_1       
        //    17: getstatic       java/lang/Byte.TYPE:Ljava/lang/Class;
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    23: aastore        
        //    24: aload_0        
        //    25: iconst_2       
        //    26: getstatic       java/lang/Character.TYPE:Ljava/lang/Class;
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    32: aastore        
        //    33: aload_0        
        //    34: iconst_3       
        //    35: getstatic       java/lang/Double.TYPE:Ljava/lang/Class;
        //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    41: aastore        
        //    42: aload_0        
        //    43: iconst_4       
        //    44: getstatic       java/lang/Float.TYPE:Ljava/lang/Class;
        //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    50: aastore        
        //    51: aload_0        
        //    52: iconst_5       
        //    53: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    59: aastore        
        //    60: aload_0        
        //    61: bipush          6
        //    63: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    69: aastore        
        //    70: aload_0        
        //    71: bipush          7
        //    73: getstatic       java/lang/Short.TYPE:Ljava/lang/Class;
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    79: aastore        
        //    80: aload_0        
        //    81: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    84: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.PRIMITIVE_CLASSES:Ljava/util/List;
        //    87: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.PRIMITIVE_CLASSES:Ljava/util/List;
        //    90: checkcast       Ljava/lang/Iterable;
        //    93: astore_0        /* $this$map$iv */
        //    94: iconst_0       
        //    95: istore_1        /* $i$f$map */
        //    96: aload_0         /* $this$map$iv */
        //    97: astore_2       
        //    98: new             Ljava/util/ArrayList;
        //   101: dup            
        //   102: aload_0         /* $this$map$iv */
        //   103: bipush          10
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   108: invokespecial   java/util/ArrayList.<init>:(I)V
        //   111: checkcast       Ljava/util/Collection;
        //   114: astore_3        /* destination$iv$iv */
        //   115: iconst_0       
        //   116: istore          $i$f$mapTo
        //   118: aload_2         /* $this$mapTo$iv$iv */
        //   119: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   124: astore          5
        //   126: aload           5
        //   128: invokeinterface java/util/Iterator.hasNext:()Z
        //   133: ifeq            183
        //   136: aload           5
        //   138: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   143: astore          item$iv$iv
        //   145: aload_3         /* destination$iv$iv */
        //   146: aload           item$iv$iv
        //   148: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   151: astore          7
        //   153: astore          12
        //   155: iconst_0       
        //   156: istore          $i$a$-map-ReflectClassUtilKt$WRAPPER_TO_PRIMITIVE$1
        //   158: aload           it
        //   160: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaObjectType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //   163: aload           it
        //   165: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaPrimitiveType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //   168: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   171: aload           12
        //   173: swap           
        //   174: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   179: pop            
        //   180: goto            126
        //   183: aload_3         /* destination$iv$iv */
        //   184: checkcast       Ljava/util/List;
        //   187: nop            
        //   188: checkcast       Ljava/lang/Iterable;
        //   191: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   194: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.WRAPPER_TO_PRIMITIVE:Ljava/util/Map;
        //   197: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.PRIMITIVE_CLASSES:Ljava/util/List;
        //   200: checkcast       Ljava/lang/Iterable;
        //   203: astore_0        /* $this$map$iv */
        //   204: iconst_0       
        //   205: istore_1        /* $i$f$map */
        //   206: aload_0         /* $this$map$iv */
        //   207: astore_2       
        //   208: new             Ljava/util/ArrayList;
        //   211: dup            
        //   212: aload_0         /* $this$map$iv */
        //   213: bipush          10
        //   215: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   218: invokespecial   java/util/ArrayList.<init>:(I)V
        //   221: checkcast       Ljava/util/Collection;
        //   224: astore_3        /* destination$iv$iv */
        //   225: iconst_0       
        //   226: istore          $i$f$mapTo
        //   228: aload_2         /* $this$mapTo$iv$iv */
        //   229: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   234: astore          5
        //   236: aload           5
        //   238: invokeinterface java/util/Iterator.hasNext:()Z
        //   243: ifeq            293
        //   246: aload           5
        //   248: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   253: astore          item$iv$iv
        //   255: aload_3         /* destination$iv$iv */
        //   256: aload           item$iv$iv
        //   258: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   261: astore          7
        //   263: astore          12
        //   265: iconst_0       
        //   266: istore          $i$a$-map-ReflectClassUtilKt$PRIMITIVE_TO_WRAPPER$1
        //   268: aload           it
        //   270: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaPrimitiveType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //   273: aload           it
        //   275: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaObjectType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //   278: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   281: aload           12
        //   283: swap           
        //   284: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   289: pop            
        //   290: goto            236
        //   293: aload_3         /* destination$iv$iv */
        //   294: checkcast       Ljava/util/List;
        //   297: nop            
        //   298: checkcast       Ljava/lang/Iterable;
        //   301: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   304: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.PRIMITIVE_TO_WRAPPER:Ljava/util/Map;
        //   307: bipush          23
        //   309: anewarray       Ljava/lang/Class;
        //   312: astore_0       
        //   313: aload_0        
        //   314: iconst_0       
        //   315: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;.class
        //   318: aastore        
        //   319: aload_0        
        //   320: iconst_1       
        //   321: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;.class
        //   324: aastore        
        //   325: aload_0        
        //   326: iconst_2       
        //   327: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;.class
        //   330: aastore        
        //   331: aload_0        
        //   332: iconst_3       
        //   333: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function3;.class
        //   336: aastore        
        //   337: aload_0        
        //   338: iconst_4       
        //   339: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function4;.class
        //   342: aastore        
        //   343: aload_0        
        //   344: iconst_5       
        //   345: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function5;.class
        //   348: aastore        
        //   349: aload_0        
        //   350: bipush          6
        //   352: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function6;.class
        //   355: aastore        
        //   356: aload_0        
        //   357: bipush          7
        //   359: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function7;.class
        //   362: aastore        
        //   363: aload_0        
        //   364: bipush          8
        //   366: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function8;.class
        //   369: aastore        
        //   370: aload_0        
        //   371: bipush          9
        //   373: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function9;.class
        //   376: aastore        
        //   377: aload_0        
        //   378: bipush          10
        //   380: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function10;.class
        //   383: aastore        
        //   384: aload_0        
        //   385: bipush          11
        //   387: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function11;.class
        //   390: aastore        
        //   391: aload_0        
        //   392: bipush          12
        //   394: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function12;.class
        //   397: aastore        
        //   398: aload_0        
        //   399: bipush          13
        //   401: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function13;.class
        //   404: aastore        
        //   405: aload_0        
        //   406: bipush          14
        //   408: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function14;.class
        //   411: aastore        
        //   412: aload_0        
        //   413: bipush          15
        //   415: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function15;.class
        //   418: aastore        
        //   419: aload_0        
        //   420: bipush          16
        //   422: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function16;.class
        //   425: aastore        
        //   426: aload_0        
        //   427: bipush          17
        //   429: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function17;.class
        //   432: aastore        
        //   433: aload_0        
        //   434: bipush          18
        //   436: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function18;.class
        //   439: aastore        
        //   440: aload_0        
        //   441: bipush          19
        //   443: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function19;.class
        //   446: aastore        
        //   447: aload_0        
        //   448: bipush          20
        //   450: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function20;.class
        //   453: aastore        
        //   454: aload_0        
        //   455: bipush          21
        //   457: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function21;.class
        //   460: aastore        
        //   461: aload_0        
        //   462: bipush          22
        //   464: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function22;.class
        //   467: aastore        
        //   468: aload_0        
        //   469: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   472: checkcast       Ljava/lang/Iterable;
        //   475: astore_0       
        //   476: nop            
        //   477: iconst_0       
        //   478: istore_1        /* $i$f$mapIndexed */
        //   479: aload_0         /* $this$mapIndexed$iv */
        //   480: astore_2       
        //   481: new             Ljava/util/ArrayList;
        //   484: dup            
        //   485: aload_0         /* $this$mapIndexed$iv */
        //   486: bipush          10
        //   488: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   491: invokespecial   java/util/ArrayList.<init>:(I)V
        //   494: checkcast       Ljava/util/Collection;
        //   497: astore_3        /* destination$iv$iv */
        //   498: iconst_0       
        //   499: istore          $i$f$mapIndexedTo
        //   501: iconst_0       
        //   502: istore          index$iv$iv
        //   504: aload_2         /* $this$mapIndexedTo$iv$iv */
        //   505: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   510: astore          6
        //   512: aload           6
        //   514: invokeinterface java/util/Iterator.hasNext:()Z
        //   519: ifeq            585
        //   522: aload           6
        //   524: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   529: astore          item$iv$iv
        //   531: aload_3         /* destination$iv$iv */
        //   532: iload           index$iv$iv
        //   534: iinc            index$iv$iv, 1
        //   537: istore          8
        //   539: iload           8
        //   541: ifge            547
        //   544: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   547: iload           8
        //   549: aload           item$iv$iv
        //   551: checkcast       Ljava/lang/Class;
        //   554: astore          9
        //   556: istore          10
        //   558: astore          12
        //   560: iconst_0       
        //   561: istore          $i$a$-mapIndexed-ReflectClassUtilKt$FUNCTION_CLASSES$1
        //   563: aload           clazz
        //   565: iload           i
        //   567: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   570: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   573: aload           12
        //   575: swap           
        //   576: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   581: pop            
        //   582: goto            512
        //   585: aload_3         /* destination$iv$iv */
        //   586: checkcast       Ljava/util/List;
        //   589: nop            
        //   590: checkcast       Ljava/lang/Iterable;
        //   593: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   596: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.FUNCTION_CLASSES:Ljava/util/Map;
        //   599: return         
        //    StackMapTable: 00 07 FF 00 7E 00 06 00 00 00 07 01 74 00 07 01 7A 00 00 F9 00 38 FD 00 34 00 07 01 7A F9 00 38 FE 00 DA 00 01 07 01 7A FF 00 22 00 09 00 00 00 07 01 74 00 01 07 01 7A 07 00 04 01 00 01 07 01 74 FF 00 25 00 04 00 00 00 07 01 74 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
