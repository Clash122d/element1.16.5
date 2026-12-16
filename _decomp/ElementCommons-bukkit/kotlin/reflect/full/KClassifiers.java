// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.SinceKotlin;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.KClassifierImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import java.lang.annotation.Annotation;
import kotlin.reflect.KTypeProjection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClassifier;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a6\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007\u001a.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\"\u001e\u0010\u0010\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015" }, d2 = { "createType", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClassifier;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "nullable", "", "annotations", "", "createKotlinType", "Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", "attributes", "Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;", "typeConstructor", "Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;", "starProjectedType", "getStarProjectedType$annotations", "(Lkotlin/reflect/KClassifier;)V", "getStarProjectedType", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KType;", "kotlin-reflection" })
@JvmName(name = "KClassifiers")
@SourceDebugExtension({ "SMAP\nKClassifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClassifiers.kt\nkotlin/reflect/full/KClassifiers\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1567#2:98\n1598#2,4:99\n1557#2:103\n1628#2,3:104\n*S KotlinDebug\n*F\n+ 1 KClassifiers.kt\nkotlin/reflect/full/KClassifiers\n*L\n69#1:98\n69#1:99,4\n95#1:103\n95#1:104,3\n*E\n" })
public final class KClassifiers
{
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final KType createType(@NotNull final KClassifier $this$createType, @NotNull final List<KTypeProjection> arguments, final boolean nullable, @NotNull final List<? extends Annotation> annotations) {
        Intrinsics.checkNotNullParameter($this$createType, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        final KClassifierImpl kClassifierImpl = ($this$createType instanceof KClassifierImpl) ? $this$createType : null;
        if (kClassifierImpl != null) {
            final ClassifierDescriptor descriptor2 = kClassifierImpl.getDescriptor();
            if (descriptor2 != null) {
                final ClassifierDescriptor descriptor = descriptor2;
                final TypeConstructor typeConstructor2 = descriptor.getTypeConstructor();
                Intrinsics.checkNotNullExpressionValue(typeConstructor2, "getTypeConstructor(...)");
                final TypeConstructor typeConstructor = typeConstructor2;
                final List<TypeParameterDescriptor> parameters2 = typeConstructor.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                final List parameters = parameters2;
                if (parameters.size() != arguments.size()) {
                    throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
                }
                final TypeAttributes typeAttributes = annotations.isEmpty() ? TypeAttributes.Companion.getEmpty() : TypeAttributes.Companion.getEmpty();
                return new KTypeImpl(createKotlinType(typeAttributes, typeConstructor, arguments, nullable), null, 2, null);
            }
        }
        throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + $this$createType + " (" + $this$createType.getClass() + ')');
    }
    
    private static final SimpleType createKotlinType(final TypeAttributes attributes, final TypeConstructor typeConstructor, final List<KTypeProjection> arguments, final boolean nullable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //     6: dup            
        //     7: ldc             "getParameters(...)"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: astore          parameters
        //    14: aload_0         /* attributes */
        //    15: aload_1         /* typeConstructor */
        //    16: aload_2         /* arguments */
        //    17: checkcast       Ljava/lang/Iterable;
        //    20: astore          5
        //    22: astore          19
        //    24: astore          18
        //    26: iconst_0       
        //    27: istore          $i$f$mapIndexed
        //    29: aload           $this$mapIndexed$iv
        //    31: astore          7
        //    33: new             Ljava/util/ArrayList;
        //    36: dup            
        //    37: aload           $this$mapIndexed$iv
        //    39: bipush          10
        //    41: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    44: invokespecial   java/util/ArrayList.<init>:(I)V
        //    47: checkcast       Ljava/util/Collection;
        //    50: astore          destination$iv$iv
        //    52: iconst_0       
        //    53: istore          $i$f$mapIndexedTo
        //    55: iconst_0       
        //    56: istore          index$iv$iv
        //    58: aload           $this$mapIndexedTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          11
        //    67: aload           11
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            315
        //    77: aload           11
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          item$iv$iv
        //    86: aload           destination$iv$iv
        //    88: iload           index$iv$iv
        //    90: iinc            index$iv$iv, 1
        //    93: istore          13
        //    95: iload           13
        //    97: ifge            103
        //   100: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   103: iload           13
        //   105: aload           item$iv$iv
        //   107: checkcast       Lkotlin/reflect/KTypeProjection;
        //   110: astore          14
        //   112: istore          15
        //   114: astore          20
        //   116: iconst_0       
        //   117: istore          $i$a$-mapIndexed-KClassifiers$createKotlinType$1
        //   119: aload           typeProjection
        //   121: invokevirtual   kotlin/reflect/KTypeProjection.getType:()Lkotlin/reflect/KType;
        //   124: checkcast       Lkotlin/reflect/jvm/internal/KTypeImpl;
        //   127: dup            
        //   128: ifnull          137
        //   131: invokevirtual   kotlin/reflect/jvm/internal/KTypeImpl.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   134: goto            139
        //   137: pop            
        //   138: aconst_null    
        //   139: astore          type
        //   141: aload           typeProjection
        //   143: invokevirtual   kotlin/reflect/KTypeProjection.getVariance:()Lkotlin/reflect/KVariance;
        //   146: dup            
        //   147: ifnonnull       155
        //   150: pop            
        //   151: iconst_m1      
        //   152: goto            163
        //   155: getstatic       kotlin/reflect/full/KClassifiers$WhenMappings.$EnumSwitchMapping$0:[I
        //   158: swap           
        //   159: invokevirtual   kotlin/reflect/KVariance.ordinal:()I
        //   162: iaload         
        //   163: tableswitch {
        //               -2: 262
        //               -1: 294
        //                0: 196
        //                1: 218
        //                2: 240
        //          default: 294
        //        }
        //   196: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   199: dup            
        //   200: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   203: aload           type
        //   205: dup            
        //   206: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   209: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   212: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   215: goto            302
        //   218: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   221: dup            
        //   222: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   225: aload           type
        //   227: dup            
        //   228: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   231: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   234: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   237: goto            302
        //   240: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   243: dup            
        //   244: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   247: aload           type
        //   249: dup            
        //   250: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   253: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   256: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   259: goto            302
        //   262: new             Lkotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   265: dup            
        //   266: aload           parameters
        //   268: iload           index
        //   270: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   275: dup            
        //   276: ldc_w           "get(...)"
        //   279: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   282: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   285: invokespecial   kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   288: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionBase;
        //   291: goto            302
        //   294: new             Lkotlin/NoWhenBranchMatchedException;
        //   297: dup            
        //   298: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   301: athrow         
        //   302: nop            
        //   303: aload           20
        //   305: swap           
        //   306: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   311: pop            
        //   312: goto            67
        //   315: aload           destination$iv$iv
        //   317: checkcast       Ljava/util/List;
        //   320: nop            
        //   321: astore          20
        //   323: aload           18
        //   325: aload           19
        //   327: aload           20
        //   329: iload_3         /* nullable */
        //   330: aconst_null    
        //   331: bipush          16
        //   333: aconst_null    
        //   334: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType$default:(Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLkotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   337: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List<Lkotlin/reflect/KTypeProjection;>;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    StackMapTable: 00 0D FF 00 43 00 14 00 00 00 01 07 00 71 00 00 00 07 00 C9 00 01 07 00 CF 00 00 00 00 00 00 07 00 36 07 00 7E 00 00 FF 00 23 00 14 00 00 00 01 07 00 71 00 00 00 07 00 C9 00 01 07 00 CF 07 00 04 01 00 00 00 00 07 00 36 07 00 7E 00 01 07 00 C9 FF 00 21 00 15 00 00 00 01 07 00 71 00 00 00 07 00 C9 00 01 07 00 CF 00 00 07 00 2E 01 00 00 07 00 36 07 00 7E 07 00 C9 00 01 07 00 A1 41 07 00 A6 FF 00 0F 00 15 00 00 00 01 07 00 71 00 00 00 07 00 C9 00 01 07 00 CF 00 00 00 01 00 07 00 A6 07 00 36 07 00 7E 07 00 C9 00 01 07 00 E6 47 01 FF 00 20 00 15 00 00 00 01 07 00 71 00 00 00 07 00 C9 00 01 07 00 CF 00 00 00 00 00 07 00 A6 07 00 36 07 00 7E 07 00 C9 00 00 15 15 FF 00 15 00 15 00 00 00 01 07 00 71 00 00 00 07 00 C9 00 01 07 00 CF 00 00 00 01 00 00 07 00 36 07 00 7E 07 00 C9 00 00 FF 00 1F 00 00 00 00 FF 00 07 00 15 00 00 00 01 07 00 71 00 00 00 07 00 C9 00 01 07 00 CF 00 00 00 00 00 00 07 00 36 07 00 7E 07 00 C9 00 01 07 00 FE FF 00 0C 00 14 00 00 00 01 00 00 00 00 07 00 C9 00 00 00 00 00 00 00 00 00 07 00 36 07 00 7E 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final KType getStarProjectedType(@NotNull final KClassifier $this$starProjectedType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$starProjectedType */
        //     7: instanceof      Lkotlin/reflect/jvm/internal/KClassifierImpl;
        //    10: ifeq            20
        //    13: aload_0         /* $this$starProjectedType */
        //    14: checkcast       Lkotlin/reflect/jvm/internal/KClassifierImpl;
        //    17: goto            21
        //    20: aconst_null    
        //    21: dup            
        //    22: ifnull          34
        //    25: invokeinterface kotlin/reflect/jvm/internal/KClassifierImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    30: dup            
        //    31: ifnonnull       46
        //    34: pop            
        //    35: aload_0         /* $this$starProjectedType */
        //    36: aconst_null    
        //    37: iconst_0       
        //    38: aconst_null    
        //    39: bipush          7
        //    41: aconst_null    
        //    42: invokestatic    kotlin/reflect/full/KClassifiers.createType$default:(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)Lkotlin/reflect/KType;
        //    45: areturn        
        //    46: astore_1        /* descriptor */
        //    47: aload_1         /* descriptor */
        //    48: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    53: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    58: dup            
        //    59: ldc             "getParameters(...)"
        //    61: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    64: astore_2        /* typeParameters */
        //    65: aload_2         /* typeParameters */
        //    66: invokeinterface java/util/List.isEmpty:()Z
        //    71: ifeq            85
        //    74: aload_0         /* $this$starProjectedType */
        //    75: aconst_null    
        //    76: iconst_0       
        //    77: aconst_null    
        //    78: bipush          7
        //    80: aconst_null    
        //    81: invokestatic    kotlin/reflect/full/KClassifiers.createType$default:(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)Lkotlin/reflect/KType;
        //    84: areturn        
        //    85: aload_0         /* $this$starProjectedType */
        //    86: aload_2         /* typeParameters */
        //    87: checkcast       Ljava/lang/Iterable;
        //    90: astore_3       
        //    91: astore          12
        //    93: iconst_0       
        //    94: istore          $i$f$map
        //    96: aload_3         /* $this$map$iv */
        //    97: astore          5
        //    99: new             Ljava/util/ArrayList;
        //   102: dup            
        //   103: aload_3         /* $this$map$iv */
        //   104: bipush          10
        //   106: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   109: invokespecial   java/util/ArrayList.<init>:(I)V
        //   112: checkcast       Ljava/util/Collection;
        //   115: astore          destination$iv$iv
        //   117: iconst_0       
        //   118: istore          $i$f$mapTo
        //   120: aload           $this$mapTo$iv$iv
        //   122: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   127: astore          8
        //   129: aload           8
        //   131: invokeinterface java/util/Iterator.hasNext:()Z
        //   136: ifeq            180
        //   139: aload           8
        //   141: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   146: astore          item$iv$iv
        //   148: aload           destination$iv$iv
        //   150: aload           item$iv$iv
        //   152: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   155: astore          10
        //   157: astore          13
        //   159: iconst_0       
        //   160: istore          $i$a$-map-KClassifiers$starProjectedType$1
        //   162: getstatic       kotlin/reflect/KTypeProjection.Companion:Lkotlin/reflect/KTypeProjection$Companion;
        //   165: invokevirtual   kotlin/reflect/KTypeProjection$Companion.getSTAR:()Lkotlin/reflect/KTypeProjection;
        //   168: aload           13
        //   170: swap           
        //   171: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   176: pop            
        //   177: goto            129
        //   180: aload           destination$iv$iv
        //   182: checkcast       Ljava/util/List;
        //   185: nop            
        //   186: aload           12
        //   188: swap           
        //   189: iconst_0       
        //   190: aconst_null    
        //   191: bipush          6
        //   193: aconst_null    
        //   194: invokestatic    kotlin/reflect/full/KClassifiers.createType$default:(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)Lkotlin/reflect/KType;
        //   197: areturn        
        //    StackMapTable: 00 07 14 40 07 00 48 4C 07 00 04 4B 07 00 73 FD 00 26 00 07 00 71 FF 00 2B 00 0D 00 00 00 00 00 00 07 00 C9 00 07 00 CF 00 00 00 07 00 4E 00 00 FF 00 32 00 0D 00 00 00 00 00 00 07 00 C9 00 00 00 00 00 07 00 4E 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
