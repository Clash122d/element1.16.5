// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nprotoTypeTableUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 protoTypeTableUtil.kt\norg/jetbrains/kotlin/metadata/deserialization/ProtoTypeTableUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1#2:126\n1557#3:127\n1628#3,3:128\n1557#3:131\n1628#3,3:132\n1557#3:135\n1628#3,3:136\n1557#3:139\n1628#3,3:140\n1557#3:143\n1628#3,3:144\n*S KotlinDebug\n*F\n+ 1 protoTypeTableUtil.kt\norg/jetbrains/kotlin/metadata/deserialization/ProtoTypeTableUtilKt\n*L\n24#1:127\n24#1:128,3\n45#1:131\n45#1:132,3\n118#1:135\n118#1:136,3\n121#1:139\n121#1:140,3\n124#1:143\n124#1:144,3\n*E\n" })
public final class ProtoTypeTableUtilKt
{
    @NotNull
    public static final List<ProtoBuf.Type> supertypes(@NotNull final ProtoBuf.Class $this$supertypes, @NotNull final TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeTable */
        //     7: ldc             "typeTable"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$supertypes */
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getSupertypeList:()Ljava/util/List;
        //    16: astore_2       
        //    17: aload_2        
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore_3        /* p0 */
        //    22: iconst_0       
        //    23: istore          $i$a$-takeIf-ProtoTypeTableUtilKt$supertypes$1
        //    25: aload_3         /* p0 */
        //    26: invokeinterface java/util/Collection.isEmpty:()Z
        //    31: ifne            38
        //    34: iconst_1       
        //    35: goto            39
        //    38: iconst_0       
        //    39: ifeq            46
        //    42: aload_2        
        //    43: goto            47
        //    46: aconst_null    
        //    47: dup            
        //    48: ifnonnull       166
        //    51: pop            
        //    52: aload_0         /* $this$supertypes */
        //    53: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getSupertypeIdList:()Ljava/util/List;
        //    56: dup            
        //    57: ldc             "getSupertypeIdList(...)"
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore_2        /* $this$map$iv */
        //    66: iconst_0       
        //    67: istore_3        /* $i$f$map */
        //    68: aload_2         /* $this$map$iv */
        //    69: astore          4
        //    71: new             Ljava/util/ArrayList;
        //    74: dup            
        //    75: aload_2         /* $this$map$iv */
        //    76: bipush          10
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    81: invokespecial   java/util/ArrayList.<init>:(I)V
        //    84: checkcast       Ljava/util/Collection;
        //    87: astore          destination$iv$iv
        //    89: iconst_0       
        //    90: istore          $i$f$mapTo
        //    92: aload           $this$mapTo$iv$iv
        //    94: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    99: astore          7
        //   101: aload           7
        //   103: invokeinterface java/util/Iterator.hasNext:()Z
        //   108: ifeq            160
        //   111: aload           7
        //   113: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   118: astore          item$iv$iv
        //   120: aload           destination$iv$iv
        //   122: aload           item$iv$iv
        //   124: checkcast       Ljava/lang/Integer;
        //   127: astore          9
        //   129: astore          11
        //   131: iconst_0       
        //   132: istore          $i$a$-map-ProtoTypeTableUtilKt$supertypes$2
        //   134: aload_1         /* typeTable */
        //   135: aload           it
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   140: aload           it
        //   142: invokevirtual   java/lang/Integer.intValue:()I
        //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   148: aload           11
        //   150: swap           
        //   151: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   156: pop            
        //   157: goto            101
        //   160: aload           destination$iv$iv
        //   162: checkcast       Ljava/util/List;
        //   165: nop            
        //   166: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;>;
        //    StackMapTable: 00 07 FC 00 26 07 00 3F 40 01 FA 00 06 40 07 00 3F FF 00 35 00 08 00 07 00 5B 00 00 00 07 00 39 00 07 00 5D 00 00 FF 00 3A 00 06 00 00 00 00 00 07 00 39 00 00 FF 00 05 00 00 00 01 07 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public static final ProtoBuf.Type inlineClassUnderlyingType(@NotNull final ProtoBuf.Class $this$inlineClassUnderlyingType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$inlineClassUnderlyingType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$inlineClassUnderlyingType.hasInlineClassUnderlyingType() ? $this$inlineClassUnderlyingType.getInlineClassUnderlyingType() : ($this$inlineClassUnderlyingType.hasInlineClassUnderlyingTypeId() ? typeTable.get($this$inlineClassUnderlyingType.getInlineClassUnderlyingTypeId()) : null);
    }
    
