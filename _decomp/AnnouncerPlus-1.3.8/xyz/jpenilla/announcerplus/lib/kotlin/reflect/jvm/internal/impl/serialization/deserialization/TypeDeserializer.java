// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.StarProjectionForAbsentTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1557#2:301\n1628#2,3:302\n1567#2:305\n1598#2,4:306\n1557#2:311\n1628#2,3:312\n1#3:310\n*S KotlinDebug\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n*L\n76#1:301\n76#1:302,3\n105#1:305\n105#1:306,4\n246#1:311\n246#1:312,3\n*E\n" })
public final class TypeDeserializer
{
    @NotNull
    private final DeserializationContext c;
    @Nullable
    private final TypeDeserializer parent;
    @NotNull
    private final String debugName;
    @NotNull
    private final String containerPresentableName;
    @NotNull
    private final Function1<Integer, ClassifierDescriptor> classifierDescriptors;
    @NotNull
    private final Function1<Integer, ClassifierDescriptor> typeAliasDescriptors;
    @NotNull
    private final Map<Integer, TypeParameterDescriptor> typeParameterDescriptors;
    
    public TypeDeserializer(@NotNull final DeserializationContext c, @Nullable final TypeDeserializer parent, @NotNull final List<ProtoBuf.TypeParameter> typeParameterProtos, @NotNull final String debugName, @NotNull final String containerPresentableName) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(containerPresentableName, "containerPresentableName");
        this.c = c;
        this.parent = parent;
        this.debugName = debugName;
        this.containerPresentableName = containerPresentableName;
        this.classifierDescriptors = (Function1)this.c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super Object, ?>)new TypeDeserializer$$Lambda$0(this));
        this.typeAliasDescriptors = (Function1)this.c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super Object, ?>)new TypeDeserializer$$Lambda$1(this));
        TypeDeserializer typeDeserializer = this;
        Map<Integer, TypeParameterDescriptor> emptyMap;
        if (typeParameterProtos.isEmpty()) {
            emptyMap = MapsKt__MapsKt.emptyMap();
        }
        else {
            final LinkedHashMap result = new LinkedHashMap();
            final Iterator iterator = typeParameterProtos.iterator();
            int n = 0;
            while (iterator.hasNext()) {
                final int index = n;
                ++n;
                final ProtoBuf.TypeParameter proto = (ProtoBuf.TypeParameter)iterator.next();
                result.put(proto.getId(), new DeserializedTypeParameterDescriptor(this.c, proto, index));
            }
            typeDeserializer = this;
            emptyMap = result;
        }
        typeDeserializer.typeParameterDescriptors = emptyMap;
    }
    
    @NotNull
    public final List<TypeParameterDescriptor> getOwnTypeParameters() {
        return CollectionsKt___CollectionsKt.toList((Iterable<? extends TypeParameterDescriptor>)this.typeParameterDescriptors.values());
    }
    
    @NotNull
    public final KotlinType type(@NotNull final ProtoBuf.Type proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        if (proto.hasFlexibleTypeCapabilitiesId()) {
            final String id = this.c.getNameResolver().getString(proto.getFlexibleTypeCapabilitiesId());
            final SimpleType lowerBound = simpleType$default(this, proto, false, 2, null);
            final ProtoBuf.Type flexibleUpperBound = ProtoTypeTableUtilKt.flexibleUpperBound(proto, this.c.getTypeTable());
            Intrinsics.checkNotNull(flexibleUpperBound);
            final SimpleType upperBound = simpleType$default(this, flexibleUpperBound, false, 2, null);
            return this.c.getComponents().getFlexibleTypeDeserializer().create(proto, id, lowerBound, upperBound);
        }
        return this.simpleType(proto, true);
    }
    
    private final TypeAttributes toAttributes(final List<? extends TypeAttributeTranslator> $this$toAttributes, final Annotations annotations, final TypeConstructor constructor, final DeclarationDescriptor containingDeclaration) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore          $this$map$iv
        //     6: iconst_0       
        //     7: istore          $i$f$map
        //     9: aload           $this$map$iv
        //    11: astore          8
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload           $this$map$iv
        //    19: bipush          10
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload           $this$mapTo$iv$iv
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          11
        //    44: aload           11
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            100
        //    54: aload           11
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributeTranslator;
        //    70: astore          13
        //    72: astore          15
        //    74: iconst_0       
        //    75: istore          $i$a$-map-TypeDeserializer$toAttributes$translated$1
        //    77: aload           translator
        //    79: aload_2         /* annotations */
        //    80: aload_3         /* constructor */
        //    81: aload           containingDeclaration
        //    83: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributeTranslator.toAttributes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //    88: aload           15
        //    90: swap           
        //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    96: pop            
        //    97: goto            44
        //   100: aload           destination$iv$iv
        //   102: checkcast       Ljava/util/List;
        //   105: nop            
        //   106: checkcast       Ljava/lang/Iterable;
        //   109: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.flatten:(Ljava/lang/Iterable;)Ljava/util/List;
        //   112: astore          translated
        //   114: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
        //   117: aload           translated
        //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   122: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributeTranslator;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //    StackMapTable: 00 02 FF 00 2C 00 0C 00 00 07 00 0C 07 01 07 07 01 09 00 00 00 00 07 01 05 00 07 00 84 00 00 FF 00 37 00 0A 00 00 00 00 00 00 00 00 00 07 01 05 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final SimpleType simpleType(@NotNull final ProtoBuf.Type proto, final boolean expandTypeAliases) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: nop            
        //     7: aload_1         /* proto */
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.hasClassName:()Z
        //    11: ifeq            25
        //    14: aload_0         /* this */
        //    15: aload_1         /* proto */
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getClassName:()I
        //    19: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.computeLocalClassifierReplacementType:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    22: goto            44
        //    25: aload_1         /* proto */
        //    26: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.hasTypeAliasName:()Z
        //    29: ifeq            43
        //    32: aload_0         /* this */
        //    33: aload_1         /* proto */
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getTypeAliasName:()I
        //    37: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.computeLocalClassifierReplacementType:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    40: goto            44
        //    43: aconst_null    
        //    44: astore_3        /* localClassifierType */
        //    45: aload_3         /* localClassifierType */
        //    46: dup            
        //    47: ifnull          51
        //    50: areturn        
        //    51: pop            
        //    52: aload_0         /* this */
        //    53: aload_1         /* proto */
        //    54: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    57: astore          constructor
        //    59: aload           constructor
        //    61: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.isError:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    72: ifeq            107
        //    75: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils;
        //    78: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;
        //    81: aload           constructor
        //    83: iconst_1       
        //    84: anewarray       Ljava/lang/String;
        //    87: astore          5
        //    89: aload           5
        //    91: iconst_0       
        //    92: aload           constructor
        //    94: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    97: aastore        
        //    98: aload           5
        //   100: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.createErrorType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;[Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorType;
        //   103: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   106: areturn        
        //   107: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedAnnotations;
        //   110: dup            
        //   111: aload_0         /* this */
        //   112: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   115: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   118: aload_0         /* this */
        //   119: aload_1         /* proto */
        //   120: astore          21
        //   122: astore          22
        //   124: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$$Lambda$2;
        //   127: dup            
        //   128: aload           22
        //   130: aload           21
        //   132: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer$$Lambda$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)V
        //   135: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedAnnotations.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
        //   138: astore          annotations
        //   140: aload_0         /* this */
        //   141: aload_0         /* this */
        //   142: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   148: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getTypeAttributeTranslators:()Ljava/util/List;
        //   151: aload           annotations
        //   153: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   156: aload           constructor
        //   158: aload_0         /* this */
        //   159: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   162: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   165: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.toAttributes:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   168: astore          attributes
        //   170: aload_1         /* proto */
        //   171: aload_0         /* this */
        //   172: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.simpleType$collectAllArguments:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;)Ljava/util/List;
        //   175: checkcast       Ljava/lang/Iterable;
        //   178: astore          $this$mapIndexed$iv
        //   180: iconst_0       
        //   181: istore          $i$f$mapIndexed
        //   183: aload           $this$mapIndexed$iv
        //   185: astore          10
        //   187: new             Ljava/util/ArrayList;
        //   190: dup            
        //   191: aload           $this$mapIndexed$iv
        //   193: bipush          10
        //   195: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   198: invokespecial   java/util/ArrayList.<init>:(I)V
        //   201: checkcast       Ljava/util/Collection;
        //   204: astore          destination$iv$iv
        //   206: iconst_0       
        //   207: istore          $i$f$mapIndexedTo
        //   209: iconst_0       
        //   210: istore          index$iv$iv
        //   212: aload           $this$mapIndexedTo$iv$iv
        //   214: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   219: astore          14
        //   221: aload           14
        //   223: invokeinterface java/util/Iterator.hasNext:()Z
        //   228: ifeq            313
        //   231: aload           14
        //   233: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   238: astore          item$iv$iv
        //   240: aload           destination$iv$iv
        //   242: iload           index$iv$iv
        //   244: iinc            index$iv$iv, 1
        //   247: istore          16
        //   249: iload           16
        //   251: ifge            257
        //   254: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   257: iload           16
        //   259: aload           item$iv$iv
        //   261: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument;
        //   264: astore          17
        //   266: istore          18
        //   268: astore          20
        //   270: iconst_0       
        //   271: istore          $i$a$-mapIndexed-TypeDeserializer$simpleType$arguments$1
        //   273: aload_0         /* this */
        //   274: aload           constructor
        //   276: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   281: dup            
        //   282: ldc_w           "getParameters(...)"
        //   285: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   288: iload           index
        //   290: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
        //   293: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   296: aload           argumentProto
        //   298: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.typeArgument:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   301: aload           20
        //   303: swap           
        //   304: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   309: pop            
        //   310: goto            221
        //   313: aload           destination$iv$iv
        //   315: checkcast       Ljava/util/List;
        //   318: nop            
        //   319: checkcast       Ljava/lang/Iterable;
        //   322: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   325: astore          arguments
        //   327: aload           constructor
        //   329: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   334: astore          declarationDescriptor
        //   336: nop            
        //   337: iload_2         /* expandTypeAliases */
        //   338: ifeq            453
        //   341: aload           declarationDescriptor
        //   343: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   346: ifeq            453
        //   349: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory;
        //   352: astore          $this$simpleType_u24lambda_u245
        //   354: iconst_0       
        //   355: istore          $i$a$-with-TypeDeserializer$simpleType$simpleType$expandedType$1
        //   357: aload           declarationDescriptor
        //   359: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   362: aload           arguments
        //   364: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.computeExpandedType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   367: nop            
        //   368: astore          expandedType
        //   370: aload_0         /* this */
        //   371: aload_0         /* this */
        //   372: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   375: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   378: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getTypeAttributeTranslators:()Ljava/util/List;
        //   381: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   384: aload           annotations
        //   386: checkcast       Ljava/lang/Iterable;
        //   389: aload           expandedType
        //   391: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   394: checkcast       Ljava/lang/Iterable;
        //   397: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   400: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   403: aload           constructor
        //   405: aload_0         /* this */
        //   406: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   409: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   412: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.toAttributes:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   415: astore          expandedAttributes
        //   417: aload           expandedType
        //   419: aload           expandedType
        //   421: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   424: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isNullable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   427: ifne            437
        //   430: aload_1         /* proto */
        //   431: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getNullable:()Z
        //   434: ifeq            441
        //   437: iconst_1       
        //   438: goto            442
        //   441: iconst_0       
        //   442: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   445: aload           expandedAttributes
        //   447: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.replaceAttributes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   450: goto            590
        //   453: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.SUSPEND_TYPE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   456: aload_1         /* proto */
        //   457: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getFlags:()I
        //   460: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   463: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   466: ifeq            486
        //   469: aload_0         /* this */
        //   470: aload           attributes
        //   472: aload           constructor
        //   474: aload           arguments
        //   476: aload_1         /* proto */
        //   477: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getNullable:()Z
        //   480: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.createSuspendFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   483: goto            590
        //   486: aload           attributes
        //   488: aload           constructor
        //   490: aload           arguments
        //   492: aload_1         /* proto */
        //   493: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getNullable:()Z
        //   496: aconst_null    
        //   497: bipush          16
        //   499: aconst_null    
        //   500: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   503: astore          it
        //   505: iconst_0       
        //   506: istore          $i$a$-let-TypeDeserializer$simpleType$simpleType$1
        //   508: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.DEFINITELY_NOT_NULL_TYPE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   511: aload_1         /* proto */
        //   512: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getFlags:()I
        //   515: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   518: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   521: ifeq            587
        //   524: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DefinitelyNotNullType.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DefinitelyNotNullType$Companion;
        //   527: aload           it
        //   529: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   532: iconst_1       
        //   533: iconst_0       
        //   534: iconst_4       
        //   535: aconst_null    
        //   536: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DefinitelyNotNullType$Companion.makeDefinitelyNotNull$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DefinitelyNotNullType$Companion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;ZZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DefinitelyNotNullType;
        //   539: dup            
        //   540: ifnonnull       581
        //   543: pop            
        //   544: new             Ljava/lang/IllegalStateException;
        //   547: dup            
        //   548: new             Ljava/lang/StringBuilder;
        //   551: dup            
        //   552: invokespecial   java/lang/StringBuilder.<init>:()V
        //   555: ldc_w           "null DefinitelyNotNullType for '"
        //   558: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   561: aload           it
        //   563: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   566: bipush          39
        //   568: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   571: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   574: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   577: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   580: athrow         
        //   581: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   584: goto            589
        //   587: aload           it
        //   589: nop            
        //   590: astore          simpleType
        //   592: aload_1         /* proto */
        //   593: aload_0         /* this */
        //   594: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   597: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   600: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.abbreviatedType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   603: dup            
        //   604: ifnull          629
        //   607: astore          it
        //   609: iconst_0       
        //   610: istore          $i$a$-let-TypeDeserializer$simpleType$computedType$1
        //   612: aload           simpleType
        //   614: aload_0         /* this */
        //   615: aload           it
        //   617: iconst_0       
        //   618: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.simpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   621: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.withAbbreviation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   624: nop            
        //   625: dup            
        //   626: ifnonnull       632
        //   629: pop            
        //   630: aload           simpleType
        //   632: astore          computedType
        //   634: aload           computedType
        //   636: areturn        
        //    StackMapTable: 00 13 19 11 40 07 01 41 46 07 01 41 FD 00 37 00 07 01 07 FF 00 71 00 0F 07 00 02 07 00 0F 01 00 07 01 07 07 01 65 07 00 2A 00 00 00 00 07 01 05 00 01 07 00 84 00 00 FF 00 23 00 11 07 00 02 07 00 0F 01 00 07 01 07 07 01 65 07 00 2A 00 00 00 00 07 01 05 00 01 07 00 84 07 00 04 01 00 01 07 01 05 FF 00 37 00 0C 07 00 02 07 00 0F 01 00 07 01 07 07 01 65 07 00 2A 00 00 00 00 07 01 05 00 00 FF 00 7B 00 0C 07 00 02 07 00 0F 00 00 00 00 00 00 00 00 00 07 00 2A 00 01 07 01 41 43 07 01 41 FF 00 00 00 0C 07 00 02 07 00 0F 00 00 00 00 00 00 00 00 00 07 00 2A 00 02 07 01 41 01 FF 00 0A 00 08 07 00 02 07 00 0F 00 00 07 01 07 00 07 00 2A 07 00 6F 00 00 20 FF 00 5E 00 02 07 00 02 07 00 0F 00 01 07 00 26 FF 00 05 00 0C 07 00 02 07 00 0F 00 00 00 00 00 00 00 00 00 07 01 41 00 00 FF 00 01 00 02 07 00 02 07 00 0F 00 01 07 01 41 40 07 01 41 FF 00 26 00 0A 00 00 00 00 00 00 00 00 00 07 01 41 00 01 07 00 04 FF 00 02 00 00 00 01 07 01 41
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static /* synthetic */ SimpleType simpleType$default(final TypeDeserializer typeDeserializer, final ProtoBuf.Type proto, boolean expandTypeAliases, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            expandTypeAliases = true;
        }
        return typeDeserializer.simpleType(proto, expandTypeAliases);
    }
    
    private final TypeConstructor typeConstructor(final ProtoBuf.Type proto) {
        ClassifierDescriptor classifierDescriptor = null;
        Label_0324: {
            if (proto.hasClassName()) {
                if ((classifierDescriptor = this.classifierDescriptors.invoke(proto.getClassName())) == null) {
                    classifierDescriptor = typeConstructor$notFoundClass(this, proto, proto.getClassName());
                }
            }
            else if (proto.hasTypeParameter()) {
                final TypeParameterDescriptor loadTypeParameter = this.loadTypeParameter(proto.getTypeParameter());
                if (loadTypeParameter == null) {
                    return ErrorUtils.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(proto.getTypeParameter()), this.containerPresentableName);
                }
                classifierDescriptor = loadTypeParameter;
            }
            else {
                if (proto.hasTypeParameterName()) {
                    final String name = this.c.getNameResolver().getString(proto.getTypeParameterName());
                    while (true) {
                        for (final Object next : this.getOwnTypeParameters()) {
                            final TypeParameterDescriptor it = (TypeParameterDescriptor)next;
                            final int n = 0;
                            if (Intrinsics.areEqual(it.getName().asString(), name)) {
                                final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)next;
                                final TypeParameterDescriptor typeParameterDescriptor2 = typeParameterDescriptor;
                                if (typeParameterDescriptor2 == null) {
                                    return ErrorUtils.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, name, this.c.getContainingDeclaration().toString());
                                }
                                classifierDescriptor = typeParameterDescriptor2;
                                break Label_0324;
                            }
                        }
                        final TypeParameterDescriptor typeParameterDescriptor = null;
                        continue;
                    }
                }
                if (!proto.hasTypeAliasName()) {
                    return ErrorUtils.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
                }
                if ((classifierDescriptor = this.typeAliasDescriptors.invoke(proto.getTypeAliasName())) == null) {
                    classifierDescriptor = typeConstructor$notFoundClass(this, proto, proto.getTypeAliasName());
                }
            }
        }
        final ClassifierDescriptor classifier = classifierDescriptor;
        final TypeConstructor typeConstructor = classifier.getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        return typeConstructor;
    }
    
    private final SimpleType createSuspendFunctionType(final TypeAttributes attributes, final TypeConstructor functionTypeConstructor, final List<? extends TypeProjection> arguments, final boolean nullable) {
        final SimpleType result = switch (functionTypeConstructor.getParameters().size() - arguments.size()) {
            case 0 -> this.createSuspendFunctionTypeForBasicCase(attributes, functionTypeConstructor, arguments, nullable);
            case 1 -> {
                final int arity = arguments.size() - 1;
                if (arity >= 0) {
                    final TypeConstructor typeConstructor = functionTypeConstructor.getBuiltIns().getSuspendFunction(arity).getTypeConstructor();
                    Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
                    yield KotlinTypeFactory.simpleType$default(attributes, typeConstructor, arguments, nullable, null, 16, null);
                }
                yield null;
            }
            default -> null;
        };
        SimpleType simpleType2;
        if ((simpleType2 = result) == null) {
            simpleType2 = ErrorUtils.INSTANCE.createErrorTypeWithArguments(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, arguments, functionTypeConstructor, new String[0]);
        }
        return simpleType2;
    }
    
    private final SimpleType createSuspendFunctionTypeForBasicCase(final TypeAttributes attributes, final TypeConstructor functionTypeConstructor, final List<? extends TypeProjection> arguments, final boolean nullable) {
        final SimpleType functionType = KotlinTypeFactory.simpleType$default(attributes, functionTypeConstructor, arguments, nullable, null, 16, null);
        return FunctionTypesKt.isFunctionType(functionType) ? this.transformRuntimeFunctionTypeToSuspendFunction(functionType) : null;
    }
    
    private final SimpleType transformRuntimeFunctionTypeToSuspendFunction(final KotlinType funType) {
        final TypeProjection typeProjection = CollectionsKt___CollectionsKt.lastOrNull((List<? extends TypeProjection>)FunctionTypesKt.getValueParameterTypesFromFunctionType(funType));
        if (typeProjection != null) {
            final KotlinType type = typeProjection.getType();
            if (type != null) {
                final KotlinType continuationArgumentType = type;
                final ClassifierDescriptor declarationDescriptor = continuationArgumentType.getConstructor().getDeclarationDescriptor();
                final FqName continuationArgumentFqName = (declarationDescriptor != null) ? DescriptorUtilsKt.getFqNameSafe(declarationDescriptor) : null;
                if (continuationArgumentType.getArguments().size() != 1 || (!Intrinsics.areEqual(continuationArgumentFqName, StandardNames.CONTINUATION_INTERFACE_FQ_NAME) && !Intrinsics.areEqual(continuationArgumentFqName, TypeDeserializerKt.access$getEXPERIMENTAL_CONTINUATION_FQ_NAME$p()))) {
                    return (SimpleType)funType;
                }
                final KotlinType type2 = CollectionsKt___CollectionsKt.single((List<? extends TypeProjection>)continuationArgumentType.getArguments()).getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                final KotlinType suspendReturnType = type2;
                final DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
                final CallableDescriptor callableDescriptor = (containingDeclaration instanceof CallableDescriptor) ? ((CallableDescriptor)containingDeclaration) : null;
                if (Intrinsics.areEqual((callableDescriptor != null) ? DescriptorUtilsKt.fqNameOrNull(callableDescriptor) : null, SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
                    return this.createSimpleSuspendFunctionType(funType, suspendReturnType);
                }
                return this.createSimpleSuspendFunctionType(funType, suspendReturnType);
            }
        }
        return null;
    }
    
    private final SimpleType createSimpleSuspendFunctionType(final KotlinType funType, final KotlinType suspendReturnType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //     4: aload_1         /* funType */
        //     5: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //     8: aload_1         /* funType */
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReceiverTypeFromFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    12: aload_1         /* funType */
        //    13: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getContextReceiverTypesFromFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
        //    16: aload_1         /* funType */
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getValueParameterTypesFromFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
        //    20: iconst_1       
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.dropLast:(Ljava/util/List;I)Ljava/util/List;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_3       
        //    28: astore          15
        //    30: astore          14
        //    32: astore          13
        //    34: astore          12
        //    36: iconst_0       
        //    37: istore          $i$f$map
        //    39: aload_3         /* $this$map$iv */
        //    40: astore          5
        //    42: new             Ljava/util/ArrayList;
        //    45: dup            
        //    46: aload_3         /* $this$map$iv */
        //    47: bipush          10
        //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    52: invokespecial   java/util/ArrayList.<init>:(I)V
        //    55: checkcast       Ljava/util/Collection;
        //    58: astore          destination$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$mapTo
        //    63: aload           $this$mapTo$iv$iv
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore          8
        //    72: aload           8
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            124
        //    82: aload           8
        //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    89: astore          item$iv$iv
        //    91: aload           destination$iv$iv
        //    93: aload           item$iv$iv
        //    95: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    98: astore          10
        //   100: astore          16
        //   102: iconst_0       
        //   103: istore          $i$a$-map-TypeDeserializer$createSimpleSuspendFunctionType$1
        //   105: aload           p0
        //   107: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   112: aload           16
        //   114: swap           
        //   115: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   120: pop            
        //   121: goto            72
        //   124: aload           destination$iv$iv
        //   126: checkcast       Ljava/util/List;
        //   129: nop            
        //   130: astore          16
        //   132: aload           12
        //   134: aload           13
        //   136: aload           14
        //   138: aload           15
        //   140: aload           16
        //   142: aconst_null    
        //   143: aload_2         /* suspendReturnType */
        //   144: iconst_1       
        //   145: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.createFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   148: aload_1         /* funType */
        //   149: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
        //   152: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   155: areturn        
        //    StackMapTable: 00 02 FF 00 48 00 10 00 07 00 F2 07 00 F2 00 00 00 07 01 05 00 07 00 84 00 00 00 07 02 62 07 00 0C 07 00 F2 07 00 6F 00 00 FF 00 33 00 10 00 07 00 F2 07 00 F2 00 00 00 07 01 05 00 00 00 00 00 07 02 62 07 00 0C 07 00 F2 07 00 6F 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final TypeParameterDescriptor loadTypeParameter(final int typeParameterId) {
        TypeParameterDescriptor typeParameterDescriptor;
        if ((typeParameterDescriptor = this.typeParameterDescriptors.get(typeParameterId)) == null) {
            final TypeDeserializer parent = this.parent;
            typeParameterDescriptor = ((parent != null) ? parent.loadTypeParameter(typeParameterId) : null);
        }
        return typeParameterDescriptor;
    }
    
    private final ClassifierDescriptor computeClassifierDescriptor(final int fqNameIndex) {
        final ClassId id = NameResolverUtilKt.getClassId(this.c.getNameResolver(), fqNameIndex);
        if (id.isLocal()) {
            return this.c.getComponents().deserializeClass(id);
        }
        return FindClassInModuleKt.findClassifierAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), id);
    }
    
    private final SimpleType computeLocalClassifierReplacementType(final int className) {
        if (NameResolverUtilKt.getClassId(this.c.getNameResolver(), className).isLocal()) {
            return this.c.getComponents().getLocalClassifierTypeSettings().getReplacementTypeForLocalClassifiers();
        }
        return null;
    }
    
    private final ClassifierDescriptor computeTypeAliasDescriptor(final int fqNameIndex) {
        final ClassId id = NameResolverUtilKt.getClassId(this.c.getNameResolver(), fqNameIndex);
        if (id.isLocal()) {
            return null;
        }
        return FindClassInModuleKt.findTypeAliasAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), id);
    }
    
    private final TypeProjection typeArgument(final TypeParameterDescriptor parameter, final ProtoBuf.Type.Argument typeArgumentProto) {
        if (typeArgumentProto.getProjection() == ProtoBuf.Type.Argument.Projection.STAR) {
            return (parameter == null) ? new StarProjectionForAbsentTypeParameter(this.c.getComponents().getModuleDescriptor().getBuiltIns()) : ((TypeProjection)new StarProjectionImpl(parameter));
        }
        final ProtoEnumFlags instance = ProtoEnumFlags.INSTANCE;
        final ProtoBuf.Type.Argument.Projection projection2 = typeArgumentProto.getProjection();
        Intrinsics.checkNotNullExpressionValue(projection2, "getProjection(...)");
        final Variance projection = instance.variance(projection2);
        final ProtoBuf.Type type2 = ProtoTypeTableUtilKt.type(typeArgumentProto, this.c.getTypeTable());
        if (type2 == null) {
            return new TypeProjectionImpl(ErrorUtils.createErrorType(ErrorTypeKind.NO_RECORDED_TYPE, typeArgumentProto.toString()));
        }
        final ProtoBuf.Type type = type2;
        return new TypeProjectionImpl(projection, this.type(type));
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.debugName + ((this.parent == null) ? "" : (". Child of " + this.parent.debugName));
    }
    
    private static final ClassifierDescriptor classifierDescriptors$lambda$0(final TypeDeserializer this$0, final int fqNameIndex) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeClassifierDescriptor(fqNameIndex);
    }
    
    private static final ClassifierDescriptor typeAliasDescriptors$lambda$1(final TypeDeserializer this$0, final int fqNameIndex) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeTypeAliasDescriptor(fqNameIndex);
    }
    
    private static final List simpleType$lambda$3(final TypeDeserializer this$0, final ProtoBuf.Type $proto) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        return this$0.c.getComponents().getAnnotationAndConstantLoader().loadTypeAnnotations($proto, this$0.c.getNameResolver());
    }
    
    private static final List<ProtoBuf.Type.Argument> simpleType$collectAllArguments(final ProtoBuf.Type $this$simpleType_u24collectAllArguments, final TypeDeserializer this$0) {
        final List<ProtoBuf.Type.Argument> argumentList = $this$simpleType_u24collectAllArguments.getArgumentList();
        Intrinsics.checkNotNullExpressionValue(argumentList, "getArgumentList(...)");
        final Collection $this$plus = argumentList;
        final ProtoBuf.Type outerType = ProtoTypeTableUtilKt.outerType($this$simpleType_u24collectAllArguments, this$0.c.getTypeTable());
        Object emptyList = (outerType != null) ? simpleType$collectAllArguments(outerType, this$0) : null;
        if (emptyList == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<ProtoBuf.Type.Argument>)CollectionsKt___CollectionsKt.plus((Collection<?>)$this$plus, (Iterable<?>)emptyList);
    }
    
    private static final ProtoBuf.Type typeConstructor$notFoundClass$lambda$8(final TypeDeserializer this$0, final ProtoBuf.Type it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        return ProtoTypeTableUtilKt.outerType(it, this$0.c.getTypeTable());
    }
    
    private static final int typeConstructor$notFoundClass$lambda$9(final ProtoBuf.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getArgumentCount();
    }
    
    private static final ClassDescriptor typeConstructor$notFoundClass(final TypeDeserializer this$0, final ProtoBuf.Type $proto, final int classIdIndex) {
        final ClassId classId = NameResolverUtilKt.getClassId(this$0.c.getNameResolver(), classIdIndex);
        final List typeParametersCount = SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt__SequencesKt.generateSequence($proto, new TypeDeserializer$$Lambda$3(this$0)), (Function1<? super Object, ?>)TypeDeserializer$$Lambda$4.INSTANCE));
        final int classNestingLevel = SequencesKt___SequencesKt.count((Sequence<?>)SequencesKt__SequencesKt.generateSequence((T)classId, (Function1<? super T, ? extends T>)TypeDeserializer$typeConstructor$notFoundClass$classNestingLevel.TypeDeserializer$typeConstructor$notFoundClass$classNestingLevel$1.INSTANCE));
        while (typeParametersCount.size() < classNestingLevel) {
            typeParametersCount.add(0);
        }
        return this$0.c.getComponents().getNotFoundClasses().getClass(classId, typeParametersCount);
    }
}
