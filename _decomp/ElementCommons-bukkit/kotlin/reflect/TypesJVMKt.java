// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect;

import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import kotlin.NoWhenBranchMatchedException;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.ExperimentalStdlibApi;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0016\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\u0003\u001a\"\u0010\n\u001a\u00020\u00012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0002\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u000f8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011¨\u0006\u0015" }, d2 = { "javaType", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KType;", "getJavaType$annotations", "(Lkotlin/reflect/KType;)V", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "computeJavaType", "forceWrapper", "", "createPossiblyInnerType", "jClass", "Ljava/lang/Class;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "(Lkotlin/reflect/KTypeProjection;)V", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;", "typeToString", "", "type", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1#2:231\n1557#3:232\n1628#3,3:233\n1557#3:236\n1628#3,3:237\n1557#3:240\n1628#3,3:241\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n*L\n69#1:232\n69#1:233,3\n71#1:236\n71#1:237,3\n77#1:240\n77#1:241,3\n*E\n" })
public final class TypesJVMKt
{
    @NotNull
    public static final Type getJavaType(@NotNull final KType $this$javaType) {
        Intrinsics.checkNotNullParameter($this$javaType, "<this>");
        if ($this$javaType instanceof KTypeBase) {
            final Type javaType = ((KTypeBase)$this$javaType).getJavaType();
            if (javaType != null) {
                final Type it = javaType;
                final int n = 0;
                return it;
            }
        }
        return computeJavaType$default($this$javaType, false, 1, null);
    }
    