    @Nullable
    public static final ProtoBuf.Type type(@NotNull final ProtoBuf.Type.Argument $this$type, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$type, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$type.hasType() ? $this$type.getType() : ($this$type.hasTypeId() ? typeTable.get($this$type.getTypeId()) : null);
    }
    
    @Nullable
    public static final ProtoBuf.Type flexibleUpperBound(@NotNull final ProtoBuf.Type $this$flexibleUpperBound, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$flexibleUpperBound, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$flexibleUpperBound.hasFlexibleUpperBound() ? $this$flexibleUpperBound.getFlexibleUpperBound() : ($this$flexibleUpperBound.hasFlexibleUpperBoundId() ? typeTable.get($this$flexibleUpperBound.getFlexibleUpperBoundId()) : null);
    }
    
    @NotNull
    public static final List<ProtoBuf.Type> upperBounds(@NotNull final ProtoBuf.TypeParameter $this$upperBounds, @NotNull final TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeTable */
        //     7: ldc             "typeTable"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$upperBounds */
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getUpperBoundList:()Ljava/util/List;
        //    16: astore_2       
        //    17: aload_2        
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore_3        /* p0 */
        //    22: iconst_0       
        //    23: istore          $i$a$-takeIf-ProtoTypeTableUtilKt$upperBounds$1
        //    25: aload_3         /* p0 */
        //    26: invokeinterface java/util/Collection.isEmpty:()Z
        //    31: ifne            38
        //    34: iconst_1       
        //    35: goto            39
        //    38: iconst_0       
        //    39: ifeq            46
        //    42: aload_2        
        //    43: goto            47
        //    46: aconst_null    
        //    47: dup            
        //    48: ifnonnull       166
        //    51: pop            
        //    52: aload_0         /* $this$upperBounds */
        //    53: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getUpperBoundIdList:()Ljava/util/List;
        //    56: dup            
        //    57: ldc             "getUpperBoundIdList(...)"
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore_2        /* $this$map$iv */
        //    66: iconst_0       
        //    67: istore_3        /* $i$f$map */
        //    68: aload_2         /* $this$map$iv */
        //    69: astore          4
        //    71: new             Ljava/util/ArrayList;
        //    74: dup            
        //    75: aload_2         /* $this$map$iv */
        //    76: bipush          10
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    81: invokespecial   java/util/ArrayList.<init>:(I)V
        //    84: checkcast       Ljava/util/Collection;
        //    87: astore          destination$iv$iv
        //    89: iconst_0       
        //    90: istore          $i$f$mapTo
        //    92: aload           $this$mapTo$iv$iv
        //    94: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    99: astore          7
        //   101: aload           7
        //   103: invokeinterface java/util/Iterator.hasNext:()Z
        //   108: ifeq            160
        //   111: aload           7
        //   113: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   118: astore          item$iv$iv
        //   120: aload           destination$iv$iv
        //   122: aload           item$iv$iv
        //   124: checkcast       Ljava/lang/Integer;
        //   127: astore          9
        //   129: astore          11
        //   131: iconst_0       
        //   132: istore          $i$a$-map-ProtoTypeTableUtilKt$upperBounds$2
        //   134: aload_1         /* typeTable */
        //   135: aload           it
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   140: aload           it
        //   142: invokevirtual   java/lang/Integer.intValue:()I
        //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   148: aload           11
        //   150: swap           
        //   151: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   156: pop            
        //   157: goto            101
        //   160: aload           destination$iv$iv
        //   162: checkcast       Ljava/util/List;
        //   165: nop            
        //   166: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;>;
        //    StackMapTable: 00 07 FC 00 26 07 00 3F 40 01 FA 00 06 40 07 00 3F FF 00 35 00 08 00 07 00 5B 00 00 00 07 00 39 00 07 00 5D 00 00 FF 00 3A 00 06 00 00 00 00 00 07 00 39 00 00 FF 00 05 00 00 00 01 07 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final ProtoBuf.Type returnType(@NotNull final ProtoBuf.Function $this$returnType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$returnType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        ProtoBuf.Type type;
        if ($this$returnType.hasReturnType()) {
            Intrinsics.checkNotNullExpressionValue(type = $this$returnType.getReturnType(), "getReturnType(...)");
        }
        else {
            if (!$this$returnType.hasReturnTypeId()) {
                throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
            }
            type = typeTable.get($this$returnType.getReturnTypeId());
        }
        return type;
    }
    
