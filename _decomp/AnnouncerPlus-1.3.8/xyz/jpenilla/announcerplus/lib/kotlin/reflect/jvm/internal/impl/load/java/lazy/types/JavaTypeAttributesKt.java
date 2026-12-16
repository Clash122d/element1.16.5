// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJavaTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaTypeAttributes.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeAttributesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n" })
public final class JavaTypeAttributesKt
{
    @NotNull
    public static final JavaTypeAttributes toAttributes(@NotNull final TypeUsage $this$toAttributes, final boolean isForAnnotationParameter, final boolean isRaw, @Nullable final TypeParameterDescriptor upperBoundForTypeParameter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$toAttributes */
        //     7: aconst_null    
        //     8: iload_2         /* isRaw */
        //     9: iload_1         /* isForAnnotationParameter */
        //    10: aload_3         /* upperBoundForTypeParameter */
        //    11: dup            
        //    12: ifnull          48
        //    15: astore          4
        //    17: istore          9
        //    19: istore          8
        //    21: astore          7
        //    23: astore          6
        //    25: iconst_0       
        //    26: istore          $i$a$-let-JavaTypeAttributesKt$toAttributes$1
        //    28: aload           p0
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
        //    33: astore          10
        //    35: aload           6
        //    37: aload           7
        //    39: iload           8
        //    41: iload           9
        //    43: aload           10
        //    45: goto            50
        //    48: pop            
        //    49: aconst_null    
        //    50: aconst_null    
        //    51: bipush          34
        //    53: aconst_null    
        //    54: astore          11
        //    56: istore          12
        //    58: astore          13
        //    60: astore          14
        //    62: istore          15
        //    64: istore          16
        //    66: astore          17
        //    68: astore          18
        //    70: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //    73: dup            
        //    74: aload           18
        //    76: aload           17
        //    78: iload           16
        //    80: iload           15
        //    82: aload           14
        //    84: aload           13
        //    86: iload           12
        //    88: aload           11
        //    90: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeFlexibility;ZZLjava/util/Set;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    93: areturn        
        //    StackMapTable: 00 02 FF 00 30 00 00 00 05 07 00 1C 05 01 01 07 00 1E FF 00 01 00 00 00 05 07 00 1C 05 01 01 07 00 20
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
