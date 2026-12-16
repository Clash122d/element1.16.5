// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

@SourceDebugExtension({ "SMAP\nValueClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/ValueClassRepresentation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1557#2:51\n1628#2,3:52\n*S KotlinDebug\n*F\n+ 1 ValueClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/ValueClassRepresentation\n*L\n22#1:51\n22#1:52,3\n*E\n" })
public abstract class ValueClassRepresentation<Type extends SimpleTypeMarker>
{
    private ValueClassRepresentation() {
    }
    
    public abstract boolean containsPropertyWithName(@NotNull final Name p0);
    
    @NotNull
    public final <Other extends SimpleTypeMarker> ValueClassRepresentation<Other> mapUnderlyingType(@NotNull final Function1<? super Type, ? extends Other> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "transform"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2       
        //     8: aload_2        
        //     9: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation;
        //    12: ifeq            51
        //    15: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation;
        //    18: dup            
        //    19: aload_0         /* this */
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation;
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation.getUnderlyingPropertyName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    26: aload_1         /* transform */
        //    27: aload_0         /* this */
        //    28: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation;
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation.getUnderlyingType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //    34: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    39: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //    42: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)V
        //    45: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueClassRepresentation;
        //    48: goto            214
        //    51: aload_2        
        //    52: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation;
        //    55: ifeq            206
        //    58: aload_0         /* this */
        //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation;
        //    62: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.getUnderlyingPropertyNamesToTypes:()Ljava/util/List;
        //    65: checkcast       Ljava/lang/Iterable;
        //    68: astore_3        /* $this$map$iv */
        //    69: iconst_0       
        //    70: istore          $i$f$map
        //    72: aload_3         /* $this$map$iv */
        //    73: astore          5
        //    75: new             Ljava/util/ArrayList;
        //    78: dup            
        //    79: aload_3         /* $this$map$iv */
        //    80: bipush          10
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    85: invokespecial   java/util/ArrayList.<init>:(I)V
        //    88: checkcast       Ljava/util/Collection;
        //    91: astore          destination$iv$iv
        //    93: iconst_0       
        //    94: istore          $i$f$mapTo
        //    96: aload           $this$mapTo$iv$iv
        //    98: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   103: astore          8
        //   105: aload           8
        //   107: invokeinterface java/util/Iterator.hasNext:()Z
        //   112: ifeq            183
        //   115: aload           8
        //   117: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   122: astore          item$iv$iv
        //   124: aload           destination$iv$iv
        //   126: aload           item$iv$iv
        //   128: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   131: astore          10
        //   133: astore          14
        //   135: iconst_0       
        //   136: istore          $i$a$-map-ValueClassRepresentation$mapUnderlyingType$1
        //   138: aload           10
        //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   143: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   146: astore          name
        //   148: aload           10
        //   150: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   153: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   156: astore          type
        //   158: aload           name
        //   160: aload_1         /* transform */
        //   161: aload           type
        //   163: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   168: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   171: aload           14
        //   173: swap           
        //   174: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   179: pop            
        //   180: goto            105
        //   183: aload           destination$iv$iv
        //   185: checkcast       Ljava/util/List;
        //   188: nop            
        //   189: astore          15
        //   191: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation;
        //   194: dup            
        //   195: aload           15
        //   197: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.<init>:(Ljava/util/List;)V
        //   200: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueClassRepresentation;
        //   203: goto            214
        //   206: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //   209: dup            
        //   210: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //   213: athrow         
        //   214: areturn        
        //    Signature:
        //  <Other::Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TType;+TOther;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueClassRepresentation<TOther;>;
        //    StackMapTable: 00 05 FC 00 33 07 00 02 FF 00 35 00 09 00 07 00 29 00 00 00 00 07 00 47 00 07 00 4D 00 00 FF 00 4D 00 07 00 00 00 00 00 00 07 00 47 00 00 FF 00 16 00 00 00 00 47 07 00 02
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
