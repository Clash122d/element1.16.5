// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nValueClassUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassUtil.kt\norg/jetbrains/kotlin/serialization/deserialization/ValueClassUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1557#2:47\n1628#2,3:48\n1557#2:51\n1628#2,3:52\n1557#2:55\n1628#2,3:56\n*S KotlinDebug\n*F\n+ 1 ValueClassUtil.kt\norg/jetbrains/kotlin/serialization/deserialization/ValueClassUtilKt\n*L\n25#1:47\n25#1:48,3\n29#1:51\n29#1:52,3\n32#1:55\n32#1:56,3\n*E\n" })
public final class ValueClassUtilKt
{
    @Nullable
    public static final <T extends SimpleTypeMarker> ValueClassRepresentation<T> loadValueClassRepresentation(@NotNull final ProtoBuf.Class $this$loadValueClassRepresentation, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final Function1<? super ProtoBuf.Type, ? extends T> typeDeserializer, @NotNull final Function1<? super Name, ? extends T> typeOfPublicProperty) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* nameResolver */
        //     7: ldc             "nameResolver"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* typeTable */
        //    13: ldc             "typeTable"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_3         /* typeDeserializer */
        //    19: ldc             "typeDeserializer"
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: aload           typeOfPublicProperty
        //    26: ldc             "typeOfPublicProperty"
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    31: aload_0         /* $this$loadValueClassRepresentation */
        //    32: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getMultiFieldValueClassUnderlyingNameCount:()I
        //    35: ifle            528
        //    38: aload_0         /* $this$loadValueClassRepresentation */
        //    39: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getMultiFieldValueClassUnderlyingNameList:()Ljava/util/List;
        //    42: dup            
        //    43: ldc             "getMultiFieldValueClassUnderlyingNameList(...)"
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    48: checkcast       Ljava/lang/Iterable;
        //    51: astore          $this$map$iv
        //    53: iconst_0       
        //    54: istore          $i$f$map
        //    56: aload           $this$map$iv
        //    58: astore          8
        //    60: new             Ljava/util/ArrayList;
        //    63: dup            
        //    64: aload           $this$map$iv
        //    66: bipush          10
        //    68: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    71: invokespecial   java/util/ArrayList.<init>:(I)V
        //    74: checkcast       Ljava/util/Collection;
        //    77: astore          destination$iv$iv
        //    79: iconst_0       
        //    80: istore          $i$f$mapTo
        //    82: aload           $this$mapTo$iv$iv
        //    84: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    89: astore          11
        //    91: aload           11
        //    93: invokeinterface java/util/Iterator.hasNext:()Z
        //    98: ifeq            150
        //   101: aload           11
        //   103: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   108: astore          item$iv$iv
        //   110: aload           destination$iv$iv
        //   112: aload           item$iv$iv
        //   114: checkcast       Ljava/lang/Integer;
        //   117: astore          13
        //   119: astore          20
        //   121: iconst_0       
        //   122: istore          $i$a$-map-ValueClassUtilKt$loadValueClassRepresentation$names$1
        //   124: aload_1         /* nameResolver */
        //   125: aload           it
        //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   130: aload           it
        //   132: invokevirtual   java/lang/Integer.intValue:()I
        //   135: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   138: aload           20
        //   140: swap           
        //   141: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   146: pop            
        //   147: goto            91
        //   150: aload           destination$iv$iv
        //   152: checkcast       Ljava/util/List;
        //   155: nop            
        //   156: astore          names
        //   158: aload_0         /* $this$loadValueClassRepresentation */
        //   159: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getMultiFieldValueClassUnderlyingTypeIdCount:()I
        //   162: istore          typeIdCount
        //   164: aload_0         /* $this$loadValueClassRepresentation */
        //   165: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getMultiFieldValueClassUnderlyingTypeCount:()I
        //   168: istore          typeCount
        //   170: iload           typeIdCount
        //   172: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   175: iload           typeCount
        //   177: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   180: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   183: astore          10
        //   185: aload           10
        //   187: aload           names
        //   189: invokeinterface java/util/List.size:()I
        //   194: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   197: iconst_0       
        //   198: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   204: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   207: ifeq            331
        //   210: aload_0         /* $this$loadValueClassRepresentation */
        //   211: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getMultiFieldValueClassUnderlyingTypeIdList:()Ljava/util/List;
        //   214: dup            
        //   215: ldc             "getMultiFieldValueClassUnderlyingTypeIdList(...)"
        //   217: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   220: checkcast       Ljava/lang/Iterable;
        //   223: astore          $this$map$iv
        //   225: iconst_0       
        //   226: istore          $i$f$map
        //   228: aload           $this$map$iv
        //   230: astore          13
        //   232: new             Ljava/util/ArrayList;
        //   235: dup            
        //   236: aload           $this$map$iv
        //   238: bipush          10
        //   240: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   243: invokespecial   java/util/ArrayList.<init>:(I)V
        //   246: checkcast       Ljava/util/Collection;
        //   249: astore          destination$iv$iv
        //   251: iconst_0       
        //   252: istore          $i$f$mapTo
        //   254: aload           $this$mapTo$iv$iv
        //   256: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   261: astore          16
        //   263: aload           16
        //   265: invokeinterface java/util/Iterator.hasNext:()Z
        //   270: ifeq            322
        //   273: aload           16
        //   275: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   280: astore          item$iv$iv
        //   282: aload           destination$iv$iv
        //   284: aload           item$iv$iv
        //   286: checkcast       Ljava/lang/Integer;
        //   289: astore          18
        //   291: astore          20
        //   293: iconst_0       
        //   294: istore          $i$a$-map-ValueClassUtilKt$loadValueClassRepresentation$types$1
        //   296: aload_2         /* typeTable */
        //   297: aload           it
        //   299: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   302: aload           it
        //   304: invokevirtual   java/lang/Integer.intValue:()I
        //   307: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   310: aload           20
        //   312: swap           
        //   313: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   318: pop            
        //   319: goto            263
        //   322: aload           destination$iv$iv
        //   324: checkcast       Ljava/util/List;
        //   327: nop            
        //   328: goto            405
        //   331: aload           10
        //   333: iconst_0       
        //   334: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   337: aload           names
        //   339: invokeinterface java/util/List.size:()I
        //   344: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   347: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   350: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   353: ifeq            363
        //   356: aload_0         /* $this$loadValueClassRepresentation */
        //   357: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getMultiFieldValueClassUnderlyingTypeList:()Ljava/util/List;
        //   360: goto            405
        //   363: new             Ljava/lang/IllegalStateException;
        //   366: dup            
        //   367: new             Ljava/lang/StringBuilder;
        //   370: dup            
        //   371: invokespecial   java/lang/StringBuilder.<init>:()V
        //   374: ldc             "class "
        //   376: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   379: aload_1         /* nameResolver */
        //   380: aload_0         /* $this$loadValueClassRepresentation */
        //   381: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFqName:()I
        //   384: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   387: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   390: ldc             " has illegal multi-field value class representation"
        //   392: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   395: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   398: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   401: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   404: athrow         
        //   405: astore          9
        //   407: aload           9
        //   409: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   412: aload           9
        //   414: checkcast       Ljava/lang/Iterable;
        //   417: astore          9
        //   419: nop            
        //   420: iconst_0       
        //   421: istore          $i$f$map
        //   423: aload           $this$map$iv
        //   425: astore          11
        //   427: new             Ljava/util/ArrayList;
        //   430: dup            
        //   431: aload           $this$map$iv
        //   433: bipush          10
        //   435: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   438: invokespecial   java/util/ArrayList.<init>:(I)V
        //   441: checkcast       Ljava/util/Collection;
        //   444: astore          destination$iv$iv
        //   446: iconst_0       
        //   447: istore          $i$f$mapTo
        //   449: aload           $this$mapTo$iv$iv
        //   451: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   456: astore          14
        //   458: aload           14
        //   460: invokeinterface java/util/Iterator.hasNext:()Z
        //   465: ifeq            496
        //   468: aload           14
        //   470: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   475: astore          item$iv$iv
        //   477: aload           destination$iv$iv
        //   479: aload_3         /* typeDeserializer */
        //   480: aload           item$iv$iv
        //   482: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   487: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   492: pop            
        //   493: goto            458
        //   496: aload           destination$iv$iv
        //   498: checkcast       Ljava/util/List;
        //   501: nop            
        //   502: astore          types
        //   504: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation;
        //   507: dup            
        //   508: aload           names
        //   510: checkcast       Ljava/lang/Iterable;
        //   513: aload           types
        //   515: checkcast       Ljava/lang/Iterable;
        //   518: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   521: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.<init>:(Ljava/util/List;)V
        //   524: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueClassRepresentation;
        //   527: areturn        
        //   528: aload_0         /* $this$loadValueClassRepresentation */
        //   529: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.hasInlineClassUnderlyingPropertyName:()Z
        //   532: ifeq            650
        //   535: aload_1         /* nameResolver */
        //   536: aload_0         /* $this$loadValueClassRepresentation */
        //   537: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getInlineClassUnderlyingPropertyName:()I
        //   540: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   543: astore          propertyName
        //   545: aload_0         /* $this$loadValueClassRepresentation */
        //   546: aload_2         /* typeTable */
        //   547: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.inlineClassUnderlyingType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   550: dup            
        //   551: ifnull          568
        //   554: aload_3         /* typeDeserializer */
        //   555: swap           
        //   556: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   561: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   564: dup            
        //   565: ifnonnull       633
        //   568: pop            
        //   569: aload           typeOfPublicProperty
        //   571: aload           propertyName
        //   573: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   578: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   581: dup            
        //   582: ifnonnull       633
        //   585: pop            
        //   586: new             Ljava/lang/IllegalStateException;
        //   589: dup            
        //   590: new             Ljava/lang/StringBuilder;
        //   593: dup            
        //   594: invokespecial   java/lang/StringBuilder.<init>:()V
        //   597: ldc             "cannot determine underlying type for value class "
        //   599: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   602: aload_1         /* nameResolver */
        //   603: aload_0         /* $this$loadValueClassRepresentation */
        //   604: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFqName:()I
        //   607: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   610: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   613: ldc             " with property "
        //   615: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   618: aload           propertyName
        //   620: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   623: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   626: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   629: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   632: athrow         
        //   633: astore          propertyType
        //   635: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation;
        //   638: dup            
        //   639: aload           propertyName
        //   641: aload           propertyType
        //   643: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/InlineClassRepresentation.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)V
        //   646: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueClassRepresentation;
        //   649: areturn        
        //   650: aconst_null    
        //   651: areturn        
        //    Signature:
        //  <T::Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;+TT;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;+TT;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueClassRepresentation<TT;>;
        //    StackMapTable: 00 0D FF 00 5B 00 0C 07 00 0A 07 00 48 07 00 4A 07 00 4C 00 00 00 00 00 07 00 42 00 07 00 4E 00 00 F9 00 3A FF 00 70 00 11 00 00 07 00 4A 07 00 4C 00 07 00 6B 00 00 00 00 00 00 00 00 07 00 42 00 07 00 4E 00 00 FF 00 3A 00 0F 00 00 00 07 00 4C 00 07 00 6B 00 00 00 00 00 00 00 00 07 00 42 00 00 FF 00 08 00 0B 07 00 0A 07 00 48 00 07 00 4C 00 07 00 6B 00 00 00 00 07 00 8D 00 00 FF 00 1F 00 02 07 00 0A 07 00 48 00 00 FF 00 29 00 06 00 00 00 07 00 4C 00 07 00 6B 00 01 07 00 6B FF 00 34 00 0F 00 00 00 07 00 4C 00 07 00 6B 00 00 00 00 00 00 07 00 42 00 07 00 4E 00 00 FF 00 25 00 0D 00 00 00 00 00 07 00 6B 00 00 00 00 00 00 07 00 42 00 00 FF 00 1F 00 05 07 00 0A 07 00 48 07 00 4A 07 00 4C 07 00 4C 00 00 FF 00 27 00 06 07 00 0A 07 00 48 00 00 07 00 4C 07 00 CC 00 01 07 00 04 FF 00 40 00 06 00 00 00 00 00 07 00 CC 00 01 07 00 CA FF 00 10 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
