// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.kotlin;

import org.jetbrains.annotations.Nullable;
import java.lang.reflect.AnnotatedType;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.reflect.KParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.FieldDiscoverer;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0005JN\u0010\u0006\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0018\u00010\u0007\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2 \u0010\u000b\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0004\u0012\u0002H\b0\fH\u0016¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer;", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldDiscoverer;", "", "Lkotlin/reflect/KParameter;", "", "()V", "discover", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldDiscoverer$InstanceFactory;", "V", "target", "Ljava/lang/reflect/AnnotatedType;", "collector", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldDiscoverer$FieldCollector;", "extra-kotlin" })
final class DataClassFieldDiscoverer implements FieldDiscoverer<Map<KParameter, Object>>
{
    @NotNull
    public static final DataClassFieldDiscoverer INSTANCE;
    
    @Nullable
    @Override
    public <V> InstanceFactory<Map<KParameter, Object>> discover(@NotNull final AnnotatedType target, @NotNull final FieldCollector<Map<KParameter, Object>, V> collector) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "target"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* collector */
        //     7: ldc             "collector"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* target */
        //    13: invokeinterface java/lang/reflect/AnnotatedType.getType:()Ljava/lang/reflect/Type;
        //    18: invokestatic    ru/elementcraft/commons/__libraries__/io/leangen/geantyref/GenericTypeReflector.erase:(Ljava/lang/reflect/Type;)Ljava/lang/Class;
        //    21: dup            
        //    22: ldc             "erase(target.type)"
        //    24: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    30: astore_3        /* klass */
        //    31: aload_3         /* klass */
        //    32: invokeinterface kotlin/reflect/KClass.isData:()Z
        //    37: ifne            42
        //    40: aconst_null    
        //    41: areturn        
        //    42: aload_3         /* klass */
        //    43: invokestatic    kotlin/reflect/full/KClasses.getPrimaryConstructor:(Lkotlin/reflect/KClass;)Lkotlin/reflect/KFunction;
        //    46: dup            
        //    47: ifnull          53
        //    50: goto            56
        //    53: pop            
        //    54: aconst_null    
        //    55: areturn        
        //    56: astore          constructor
        //    58: aload           constructor
        //    60: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaMethod:(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;
        //    63: pop            
        //    64: aload           constructor
        //    66: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaConstructor:(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;
        //    69: dup            
        //    70: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    73: invokevirtual   java/lang/reflect/Constructor.getAnnotatedParameterTypes:()[Ljava/lang/reflect/AnnotatedType;
        //    76: astore          annotatedTypes
        //    78: aload_3         /* klass */
        //    79: invokestatic    kotlin/reflect/full/KClasses.getMemberProperties:(Lkotlin/reflect/KClass;)Ljava/util/Collection;
        //    82: astore          properties
        //    84: aload           constructor
        //    86: invokeinterface kotlin/reflect/KFunction.getParameters:()Ljava/util/List;
        //    91: checkcast       Ljava/lang/Iterable;
        //    94: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    97: aload           annotatedTypes
        //    99: dup            
        //   100: ldc             "annotatedTypes"
        //   102: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   105: invokestatic    kotlin/collections/ArraysKt.asSequence:([Ljava/lang/Object;)Lkotlin/sequences/Sequence;
        //   108: invokestatic    kotlin/sequences/SequencesKt.zip:(Lkotlin/sequences/Sequence;Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;
        //   111: astore          $this$forEach$iv
        //   113: iconst_0       
        //   114: istore          $i$f$forEach
        //   116: aload           $this$forEach$iv
        //   118: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   123: astore          9
        //   125: aload           9
        //   127: invokeinterface java/util/Iterator.hasNext:()Z
        //   132: ifeq            365
        //   135: aload           9
        //   137: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   142: astore          element$iv
        //   144: aload           element$iv
        //   146: checkcast       Lkotlin/Pair;
        //   149: astore          $dstr$param$type
        //   151: iconst_0       
        //   152: istore          $i$a$-forEach-DataClassFieldDiscoverer$discover$1
        //   154: aload           $dstr$param$type
        //   156: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   159: checkcast       Lkotlin/reflect/KParameter;
        //   162: astore          13
        //   164: aload           $dstr$param$type
        //   166: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   169: checkcast       Ljava/lang/reflect/AnnotatedType;
        //   172: astore          type
        //   174: aload           type
        //   176: aload_1         /* target */
        //   177: invokestatic    ru/elementcraft/commons/__libraries__/io/leangen/geantyref/GenericTypeReflector.resolveType:(Ljava/lang/reflect/AnnotatedType;Ljava/lang/reflect/AnnotatedType;)Ljava/lang/reflect/AnnotatedType;
        //   180: astore          resolvedType
        //   182: aload           properties
        //   184: checkcast       Ljava/lang/Iterable;
        //   187: astore          $this$first$iv
        //   189: iconst_0       
        //   190: istore          $i$f$first
        //   192: aload           $this$first$iv
        //   194: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   199: astore          18
        //   201: aload           18
        //   203: invokeinterface java/util/Iterator.hasNext:()Z
        //   208: ifeq            255
        //   211: aload           18
        //   213: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   218: astore          element$iv
        //   220: aload           element$iv
        //   222: checkcast       Lkotlin/reflect/KProperty1;
        //   225: astore          it
        //   227: iconst_0       
        //   228: istore          $i$a$-first-DataClassFieldDiscoverer$discover$1$field$1
        //   230: aload           it
        //   232: invokeinterface kotlin/reflect/KProperty1.getName:()Ljava/lang/String;
        //   237: aload           param
        //   239: invokeinterface kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   244: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   247: ifeq            201
        //   250: aload           element$iv
        //   252: goto            268
        //   255: new             Ljava/util/NoSuchElementException;
        //   258: dup            
        //   259: ldc             "Collection contains no element matching the predicate."
        //   261: invokespecial   java/util/NoSuchElementException.<init>:(Ljava/lang/String;)V
        //   264: checkcast       Ljava/lang/Throwable;
        //   267: athrow         
        //   268: checkcast       Lkotlin/reflect/KProperty1;
        //   271: astore          field
        //   273: aload_2         /* collector */
        //   274: aload           param
        //   276: invokeinterface kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   281: aload           resolvedType
        //   283: iconst_3       
        //   284: anewarray       Ljava/lang/reflect/AnnotatedElement;
        //   287: dup            
        //   288: iconst_0       
        //   289: aload           param
        //   291: invokeinterface kotlin/reflect/KParameter.getType:()Lkotlin/reflect/KType;
        //   296: checkcast       Lkotlin/reflect/KAnnotatedElement;
        //   299: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/ObjectMappingKt.access$getJavaElement$p:(Lkotlin/reflect/KAnnotatedElement;)Ljava/lang/reflect/AnnotatedElement;
        //   302: aastore        
        //   303: dup            
        //   304: iconst_1       
        //   305: aload           param
        //   307: checkcast       Lkotlin/reflect/KAnnotatedElement;
        //   310: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/ObjectMappingKt.access$getJavaElement$p:(Lkotlin/reflect/KAnnotatedElement;)Ljava/lang/reflect/AnnotatedElement;
        //   313: aastore        
        //   314: dup            
        //   315: iconst_2       
        //   316: aload           field
        //   318: checkcast       Lkotlin/reflect/KProperty;
        //   321: invokestatic    kotlin/reflect/jvm/ReflectJvmMapping.getJavaField:(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;
        //   324: checkcast       Ljava/lang/reflect/AnnotatedElement;
        //   327: aastore        
        //   328: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/Types.combinedAnnotations:([Ljava/lang/reflect/AnnotatedElement;)Ljava/lang/reflect/AnnotatedElement;
        //   331: new             Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$1;
        //   334: dup            
        //   335: aload           param
        //   337: invokespecial   ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$1.<init>:(Lkotlin/reflect/KParameter;)V
        //   340: checkcast       Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldData$Deserializer;
        //   343: new             Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$2;
        //   346: dup            
        //   347: aload           field
        //   349: invokespecial   ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$2.<init>:(Lkotlin/reflect/KProperty1;)V
        //   352: checkcast       Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;
        //   355: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldDiscoverer$FieldCollector.accept:(Ljava/lang/String;Ljava/lang/reflect/AnnotatedType;Ljava/lang/reflect/AnnotatedElement;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldData$Deserializer;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;)V
        //   360: nop            
        //   361: nop            
        //   362: goto            125
        //   365: nop            
        //   366: new             Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$2;
        //   369: dup            
        //   370: aload           constructor
        //   372: invokespecial   ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$2.<init>:(Lkotlin/reflect/KFunction;)V
        //   375: checkcast       Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldDiscoverer$InstanceFactory;
        //   378: areturn        
        //    Signature:
        //  <V:Ljava/lang/Object;>(Ljava/lang/reflect/AnnotatedType;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldDiscoverer$FieldCollector<Ljava/util/Map<Lkotlin/reflect/KParameter;Ljava/lang/Object;>;TV;>;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/FieldDiscoverer$InstanceFactory<Ljava/util/Map<Lkotlin/reflect/KParameter;Ljava/lang/Object;>;>;
        //    StackMapTable: 00 08 FC 00 2A 07 00 48 4A 07 00 54 42 07 00 54 FF 00 44 00 0A 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 00 00 FF 00 4B 00 13 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 07 00 05 07 00 9C 01 07 00 A1 07 00 31 07 00 31 07 00 72 01 07 00 93 00 00 35 FF 00 0C 00 16 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 07 00 05 07 00 9C 01 07 00 A1 07 00 31 07 00 31 07 00 72 01 07 00 93 07 00 05 07 00 AB 01 00 01 07 00 05 FF 00 60 00 0A 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 00 00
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
    
    private DataClassFieldDiscoverer() {
    }
    
    static {
        INSTANCE = new DataClassFieldDiscoverer();
    }
}
