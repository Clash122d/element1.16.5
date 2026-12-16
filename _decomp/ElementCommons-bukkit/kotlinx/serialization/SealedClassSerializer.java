// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization;

import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlin.jvm.internal.StringCompanionObject;
import java.util.Iterator;
import kotlin.Unit;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import kotlin.Lazy;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003BI\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00070\t\u0012\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b0\t¢\u0006\u0004\b\f\u0010\rBY\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00070\t\u0012\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\f\u0010\u0010J\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0016J%\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u001b\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0007\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "Lkotlinx/serialization/SealedClassSerializer;", "T", "", "Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "serialName", "", "baseClass", "Lkotlin/reflect/KClass;", "subclasses", "", "subclassSerializers", "Lkotlinx/serialization/KSerializer;", "<init>", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;)V", "classAnnotations", "", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;[Ljava/lang/annotation/Annotation;)V", "getBaseClass", "()Lkotlin/reflect/KClass;", "_annotations", "", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor$delegate", "Lkotlin/Lazy;", "class2Serializer", "", "serialName2Serializer", "findPolymorphicSerializerOrNull", "Lkotlinx/serialization/DeserializationStrategy;", "decoder", "Lkotlinx/serialization/encoding/CompositeDecoder;", "klassName", "Lkotlinx/serialization/SerializationStrategy;", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nSealedSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,154:1\n1544#2:155\n1246#2,4:165\n53#3:156\n80#3,6:157\n462#4:163\n412#4:164\n82#5:169\n216#6,2:170\n*S KotlinDebug\n*F\n+ 1 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n*L\n130#1:155\n140#1:165,4\n131#1:156\n131#1:157,6\n140#1:163\n140#1:164\n151#1:169\n109#1:170,2\n*E\n" })
public final class SealedClassSerializer<T> extends AbstractPolymorphicSerializer<T>
{
    @NotNull
    private final KClass<T> baseClass;
    @NotNull
    private List<? extends Annotation> _annotations;
    @NotNull
    private final Lazy descriptor$delegate;
    @NotNull
    private final Map<KClass<? extends T>, KSerializer<? extends T>> class2Serializer;
    @NotNull
    private final Map<String, KSerializer<? extends T>> serialName2Serializer;
    
