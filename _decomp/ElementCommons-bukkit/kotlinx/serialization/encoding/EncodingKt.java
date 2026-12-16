// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.encoding;

import kotlin.jvm.functions.Function3;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\b\u0004\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\bH\u0086\b\u00f8\u0001\u0000\u001a;\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0019\b\u0004\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\bH\u0086\b\u00f8\u0001\u0000\u001ab\u0010\t\u001a\u00020\u0001\"\u0004\b\u0000\u0010\f*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e24\b\u0004\u0010\u0005\u001a.\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\bH\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013" }, d2 = { "encodeStructure", "", "Lkotlinx/serialization/encoding/Encoder;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "block", "Lkotlin/Function1;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "Lkotlin/ExtensionFunctionType;", "encodeCollection", "collectionSize", "", "E", "collection", "", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nEncoding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,507:1\n488#1,2:508\n490#1,2:513\n1872#2,3:510\n*S KotlinDebug\n*F\n+ 1 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n501#1:508,2\n501#1:513,2\n502#1:510,3\n*E\n" })
public final class EncodingKt
{
    public static final void encodeStructure(@NotNull final Encoder $this$encodeStructure, @NotNull final SerialDescriptor descriptor, @NotNull final Function1<? super CompositeEncoder, Unit> block) {
        Intrinsics.checkNotNullParameter($this$encodeStructure, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$encodeStructure = 0;
        final CompositeEncoder composite = $this$encodeStructure.beginStructure(descriptor);
        block.invoke(composite);
        composite.endStructure(descriptor);
    }
    
    public static final void encodeCollection(@NotNull final Encoder $this$encodeCollection, @NotNull final SerialDescriptor descriptor, final int collectionSize, @NotNull final Function1<? super CompositeEncoder, Unit> block) {
        Intrinsics.checkNotNullParameter($this$encodeCollection, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$encodeCollection = 0;
        final CompositeEncoder composite = $this$encodeCollection.beginCollection(descriptor, collectionSize);
        block.invoke(composite);
        composite.endStructure(descriptor);
    }
    
    public static final <E> void encodeCollection(@NotNull final Encoder $this$encodeCollection, @NotNull final SerialDescriptor descriptor, @NotNull final Collection<? extends E> collection, @NotNull final Function3<? super CompositeEncoder, ? super Integer, ? super E, Unit> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* descriptor */
        //     7: ldc             "descriptor"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* collection */
        //    13: ldc             "collection"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_3         /* block */
        //    19: ldc             "block"
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: iconst_0       
        //    25: istore          $i$f$encodeCollection
        //    27: aload_0         /* $this$encodeCollection */
        //    28: astore          5
        //    30: aload_2         /* collection */
        //    31: invokeinterface java/util/Collection.size:()I
        //    36: istore          collectionSize$iv
        //    38: iconst_0       
        //    39: istore          $i$f$encodeCollection
        //    41: aload           $this$encodeCollection$iv
        //    43: aload_1         /* descriptor */
        //    44: iload           collectionSize$iv
        //    46: invokeinterface kotlinx/serialization/encoding/Encoder.beginCollection:(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/CompositeEncoder;
        //    51: astore          composite$iv
        //    53: aload           composite$iv
        //    55: astore          $this$encodeCollection_u24lambda_u241
        //    57: iconst_0       
        //    58: istore          $i$a$-encodeCollection-EncodingKt$encodeCollection$1
        //    60: aload_2         /* collection */
        //    61: checkcast       Ljava/lang/Iterable;
        //    64: astore          $this$forEachIndexed$iv
        //    66: iconst_0       
        //    67: istore          $i$f$forEachIndexed
        //    69: iconst_0       
        //    70: istore          index$iv
        //    72: aload           $this$forEachIndexed$iv
        //    74: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    79: astore          14
        //    81: aload           14
        //    83: invokeinterface java/util/Iterator.hasNext:()Z
        //    88: ifeq            147
        //    91: aload           14
        //    93: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    98: astore          item$iv
        //   100: iload           index$iv
        //   102: iinc            index$iv, 1
        //   105: istore          16
        //   107: iload           16
        //   109: ifge            115
        //   112: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   115: iload           16
        //   117: aload           item$iv
        //   119: astore          17
        //   121: istore          index
        //   123: iconst_0       
        //   124: istore          $i$a$-forEachIndexed-EncodingKt$encodeCollection$1$1
        //   126: aload_3         /* block */
        //   127: aload           $this$encodeCollection_u24lambda_u241
        //   129: iload           index
        //   131: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   134: aload           e
        //   136: invokeinterface kotlin/jvm/functions/Function3.invoke:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   141: pop            
        //   142: nop            
        //   143: nop            
        //   144: goto            81
        //   147: nop            
        //   148: nop            
        //   149: nop            
        //   150: aload           composite$iv
        //   152: aload_1         /* descriptor */
        //   153: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   158: nop            
        //   159: return         
        //    Signature:
        //  <E:Ljava/lang/Object;>(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/util/Collection<+TE;>;Lkotlin/jvm/functions/Function3<-Lkotlinx/serialization/encoding/CompositeEncoder;-Ljava/lang/Integer;-TE;Lkotlin/Unit;>;)V
        //    StackMapTable: 00 03 FF 00 51 00 0F 07 00 33 07 00 61 07 00 55 07 00 63 01 07 00 33 01 01 07 00 3F 07 00 3F 01 07 00 5B 01 01 07 00 65 00 00 FD 00 21 07 00 04 01 F9 00 1F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