    public static final boolean hasReceiver(@NotNull final ProtoBuf.Function $this$hasReceiver) {
        Intrinsics.checkNotNullParameter($this$hasReceiver, "<this>");
        return $this$hasReceiver.hasReceiverType() || $this$hasReceiver.hasReceiverTypeId();
    }
    
    @Nullable
    public static final ProtoBuf.Type receiverType(@NotNull final ProtoBuf.Function $this$receiverType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$receiverType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$receiverType.hasReceiverType() ? $this$receiverType.getReceiverType() : ($this$receiverType.hasReceiverTypeId() ? typeTable.get($this$receiverType.getReceiverTypeId()) : null);
    }
    
    @NotNull
    public static final ProtoBuf.Type returnType(@NotNull final ProtoBuf.Property $this$returnType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$returnType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        ProtoBuf.Type type;
        if ($this$returnType.hasReturnType()) {
            Intrinsics.checkNotNullExpressionValue(type = $this$returnType.getReturnType(), "getReturnType(...)");
        }
        else {
            if (!$this$returnType.hasReturnTypeId()) {
                throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
            }
            type = typeTable.get($this$returnType.getReturnTypeId());
        }
        return type;
    }
    
    public static final boolean hasReceiver(@NotNull final ProtoBuf.Property $this$hasReceiver) {
        Intrinsics.checkNotNullParameter($this$hasReceiver, "<this>");
        return $this$hasReceiver.hasReceiverType() || $this$hasReceiver.hasReceiverTypeId();
    }
    
    @Nullable
    public static final ProtoBuf.Type receiverType(@NotNull final ProtoBuf.Property $this$receiverType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$receiverType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$receiverType.hasReceiverType() ? $this$receiverType.getReceiverType() : ($this$receiverType.hasReceiverTypeId() ? typeTable.get($this$receiverType.getReceiverTypeId()) : null);
    }
    
    @NotNull
    public static final ProtoBuf.Type type(@NotNull final ProtoBuf.ValueParameter $this$type, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$type, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        ProtoBuf.Type type;
        if ($this$type.hasType()) {
            Intrinsics.checkNotNullExpressionValue(type = $this$type.getType(), "getType(...)");
        }
        else {
            if (!$this$type.hasTypeId()) {
                throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
            }
            type = typeTable.get($this$type.getTypeId());
        }
        return type;
    }
    
    @Nullable
    public static final ProtoBuf.Type varargElementType(@NotNull final ProtoBuf.ValueParameter $this$varargElementType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$varargElementType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$varargElementType.hasVarargElementType() ? $this$varargElementType.getVarargElementType() : ($this$varargElementType.hasVarargElementTypeId() ? typeTable.get($this$varargElementType.getVarargElementTypeId()) : null);
    }
    