    public SealedClassSerializer(@NotNull final String serialName, @NotNull final KClass<T> baseClass, @NotNull final KClass<? extends T>[] subclasses, @NotNull final KSerializer<? extends T>[] subclassSerializers) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "serialName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* baseClass */
        //     7: ldc             "baseClass"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* subclasses */
        //    13: ldc             "subclasses"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           subclassSerializers
        //    20: ldc             "subclassSerializers"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload_0         /* this */
        //    26: invokespecial   kotlinx/serialization/internal/AbstractPolymorphicSerializer.<init>:()V
        //    29: aload_0         /* this */
        //    30: aload_2         /* baseClass */
        //    31: putfield        kotlinx/serialization/SealedClassSerializer.baseClass:Lkotlin/reflect/KClass;
        //    34: aload_0         /* this */
        //    35: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    38: putfield        kotlinx/serialization/SealedClassSerializer._annotations:Ljava/util/List;
        //    41: aload_0         /* this */
        //    42: getstatic       kotlin/LazyThreadSafetyMode.PUBLICATION:Lkotlin/LazyThreadSafetyMode;
        //    45: aload_1         /* serialName */
        //    46: aload_0         /* this */
        //    47: invokedynamic   BootstrapMethod #0, invoke:(Ljava/lang/String;Lkotlinx/serialization/SealedClassSerializer;)Lkotlin/jvm/functions/Function0;
        //    52: invokestatic    kotlin/LazyKt.lazy:(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
        //    55: putfield        kotlinx/serialization/SealedClassSerializer.descriptor$delegate:Lkotlin/Lazy;
        //    58: nop            
        //    59: aload_3         /* subclasses */
        //    60: arraylength    
        //    61: aload           subclassSerializers
        //    63: arraylength    
        //    64: if_icmpeq       107
        //    67: new             Ljava/lang/IllegalArgumentException;
        //    70: dup            
        //    71: new             Ljava/lang/StringBuilder;
        //    74: dup            
        //    75: invokespecial   java/lang/StringBuilder.<init>:()V
        //    78: ldc             "All subclasses of sealed class "
        //    80: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    83: aload_0         /* this */
        //    84: invokevirtual   kotlinx/serialization/SealedClassSerializer.getBaseClass:()Lkotlin/reflect/KClass;
        //    87: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    92: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    95: ldc             " should be marked @Serializable"
        //    97: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   100: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   103: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   106: athrow         
        //   107: aload_0         /* this */
        //   108: aload_3         /* subclasses */
        //   109: aload           subclassSerializers
        //   111: invokestatic    kotlin/collections/ArraysKt.zip:([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;
        //   114: checkcast       Ljava/lang/Iterable;
        //   117: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   120: putfield        kotlinx/serialization/SealedClassSerializer.class2Serializer:Ljava/util/Map;
        //   123: aload_0         /* this */
        //   124: aload_0         /* this */
        //   125: getfield        kotlinx/serialization/SealedClassSerializer.class2Serializer:Ljava/util/Map;
        //   128: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   133: checkcast       Ljava/lang/Iterable;
        //   136: astore          $this$groupingBy$iv
        //   138: iconst_0       
        //   139: istore          $i$f$groupingBy
        //   141: new             Lkotlinx/serialization/SealedClassSerializer$special$$inlined$groupingBy$1;
        //   144: dup            
        //   145: aload           $this$groupingBy$iv
        //   147: invokespecial   kotlinx/serialization/SealedClassSerializer$special$$inlined$groupingBy$1.<init>:(Ljava/lang/Iterable;)V
        //   150: checkcast       Lkotlin/collections/Grouping;
        //   153: astore          null
        //   155: astore          19
        //   157: iconst_0       
        //   158: istore          $i$f$aggregate
        //   160: aload           $this$aggregate$iv
        //   162: astore          7
        //   164: new             Ljava/util/LinkedHashMap;
        //   167: dup            
        //   168: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   171: checkcast       Ljava/util/Map;
        //   174: astore          8
        //   176: nop            
        //   177: iconst_0       
        //   178: istore          $i$f$aggregateTo
        //   180: aload           $this$aggregateTo$iv$iv
        //   182: invokeinterface kotlin/collections/Grouping.sourceIterator:()Ljava/util/Iterator;
        //   187: astore          10
        //   189: aload           10
        //   191: invokeinterface java/util/Iterator.hasNext:()Z
        //   196: ifeq            381
        //   199: aload           10
        //   201: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   206: astore          e$iv$iv
        //   208: aload           $this$aggregateTo$iv$iv
        //   210: aload           e$iv$iv
        //   212: invokeinterface kotlin/collections/Grouping.keyOf:(Ljava/lang/Object;)Ljava/lang/Object;
        //   217: astore          key$iv$iv
        //   219: aload           destination$iv$iv
        //   221: aload           key$iv$iv
        //   223: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   228: astore          accumulator$iv$iv
        //   230: aload           destination$iv$iv
        //   232: aload           key$iv$iv
        //   234: aload           key$iv$iv
        //   236: aload           accumulator$iv$iv
        //   238: aload           e$iv$iv
        //   240: aload           accumulator$iv$iv
        //   242: ifnonnull       257
        //   245: aload           destination$iv$iv
        //   247: aload           key$iv$iv
        //   249: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   254: ifne            257
        //   257: checkcast       Ljava/util/Map$Entry;
        //   260: astore          15
        //   262: checkcast       Ljava/util/Map$Entry;
        //   265: astore          16
        //   267: checkcast       Ljava/lang/String;
        //   270: astore          17
        //   272: astore          21
        //   274: astore          20
        //   276: iconst_0       
        //   277: istore          $i$a$-aggregate-SealedClassSerializer$2
        //   279: aload           accumulator
        //   281: ifnull          362
        //   284: new             Ljava/lang/IllegalStateException;
        //   287: dup            
        //   288: new             Ljava/lang/StringBuilder;
        //   291: dup            
        //   292: invokespecial   java/lang/StringBuilder.<init>:()V
        //   295: ldc             "Multiple sealed subclasses of '"
        //   297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   300: aload_0         /* this */
        //   301: invokevirtual   kotlinx/serialization/SealedClassSerializer.getBaseClass:()Lkotlin/reflect/KClass;
        //   304: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   307: ldc             "' have the same serial name '"
        //   309: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   312: aload           key
        //   314: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   317: ldc             "': '"
        //   319: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   322: aload           accumulator
        //   324: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   329: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   332: ldc             "', '"
        //   334: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   337: aload           element
        //   339: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   344: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   347: bipush          39
        //   349: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   352: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   355: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   358: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   361: athrow         
        //   362: aload           element
        //   364: astore          22
        //   366: aload           20
        //   368: aload           21
        //   370: aload           22
        //   372: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   377: pop            
        //   378: goto            189
        //   381: aload           destination$iv$iv
        //   383: nop            
        //   384: aload           19
        //   386: swap           
        //   387: astore          5
        //   389: astore          19
        //   391: iconst_0       
        //   392: istore          $i$f$mapValues
        //   394: aload           $this$mapValues$iv
        //   396: astore          7
        //   398: new             Ljava/util/LinkedHashMap;
        //   401: dup            
        //   402: aload           $this$mapValues$iv
        //   404: invokeinterface java/util/Map.size:()I
        //   409: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   412: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   415: checkcast       Ljava/util/Map;
        //   418: astore          destination$iv$iv
        //   420: iconst_0       
        //   421: istore          $i$f$mapValuesTo
        //   423: aload           $this$mapValuesTo$iv$iv
        //   425: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   430: checkcast       Ljava/lang/Iterable;
        //   433: astore          $this$associateByTo$iv$iv$iv
        //   435: iconst_0       
        //   436: istore          $i$f$associateByTo
        //   438: aload           $this$associateByTo$iv$iv$iv
        //   440: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   445: astore          12
        //   447: aload           12
        //   449: invokeinterface java/util/Iterator.hasNext:()Z
        //   454: ifeq            539
        //   457: aload           12
        //   459: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   464: astore          element$iv$iv$iv
        //   466: aload           destination$iv$iv
        //   468: aload           element$iv$iv$iv
        //   470: checkcast       Ljava/util/Map$Entry;
        //   473: astore          14
        //   475: astore          15
        //   477: iconst_0       
        //   478: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //   480: aload           it$iv$iv
        //   482: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   487: aload           15
        //   489: swap           
        //   490: aload           element$iv$iv$iv
        //   492: checkcast       Ljava/util/Map$Entry;
        //   495: astore          17
        //   497: astore          21
        //   499: astore          20
        //   501: iconst_0       
        //   502: istore          $i$a$-mapValues-SealedClassSerializer$3
        //   504: aload           it
        //   506: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   511: checkcast       Ljava/util/Map$Entry;
        //   514: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   519: checkcast       Lkotlinx/serialization/KSerializer;
        //   522: astore          22
        //   524: aload           20
        //   526: aload           21
        //   528: aload           22
        //   530: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   535: pop            
        //   536: goto            447
        //   539: aload           destination$iv$iv
        //   541: nop            
        //   542: nop            
        //   543: aload           19
        //   545: swap           
        //   546: putfield        kotlinx/serialization/SealedClassSerializer.serialName2Serializer:Ljava/util/Map;
        //   549: nop            
        //   550: return         
        //    Signature:
        //  (Ljava/lang/String;Lkotlin/reflect/KClass<TT;>;[Lkotlin/reflect/KClass<+TT;>;[Lkotlinx/serialization/KSerializer<+TT;>;)V
        //    StackMapTable: 00 07 FF 00 6B 00 05 07 00 02 07 00 A4 07 00 96 07 00 A6 07 00 A8 00 00 FF 00 51 00 14 07 00 02 07 00 A4 07 00 96 07 00 A6 07 00 A8 07 00 C3 01 07 00 C3 07 00 3C 01 07 00 CC 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 43 00 14 07 00 02 07 00 A4 07 00 96 07 00 A6 07 00 A8 07 00 C3 01 07 00 C3 07 00 3C 01 07 00 CC 07 00 E0 07 00 E0 07 00 E0 00 00 00 00 00 07 00 02 00 05 07 00 3C 07 00 E0 07 00 E0 07 00 E0 07 00 E0 FF 00 68 00 16 07 00 02 07 00 A4 07 00 96 07 00 A6 07 00 A8 07 00 C3 01 07 00 C3 07 00 3C 01 07 00 CC 07 00 E0 07 00 E0 07 00 E0 00 07 00 3A 07 00 3A 07 00 A4 01 07 00 02 07 00 3C 07 00 E0 00 00 FF 00 12 00 14 07 00 02 07 00 A4 07 00 96 07 00 A6 07 00 A8 07 00 C3 01 07 00 C3 07 00 3C 01 07 00 CC 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 41 00 14 07 00 02 07 00 A4 07 00 96 07 00 A6 07 00 A8 07 00 3C 01 07 00 3C 07 00 3C 01 07 00 B0 01 07 00 CC 00 00 00 00 00 00 07 00 02 00 00 FB 00 5B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public KClass<T> getBaseClass() {
        return this.baseClass;
    }
    
    @PublishedApi
    public SealedClassSerializer(@NotNull final String serialName, @NotNull final KClass<T> baseClass, @NotNull final KClass<? extends T>[] subclasses, @NotNull final KSerializer<? extends T>[] subclassSerializers, @NotNull final Annotation[] classAnnotations) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this(serialName, baseClass, subclasses, subclassSerializers);
        this._annotations = ArraysKt___ArraysJvmKt.asList(classAnnotations);
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return this.descriptor$delegate.getValue();
    }
    
    @Nullable
    @Override
    public DeserializationStrategy<T> findPolymorphicSerializerOrNull(@NotNull final CompositeDecoder decoder, @Nullable final String klassName) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        final KSerializer kSerializer = this.serialName2Serializer.get(klassName);
        return (kSerializer != null) ? kSerializer : super.findPolymorphicSerializerOrNull(decoder, klassName);
    }
    
    @Nullable
    @Override
    public SerializationStrategy<T> findPolymorphicSerializerOrNull(@NotNull final Encoder encoder, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        final KSerializer kSerializer = this.class2Serializer.get(Reflection.getOrCreateKotlinClass(value.getClass()));
        final SerializationStrategy<T> serializationStrategy = (kSerializer != null) ? kSerializer : super.findPolymorphicSerializerOrNull(encoder, value);
        SerializationStrategy<T> serializationStrategy2;
        if (serializationStrategy != null) {
            final SerializationStrategy $this$cast$iv = serializationStrategy;
            final int $i$f$cast = 0;
            serializationStrategy2 = $this$cast$iv;
        }
        else {
            serializationStrategy2 = null;
        }
        return serializationStrategy2;
    }
    
    private static final Unit descriptor_delegate$lambda$3$lambda$2$lambda$1(final SealedClassSerializer this$0, final ClassSerialDescriptorBuilder $this$buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$buildSerialDescriptor, "$this$buildSerialDescriptor");
        final Map $this$forEach$iv = this$0.serialName2Serializer;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final String name = (String)entry.getKey();
            final KSerializer serializer = (KSerializer)entry.getValue();
            ClassSerialDescriptorBuilder.element$default($this$buildSerialDescriptor, name, serializer.getDescriptor(), null, false, 12, null);
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit descriptor_delegate$lambda$3$lambda$2(final SealedClassSerializer this$0, final ClassSerialDescriptorBuilder $this$buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$buildSerialDescriptor, "$this$buildSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default($this$buildSerialDescriptor, "type", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
        final SerialDescriptor elementDescriptor = SerialDescriptorsKt.buildSerialDescriptor("kotlinx.serialization.Sealed<" + this$0.getBaseClass().getSimpleName() + '>', SerialKind.CONTEXTUAL.INSTANCE, new SerialDescriptor[0], SealedClassSerializer::descriptor_delegate$lambda$3$lambda$2$lambda$1);
        ClassSerialDescriptorBuilder.element$default($this$buildSerialDescriptor, "value", elementDescriptor, null, false, 12, null);
        $this$buildSerialDescriptor.setAnnotations(this$0._annotations);
        return Unit.INSTANCE;
    }
    
    private static final SerialDescriptor descriptor_delegate$lambda$3(final String $serialName, final SealedClassSerializer this$0) {
        Intrinsics.checkNotNullParameter($serialName, "$serialName");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return SerialDescriptorsKt.buildSerialDescriptor($serialName, PolymorphicKind.SEALED.INSTANCE, new SerialDescriptor[0], SealedClassSerializer::descriptor_delegate$lambda$3$lambda$2);
    }
}
