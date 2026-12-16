// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;

@SourceDebugExtension({ "SMAP\nReflectJavaAnnotationArguments.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaAnnotationArguments.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaArrayAnnotationArgument\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,79:1\n11102#2:80\n11437#2,3:81\n*S KotlinDebug\n*F\n+ 1 ReflectJavaAnnotationArguments.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaArrayAnnotationArgument\n*L\n48#1:80\n48#1:81,3\n*E\n" })
public final class ReflectJavaArrayAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaArrayAnnotationArgument
{
    @NotNull
    private final Object[] values;
    
    public ReflectJavaArrayAnnotationArgument(@Nullable final Name name, @NotNull final Object[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        super(name, null);
        this.values = values;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotationArgument> getElements() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaArrayAnnotationArgument.values:[Ljava/lang/Object;
        //     4: astore_1        /* $this$map$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$map */
        //     7: aload_1         /* $this$map$iv */
        //     8: astore_3       
        //     9: new             Ljava/util/ArrayList;
        //    12: dup            
        //    13: aload_1         /* $this$map$iv */
        //    14: arraylength    
        //    15: invokespecial   java/util/ArrayList.<init>:(I)V
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore          destination$iv$iv
        //    23: iconst_0       
        //    24: istore          $i$f$mapTo
        //    26: iconst_0       
        //    27: istore          6
        //    29: aload_3         /* $this$mapTo$iv$iv */
        //    30: arraylength    
        //    31: istore          7
        //    33: iload           6
        //    35: iload           7
        //    37: if_icmpge       85
        //    40: aload_3         /* $this$mapTo$iv$iv */
        //    41: iload           6
        //    43: aaload         
        //    44: astore          item$iv$iv
        //    46: aload           destination$iv$iv
        //    48: aload           item$iv$iv
        //    50: astore          9
        //    52: astore          11
        //    54: iconst_0       
        //    55: istore          $i$a$-map-ReflectJavaArrayAnnotationArgument$getElements$1
        //    57: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument.Factory:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument$Factory;
        //    60: aload           it
        //    62: dup            
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    66: aconst_null    
        //    67: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument$Factory.create:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument;
        //    70: aload           11
        //    72: swap           
        //    73: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    78: pop            
        //    79: iinc            6, 1
        //    82: goto            33
        //    85: aload           destination$iv$iv
        //    87: checkcast       Ljava/util/List;
        //    90: nop            
        //    91: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument;>;
        //    StackMapTable: 00 02 FF 00 21 00 08 00 00 00 07 00 2E 07 00 2D 00 01 01 00 00 FF 00 33 00 05 00 00 00 00 07 00 2D 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
