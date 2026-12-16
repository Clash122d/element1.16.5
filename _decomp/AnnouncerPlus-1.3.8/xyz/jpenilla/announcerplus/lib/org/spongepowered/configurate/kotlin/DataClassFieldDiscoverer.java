// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin;

import org.jetbrains.annotations.Nullable;
import java.lang.reflect.AnnotatedType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KParameter;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.FieldDiscoverer;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0005JN\u0010\u0006\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0018\u00010\u0007\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2 \u0010\u000b\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0004\u0012\u0002H\b0\fH\u0016¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;", "", "()V", "discover", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer$InstanceFactory;", "V", "target", "Ljava/lang/reflect/AnnotatedType;", "collector", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer$FieldCollector;", "extra-kotlin" })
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
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* collector */
        //     7: ldc             "collector"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* target */
        //    13: invokeinterface java/lang/reflect/AnnotatedType.getType:()Ljava/lang/reflect/Type;
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/io/leangen/geantyref/GenericTypeReflector.erase:(Ljava/lang/reflect/Type;)Ljava/lang/Class;
        //    21: dup            
        //    22: ldc             "erase(target.type)"
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    30: astore_3        /* klass */
        //    31: aload_3         /* klass */
        //    32: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass.isData:()Z
        //    37: ifne            42
        //    40: aconst_null    
        //    41: areturn        
        //    42: aload_3         /* klass */
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KClasses.getPrimaryConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
        //    46: dup            
        //    47: ifnull          53
        //    50: goto            56
        //    53: pop            
        //    54: aconst_null    
        //    55: areturn        
        //    56: astore          constructor
        //    58: aload           constructor
        //    60: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/ReflectJvmMapping.getJavaMethod:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;)Ljava/lang/reflect/Method;
        //    63: pop            
        //    64: aload           constructor
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/ReflectJvmMapping.getJavaConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;
        //    69: dup            
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    73: invokevirtual   java/lang/reflect/Constructor.getAnnotatedParameterTypes:()[Ljava/lang/reflect/AnnotatedType;
        //    76: astore          annotatedTypes
        //    78: aload_3         /* klass */
        //    79: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KClasses.getMemberProperties:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/util/Collection;
        //    82: astore          properties
        //    84: aload           constructor
        //    86: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction.getParameters:()Ljava/util/List;
        //    91: checkcast       Ljava/lang/Iterable;
        //    94: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    97: aload           annotatedTypes
        //    99: dup            
        //   100: ldc             "annotatedTypes"
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.asSequence:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.zip:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   111: astore          $this$forEach$iv
        //   113: iconst_0       
        //   114: istore          $i$f$forEach
        //   116: aload           $this$forEach$iv
        //   118: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   123: astore          9
        //   125: aload           9
        //   127: invokeinterface java/util/Iterator.hasNext:()Z
        //   132: ifeq            365
        //   135: aload           9
        //   137: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   142: astore          element$iv
        //   144: aload           element$iv
        //   146: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   149: astore          $dstr$param$type
        //   151: iconst_0       
        //   152: istore          $i$a$-forEach-DataClassFieldDiscoverer$discover$1
        //   154: aload           $dstr$param$type
        //   156: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   159: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;
        //   162: astore          13
        //   164: aload           $dstr$param$type
        //   166: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   169: checkcast       Ljava/lang/reflect/AnnotatedType;
        //   172: astore          type
        //   174: aload           type
        //   176: aload_1         /* target */
        //   177: invokestatic    xyz/jpenilla/announcerplus/lib/io/leangen/geantyref/GenericTypeReflector.resolveType:(Ljava/lang/reflect/AnnotatedType;Ljava/lang/reflect/AnnotatedType;)Ljava/lang/reflect/AnnotatedType;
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
        //   222: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty1;
        //   225: astore          it
        //   227: iconst_0       
        //   228: istore          $i$a$-first-DataClassFieldDiscoverer$discover$1$field$1
        //   230: aload           it
        //   232: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty1.getName:()Ljava/lang/String;
        //   237: aload           param
        //   239: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   244: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   247: ifeq            201
        //   250: aload           element$iv
        //   252: goto            268
        //   255: new             Ljava/util/NoSuchElementException;
        //   258: dup            
        //   259: ldc             "Collection contains no element matching the predicate."
        //   261: invokespecial   java/util/NoSuchElementException.<init>:(Ljava/lang/String;)V
        //   264: checkcast       Ljava/lang/Throwable;
        //   267: athrow         
        //   268: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty1;
        //   271: astore          field
        //   273: aload_2         /* collector */
        //   274: aload           param
        //   276: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter.getName:()Ljava/lang/String;
        //   281: aload           resolvedType
        //   283: iconst_3       
        //   284: anewarray       Ljava/lang/reflect/AnnotatedElement;
        //   287: dup            
        //   288: iconst_0       
        //   289: aload           param
        //   291: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   296: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KAnnotatedElement;
        //   299: invokestatic    xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/ObjectMappingKt.access$getJavaElement$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KAnnotatedElement;)Ljava/lang/reflect/AnnotatedElement;
        //   302: aastore        
        //   303: dup            
        //   304: iconst_1       
        //   305: aload           param
        //   307: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KAnnotatedElement;
        //   310: invokestatic    xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/ObjectMappingKt.access$getJavaElement$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KAnnotatedElement;)Ljava/lang/reflect/AnnotatedElement;
        //   313: aastore        
        //   314: dup            
        //   315: iconst_2       
        //   316: aload           field
        //   318: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;
        //   321: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/ReflectJvmMapping.getJavaField:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;)Ljava/lang/reflect/Field;
        //   324: checkcast       Ljava/lang/reflect/AnnotatedElement;
        //   327: aastore        
        //   328: invokestatic    xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/util/Types.combinedAnnotations:([Ljava/lang/reflect/AnnotatedElement;)Ljava/lang/reflect/AnnotatedElement;
        //   331: new             Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$1;
        //   334: dup            
        //   335: aload           param
        //   337: invokespecial   xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;)V
        //   340: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldData$Deserializer;
        //   343: new             Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$2;
        //   346: dup            
        //   347: aload           field
        //   349: invokespecial   xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$1$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty1;)V
        //   352: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/util/CheckedFunction;
        //   355: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer$FieldCollector.accept:(Ljava/lang/String;Ljava/lang/reflect/AnnotatedType;Ljava/lang/reflect/AnnotatedElement;Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldData$Deserializer;Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/util/CheckedFunction;)V
        //   360: nop            
        //   361: nop            
        //   362: goto            125
        //   365: nop            
        //   366: new             Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$2;
        //   369: dup            
        //   370: aload           constructor
        //   372: invokespecial   xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/DataClassFieldDiscoverer$discover$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;)V
        //   375: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer$InstanceFactory;
        //   378: areturn        
        //    Signature:
        //  <V:Ljava/lang/Object;>(Ljava/lang/reflect/AnnotatedType;Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer$FieldCollector<Ljava/util/Map<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;Ljava/lang/Object;>;TV;>;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/FieldDiscoverer$InstanceFactory<Ljava/util/Map<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;Ljava/lang/Object;>;>;
        //    StackMapTable: 00 08 FC 00 2A 07 00 48 4A 07 00 54 42 07 00 54 FF 00 44 00 0A 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 00 00 FF 00 4B 00 13 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 07 00 05 07 00 9C 01 07 00 A1 07 00 31 07 00 31 07 00 72 01 07 00 93 00 00 35 FF 00 0C 00 16 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 07 00 05 07 00 9C 01 07 00 A1 07 00 31 07 00 31 07 00 72 01 07 00 93 07 00 05 07 00 AB 01 00 01 07 00 05 FF 00 60 00 0A 07 00 02 07 00 31 07 00 8D 07 00 48 07 00 54 07 00 8F 07 00 91 07 00 87 01 07 00 93 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private DataClassFieldDiscoverer() {
    }
    
    static {
        INSTANCE = new DataClassFieldDiscoverer();
    }
}
