// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import org.jetbrains.annotations.Nullable;
import java.lang.annotation.Annotation;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u001b\n\u0002\b\u0006\u001a9\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a_\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u0007H\u0001¢\u0006\u0002\u0010\r\u001ao\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\u0014\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u0001¢\u0006\u0002\u0010\u0011¨\u0006\u0012" }, d2 = { "createSimpleEnumSerializer", "Lkotlinx/serialization/KSerializer;", "T", "", "serialName", "", "values", "", "(Ljava/lang/String;[Ljava/lang/Enum;)Lkotlinx/serialization/KSerializer;", "createMarkedEnumSerializer", "names", "annotations", "", "(Ljava/lang/String;[Ljava/lang/Enum;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;)Lkotlinx/serialization/KSerializer;", "createAnnotatedEnumSerializer", "entryAnnotations", "classAnnotations", "(Ljava/lang/String;[Ljava/lang/Enum;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lkotlinx/serialization/KSerializer;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,148:1\n13411#2,2:149\n13346#2,2:151\n13413#2:153\n13346#2,2:154\n13411#2,2:156\n13346#2,2:158\n13413#2:160\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumsKt\n*L\n68#1:149,2\n71#1:151,2\n68#1:153\n88#1:154,2\n91#1:156,2\n94#1:158,2\n91#1:160\n*E\n" })
public final class EnumsKt
{
    @PublishedApi
    @NotNull
    public static final <T extends Enum<T>> KSerializer<T> createSimpleEnumSerializer(@NotNull final String serialName, @NotNull final T[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new EnumSerializer<T>(serialName, values);
    }
    
    @PublishedApi
    @NotNull
    public static final <T extends Enum<T>> KSerializer<T> createMarkedEnumSerializer(@NotNull final String serialName, @NotNull final T[] values, @NotNull final String[] names, @NotNull final Annotation[][] annotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "serialName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* values */
        //     7: ldc             "values"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* names */
        //    13: ldc             "names"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_3         /* annotations */
        //    19: ldc             "annotations"
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: new             Lkotlinx/serialization/internal/EnumDescriptor;
        //    27: dup            
        //    28: aload_0         /* serialName */
        //    29: aload_1         /* values */
        //    30: arraylength    
        //    31: invokespecial   kotlinx/serialization/internal/EnumDescriptor.<init>:(Ljava/lang/String;I)V
        //    34: astore          descriptor
        //    36: aload_1         /* values */
        //    37: astore          $this$forEachIndexed$iv
        //    39: iconst_0       
        //    40: istore          $i$f$forEachIndexed
        //    42: iconst_0       
        //    43: istore          index$iv
        //    45: iconst_0       
        //    46: istore          8
        //    48: aload           $this$forEachIndexed$iv
        //    50: arraylength    
        //    51: istore          9
        //    53: iload           8
        //    55: iload           9
        //    57: if_icmpge       194
        //    60: aload           $this$forEachIndexed$iv
        //    62: iload           8
        //    64: aaload         
        //    65: astore          item$iv
        //    67: iload           index$iv
        //    69: iinc            index$iv, 1
        //    72: aload           item$iv
        //    74: astore          11
        //    76: istore          i
        //    78: iconst_0       
        //    79: istore          $i$a$-forEachIndexed-EnumsKt$createMarkedEnumSerializer$1
        //    81: aload_2         /* names */
        //    82: iload           i
        //    84: invokestatic    kotlin/collections/ArraysKt.getOrNull:([Ljava/lang/Object;I)Ljava/lang/Object;
        //    87: checkcast       Ljava/lang/String;
        //    90: dup            
        //    91: ifnonnull       100
        //    94: pop            
        //    95: aload           v
        //    97: invokevirtual   java/lang/Enum.name:()Ljava/lang/String;
        //   100: astore          elementName
        //   102: aload           descriptor
        //   104: checkcast       Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;
        //   107: aload           elementName
        //   109: iconst_0       
        //   110: iconst_2       
        //   111: aconst_null    
        //   112: invokestatic    kotlinx/serialization/internal/PluginGeneratedSerialDescriptor.addElement$default:(Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;Ljava/lang/String;ZILjava/lang/Object;)V
        //   115: aload_3         /* annotations */
        //   116: checkcast       [Ljava/lang/Object;
        //   119: iload           i
        //   121: invokestatic    kotlin/collections/ArraysKt.getOrNull:([Ljava/lang/Object;I)Ljava/lang/Object;
        //   124: checkcast       [Ljava/lang/annotation/Annotation;
        //   127: dup            
        //   128: ifnull          184
        //   131: astore          $this$forEach$iv
        //   133: iconst_0       
        //   134: istore          $i$f$forEach
        //   136: iconst_0       
        //   137: istore          17
        //   139: aload           $this$forEach$iv
        //   141: arraylength    
        //   142: istore          18
        //   144: iload           17
        //   146: iload           18
        //   148: if_icmpge       180
        //   151: aload           $this$forEach$iv
        //   153: iload           17
        //   155: aaload         
        //   156: astore          element$iv
        //   158: aload           element$iv
        //   160: astore          it
        //   162: iconst_0       
        //   163: istore          $i$a$-forEach-EnumsKt$createMarkedEnumSerializer$1$1
        //   165: aload           descriptor
        //   167: aload           it
        //   169: invokevirtual   kotlinx/serialization/internal/EnumDescriptor.pushAnnotation:(Ljava/lang/annotation/Annotation;)V
        //   172: nop            
        //   173: nop            
        //   174: iinc            17, 1
        //   177: goto            144
        //   180: nop            
        //   181: goto            186
        //   184: pop            
        //   185: nop            
        //   186: nop            
        //   187: nop            
        //   188: iinc            8, 1
        //   191: goto            53
        //   194: nop            
        //   195: new             Lkotlinx/serialization/internal/EnumSerializer;
        //   198: dup            
        //   199: aload_0         /* serialName */
        //   200: aload_1         /* values */
        //   201: aload           descriptor
        //   203: checkcast       Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   206: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   209: checkcast       Lkotlinx/serialization/KSerializer;
        //   212: areturn        
        //    Signature:
        //  <T:Ljava/lang/Enum<TT;>;>(Ljava/lang/String;[TT;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;)Lkotlinx/serialization/KSerializer<TT;>;
        //    StackMapTable: 00 07 FF 00 35 00 0A 07 00 41 07 00 42 07 00 44 07 00 46 07 00 3C 07 00 42 01 01 01 01 00 00 FF 00 2E 00 0E 07 00 41 07 00 42 07 00 44 07 00 46 07 00 3C 07 00 42 01 01 01 01 07 00 4E 07 00 4E 01 01 00 01 07 00 41 FF 00 2B 00 13 07 00 41 07 00 42 07 00 44 07 00 46 07 00 3C 07 00 42 01 01 01 01 07 00 4E 07 00 4E 01 01 07 00 41 07 00 5C 01 01 01 00 00 23 FF 00 03 00 0F 07 00 41 07 00 42 07 00 44 07 00 46 07 00 3C 07 00 42 01 01 01 01 07 00 4E 07 00 4E 01 01 07 00 41 00 01 07 00 5C 01 FF 00 07 00 0A 07 00 41 07 00 42 07 00 44 07 00 46 07 00 3C 07 00 42 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @PublishedApi
    @NotNull
    public static final <T extends Enum<T>> KSerializer<T> createAnnotatedEnumSerializer(@NotNull final String serialName, @NotNull final T[] values, @NotNull final String[] names, @NotNull final Annotation[][] entryAnnotations, @Nullable final Annotation[] classAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "serialName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* values */
        //     7: ldc             "values"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* names */
        //    13: ldc             "names"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_3         /* entryAnnotations */
        //    19: ldc             "entryAnnotations"
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: new             Lkotlinx/serialization/internal/EnumDescriptor;
        //    27: dup            
        //    28: aload_0         /* serialName */
        //    29: aload_1         /* values */
        //    30: arraylength    
        //    31: invokespecial   kotlinx/serialization/internal/EnumDescriptor.<init>:(Ljava/lang/String;I)V
        //    34: astore          descriptor
        //    36: aload           classAnnotations
        //    38: dup            
        //    39: ifnull          95
        //    42: astore          $this$forEach$iv
        //    44: iconst_0       
        //    45: istore          $i$f$forEach
        //    47: iconst_0       
        //    48: istore          8
        //    50: aload           $this$forEach$iv
        //    52: arraylength    
        //    53: istore          9
        //    55: iload           8
        //    57: iload           9
        //    59: if_icmpge       91
        //    62: aload           $this$forEach$iv
        //    64: iload           8
        //    66: aaload         
        //    67: astore          element$iv
        //    69: aload           element$iv
        //    71: astore          it
        //    73: iconst_0       
        //    74: istore          $i$a$-forEach-EnumsKt$createAnnotatedEnumSerializer$1
        //    76: aload           descriptor
        //    78: aload           it
        //    80: invokevirtual   kotlinx/serialization/internal/EnumDescriptor.pushClassAnnotation:(Ljava/lang/annotation/Annotation;)V
        //    83: nop            
        //    84: nop            
        //    85: iinc            8, 1
        //    88: goto            55
        //    91: nop            
        //    92: goto            97
        //    95: pop            
        //    96: nop            
        //    97: aload_1         /* values */
        //    98: astore          $this$forEachIndexed$iv
        //   100: iconst_0       
        //   101: istore          $i$f$forEachIndexed
        //   103: iconst_0       
        //   104: istore          index$iv
        //   106: iconst_0       
        //   107: istore          9
        //   109: aload           $this$forEachIndexed$iv
        //   111: arraylength    
        //   112: istore          10
        //   114: iload           9
        //   116: iload           10
        //   118: if_icmpge       255
        //   121: aload           $this$forEachIndexed$iv
        //   123: iload           9
        //   125: aaload         
        //   126: astore          item$iv
        //   128: iload           index$iv
        //   130: iinc            index$iv, 1
        //   133: aload           item$iv
        //   135: astore          12
        //   137: istore          i
        //   139: iconst_0       
        //   140: istore          $i$a$-forEachIndexed-EnumsKt$createAnnotatedEnumSerializer$2
        //   142: aload_2         /* names */
        //   143: iload           i
        //   145: invokestatic    kotlin/collections/ArraysKt.getOrNull:([Ljava/lang/Object;I)Ljava/lang/Object;
        //   148: checkcast       Ljava/lang/String;
        //   151: dup            
        //   152: ifnonnull       161
        //   155: pop            
        //   156: aload           v
        //   158: invokevirtual   java/lang/Enum.name:()Ljava/lang/String;
        //   161: astore          elementName
        //   163: aload           descriptor
        //   165: checkcast       Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;
        //   168: aload           elementName
        //   170: iconst_0       
        //   171: iconst_2       
        //   172: aconst_null    
        //   173: invokestatic    kotlinx/serialization/internal/PluginGeneratedSerialDescriptor.addElement$default:(Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;Ljava/lang/String;ZILjava/lang/Object;)V
        //   176: aload_3         /* entryAnnotations */
        //   177: checkcast       [Ljava/lang/Object;
        //   180: iload           i
        //   182: invokestatic    kotlin/collections/ArraysKt.getOrNull:([Ljava/lang/Object;I)Ljava/lang/Object;
        //   185: checkcast       [Ljava/lang/annotation/Annotation;
        //   188: dup            
        //   189: ifnull          245
        //   192: astore          $this$forEach$iv
        //   194: iconst_0       
        //   195: istore          $i$f$forEach
        //   197: iconst_0       
        //   198: istore          18
        //   200: aload           $this$forEach$iv
        //   202: arraylength    
        //   203: istore          19
        //   205: iload           18
        //   207: iload           19
        //   209: if_icmpge       241
        //   212: aload           $this$forEach$iv
        //   214: iload           18
        //   216: aaload         
        //   217: astore          element$iv
        //   219: aload           element$iv
        //   221: astore          it
        //   223: iconst_0       
        //   224: istore          $i$a$-forEach-EnumsKt$createAnnotatedEnumSerializer$2$1
        //   226: aload           descriptor
        //   228: aload           it
        //   230: invokevirtual   kotlinx/serialization/internal/EnumDescriptor.pushAnnotation:(Ljava/lang/annotation/Annotation;)V
        //   233: nop            
        //   234: nop            
        //   235: iinc            18, 1
        //   238: goto            205
        //   241: nop            
        //   242: goto            247
        //   245: pop            
        //   246: nop            
        //   247: nop            
        //   248: nop            
        //   249: iinc            9, 1
        //   252: goto            114
        //   255: nop            
        //   256: new             Lkotlinx/serialization/internal/EnumSerializer;
        //   259: dup            
        //   260: aload_0         /* serialName */
        //   261: aload_1         /* values */
        //   262: aload           descriptor
        //   264: checkcast       Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   267: invokespecial   kotlinx/serialization/internal/EnumSerializer.<init>:(Ljava/lang/String;[Ljava/lang/Enum;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   270: checkcast       Lkotlinx/serialization/KSerializer;
        //   273: areturn        
        //    Signature:
        //  <T:Ljava/lang/Enum<TT;>;>(Ljava/lang/String;[TT;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lkotlinx/serialization/KSerializer<TT;>;
        //    StackMapTable: 00 0B FF 00 37 00 0A 07 00 41 07 00 42 07 00 44 07 00 46 07 00 5C 07 00 3C 07 00 5C 01 01 01 00 00 23 FF 00 03 00 06 07 00 41 07 00 42 07 00 44 07 00 46 07 00 5C 07 00 3C 00 01 07 00 5C 01 FF 00 10 00 0B 07 00 41 07 00 42 07 00 44 07 00 46 07 00 5C 07 00 3C 07 00 42 01 01 01 01 00 00 FF 00 2E 00 0F 07 00 41 07 00 42 07 00 44 07 00 46 07 00 5C 07 00 3C 07 00 42 01 01 01 01 07 00 4E 07 00 4E 01 01 00 01 07 00 41 FF 00 2B 00 14 07 00 41 07 00 42 07 00 44 07 00 46 07 00 5C 07 00 3C 07 00 42 01 01 01 01 07 00 4E 07 00 4E 01 01 07 00 41 07 00 5C 01 01 01 00 00 23 FF 00 03 00 10 07 00 41 07 00 42 07 00 44 07 00 46 07 00 5C 07 00 3C 07 00 42 01 01 01 01 07 00 4E 07 00 4E 01 01 07 00 41 00 01 07 00 5C 01 FF 00 07 00 0B 07 00 41 07 00 42 07 00 44 07 00 46 07 00 5C 07 00 3C 07 00 42 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
