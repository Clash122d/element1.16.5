// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nMemberDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,371:1\n1#2:372\n1#2:391\n1567#3:373\n1598#3,4:374\n1577#3,11:378\n1872#3,2:389\n1874#3:392\n1588#3:393\n1557#3:394\n1628#3,3:395\n1567#3:398\n1598#3,4:399\n*S KotlinDebug\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n*L\n215#1:391\n63#1:373\n63#1:374,4\n215#1:378,11\n215#1:389,2\n215#1:392\n215#1:393\n243#1:394\n243#1:395,3\n327#1:398\n327#1:399,4\n*E\n" })
public final class MemberDeserializer
{
    @NotNull
    private final DeserializationContext c;
    @NotNull
    private final AnnotationDeserializer annotationDeserializer;
    
    public MemberDeserializer(@NotNull final DeserializationContext c) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.c = c;
        this.annotationDeserializer = new AnnotationDeserializer(this.c.getComponents().getModuleDescriptor(), this.c.getComponents().getNotFoundClasses());
    }
    
    @NotNull
    public final PropertyDescriptor loadProperty(@NotNull final ProtoBuf.Property proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* proto */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.hasFlags:()Z
        //    10: ifeq            20
        //    13: aload_1         /* proto */
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getFlags:()I
        //    17: goto            28
        //    20: aload_0         /* this */
        //    21: aload_1         /* proto */
        //    22: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getOldFlags:()I
        //    25: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadOldFlags:(I)I
        //    28: istore_2        /* flags */
        //    29: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor;
        //    32: dup            
        //    33: aload_0         /* this */
        //    34: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    37: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    40: aconst_null    
        //    41: aload_0         /* this */
        //    42: aload_1         /* proto */
        //    43: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //    46: iload_2         /* flags */
        //    47: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //    50: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    53: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //    56: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.MODALITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //    59: iload_2         /* flags */
        //    60: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //    63: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;
        //    66: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.modality:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //    69: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //    72: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.VISIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //    75: iload_2         /* flags */
        //    76: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //    79: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlagsUtilsKt.descriptorVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //    85: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_VAR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //    88: iload_2         /* flags */
        //    89: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //    92: dup            
        //    93: ldc             "get(...)"
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    98: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   101: aload_0         /* this */
        //   102: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   105: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   108: aload_1         /* proto */
        //   109: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getName:()I
        //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   115: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   118: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.MEMBER_KIND:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   121: iload_2         /* flags */
        //   122: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   125: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$MemberKind;
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlagsUtilsKt.memberKind:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$MemberKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //   131: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_LATEINIT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   134: iload_2         /* flags */
        //   135: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   138: dup            
        //   139: ldc             "get(...)"
        //   141: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   144: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   147: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_CONST:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   150: iload_2         /* flags */
        //   151: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   154: dup            
        //   155: ldc             "get(...)"
        //   157: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   160: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   163: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_EXTERNAL_PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   166: iload_2         /* flags */
        //   167: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   170: dup            
        //   171: ldc             "get(...)"
        //   173: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   176: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   179: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_DELEGATED:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   182: iload_2         /* flags */
        //   183: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   186: dup            
        //   187: ldc             "get(...)"
        //   189: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   192: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   195: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_EXPECT_PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   198: iload_2         /* flags */
        //   199: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   202: dup            
        //   203: ldc             "get(...)"
        //   205: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   208: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   211: aload_1         /* proto */
        //   212: aload_0         /* this */
        //   213: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   216: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   219: aload_0         /* this */
        //   220: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   223: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   226: aload_0         /* this */
        //   227: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   230: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getVersionRequirementTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;
        //   233: aload_0         /* this */
        //   234: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   237: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainerSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;
        //   240: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;ZZZZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;)V
        //   243: astore_3        /* property */
        //   244: aload_0         /* this */
        //   245: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   248: aload_3         /* property */
        //   249: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   252: aload_1         /* proto */
        //   253: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getTypeParameterList:()Ljava/util/List;
        //   256: dup            
        //   257: ldc_w           "getTypeParameterList(...)"
        //   260: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   263: aconst_null    
        //   264: aconst_null    
        //   265: aconst_null    
        //   266: aconst_null    
        //   267: bipush          60
        //   269: aconst_null    
        //   270: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.childContext$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   273: astore          local
        //   275: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.HAS_GETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   278: iload_2         /* flags */
        //   279: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   282: dup            
        //   283: ldc             "get(...)"
        //   285: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   288: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   291: istore          hasGetter
        //   293: iload           hasGetter
        //   295: ifeq            319
        //   298: aload_1         /* proto */
        //   299: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.hasReceiver:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;)Z
        //   302: ifeq            319
        //   305: aload_0         /* this */
        //   306: aload_1         /* proto */
        //   307: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   310: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.PROPERTY_GETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //   313: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getReceiverParameterAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   316: goto            325
        //   319: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   322: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   325: astore          receiverAnnotations
        //   327: aload_3         /* property */
        //   328: aload           local
        //   330: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   333: aload_1         /* proto */
        //   334: aload_0         /* this */
        //   335: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   338: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   341: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.returnType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   344: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   347: aload           local
        //   349: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   352: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.getOwnTypeParameters:()Ljava/util/List;
        //   355: aload_0         /* this */
        //   356: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getDispatchReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   359: aload_1         /* proto */
        //   360: aload_0         /* this */
        //   361: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   364: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   367: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.receiverType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   370: dup            
        //   371: ifnull          461
        //   374: astore          9
        //   376: aload           local
        //   378: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   381: astore          10
        //   383: aload           9
        //   385: astore          11
        //   387: astore          22
        //   389: astore          21
        //   391: astore          20
        //   393: astore          19
        //   395: iconst_0       
        //   396: istore          $i$a$-let-MemberDeserializer$loadProperty$1
        //   398: aload           10
        //   400: aload           p0
        //   402: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   405: astore          23
        //   407: aload           19
        //   409: aload           20
        //   411: aload           21
        //   413: aload           22
        //   415: aload           23
        //   417: nop            
        //   418: dup            
        //   419: ifnull          461
        //   422: astore          10
        //   424: astore          22
        //   426: astore          21
        //   428: astore          20
        //   430: astore          19
        //   432: iconst_0       
        //   433: istore          $i$a$-let-MemberDeserializer$loadProperty$2
        //   435: aload_3         /* property */
        //   436: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   439: aload           receiverType
        //   441: aload           receiverAnnotations
        //   443: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createExtensionReceiverParameterForCallable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   446: astore          23
        //   448: aload           19
        //   450: aload           20
        //   452: aload           21
        //   454: aload           22
        //   456: aload           23
        //   458: goto            463
        //   461: pop            
        //   462: aconst_null    
        //   463: aload_1         /* proto */
        //   464: aload_0         /* this */
        //   465: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   468: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   471: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.contextReceiverTypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List;
        //   474: checkcast       Ljava/lang/Iterable;
        //   477: astore          7
        //   479: astore          23
        //   481: astore          22
        //   483: astore          21
        //   485: astore          20
        //   487: astore          19
        //   489: iconst_0       
        //   490: istore          $i$f$mapIndexed
        //   492: aload           $this$mapIndexed$iv
        //   494: astore          9
        //   496: new             Ljava/util/ArrayList;
        //   499: dup            
        //   500: aload           $this$mapIndexed$iv
        //   502: bipush          10
        //   504: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   507: invokespecial   java/util/ArrayList.<init>:(I)V
        //   510: checkcast       Ljava/util/Collection;
        //   513: astore          destination$iv$iv
        //   515: iconst_0       
        //   516: istore          $i$f$mapIndexedTo
        //   518: iconst_0       
        //   519: istore          index$iv$iv
        //   521: aload           $this$mapIndexedTo$iv$iv
        //   523: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   528: astore          13
        //   530: aload           13
        //   532: invokeinterface java/util/Iterator.hasNext:()Z
        //   537: ifeq            608
        //   540: aload           13
        //   542: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   547: astore          item$iv$iv
        //   549: aload           destination$iv$iv
        //   551: iload           index$iv$iv
        //   553: iinc            index$iv$iv, 1
        //   556: istore          15
        //   558: iload           15
        //   560: ifge            566
        //   563: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   566: iload           15
        //   568: aload           item$iv$iv
        //   570: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   573: astore          16
        //   575: istore          17
        //   577: astore          24
        //   579: iconst_0       
        //   580: istore          $i$a$-mapIndexed-MemberDeserializer$loadProperty$3
        //   582: aload_0         /* this */
        //   583: aload           type
        //   585: aload           local
        //   587: aload_3         /* property */
        //   588: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   591: iload           index
        //   593: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.toContextReceiver:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   596: aload           24
        //   598: swap           
        //   599: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   604: pop            
        //   605: goto            530
        //   608: aload           destination$iv$iv
        //   610: checkcast       Ljava/util/List;
        //   613: nop            
        //   614: astore          24
        //   616: aload           19
        //   618: aload           20
        //   620: aload           21
        //   622: aload           22
        //   624: aload           23
        //   626: aload           24
        //   628: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.setType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;)V
        //   631: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.HAS_ANNOTATIONS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   634: iload_2         /* flags */
        //   635: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   638: dup            
        //   639: ldc             "get(...)"
        //   641: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   644: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   647: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.VISIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   650: iload_2         /* flags */
        //   651: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   654: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;
        //   657: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.MODALITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   660: iload_2         /* flags */
        //   661: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   664: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;
        //   667: iconst_0       
        //   668: iconst_0       
        //   669: iconst_0       
        //   670: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.getAccessorFlags:(ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;ZZZ)I
        //   673: istore          defaultAccessorFlags
        //   675: iload           hasGetter
        //   677: ifeq            881
        //   680: aload_1         /* proto */
        //   681: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.hasGetterFlags:()Z
        //   684: ifeq            694
        //   687: aload_1         /* proto */
        //   688: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getGetterFlags:()I
        //   691: goto            696
        //   694: iload           defaultAccessorFlags
        //   696: istore          getterFlags
        //   698: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_NOT_DEFAULT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   701: iload           getterFlags
        //   703: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   706: dup            
        //   707: ldc             "get(...)"
        //   709: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   712: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   715: istore          isNotDefault
        //   717: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_EXTERNAL_ACCESSOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   720: iload           getterFlags
        //   722: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   725: dup            
        //   726: ldc             "get(...)"
        //   728: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   731: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   734: istore          isExternal
        //   736: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_INLINE_ACCESSOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   739: iload           getterFlags
        //   741: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   744: dup            
        //   745: ldc             "get(...)"
        //   747: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   750: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   753: istore          isInline
        //   755: aload_0         /* this */
        //   756: aload_1         /* proto */
        //   757: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   760: iload           getterFlags
        //   762: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.PROPERTY_GETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //   765: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   768: astore          annotations
        //   770: iload           isNotDefault
        //   772: ifeq            847
        //   775: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //   778: dup            
        //   779: aload_3         /* property */
        //   780: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   783: aload           annotations
        //   785: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   788: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.MODALITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   791: iload           getterFlags
        //   793: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   796: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;
        //   799: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.modality:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //   802: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   805: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.VISIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   808: iload           getterFlags
        //   810: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   813: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;
        //   816: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlagsUtilsKt.descriptorVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   819: iload           isNotDefault
        //   821: ifne            828
        //   824: iconst_1       
        //   825: goto            829
        //   828: iconst_0       
        //   829: iload           isExternal
        //   831: iload           isInline
        //   833: aload_3         /* property */
        //   834: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //   837: aconst_null    
        //   838: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   841: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;ZZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyGetterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   844: goto            865
        //   847: aload_3         /* property */
        //   848: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   851: aload           annotations
        //   853: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createDefaultGetter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //   856: astore          15
        //   858: aload           15
        //   860: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   863: aload           15
        //   865: astore          getter
        //   867: aload           getter
        //   869: aload_3         /* property */
        //   870: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   873: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl.initialize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   876: aload           getter
        //   878: goto            882
        //   881: aconst_null    
        //   882: astore          getter
        //   884: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.HAS_SETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   887: iload_2         /* flags */
        //   888: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   891: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   894: ifeq            1154
        //   897: aload_1         /* proto */
        //   898: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.hasSetterFlags:()Z
        //   901: ifeq            911
        //   904: aload_1         /* proto */
        //   905: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getSetterFlags:()I
        //   908: goto            913
        //   911: iload           defaultAccessorFlags
        //   913: istore          setterFlags
        //   915: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_NOT_DEFAULT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   918: iload           setterFlags
        //   920: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   923: dup            
        //   924: ldc             "get(...)"
        //   926: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   929: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   932: istore          isNotDefault
        //   934: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_EXTERNAL_ACCESSOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   937: iload           setterFlags
        //   939: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   942: dup            
        //   943: ldc             "get(...)"
        //   945: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   948: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   951: istore          isExternal
        //   953: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_INLINE_ACCESSOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   956: iload           setterFlags
        //   958: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   961: dup            
        //   962: ldc             "get(...)"
        //   964: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   967: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   970: istore          isInline
        //   972: aload_0         /* this */
        //   973: aload_1         /* proto */
        //   974: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   977: iload           setterFlags
        //   979: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.PROPERTY_SETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //   982: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   985: astore          annotations
        //   987: iload           isNotDefault
        //   989: ifeq            1127
        //   992: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl;
        //   995: dup            
        //   996: aload_3         /* property */
        //   997: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //  1000: aload           annotations
        //  1002: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //  1005: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.MODALITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //  1008: iload           setterFlags
        //  1010: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //  1013: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;
        //  1016: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.modality:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //  1019: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //  1022: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.VISIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //  1025: iload           setterFlags
        //  1027: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //  1030: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;
        //  1033: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlagsUtilsKt.descriptorVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //  1036: iload           isNotDefault
        //  1038: ifne            1045
        //  1041: iconst_1       
        //  1042: goto            1046
        //  1045: iconst_0       
        //  1046: iload           isExternal
        //  1048: iload           isInline
        //  1050: aload_3         /* property */
        //  1051: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //  1054: aconst_null    
        //  1055: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //  1058: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;ZZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //  1061: astore          setter
        //  1063: aload           local
        //  1065: aload           setter
        //  1067: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //  1070: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //  1073: aconst_null    
        //  1074: aconst_null    
        //  1075: aconst_null    
        //  1076: aconst_null    
        //  1077: bipush          60
        //  1079: aconst_null    
        //  1080: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.childContext$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //  1083: astore          setterLocal
        //  1085: aload           setterLocal
        //  1087: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
        //  1090: aload_1         /* proto */
        //  1091: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getSetterValueParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
        //  1094: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //  1097: aload_1         /* proto */
        //  1098: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //  1101: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.PROPERTY_SETTER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //  1104: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.valueParameters:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Ljava/util/List;
        //  1107: astore          valueParameters
        //  1109: aload           setter
        //  1111: aload           valueParameters
        //  1113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //  1116: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //  1119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl.initialize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;)V
        //  1122: aload           setter
        //  1124: goto            1155
        //  1127: aload_3         /* property */
        //  1128: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //  1131: aload           annotations
        //  1133: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //  1136: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //  1139: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createDefaultSetter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl;
        //  1142: astore          15
        //  1144: aload           15
        //  1146: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //  1149: aload           15
        //  1151: goto            1155
        //  1154: aconst_null    
        //  1155: astore          setter
        //  1157: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.HAS_CONSTANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //  1160: iload_2         /* flags */
        //  1161: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //  1164: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //  1167: ifeq            1196
        //  1170: aload_3         /* property */
        //  1171: aload_0         /* this */
        //  1172: aload_1         /* proto */
        //  1173: aload_3         /* property */
        //  1174: astore          25
        //  1176: astore          26
        //  1178: astore          27
        //  1180: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$$Lambda$0;
        //  1183: dup            
        //  1184: aload           27
        //  1186: aload           26
        //  1188: aload           25
        //  1190: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor;)V
        //  1193: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.setCompileTimeInitializerFactory:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
        //  1196: aload_0         /* this */
        //  1197: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //  1200: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //  1203: astore          11
        //  1205: aload           11
        //  1207: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //  1210: ifeq            1221
        //  1213: aload           11
        //  1215: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //  1218: goto            1222
        //  1221: aconst_null    
        //  1222: dup            
        //  1223: ifnull          1234
        //  1226: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //  1231: goto            1236
        //  1234: pop            
        //  1235: aconst_null    
        //  1236: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.ANNOTATION_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //  1239: if_acmpne       1268
        //  1242: aload_3         /* property */
        //  1243: aload_0         /* this */
        //  1244: aload_1         /* proto */
        //  1245: aload_3         /* property */
        //  1246: astore          25
        //  1248: astore          26
        //  1250: astore          27
        //  1252: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$$Lambda$1;
        //  1255: dup            
        //  1256: aload           27
        //  1258: aload           26
        //  1260: aload           25
        //  1262: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor;)V
        //  1265: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.setCompileTimeInitializerFactory:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
        //  1268: aload_3         /* property */
        //  1269: aload           getter
        //  1271: aload           setter
        //  1273: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;
        //  1276: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FieldDescriptorImpl;
        //  1279: dup            
        //  1280: aload_0         /* this */
        //  1281: aload_1         /* proto */
        //  1282: iconst_0       
        //  1283: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getPropertyFieldAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //  1286: aload_3         /* property */
        //  1287: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //  1290: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FieldDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)V
        //  1293: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FieldDescriptor;
        //  1296: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FieldDescriptorImpl;
        //  1299: dup            
        //  1300: aload_0         /* this */
        //  1301: aload_1         /* proto */
        //  1302: iconst_1       
        //  1303: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getPropertyFieldAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //  1306: aload_3         /* property */
        //  1307: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //  1310: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FieldDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)V
        //  1313: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FieldDescriptor;
        //  1316: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.initialize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FieldDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FieldDescriptor;)V
        //  1319: aload_3         /* property */
        //  1320: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //  1323: areturn        
        //    StackMapTable: 00 1E 14 47 01 FF 01 22 00 06 07 00 02 07 00 2A 01 07 00 8F 07 00 65 01 00 00 45 07 00 16 FF 00 87 00 06 07 00 02 07 00 2A 01 07 00 8F 07 00 65 01 00 05 07 00 8F 07 01 3F 07 01 41 07 01 43 07 00 04 FF 00 01 00 06 07 00 02 07 00 2A 01 07 00 8F 07 00 65 01 00 05 07 00 8F 07 01 3F 07 01 41 07 01 43 07 01 43 FF 00 42 00 18 07 00 02 07 00 2A 01 07 00 8F 07 00 65 01 00 00 00 00 07 01 56 00 01 07 01 5C 00 00 00 00 00 07 00 8F 07 01 3F 07 01 41 07 01 43 07 01 43 00 00 FF 00 23 00 18 07 00 02 07 00 2A 01 07 00 8F 07 00 65 01 00 00 00 00 07 01 56 00 01 07 01 5C 07 00 04 01 00 00 00 07 00 8F 07 01 3F 07 01 41 07 01 43 07 01 43 00 01 07 01 56 FF 00 29 00 18 07 00 02 07 00 2A 01 07 00 8F 07 00 65 01 00 00 00 00 07 01 56 00 00 00 00 00 00 00 00 07 00 8F 07 01 3F 07 01 41 07 01 43 07 01 43 00 00 FF 00 55 00 08 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 01 00 00 41 01 FF 00 83 00 0D 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 01 00 00 00 01 01 00 06 08 03 07 08 03 07 07 01 8C 07 00 16 07 01 8E 07 01 90 FF 00 00 00 0D 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 01 00 00 00 01 01 00 07 08 03 07 08 03 07 07 01 8C 07 00 16 07 01 8E 07 01 90 01 FF 00 11 00 0E 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 01 00 00 00 00 00 07 00 16 00 00 FF 00 11 00 08 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 01 00 01 07 01 8A 0F 40 07 01 8A FC 00 1C 07 01 8A FF 00 01 00 09 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 00 07 01 8A 00 01 01 FF 00 83 00 0E 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 00 07 01 8A 00 00 00 01 01 00 06 08 03 E0 08 03 E0 07 01 8C 07 00 16 07 01 8E 07 01 90 FF 00 00 00 0E 07 00 02 07 00 2A 01 07 00 8F 07 00 65 00 00 00 07 01 8A 00 00 00 01 01 00 07 08 03 E0 08 03 E0 07 01 8C 07 00 16 07 01 8E 07 01 90 01 FF 00 50 00 0F 07 00 02 07 00 2A 01 07 00 8F 00 00 00 00 07 01 8A 00 00 00 00 00 07 00 16 00 00 FF 00 1A 00 09 07 00 02 07 00 2A 01 07 00 8F 00 00 00 00 07 01 8A 00 00 40 07 01 BB FF 00 28 00 0A 07 00 02 07 00 2A 00 07 00 8F 00 00 00 00 07 01 8A 07 01 BB 00 00 18 40 07 01 EC 4B 07 01 EC 41 07 01 F1 1F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void initializeWithCoroutinesExperimentalityStatus(final DeserializedSimpleFunctionDescriptor $this$initializeWithCoroutinesExperimentalityStatus, final ReceiverParameterDescriptor extensionReceiverParameter, final ReceiverParameterDescriptor dispatchReceiverParameter, final List<? extends ReceiverParameterDescriptor> contextReceiverParameters, final List<? extends TypeParameterDescriptor> typeParameters, final List<? extends ValueParameterDescriptor> unsubstitutedValueParameters, final KotlinType unsubstitutedReturnType, final Modality modality, final DescriptorVisibility visibility, final Map<? extends CallableDescriptor.UserDataKey<?>, ?> userDataMap) {
        $this$initializeWithCoroutinesExperimentalityStatus.initialize(extensionReceiverParameter, dispatchReceiverParameter, (List<ReceiverParameterDescriptor>)contextReceiverParameters, typeParameters, (List<ValueParameterDescriptor>)unsubstitutedValueParameters, unsubstitutedReturnType, modality, visibility, userDataMap);
    }
    
    private final int loadOldFlags(final int oldFlags) {
        final int lowSixBits = oldFlags & 0x3F;
        final int rest = oldFlags >> 8 << 6;
        return lowSixBits + rest;
    }
    
    @NotNull
    public final SimpleFunctionDescriptor loadFunction(@NotNull final ProtoBuf.Function proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* proto */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.hasFlags:()Z
        //    10: ifeq            20
        //    13: aload_1         /* proto */
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getFlags:()I
        //    17: goto            28
        //    20: aload_0         /* this */
        //    21: aload_1         /* proto */
        //    22: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getOldFlags:()I
        //    25: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadOldFlags:(I)I
        //    28: istore_2        /* flags */
        //    29: aload_0         /* this */
        //    30: aload_1         /* proto */
        //    31: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //    34: iload_2         /* flags */
        //    35: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //    38: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    41: astore_3        /* annotations */
        //    42: aload_1         /* proto */
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.hasReceiver:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;)Z
        //    46: ifeq            63
        //    49: aload_0         /* this */
        //    50: aload_1         /* proto */
        //    51: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //    54: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //    57: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getReceiverParameterAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    60: goto            69
        //    63: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //    66: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    69: astore          receiverAnnotations
        //    71: aload_0         /* this */
        //    72: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    75: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    81: aload_0         /* this */
        //    82: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    85: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //    88: aload_1         /* proto */
        //    89: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
        //    92: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    98: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   101: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   104: ifeq            116
        //   107: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable$Companion;
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;
        //   113: goto            123
        //   116: aload_0         /* this */
        //   117: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   120: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getVersionRequirementTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;
        //   123: astore          versionRequirementTable
        //   125: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor;
        //   128: dup            
        //   129: aload_0         /* this */
        //   130: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   133: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   136: aconst_null    
        //   137: aload_3         /* annotations */
        //   138: aload_0         /* this */
        //   139: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   142: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   145: aload_1         /* proto */
        //   146: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
        //   149: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   152: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   155: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.MEMBER_KIND:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   158: iload_2         /* flags */
        //   159: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   162: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$MemberKind;
        //   165: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlagsUtilsKt.memberKind:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$MemberKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //   168: aload_1         /* proto */
        //   169: aload_0         /* this */
        //   170: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   173: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   176: aload_0         /* this */
        //   177: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   180: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   183: aload           versionRequirementTable
        //   185: aload_0         /* this */
        //   186: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   189: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainerSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;
        //   192: aconst_null    
        //   193: sipush          1024
        //   196: aconst_null    
        //   197: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   200: astore          function
        //   202: aload_0         /* this */
        //   203: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   206: aload           function
        //   208: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   211: aload_1         /* proto */
        //   212: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getTypeParameterList:()Ljava/util/List;
        //   215: dup            
        //   216: ldc_w           "getTypeParameterList(...)"
        //   219: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   222: aconst_null    
        //   223: aconst_null    
        //   224: aconst_null    
        //   225: aconst_null    
        //   226: bipush          60
        //   228: aconst_null    
        //   229: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.childContext$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   232: astore          local
        //   234: aload_0         /* this */
        //   235: aload           function
        //   237: aload_1         /* proto */
        //   238: aload_0         /* this */
        //   239: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   242: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.receiverType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   248: dup            
        //   249: ifnull          324
        //   252: astore          10
        //   254: aload           local
        //   256: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   259: astore          11
        //   261: aload           10
        //   263: astore          12
        //   265: astore          28
        //   267: astore          27
        //   269: iconst_0       
        //   270: istore          $i$a$-let-MemberDeserializer$loadFunction$1
        //   272: aload           11
        //   274: aload           p0
        //   276: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   279: astore          29
        //   281: aload           27
        //   283: aload           28
        //   285: aload           29
        //   287: nop            
        //   288: dup            
        //   289: ifnull          324
        //   292: astore          11
        //   294: astore          28
        //   296: astore          27
        //   298: iconst_0       
        //   299: istore          $i$a$-let-MemberDeserializer$loadFunction$2
        //   301: aload           function
        //   303: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   306: aload           receiverType
        //   308: aload           receiverAnnotations
        //   310: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createExtensionReceiverParameterForCallable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   313: astore          29
        //   315: aload           27
        //   317: aload           28
        //   319: aload           29
        //   321: goto            326
        //   324: pop            
        //   325: aconst_null    
        //   326: aload_0         /* this */
        //   327: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.getDispatchReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   330: aload_1         /* proto */
        //   331: aload_0         /* this */
        //   332: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   335: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   338: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.contextReceiverTypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List;
        //   341: checkcast       Ljava/lang/Iterable;
        //   344: astore          8
        //   346: astore          30
        //   348: astore          29
        //   350: astore          28
        //   352: astore          27
        //   354: iconst_0       
        //   355: istore          $i$f$mapIndexedNotNull
        //   357: aload           $this$mapIndexedNotNull$iv
        //   359: astore          10
        //   361: new             Ljava/util/ArrayList;
        //   364: dup            
        //   365: invokespecial   java/util/ArrayList.<init>:()V
        //   368: checkcast       Ljava/util/Collection;
        //   371: astore          destination$iv$iv
        //   373: iconst_0       
        //   374: istore          $i$f$mapIndexedNotNullTo
        //   376: aload           $this$mapIndexedNotNullTo$iv$iv
        //   378: astore          $this$forEachIndexed$iv$iv$iv
        //   380: iconst_0       
        //   381: istore          $i$f$forEachIndexed
        //   383: iconst_0       
        //   384: istore          index$iv$iv$iv
        //   386: aload           $this$forEachIndexed$iv$iv$iv
        //   388: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   393: astore          16
        //   395: aload           16
        //   397: invokeinterface java/util/Iterator.hasNext:()Z
        //   402: ifeq            496
        //   405: aload           16
        //   407: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   412: astore          item$iv$iv$iv
        //   414: iload           index$iv$iv$iv
        //   416: iinc            index$iv$iv$iv, 1
        //   419: istore          18
        //   421: iload           18
        //   423: ifge            429
        //   426: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   429: iload           18
        //   431: aload           item$iv$iv$iv
        //   433: astore          19
        //   435: istore          index$iv$iv
        //   437: iconst_0       
        //   438: istore          $i$a$-forEachIndexed-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$iv$iv
        //   440: iload           index$iv$iv
        //   442: aload           element$iv$iv
        //   444: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   447: astore          22
        //   449: istore          index
        //   451: iconst_0       
        //   452: istore          $i$a$-mapIndexedNotNull-MemberDeserializer$loadFunction$3
        //   454: aload_0         /* this */
        //   455: aload           type
        //   457: aload           local
        //   459: aload           function
        //   461: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   464: iload           index
        //   466: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.toContextReceiver:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   469: dup            
        //   470: ifnull          491
        //   473: astore          it$iv$iv
        //   475: iconst_0       
        //   476: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapIndexedNotNullTo$1$1$iv$iv
        //   478: aload           destination$iv$iv
        //   480: aload           it$iv$iv
        //   482: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   487: pop            
        //   488: goto            492
        //   491: pop            
        //   492: nop            
        //   493: goto            395
        //   496: nop            
        //   497: aload           destination$iv$iv
        //   499: checkcast       Ljava/util/List;
        //   502: nop            
        //   503: astore          31
        //   505: aload           27
        //   507: aload           28
        //   509: aload           29
        //   511: aload           30
        //   513: aload           31
        //   515: aload           local
        //   517: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   520: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.getOwnTypeParameters:()Ljava/util/List;
        //   523: aload           local
        //   525: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
        //   528: aload_1         /* proto */
        //   529: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getValueParameterList:()Ljava/util/List;
        //   532: dup            
        //   533: ldc_w           "getValueParameterList(...)"
        //   536: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   539: aload_1         /* proto */
        //   540: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   543: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;
        //   546: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.valueParameters:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Ljava/util/List;
        //   549: aload           local
        //   551: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   554: aload_1         /* proto */
        //   555: aload_0         /* this */
        //   556: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   559: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   562: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.returnType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   565: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   568: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   571: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.MODALITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   574: iload_2         /* flags */
        //   575: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   578: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;
        //   581: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.modality:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Modality;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //   584: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   587: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.VISIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   590: iload_2         /* flags */
        //   591: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   594: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;
        //   597: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlagsUtilsKt.descriptorVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   600: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //   603: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.initializeWithCoroutinesExperimentalityStatus:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;Ljava/util/Map;)V
        //   606: aload           function
        //   608: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_OPERATOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   611: iload_2         /* flags */
        //   612: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   615: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   618: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setOperator:(Z)V
        //   621: aload           function
        //   623: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_INFIX:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   626: iload_2         /* flags */
        //   627: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   630: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   633: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setInfix:(Z)V
        //   636: aload           function
        //   638: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_EXTERNAL_FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   641: iload_2         /* flags */
        //   642: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   645: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   648: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setExternal:(Z)V
        //   651: aload           function
        //   653: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_INLINE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   656: iload_2         /* flags */
        //   657: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   660: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   663: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setInline:(Z)V
        //   666: aload           function
        //   668: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_TAILREC:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   671: iload_2         /* flags */
        //   672: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   675: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   678: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setTailrec:(Z)V
        //   681: aload           function
        //   683: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_SUSPEND:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   686: iload_2         /* flags */
        //   687: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   690: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   693: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setSuspend:(Z)V
        //   696: aload           function
        //   698: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_EXPECT_FUNCTION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   701: iload_2         /* flags */
        //   702: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   705: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   708: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setExpect:(Z)V
        //   711: aload           function
        //   713: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   716: iload_2         /* flags */
        //   717: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   720: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   723: ifne            730
        //   726: iconst_1       
        //   727: goto            731
        //   730: iconst_0       
        //   731: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.setHasStableParameterNames:(Z)V
        //   734: aload_0         /* this */
        //   735: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   738: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   741: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getContractDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer;
        //   744: aload_1         /* proto */
        //   745: aload           function
        //   747: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   750: aload_0         /* this */
        //   751: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   754: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   757: aload           local
        //   759: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   762: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer.deserializeContractFromFunction:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   767: astore          mapValueForContract
        //   769: aload           mapValueForContract
        //   771: ifnull          792
        //   774: aload           function
        //   776: aload           mapValueForContract
        //   778: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   781: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   784: aload           mapValueForContract
        //   786: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   789: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedSimpleFunctionDescriptor.putInUserDataMap:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;Ljava/lang/Object;)V
        //   792: aload           function
        //   794: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   797: areturn        
        //    StackMapTable: 00 10 14 47 01 FD 00 22 01 07 00 16 45 07 00 16 FC 00 2E 07 00 16 46 07 00 46 FF 00 C8 00 08 07 00 02 07 00 21 01 00 00 00 07 02 35 07 00 65 00 03 07 00 02 07 02 35 07 00 04 FF 00 01 00 08 07 00 02 07 00 21 01 00 00 00 07 02 35 07 00 65 00 03 07 00 02 07 02 35 07 01 43 FF 00 44 00 1F 07 00 02 07 00 21 01 00 00 00 07 02 35 07 00 65 00 00 00 07 01 56 00 00 00 01 07 01 5C 00 00 00 00 00 00 00 00 00 00 07 00 02 07 02 35 07 01 43 07 01 43 00 00 FF 00 21 00 1F 07 00 02 07 00 21 01 00 00 00 07 02 35 07 00 65 00 00 00 07 01 56 00 00 00 01 07 01 5C 07 00 04 01 00 00 00 00 00 00 00 00 07 00 02 07 02 35 07 01 43 07 01 43 00 00 FF 00 3D 00 1F 07 00 02 07 00 21 01 00 00 00 07 02 35 07 00 65 00 00 00 07 01 56 00 00 00 01 07 01 5C 00 00 00 00 00 00 00 00 00 00 07 00 02 07 02 35 07 01 43 07 01 43 00 01 07 01 43 00 FF 00 03 00 1F 07 00 02 07 00 21 01 00 00 00 07 02 35 07 00 65 00 00 00 07 01 56 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 02 35 07 01 43 07 01 43 00 00 FF 00 E9 00 08 07 00 02 07 00 21 00 00 00 00 07 02 35 07 00 65 00 01 07 02 35 FF 00 00 00 08 07 00 02 07 00 21 00 00 00 00 07 02 35 07 00 65 00 02 07 02 35 01 FF 00 3C 00 07 00 00 00 00 00 00 07 02 35 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final TypeAliasDescriptor loadTypeAlias(@NotNull final ProtoBuf.TypeAlias proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //     9: aload_1         /* proto */
        //    10: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getAnnotationList:()Ljava/util/List;
        //    13: dup            
        //    14: ldc_w           "getAnnotationList(...)"
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore_3       
        //    24: astore          12
        //    26: iconst_0       
        //    27: istore          $i$f$map
        //    29: aload_3         /* $this$map$iv */
        //    30: astore          5
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: aload_3         /* $this$map$iv */
        //    37: bipush          10
        //    39: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    42: invokespecial   java/util/ArrayList.<init>:(I)V
        //    45: checkcast       Ljava/util/Collection;
        //    48: astore          destination$iv$iv
        //    50: iconst_0       
        //    51: istore          $i$f$mapTo
        //    53: aload           $this$mapTo$iv$iv
        //    55: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    60: astore          8
        //    62: aload           8
        //    64: invokeinterface java/util/Iterator.hasNext:()Z
        //    69: ifeq            128
        //    72: aload           8
        //    74: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    79: astore          item$iv$iv
        //    81: aload           destination$iv$iv
        //    83: aload           item$iv$iv
        //    85: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //    88: astore          10
        //    90: astore          13
        //    92: iconst_0       
        //    93: istore          $i$a$-map-MemberDeserializer$loadTypeAlias$annotations$1
        //    95: aload_0         /* this */
        //    96: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.annotationDeserializer:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer;
        //    99: aload           it
        //   101: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   104: aload           it
        //   106: aload_0         /* this */
        //   107: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   116: aload           13
        //   118: swap           
        //   119: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            62
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: nop            
        //   134: aload           12
        //   136: swap           
        //   137: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   140: astore_2        /* annotations */
        //   141: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;
        //   144: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.VISIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField;
        //   147: aload_1         /* proto */
        //   148: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getFlags:()I
        //   151: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField.get:(I)Ljava/lang/Object;
        //   154: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;
        //   157: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlagsUtilsKt.descriptorVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoEnumFlags;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Visibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   160: astore_3        /* visibility */
        //   161: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeAliasDescriptor;
        //   164: dup            
        //   165: aload_0         /* this */
        //   166: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   169: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   172: aload_0         /* this */
        //   173: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   176: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   179: aload_2         /* annotations */
        //   180: aload_0         /* this */
        //   181: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   184: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   187: aload_1         /* proto */
        //   188: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getName:()I
        //   191: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   194: aload_3         /* visibility */
        //   195: aload_1         /* proto */
        //   196: aload_0         /* this */
        //   197: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   200: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   203: aload_0         /* this */
        //   204: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   207: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   210: aload_0         /* this */
        //   211: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   214: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getVersionRequirementTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;
        //   217: aload_0         /* this */
        //   218: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   221: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainerSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;
        //   224: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeAliasDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;)V
        //   227: astore          typeAlias
        //   229: aload_0         /* this */
        //   230: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   233: aload           typeAlias
        //   235: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   238: aload_1         /* proto */
        //   239: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getTypeParameterList:()Ljava/util/List;
        //   242: dup            
        //   243: ldc_w           "getTypeParameterList(...)"
        //   246: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   249: aconst_null    
        //   250: aconst_null    
        //   251: aconst_null    
        //   252: aconst_null    
        //   253: bipush          60
        //   255: aconst_null    
        //   256: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.childContext$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   259: astore          local
        //   261: aload           typeAlias
        //   263: aload           local
        //   265: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   268: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.getOwnTypeParameters:()Ljava/util/List;
        //   271: aload           local
        //   273: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   276: aload_1         /* proto */
        //   277: aload_0         /* this */
        //   278: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   281: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   284: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.underlyingType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   287: iconst_0       
        //   288: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.simpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   291: aload           local
        //   293: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   296: aload_1         /* proto */
        //   297: aload_0         /* this */
        //   298: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   304: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.expandedType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   307: iconst_0       
        //   308: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.simpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   311: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeAliasDescriptor.initialize:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)V
        //   314: aload           typeAlias
        //   316: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   319: areturn        
        //    StackMapTable: 00 02 FF 00 3E 00 0D 07 00 02 07 00 30 00 00 00 00 07 01 56 00 07 01 5C 00 00 00 07 00 14 00 00 FF 00 41 00 0D 07 00 02 07 00 30 00 00 00 00 07 01 56 00 00 00 00 00 07 00 14 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final ReceiverParameterDescriptor getDispatchReceiverParameter() {
        final DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        final ClassDescriptor classDescriptor = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
        return (classDescriptor != null) ? classDescriptor.getThisAsReceiverParameter() : null;
    }
    
    @NotNull
    public final ClassConstructorDescriptor loadConstructor(@NotNull final ProtoBuf.Constructor proto, final boolean isPrimary) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        final DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        final ClassDescriptor classDescriptor = (ClassDescriptor)containingDeclaration;
        final DeserializedClassConstructorDescriptor descriptor = new DeserializedClassConstructorDescriptor(classDescriptor, null, this.getAnnotations(proto, proto.getFlags(), AnnotatedCallableKind.FUNCTION), isPrimary, CallableMemberDescriptor.Kind.DECLARATION, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource(), null, 1024, null);
        final DeserializationContext local = DeserializationContext.childContext$default(this.c, descriptor, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, 60, null);
        final DeserializedClassConstructorDescriptor deserializedClassConstructorDescriptor = descriptor;
        final MemberDeserializer memberDeserializer = local.getMemberDeserializer();
        final List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
        Intrinsics.checkNotNullExpressionValue(valueParameterList, "getValueParameterList(...)");
        deserializedClassConstructorDescriptor.initialize(memberDeserializer.valueParameters(valueParameterList, proto, AnnotatedCallableKind.FUNCTION), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(proto.getFlags())));
        descriptor.setReturnType(classDescriptor.getDefaultType());
        descriptor.setExpect(classDescriptor.isExpect());
        descriptor.setHasStableParameterNames(!Flags.IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES.get(proto.getFlags()));
        return descriptor;
    }
    
    private final Annotations getAnnotations(final MessageLite proto, final int flags, final AnnotatedCallableKind kind) {
        if (!Flags.HAS_ANNOTATIONS.get(flags)) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new MemberDeserializer$$Lambda$2(this, proto, kind));
    }
    
    private final Annotations getPropertyFieldAnnotations(final ProtoBuf.Property proto, final boolean isDelegate) {
        if (!Flags.HAS_ANNOTATIONS.get(proto.getFlags())) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new MemberDeserializer$$Lambda$3(this, isDelegate, proto));
    }
    
    private final Annotations getReceiverParameterAnnotations(final MessageLite proto, final AnnotatedCallableKind kind) {
        return new DeserializedAnnotations(this.c.getStorageManager(), new MemberDeserializer$$Lambda$4(this, proto, kind));
    }
    
    private final List<ValueParameterDescriptor> valueParameters(final List<ProtoBuf.ValueParameter> valueParameters, final MessageLite callable, final AnnotatedCallableKind kind) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //     7: dup            
        //     8: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    17: astore          callableDescriptor
        //    19: aload_0         /* this */
        //    20: aload           callableDescriptor
        //    22: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    27: dup            
        //    28: ldc_w           "getContainingDeclaration(...)"
        //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    34: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.asProtoContainer:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;
        //    37: astore          containerOfCallable
        //    39: aload_1         /* valueParameters */
        //    40: checkcast       Ljava/lang/Iterable;
        //    43: astore          $this$mapIndexed$iv
        //    45: iconst_0       
        //    46: istore          $i$f$mapIndexed
        //    48: aload           $this$mapIndexed$iv
        //    50: astore          8
        //    52: new             Ljava/util/ArrayList;
        //    55: dup            
        //    56: aload           $this$mapIndexed$iv
        //    58: bipush          10
        //    60: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    63: invokespecial   java/util/ArrayList.<init>:(I)V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapIndexedTo
        //    74: iconst_0       
        //    75: istore          index$iv$iv
        //    77: aload           $this$mapIndexedTo$iv$iv
        //    79: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    84: astore          12
        //    86: aload           12
        //    88: invokeinterface java/util/Iterator.hasNext:()Z
        //    93: ifeq            491
        //    96: aload           12
        //    98: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   103: astore          item$iv$iv
        //   105: aload           destination$iv$iv
        //   107: iload           index$iv$iv
        //   109: iinc            index$iv$iv, 1
        //   112: istore          14
        //   114: iload           14
        //   116: ifge            122
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   122: iload           14
        //   124: aload           item$iv$iv
        //   126: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
        //   129: astore          15
        //   131: istore          16
        //   133: astore          32
        //   135: iconst_0       
        //   136: istore          $i$a$-mapIndexed-MemberDeserializer$valueParameters$1
        //   138: aload           proto
        //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.hasFlags:()Z
        //   143: ifeq            154
        //   146: aload           proto
        //   148: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.getFlags:()I
        //   151: goto            155
        //   154: iconst_0       
        //   155: istore          flags
        //   157: aload           containerOfCallable
        //   159: ifnull          236
        //   162: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.HAS_ANNOTATIONS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   165: iload           flags
        //   167: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   170: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   173: ifeq            236
        //   176: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/NonEmptyDeserializedAnnotations;
        //   179: dup            
        //   180: aload_0         /* this */
        //   181: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   184: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   187: aload_0         /* this */
        //   188: aload           containerOfCallable
        //   190: aload_2         /* callable */
        //   191: aload_3         /* kind */
        //   192: iload           i
        //   194: aload           proto
        //   196: astore          44
        //   198: istore          45
        //   200: astore          46
        //   202: astore          47
        //   204: astore          48
        //   206: astore          49
        //   208: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$$Lambda$5;
        //   211: dup            
        //   212: aload           49
        //   214: aload           48
        //   216: aload           47
        //   218: aload           46
        //   220: iload           45
        //   222: aload           44
        //   224: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer$$Lambda$5.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;)V
        //   227: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/NonEmptyDeserializedAnnotations.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
        //   230: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   233: goto            242
        //   236: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   239: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   242: astore          annotations
        //   244: aload           callableDescriptor
        //   246: aconst_null    
        //   247: iload           i
        //   249: aload           annotations
        //   251: aload_0         /* this */
        //   252: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   258: aload           proto
        //   260: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.getName:()I
        //   263: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   266: aload_0         /* this */
        //   267: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   270: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   273: aload           proto
        //   275: aload_0         /* this */
        //   276: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   279: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   282: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   285: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   288: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.DECLARES_DEFAULT_VALUE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   291: iload           flags
        //   293: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   296: dup            
        //   297: ldc             "get(...)"
        //   299: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   302: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   305: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_CROSSINLINE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   308: iload           flags
        //   310: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   313: dup            
        //   314: ldc             "get(...)"
        //   316: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   319: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   322: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_NOINLINE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //   325: iload           flags
        //   327: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //   330: dup            
        //   331: ldc             "get(...)"
        //   333: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   336: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   339: aload           proto
        //   341: aload_0         /* this */
        //   342: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   345: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   348: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.varargElementType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   351: dup            
        //   352: ifnull          415
        //   355: astore          20
        //   357: istore          21
        //   359: istore          22
        //   361: istore          23
        //   363: astore          24
        //   365: astore          25
        //   367: astore          26
        //   369: istore          27
        //   371: astore          28
        //   373: astore          29
        //   375: iconst_0       
        //   376: istore          $i$a$-let-MemberDeserializer$valueParameters$1$1
        //   378: aload_0         /* this */
        //   379: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   382: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //   385: aload           it
        //   387: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   390: astore          31
        //   392: aload           29
        //   394: aload           28
        //   396: iload           27
        //   398: aload           26
        //   400: aload           25
        //   402: aload           24
        //   404: iload           23
        //   406: iload           22
        //   408: iload           21
        //   410: aload           31
        //   412: goto            417
        //   415: pop            
        //   416: aconst_null    
        //   417: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   420: dup            
        //   421: ldc_w           "NO_SOURCE"
        //   424: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   427: astore          33
        //   429: astore          34
        //   431: istore          35
        //   433: istore          36
        //   435: istore          37
        //   437: astore          38
        //   439: astore          39
        //   441: astore          40
        //   443: istore          41
        //   445: astore          42
        //   447: astore          43
        //   449: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl;
        //   452: dup            
        //   453: aload           43
        //   455: aload           42
        //   457: iload           41
        //   459: aload           40
        //   461: aload           39
        //   463: aload           38
        //   465: iload           37
        //   467: iload           36
        //   469: iload           35
        //   471: aload           34
        //   473: aload           33
        //   475: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   478: nop            
        //   479: aload           32
        //   481: swap           
        //   482: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   487: pop            
        //   488: goto            86
        //   491: aload           destination$iv$iv
        //   493: checkcast       Ljava/util/List;
        //   496: nop            
        //   497: checkcast       Ljava/lang/Iterable;
        //   500: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   503: areturn        
        //    Signature:
        //  (Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;
        //    StackMapTable: 00 09 FF 00 56 00 0D 07 00 02 00 07 00 95 07 00 97 07 00 0C 07 00 4A 00 00 00 07 01 56 00 01 07 01 5C 00 00 FF 00 23 00 0F 07 00 02 00 07 00 95 07 00 97 07 00 0C 07 00 4A 00 00 00 07 01 56 00 01 07 01 5C 07 00 04 01 00 01 07 01 56 FF 00 1F 00 21 07 00 02 00 07 00 95 07 00 97 07 00 0C 07 00 4A 00 00 00 07 01 56 00 01 07 01 5C 00 00 07 00 36 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 56 00 00 40 01 FF 00 50 00 21 07 00 02 00 07 00 95 07 00 97 07 00 0C 07 00 4A 00 00 00 07 01 56 00 01 07 01 5C 00 00 07 00 36 01 00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 56 00 00 45 07 00 16 FF 00 AC 00 21 07 00 02 00 07 00 95 07 00 97 07 00 0C 07 00 4A 00 00 00 07 01 56 00 01 07 01 5C 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 56 00 0A 07 00 0C 05 01 07 00 16 07 03 88 07 01 3F 01 01 01 07 00 2D FF 00 01 00 21 07 00 02 00 07 00 95 07 00 97 07 00 0C 07 00 4A 00 00 00 07 01 56 00 01 07 01 5C 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 56 00 0A 07 00 0C 05 01 07 00 16 07 03 88 07 01 3F 01 01 01 07 01 3F FF 00 49 00 0A 00 00 00 00 00 00 00 00 00 07 01 56 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final ProtoContainer asProtoContainer(final DeclarationDescriptor $this$asProtoContainer) {
        return ($this$asProtoContainer instanceof PackageFragmentDescriptor) ? new ProtoContainer.Package(((PackageFragmentDescriptor)$this$asProtoContainer).getFqName(), this.c.getNameResolver(), this.c.getTypeTable(), this.c.getContainerSource()) : (($this$asProtoContainer instanceof DeserializedClassDescriptor) ? ((ProtoContainer)((DeserializedClassDescriptor)$this$asProtoContainer).getThisAsProtoContainer$deserialization()) : null);
    }
    
    private final ReceiverParameterDescriptor toContextReceiver(final ProtoBuf.Type $this$toContextReceiver, final DeserializationContext deserializationContext, final CallableDescriptor callableDescriptor, final int index) {
        final KotlinType contextReceiverType = deserializationContext.getTypeDeserializer().type($this$toContextReceiver);
        return DescriptorFactory.createContextReceiverParameterForCallable(callableDescriptor, contextReceiverType, null, Annotations.Companion.getEMPTY(), index);
    }
    
    private static final ConstantValue loadProperty$lambda$3$lambda$2(final MemberDeserializer this$0, final ProtoBuf.Property $proto, final DeserializedPropertyDescriptor $property) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        Intrinsics.checkNotNullParameter($property, "$property");
        final ProtoContainer protoContainer = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        Intrinsics.checkNotNull(protoContainer);
        final ProtoContainer container = protoContainer;
        final AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> annotationAndConstantLoader = this$0.c.getComponents().getAnnotationAndConstantLoader();
        final ProtoContainer protoContainer2 = container;
        final KotlinType returnType = $property.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return annotationAndConstantLoader.loadPropertyConstant(protoContainer2, $proto, returnType);
    }
    
    private static final NullableLazyValue loadProperty$lambda$3(final MemberDeserializer this$0, final ProtoBuf.Property $proto, final DeserializedPropertyDescriptor $property) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        Intrinsics.checkNotNullParameter($property, "$property");
        return this$0.c.getStorageManager().createNullableLazyValue((Function0<?>)new MemberDeserializer$$Lambda$6(this$0, $proto, $property));
    }
    
    private static final ConstantValue loadProperty$lambda$5$lambda$4(final MemberDeserializer this$0, final ProtoBuf.Property $proto, final DeserializedPropertyDescriptor $property) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        Intrinsics.checkNotNullParameter($property, "$property");
        final ProtoContainer protoContainer = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        Intrinsics.checkNotNull(protoContainer);
        final ProtoContainer container = protoContainer;
        final AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> annotationAndConstantLoader = this$0.c.getComponents().getAnnotationAndConstantLoader();
        final ProtoContainer protoContainer2 = container;
        final KotlinType returnType = $property.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return annotationAndConstantLoader.loadAnnotationDefaultValue(protoContainer2, $proto, returnType);
    }
    
    private static final NullableLazyValue loadProperty$lambda$5(final MemberDeserializer this$0, final ProtoBuf.Property $proto, final DeserializedPropertyDescriptor $property) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        Intrinsics.checkNotNullParameter($property, "$property");
        return this$0.c.getStorageManager().createNullableLazyValue((Function0<?>)new MemberDeserializer$$Lambda$7(this$0, $proto, $property));
    }
    
    private static final List getAnnotations$lambda$11(final MemberDeserializer this$0, final MessageLite $proto, final AnnotatedCallableKind $kind) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        Intrinsics.checkNotNullParameter($kind, "$kind");
        final ProtoContainer protoContainer = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        List<Object> list;
        List<Object> emptyList;
        if (protoContainer != null) {
            final ProtoContainer it = protoContainer;
            final int n = 0;
            emptyList = (list = CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getAnnotationAndConstantLoader().loadCallableAnnotations(it, $proto, $kind)));
        }
        else {
            emptyList = (list = null);
        }
        if (list == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return emptyList;
    }
    
    private static final List getPropertyFieldAnnotations$lambda$13(final MemberDeserializer this$0, final boolean $isDelegate, final ProtoBuf.Property $proto) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        final ProtoContainer protoContainer = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        List<Object> list;
        List<Object> emptyList;
        if (protoContainer != null) {
            final ProtoContainer it = protoContainer;
            final int n = 0;
            emptyList = (list = ($isDelegate ? CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getAnnotationAndConstantLoader().loadPropertyDelegateFieldAnnotations(it, $proto)) : CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getAnnotationAndConstantLoader().loadPropertyBackingFieldAnnotations(it, $proto))));
        }
        else {
            emptyList = (list = null);
        }
        if (list == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return emptyList;
    }
    
    private static final List getReceiverParameterAnnotations$lambda$15(final MemberDeserializer this$0, final MessageLite $proto, final AnnotatedCallableKind $kind) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        Intrinsics.checkNotNullParameter($kind, "$kind");
        final ProtoContainer protoContainer = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        List<Object> loadExtensionReceiverParameterAnnotations;
        List<Object> emptyList;
        if (protoContainer != null) {
            final ProtoContainer it = protoContainer;
            final int n = 0;
            emptyList = (loadExtensionReceiverParameterAnnotations = this$0.c.getComponents().getAnnotationAndConstantLoader().loadExtensionReceiverParameterAnnotations(it, $proto, $kind));
        }
        else {
            emptyList = (loadExtensionReceiverParameterAnnotations = null);
        }
        if (loadExtensionReceiverParameterAnnotations == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return emptyList;
    }
    
    private static final List valueParameters$lambda$18$lambda$16(final MemberDeserializer this$0, final ProtoContainer $containerOfCallable, final MessageLite $callable, final AnnotatedCallableKind $kind, final int $i, final ProtoBuf.ValueParameter $proto) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($callable, "$callable");
        Intrinsics.checkNotNullParameter($kind, "$kind");
        Intrinsics.checkNotNullParameter($proto, "$proto");
        return CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getAnnotationAndConstantLoader().loadValueParameterAnnotations($containerOfCallable, $callable, $kind, $i, $proto));
    }
}