    @ExperimentalStdlibApi
    private static final Type computeJavaType(final KType $this$computeJavaType, final boolean forceWrapper) {
        final KClassifier classifier = $this$computeJavaType.getClassifier();
        if (classifier instanceof KTypeParameter) {
            return new TypeVariableImpl((KTypeParameter)classifier);
        }
        if (!(classifier instanceof KClass)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + $this$computeJavaType);
        }
        final Class jClass = forceWrapper ? JvmClassMappingKt.getJavaObjectType((KClass<Object>)classifier) : JvmClassMappingKt.getJavaClass((KClass<Object>)classifier);
        final List arguments = $this$computeJavaType.getArguments();
        if (arguments.isEmpty()) {
            return jClass;
        }
        if (!jClass.isArray()) {
            return createPossiblyInnerType(jClass, arguments);
        }
        if (jClass.getComponentType().isPrimitive()) {
            return jClass;
        }
        final KTypeProjection kTypeProjection = CollectionsKt___CollectionsKt.singleOrNull((List<? extends KTypeProjection>)arguments);
        if (kTypeProjection == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + $this$computeJavaType);
        }
        final KTypeProjection kTypeProjection2 = kTypeProjection;
        final KVariance variance = kTypeProjection2.component1();
        final KType elementType = kTypeProjection2.component2();
        final KVariance kVariance = variance;
        return switch ((kVariance == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[kVariance.ordinal()]) {
            case -1,  1 -> jClass;
            case 2,  3 -> {
                final KType object = elementType;
                Intrinsics.checkNotNull(object);
                final Type javaElementType = computeJavaType$default(object, false, 1, null);
                yield (javaElementType instanceof Class) ? jClass : new GenericArrayTypeImpl(javaElementType);
            }
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    static /* synthetic */ Type computeJavaType$default(final KType $this$computeJavaType, boolean forceWrapper, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            forceWrapper = false;
        }
        return computeJavaType($this$computeJavaType, forceWrapper);
    }
    
    @ExperimentalStdlibApi
    private static final Type createPossiblyInnerType(final Class<?> jClass, final List<KTypeProjection> arguments) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/Class.getDeclaringClass:()Ljava/lang/Class;
        //     4: dup            
        //     5: ifnonnull       146
        //     8: pop            
        //     9: aload_0         /* jClass */
        //    10: aconst_null    
        //    11: aload_1         /* arguments */
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore          4
        //    17: astore          14
        //    19: astore          13
        //    21: iconst_0       
        //    22: istore          $i$f$map
        //    24: aload           $this$map$iv
        //    26: astore          6
        //    28: new             Ljava/util/ArrayList;
        //    31: dup            
        //    32: aload           $this$map$iv
        //    34: bipush          10
        //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    39: invokespecial   java/util/ArrayList.<init>:(I)V
        //    42: checkcast       Ljava/util/Collection;
        //    45: astore          destination$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$mapTo
        //    50: aload           $this$mapTo$iv$iv
        //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    57: astore          9
        //    59: aload           9
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            109
        //    69: aload           9
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          item$iv$iv
        //    78: aload           destination$iv$iv
        //    80: aload           item$iv$iv
        //    82: checkcast       Lkotlin/reflect/KTypeProjection;
        //    85: astore          11
        //    87: astore          15
        //    89: iconst_0       
        //    90: istore          $i$a$-map-TypesJVMKt$createPossiblyInnerType$ownerClass$1
        //    92: aload           p0
        //    94: invokestatic    kotlin/reflect/TypesJVMKt.getJavaType:(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;
        //    97: aload           15
        //    99: swap           
        //   100: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   105: pop            
        //   106: goto            59
        //   109: aload           destination$iv$iv
        //   111: checkcast       Ljava/util/List;
        //   114: nop            
        //   115: astore          15
        //   117: aload           13
        //   119: aload           14
        //   121: aload           15
        //   123: astore          16
        //   125: astore          17
        //   127: astore          18
        //   129: new             Lkotlin/reflect/ParameterizedTypeImpl;
        //   132: dup            
        //   133: aload           18
        //   135: aload           17
        //   137: aload           16
        //   139: invokespecial   kotlin/reflect/ParameterizedTypeImpl.<init>:(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/List;)V
        //   142: checkcast       Ljava/lang/reflect/Type;
        //   145: areturn        
        //   146: astore_2        /* ownerClass */
        //   147: aload_0         /* jClass */
        //   148: invokevirtual   java/lang/Class.getModifiers:()I
        //   151: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   154: ifeq            294
        //   157: aload_0         /* jClass */
        //   158: aload_2         /* ownerClass */
        //   159: checkcast       Ljava/lang/reflect/Type;
        //   162: aload_1         /* arguments */
        //   163: checkcast       Ljava/lang/Iterable;
        //   166: astore_3       
        //   167: astore          14
        //   169: astore          13
        //   171: iconst_0       
        //   172: istore          $i$f$map
        //   174: aload_3         /* $this$map$iv */
        //   175: astore          5
        //   177: new             Ljava/util/ArrayList;
        //   180: dup            
        //   181: aload_3         /* $this$map$iv */
        //   182: bipush          10
        //   184: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   187: invokespecial   java/util/ArrayList.<init>:(I)V
        //   190: checkcast       Ljava/util/Collection;
        //   193: astore          destination$iv$iv
        //   195: iconst_0       
        //   196: istore          $i$f$mapTo
        //   198: aload           $this$mapTo$iv$iv
        //   200: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   205: astore          8
        //   207: aload           8
        //   209: invokeinterface java/util/Iterator.hasNext:()Z
        //   214: ifeq            257
        //   217: aload           8
        //   219: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   224: astore          item$iv$iv
        //   226: aload           destination$iv$iv
        //   228: aload           item$iv$iv
        //   230: checkcast       Lkotlin/reflect/KTypeProjection;
        //   233: astore          10
        //   235: astore          15
        //   237: iconst_0       
        //   238: istore          $i$a$-map-TypesJVMKt$createPossiblyInnerType$1
        //   240: aload           p0
        //   242: invokestatic    kotlin/reflect/TypesJVMKt.getJavaType:(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;
        //   245: aload           15
        //   247: swap           
        //   248: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   253: pop            
        //   254: goto            207
        //   257: aload           destination$iv$iv
        //   259: checkcast       Ljava/util/List;
        //   262: nop            
        //   263: astore          15
        //   265: aload           13
        //   267: aload           14
        //   269: aload           15
        //   271: astore          19
        //   273: astore          20
        //   275: astore          21
        //   277: new             Lkotlin/reflect/ParameterizedTypeImpl;
        //   280: dup            
        //   281: aload           21
        //   283: aload           20
        //   285: aload           19
        //   287: invokespecial   kotlin/reflect/ParameterizedTypeImpl.<init>:(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/List;)V
        //   290: checkcast       Ljava/lang/reflect/Type;
        //   293: areturn        
        //   294: aload_0         /* jClass */
        //   295: invokevirtual   java/lang/Class.getTypeParameters:()[Ljava/lang/reflect/TypeVariable;
        //   298: arraylength    
        //   299: istore_3        /* n */
        //   300: aload_0         /* jClass */
        //   301: aload_2         /* ownerClass */
        //   302: aload_1         /* arguments */
        //   303: iload_3         /* n */
        //   304: aload_1         /* arguments */
        //   305: invokeinterface java/util/List.size:()I
        //   310: invokeinterface java/util/List.subList:(II)Ljava/util/List;
        //   315: invokestatic    kotlin/reflect/TypesJVMKt.createPossiblyInnerType:(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;
        //   318: aload_1         /* arguments */
        //   319: iconst_0       
        //   320: iload_3         /* n */
        //   321: invokeinterface java/util/List.subList:(II)Ljava/util/List;
        //   326: checkcast       Ljava/lang/Iterable;
        //   329: astore          4
        //   331: astore          14
        //   333: astore          13
        //   335: iconst_0       
        //   336: istore          $i$f$map
        //   338: aload           $this$map$iv
        //   340: astore          6
        //   342: new             Ljava/util/ArrayList;
        //   345: dup            
        //   346: aload           $this$map$iv
        //   348: bipush          10
        //   350: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   353: invokespecial   java/util/ArrayList.<init>:(I)V
        //   356: checkcast       Ljava/util/Collection;
        //   359: astore          destination$iv$iv
        //   361: iconst_0       
        //   362: istore          $i$f$mapTo
        //   364: aload           $this$mapTo$iv$iv
        //   366: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   371: astore          9
        //   373: aload           9
        //   375: invokeinterface java/util/Iterator.hasNext:()Z
        //   380: ifeq            423
        //   383: aload           9
        //   385: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   390: astore          item$iv$iv
        //   392: aload           destination$iv$iv
        //   394: aload           item$iv$iv
        //   396: checkcast       Lkotlin/reflect/KTypeProjection;
        //   399: astore          11
        //   401: astore          15
        //   403: iconst_0       
        //   404: istore          $i$a$-map-TypesJVMKt$createPossiblyInnerType$2
        //   406: aload           p0
        //   408: invokestatic    kotlin/reflect/TypesJVMKt.getJavaType:(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;
        //   411: aload           15
        //   413: swap           
        //   414: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   419: pop            
        //   420: goto            373
        //   423: aload           destination$iv$iv
        //   425: checkcast       Ljava/util/List;
        //   428: nop            
        //   429: astore          15
        //   431: aload           13
        //   433: aload           14
        //   435: aload           15
        //   437: astore          22
        //   439: astore          23
        //   441: astore          24
        //   443: new             Lkotlin/reflect/ParameterizedTypeImpl;
        //   446: dup            
        //   447: aload           24
        //   449: aload           23
        //   451: aload           22
        //   453: invokespecial   kotlin/reflect/ParameterizedTypeImpl.<init>:(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/List;)V
        //   456: checkcast       Ljava/lang/reflect/Type;
        //   459: areturn        
        //    Signature:
        //  (Ljava/lang/Class<*>;Ljava/util/List<Lkotlin/reflect/KTypeProjection;>;)Ljava/lang/reflect/Type;
        //    StackMapTable: 00 08 FF 00 3B 00 0F 07 00 6C 07 00 72 00 00 07 00 D6 01 07 00 D6 07 00 E1 01 07 00 E7 00 00 00 07 00 6C 05 00 00 31 FF 00 24 00 02 07 00 6C 07 00 72 00 01 07 00 6C FF 00 3C 00 0F 07 00 6C 07 00 72 07 00 6C 07 00 D6 01 07 00 D6 07 00 E1 01 07 00 E7 00 00 00 00 07 00 6C 07 00 5D 00 00 31 FF 00 24 00 03 07 00 6C 07 00 72 07 00 6C 00 00 FF 00 4E 00 0F 07 00 6C 07 00 72 07 00 6C 01 07 00 D6 01 07 00 D6 07 00 E1 01 07 00 E7 00 00 00 07 00 6C 07 00 5D 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Type getJavaType(final KTypeProjection $this$javaType) {
        final KVariance variance2 = $this$javaType.getVariance();
        if (variance2 == null) {
            return WildcardTypeImpl.Companion.getSTAR();
        }
        final KVariance variance = variance2;
        final KType type2 = $this$javaType.getType();
        Intrinsics.checkNotNull(type2);
        final KType type = type2;
        return switch (WhenMappings.$EnumSwitchMapping$0[variance.ordinal()]) {
            case 2 -> computeJavaType(type, true);
            case 1 -> new WildcardTypeImpl(null, computeJavaType(type, true));
            case 3 -> new WildcardTypeImpl(computeJavaType(type, true), null);
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private static final String typeToString(final Type type) {
        String s;
        if (type instanceof Class) {
            if (((Class)type).isArray()) {
                final Sequence unwrap = SequencesKt__SequencesKt.generateSequence(type, (Function1<? super Type, ? extends Type>)TypesJVMKt$typeToString$unwrap.TypesJVMKt$typeToString$unwrap$1.INSTANCE);
                s = SequencesKt___SequencesKt.last((Sequence<? extends Class>)unwrap).getName() + StringsKt__StringsJVMKt.repeat("[]", SequencesKt___SequencesKt.count((Sequence<?>)unwrap));
            }
            else {
                Intrinsics.checkNotNullExpressionValue(s = ((Class)type).getName(), "getName(...)");
            }
        }
        else {
            s = type.toString();
        }
        return s;
    }
}
