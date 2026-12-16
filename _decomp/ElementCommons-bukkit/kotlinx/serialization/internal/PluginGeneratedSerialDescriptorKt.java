// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001aN\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u0002H\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0007H\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u001f\u0010\f\u001a\u00020\r*\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fH\u0000¢\u0006\u0002\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011" }, d2 = { "equalsImpl", "", "SD", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "other", "", "typeParamsAreEqual", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "otherDescriptor", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "hashCodeImpl", "", "typeParams", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;[Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nPluginGeneratedSerialDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n160#2:135\n160#2:139\n1797#3,3:136\n1797#3,3:140\n*S KotlinDebug\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n128#1:135\n129#1:139\n128#1:136,3\n129#1:140,3\n*E\n" })
public final class PluginGeneratedSerialDescriptorKt
{
    public static final int hashCodeImpl(@NotNull final SerialDescriptor $this$hashCodeImpl, @NotNull final SerialDescriptor[] typeParams) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeParams */
        //     7: ldc             "typeParams"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$hashCodeImpl */
        //    13: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    18: invokevirtual   java/lang/String.hashCode:()I
        //    21: istore_2        /* result */
        //    22: bipush          31
        //    24: iload_2         /* result */
        //    25: imul           
        //    26: aload_1         /* typeParams */
        //    27: invokestatic    java/util/Arrays.hashCode:([Ljava/lang/Object;)I
        //    30: iadd           
        //    31: istore_2        /* result */
        //    32: aload_0         /* $this$hashCodeImpl */
        //    33: invokestatic    kotlinx/serialization/descriptors/SerialDescriptorKt.getElementDescriptors:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/Iterable;
        //    36: astore_3        /* elementDescriptors */
        //    37: aload_3         /* elementDescriptors */
        //    38: astore          $this$elementsHashCodeBy$iv
        //    40: iconst_0       
        //    41: istore          $i$f$elementsHashCodeBy
        //    43: aload           $this$elementsHashCodeBy$iv
        //    45: astore          7
        //    47: iconst_1       
        //    48: istore          initial$iv$iv
        //    50: iconst_0       
        //    51: istore          $i$f$fold
        //    53: iload           initial$iv$iv
        //    55: istore          accumulator$iv$iv
        //    57: aload           $this$fold$iv$iv
        //    59: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    64: astore          11
        //    66: aload           11
        //    68: invokeinterface java/util/Iterator.hasNext:()Z
        //    73: ifeq            144
        //    76: aload           11
        //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    83: astore          element$iv$iv
        //    85: iload           accumulator$iv$iv
        //    87: aload           element$iv$iv
        //    89: astore          13
        //    91: istore          hash$iv
        //    93: iconst_0       
        //    94: istore          $i$a$-fold-Platform_commonKt$elementsHashCodeBy$1$iv
        //    96: bipush          31
        //    98: iload           hash$iv
        //   100: imul           
        //   101: aload           element$iv
        //   103: checkcast       Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   106: astore          16
        //   108: istore          19
        //   110: iconst_0       
        //   111: istore          $i$a$-elementsHashCodeBy-PluginGeneratedSerialDescriptorKt$hashCodeImpl$namesHash$1
        //   113: aload           it
        //   115: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //   120: astore          20
        //   122: iload           19
        //   124: aload           20
        //   126: dup            
        //   127: ifnull          136
        //   130: invokevirtual   java/lang/Object.hashCode:()I
        //   133: goto            138
        //   136: pop            
        //   137: iconst_0       
        //   138: iadd           
        //   139: istore          accumulator$iv$iv
        //   141: goto            66
        //   144: iload           accumulator$iv$iv
        //   146: nop            
        //   147: istore          namesHash
        //   149: aload_3         /* elementDescriptors */
        //   150: astore          $this$elementsHashCodeBy$iv
        //   152: iconst_0       
        //   153: istore          $i$f$elementsHashCodeBy
        //   155: aload           $this$elementsHashCodeBy$iv
        //   157: astore          8
        //   159: iconst_1       
        //   160: istore          initial$iv$iv
        //   162: iconst_0       
        //   163: istore          $i$f$fold
        //   165: iload           initial$iv$iv
        //   167: istore          accumulator$iv$iv
        //   169: aload           $this$fold$iv$iv
        //   171: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   176: astore          12
        //   178: aload           12
        //   180: invokeinterface java/util/Iterator.hasNext:()Z
        //   185: ifeq            256
        //   188: aload           12
        //   190: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   195: astore          element$iv$iv
        //   197: iload           accumulator$iv$iv
        //   199: aload           element$iv$iv
        //   201: astore          14
        //   203: istore          hash$iv
        //   205: iconst_0       
        //   206: istore          $i$a$-fold-Platform_commonKt$elementsHashCodeBy$1$iv
        //   208: bipush          31
        //   210: iload           hash$iv
        //   212: imul           
        //   213: aload           element$iv
        //   215: checkcast       Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   218: astore          17
        //   220: istore          19
        //   222: iconst_0       
        //   223: istore          $i$a$-elementsHashCodeBy-PluginGeneratedSerialDescriptorKt$hashCodeImpl$kindHash$1
        //   225: aload           it
        //   227: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getKind:()Lkotlinx/serialization/descriptors/SerialKind;
        //   232: astore          20
        //   234: iload           19
        //   236: aload           20
        //   238: dup            
        //   239: ifnull          248
        //   242: invokevirtual   java/lang/Object.hashCode:()I
        //   245: goto            250
        //   248: pop            
        //   249: iconst_0       
        //   250: iadd           
        //   251: istore          accumulator$iv$iv
        //   253: goto            178
        //   256: iload           accumulator$iv$iv
        //   258: nop            
        //   259: istore          kindHash
        //   261: bipush          31
        //   263: iload_2         /* result */
        //   264: imul           
        //   265: iload           namesHash
        //   267: iadd           
        //   268: istore_2        /* result */
        //   269: bipush          31
        //   271: iload_2         /* result */
        //   272: imul           
        //   273: iload           kindHash
        //   275: iadd           
        //   276: istore_2        /* result */
        //   277: iload_2         /* result */
        //   278: ireturn        
        //    StackMapTable: 00 08 FF 00 42 00 0C 07 00 32 07 00 72 01 07 00 6C 00 07 00 6C 01 07 00 6C 01 01 01 07 00 74 00 00 FF 00 45 00 15 07 00 32 07 00 72 01 07 00 6C 00 07 00 6C 01 07 00 6C 01 01 01 07 00 74 07 00 04 07 00 04 01 01 07 00 32 01 00 01 07 00 5C 00 02 01 07 00 5C FF 00 01 00 15 07 00 32 07 00 72 01 07 00 6C 00 07 00 6C 01 07 00 6C 01 01 01 07 00 74 07 00 04 07 00 04 01 01 07 00 32 01 00 01 07 00 5C 00 02 01 01 FF 00 05 00 0C 07 00 32 07 00 72 01 07 00 6C 00 07 00 6C 01 07 00 6C 01 01 01 07 00 74 00 00 FF 00 21 00 0D 07 00 32 07 00 72 01 07 00 6C 01 07 00 6C 07 00 6C 01 07 00 6C 01 01 01 07 00 74 00 00 FF 00 45 00 15 07 00 32 07 00 72 01 07 00 6C 01 07 00 6C 07 00 6C 01 07 00 6C 01 01 01 07 00 74 07 00 04 07 00 04 01 01 07 00 32 01 01 07 00 7E 00 02 01 07 00 7E FF 00 01 00 15 07 00 32 07 00 72 01 07 00 6C 01 07 00 6C 07 00 6C 01 07 00 6C 01 01 01 07 00 74 07 00 04 07 00 04 01 01 07 00 32 01 01 07 00 7E 00 02 01 01 FF 00 05 00 0D 07 00 32 07 00 72 01 07 00 6C 01 07 00 6C 07 00 6C 01 07 00 6C 01 01 01 07 00 74 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