    @Nullable
    public static final ProtoBuf.Type outerType(@NotNull final ProtoBuf.Type $this$outerType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$outerType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$outerType.hasOuterType() ? $this$outerType.getOuterType() : ($this$outerType.hasOuterTypeId() ? typeTable.get($this$outerType.getOuterTypeId()) : null);
    }
    
    @Nullable
    public static final ProtoBuf.Type abbreviatedType(@NotNull final ProtoBuf.Type $this$abbreviatedType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$abbreviatedType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        return $this$abbreviatedType.hasAbbreviatedType() ? $this$abbreviatedType.getAbbreviatedType() : ($this$abbreviatedType.hasAbbreviatedTypeId() ? typeTable.get($this$abbreviatedType.getAbbreviatedTypeId()) : null);
    }
    
    @NotNull
    public static final ProtoBuf.Type underlyingType(@NotNull final ProtoBuf.TypeAlias $this$underlyingType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$underlyingType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        ProtoBuf.Type type;
        if ($this$underlyingType.hasUnderlyingType()) {
            Intrinsics.checkNotNullExpressionValue(type = $this$underlyingType.getUnderlyingType(), "getUnderlyingType(...)");
        }
        else {
            if (!$this$underlyingType.hasUnderlyingTypeId()) {
                throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
            }
            type = typeTable.get($this$underlyingType.getUnderlyingTypeId());
        }
        return type;
    }
    
