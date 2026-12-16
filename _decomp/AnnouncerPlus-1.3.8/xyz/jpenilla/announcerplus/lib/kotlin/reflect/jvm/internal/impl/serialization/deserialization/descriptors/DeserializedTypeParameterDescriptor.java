// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;

@SourceDebugExtension({ "SMAP\nDeserializedTypeParameterDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1557#2:59\n1628#2,3:60\n*S KotlinDebug\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n*L\n51#1:59\n51#1:60,3\n*E\n" })
public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor
{
    @NotNull
    private final DeserializationContext c;
    @NotNull
    private final ProtoBuf.TypeParameter proto;
    @NotNull
    private final DeserializedAnnotations annotations;
    
    public DeserializedTypeParameterDescriptor(@NotNull final DeserializationContext c, @NotNull final ProtoBuf.TypeParameter proto, final int index) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(proto, "proto");
        final StorageManager storageManager = c.getStorageManager();
        final DeclarationDescriptor containingDeclaration = c.getContainingDeclaration();
        final Annotations empty = Annotations.Companion.getEMPTY();
        final Name name = NameResolverUtilKt.getName(c.getNameResolver(), proto.getName());
        final ProtoEnumFlags instance = ProtoEnumFlags.INSTANCE;
        final ProtoBuf.TypeParameter.Variance variance = proto.getVariance();
        Intrinsics.checkNotNullExpressionValue(variance, "getVariance(...)");
        super(storageManager, containingDeclaration, empty, name, instance.variance(variance), proto.getReified(), index, SourceElement.NO_SOURCE, SupertypeLoopChecker.EMPTY.INSTANCE);
        this.c = c;
        this.proto = proto;
        this.annotations = new DeserializedAnnotations(this.c.getStorageManager(), new DeserializedTypeParameterDescriptor$$Lambda$0(this));
    }
    
    @NotNull
    @Override
    public DeserializedAnnotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    protected List<KotlinType> resolveUpperBounds() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor.proto:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;
        //     4: aload_0         /* this */
        //     5: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.upperBounds:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List;
        //    14: astore_1        /* upperBounds */
        //    15: aload_1         /* upperBounds */
        //    16: invokeinterface java/util/List.isEmpty:()Z
        //    21: ifeq            38
        //    24: aload_0         /* this */
        //    25: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getDefaultBound:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    34: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    37: areturn        
        //    38: aload_1         /* upperBounds */
        //    39: checkcast       Ljava/lang/Iterable;
        //    42: astore_2       
        //    43: aload_0         /* this */
        //    44: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //    50: astore_3       
        //    51: iconst_0       
        //    52: istore          $i$f$map
        //    54: aload_2         /* $this$map$iv */
        //    55: astore          5
        //    57: new             Ljava/util/ArrayList;
        //    60: dup            
        //    61: aload_2         /* $this$map$iv */
        //    62: bipush          10
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    67: invokespecial   java/util/ArrayList.<init>:(I)V
        //    70: checkcast       Ljava/util/Collection;
        //    73: astore          destination$iv$iv
        //    75: iconst_0       
        //    76: istore          $i$f$mapTo
        //    78: aload           $this$mapTo$iv$iv
        //    80: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    85: astore          8
        //    87: aload           8
        //    89: invokeinterface java/util/Iterator.hasNext:()Z
        //    94: ifeq            138
        //    97: aload           8
        //    99: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   104: astore          item$iv$iv
        //   106: aload           destination$iv$iv
        //   108: aload           item$iv$iv
        //   110: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   113: astore          10
        //   115: astore          12
        //   117: iconst_0       
        //   118: istore          $i$a$-map-DeserializedTypeParameterDescriptor$resolveUpperBounds$1
        //   120: aload_3        
        //   121: aload           p0
        //   123: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   126: aload           12
        //   128: swap           
        //   129: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   134: pop            
        //   135: goto            87
        //   138: aload           destination$iv$iv
        //   140: checkcast       Ljava/util/List;
        //   143: nop            
        //   144: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 03 FC 00 26 07 00 94 FF 00 30 00 09 00 00 00 07 00 C2 00 00 07 00 BC 00 07 00 C4 00 00 FF 00 32 00 07 00 00 00 00 00 00 07 00 BC 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    protected Void reportSupertypeLoopError(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
    
    private static final List annotations$lambda$0(final DeserializedTypeParameterDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getAnnotationAndConstantLoader().loadTypeParameterAnnotations(this$0.proto, this$0.c.getNameResolver()));
    }
}