    @NotNull
    public static final ProtoBuf.Type expandedType(@NotNull final ProtoBuf.TypeAlias $this$expandedType, @NotNull final TypeTable typeTable) {
        Intrinsics.checkNotNullParameter($this$expandedType, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        ProtoBuf.Type type;
        if ($this$expandedType.hasExpandedType()) {
            Intrinsics.checkNotNullExpressionValue(type = $this$expandedType.getExpandedType(), "getExpandedType(...)");
        }
        else {
            if (!$this$expandedType.hasExpandedTypeId()) {
                throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
            }
            type = typeTable.get($this$expandedType.getExpandedTypeId());
        }
        return type;
    }
    
    @NotNull
    public static final List<ProtoBuf.Type> contextReceiverTypes(@NotNull final ProtoBuf.Class $this$contextReceiverTypes, @NotNull final TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeTable */
        //     7: ldc             "typeTable"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$contextReceiverTypes */
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getContextReceiverTypeList:()Ljava/util/List;
        //    16: astore_2       
        //    17: aload_2        
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore_3        /* p0 */
        //    22: iconst_0       
        //    23: istore          $i$a$-takeIf-ProtoTypeTableUtilKt$contextReceiverTypes$1
        //    25: aload_3         /* p0 */
        //    26: invokeinterface java/util/Collection.isEmpty:()Z
        //    31: ifne            38
        //    34: iconst_1       
        //    35: goto            39
        //    38: iconst_0       
        //    39: ifeq            46
        //    42: aload_2        
        //    43: goto            47
        //    46: aconst_null    
        //    47: dup            
        //    48: ifnonnull       167
        //    51: pop            
        //    52: aload_0         /* $this$contextReceiverTypes */
        //    53: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getContextReceiverTypeIdList:()Ljava/util/List;
        //    56: dup            
        //    57: ldc_w           "getContextReceiverTypeIdList(...)"
        //    60: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: checkcast       Ljava/lang/Iterable;
        //    66: astore_2        /* $this$map$iv */
        //    67: iconst_0       
        //    68: istore_3        /* $i$f$map */
        //    69: aload_2         /* $this$map$iv */
        //    70: astore          4
        //    72: new             Ljava/util/ArrayList;
        //    75: dup            
        //    76: aload_2         /* $this$map$iv */
        //    77: bipush          10
        //    79: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    82: invokespecial   java/util/ArrayList.<init>:(I)V
        //    85: checkcast       Ljava/util/Collection;
        //    88: astore          destination$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$mapTo
        //    93: aload           $this$mapTo$iv$iv
        //    95: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   100: astore          7
        //   102: aload           7
        //   104: invokeinterface java/util/Iterator.hasNext:()Z
        //   109: ifeq            161
        //   112: aload           7
        //   114: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   119: astore          item$iv$iv
        //   121: aload           destination$iv$iv
        //   123: aload           item$iv$iv
        //   125: checkcast       Ljava/lang/Integer;
        //   128: astore          9
        //   130: astore          11
        //   132: iconst_0       
        //   133: istore          $i$a$-map-ProtoTypeTableUtilKt$contextReceiverTypes$2
        //   135: aload_1         /* typeTable */
        //   136: aload           it
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   141: aload           it
        //   143: invokevirtual   java/lang/Integer.intValue:()I
        //   146: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   149: aload           11
        //   151: swap           
        //   152: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   157: pop            
        //   158: goto            102
        //   161: aload           destination$iv$iv
        //   163: checkcast       Ljava/util/List;
        //   166: nop            
        //   167: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;>;
        //    StackMapTable: 00 07 FC 00 26 07 00 3F 40 01 FA 00 06 40 07 00 3F FF 00 36 00 08 00 07 00 5B 00 00 00 07 00 39 00 07 00 5D 00 00 FF 00 3A 00 06 00 00 00 00 00 07 00 39 00 00 FF 00 05 00 00 00 01 07 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final List<ProtoBuf.Type> contextReceiverTypes(@NotNull final ProtoBuf.Function $this$contextReceiverTypes, @NotNull final TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeTable */
        //     7: ldc             "typeTable"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$contextReceiverTypes */
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getContextReceiverTypeList:()Ljava/util/List;
        //    16: astore_2       
        //    17: aload_2        
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore_3        /* p0 */
        //    22: iconst_0       
        //    23: istore          $i$a$-takeIf-ProtoTypeTableUtilKt$contextReceiverTypes$3
        //    25: aload_3         /* p0 */
        //    26: invokeinterface java/util/Collection.isEmpty:()Z
        //    31: ifne            38
        //    34: iconst_1       
        //    35: goto            39
        //    38: iconst_0       
        //    39: ifeq            46
        //    42: aload_2        
        //    43: goto            47
        //    46: aconst_null    
        //    47: dup            
        //    48: ifnonnull       167
        //    51: pop            
        //    52: aload_0         /* $this$contextReceiverTypes */
        //    53: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getContextReceiverTypeIdList:()Ljava/util/List;
        //    56: dup            
        //    57: ldc_w           "getContextReceiverTypeIdList(...)"
        //    60: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: checkcast       Ljava/lang/Iterable;
        //    66: astore_2        /* $this$map$iv */
        //    67: iconst_0       
        //    68: istore_3        /* $i$f$map */
        //    69: aload_2         /* $this$map$iv */
        //    70: astore          4
        //    72: new             Ljava/util/ArrayList;
        //    75: dup            
        //    76: aload_2         /* $this$map$iv */
        //    77: bipush          10
        //    79: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    82: invokespecial   java/util/ArrayList.<init>:(I)V
        //    85: checkcast       Ljava/util/Collection;
        //    88: astore          destination$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$mapTo
        //    93: aload           $this$mapTo$iv$iv
        //    95: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   100: astore          7
        //   102: aload           7
        //   104: invokeinterface java/util/Iterator.hasNext:()Z
        //   109: ifeq            161
        //   112: aload           7
        //   114: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   119: astore          item$iv$iv
        //   121: aload           destination$iv$iv
        //   123: aload           item$iv$iv
        //   125: checkcast       Ljava/lang/Integer;
        //   128: astore          9
        //   130: astore          11
        //   132: iconst_0       
        //   133: istore          $i$a$-map-ProtoTypeTableUtilKt$contextReceiverTypes$4
        //   135: aload_1         /* typeTable */
        //   136: aload           it
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   141: aload           it
        //   143: invokevirtual   java/lang/Integer.intValue:()I
        //   146: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   149: aload           11
        //   151: swap           
        //   152: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   157: pop            
        //   158: goto            102
        //   161: aload           destination$iv$iv
        //   163: checkcast       Ljava/util/List;
        //   166: nop            
        //   167: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;>;
        //    StackMapTable: 00 07 FC 00 26 07 00 3F 40 01 FA 00 06 40 07 00 3F FF 00 36 00 08 00 07 00 5B 00 00 00 07 00 39 00 07 00 5D 00 00 FF 00 3A 00 06 00 00 00 00 00 07 00 39 00 00 FF 00 05 00 00 00 01 07 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final List<ProtoBuf.Type> contextReceiverTypes(@NotNull final ProtoBuf.Property $this$contextReceiverTypes, @NotNull final TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* typeTable */
        //     7: ldc             "typeTable"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$contextReceiverTypes */
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getContextReceiverTypeList:()Ljava/util/List;
        //    16: astore_2       
        //    17: aload_2        
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore_3        /* p0 */
        //    22: iconst_0       
        //    23: istore          $i$a$-takeIf-ProtoTypeTableUtilKt$contextReceiverTypes$5
        //    25: aload_3         /* p0 */
        //    26: invokeinterface java/util/Collection.isEmpty:()Z
        //    31: ifne            38
        //    34: iconst_1       
        //    35: goto            39
        //    38: iconst_0       
        //    39: ifeq            46
        //    42: aload_2        
        //    43: goto            47
        //    46: aconst_null    
        //    47: dup            
        //    48: ifnonnull       167
        //    51: pop            
        //    52: aload_0         /* $this$contextReceiverTypes */
        //    53: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getContextReceiverTypeIdList:()Ljava/util/List;
        //    56: dup            
        //    57: ldc_w           "getContextReceiverTypeIdList(...)"
        //    60: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: checkcast       Ljava/lang/Iterable;
        //    66: astore_2        /* $this$map$iv */
        //    67: iconst_0       
        //    68: istore_3        /* $i$f$map */
        //    69: aload_2         /* $this$map$iv */
        //    70: astore          4
        //    72: new             Ljava/util/ArrayList;
        //    75: dup            
        //    76: aload_2         /* $this$map$iv */
        //    77: bipush          10
        //    79: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    82: invokespecial   java/util/ArrayList.<init>:(I)V
        //    85: checkcast       Ljava/util/Collection;
        //    88: astore          destination$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$mapTo
        //    93: aload           $this$mapTo$iv$iv
        //    95: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   100: astore          7
        //   102: aload           7
        //   104: invokeinterface java/util/Iterator.hasNext:()Z
        //   109: ifeq            161
        //   112: aload           7
        //   114: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   119: astore          item$iv$iv
        //   121: aload           destination$iv$iv
        //   123: aload           item$iv$iv
        //   125: checkcast       Ljava/lang/Integer;
        //   128: astore          9
        //   130: astore          11
        //   132: iconst_0       
        //   133: istore          $i$a$-map-ProtoTypeTableUtilKt$contextReceiverTypes$6
        //   135: aload_1         /* typeTable */
        //   136: aload           it
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   141: aload           it
        //   143: invokevirtual   java/lang/Integer.intValue:()I
        //   146: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.get:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   149: aload           11
        //   151: swap           
        //   152: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   157: pop            
        //   158: goto            102
        //   161: aload           destination$iv$iv
        //   163: checkcast       Ljava/util/List;
        //   166: nop            
        //   167: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;>;
        //    StackMapTable: 00 07 FC 00 26 07 00 3F 40 01 FA 00 06 40 07 00 3F FF 00 36 00 08 00 07 00 5B 00 00 00 07 00 39 00 07 00 5D 00 00 FF 00 3A 00 06 00 00 00 00 00 07 00 39 00 00 FF 00 05 00 00 00 01 07 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
