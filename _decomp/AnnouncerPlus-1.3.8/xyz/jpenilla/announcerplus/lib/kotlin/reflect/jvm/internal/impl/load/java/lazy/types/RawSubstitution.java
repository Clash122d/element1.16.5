// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeParameterErasureOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

@SourceDebugExtension({ "SMAP\nRawSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1557#2:96\n1628#2,3:97\n*S KotlinDebug\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n*L\n73#1:96\n73#1:97,3\n*E\n" })
public final class RawSubstitution extends TypeSubstitution
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final RawProjectionComputer projectionComputer;
    @NotNull
    private final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser;
    @NotNull
    private static final JavaTypeAttributes lowerTypeAttr;
    @NotNull
    private static final JavaTypeAttributes upperTypeAttr;
    
    public RawSubstitution(@Nullable final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        this.projectionComputer = new RawProjectionComputer();
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser2 = typeParameterUpperBoundEraser;
        if (typeParameterUpperBoundEraser == null) {
            typeParameterUpperBoundEraser2 = new TypeParameterUpperBoundEraser(this.projectionComputer, null, 2, null);
        }
        this.typeParameterUpperBoundEraser = typeParameterUpperBoundEraser2;
    }
    
    @NotNull
    @Override
    public TypeProjectionImpl get(@NotNull final KotlinType key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new TypeProjectionImpl(eraseType$default(this, key, null, 2, null));
    }
    
    private final KotlinType eraseType(final KotlinType type, final JavaTypeAttributes attr) {
        final ClassifierDescriptor declaration = type.getConstructor().getDeclarationDescriptor();
        KotlinType eraseType;
        if (declaration instanceof TypeParameterDescriptor) {
            eraseType = this.eraseType(this.typeParameterUpperBoundEraser.getErasedUpperBound((TypeParameterDescriptor)declaration, attr.markIsRaw(true)), attr);
        }
        else {
            if (!(declaration instanceof ClassDescriptor)) {
                throw new IllegalStateException(("Unexpected declaration kind: " + declaration).toString());
            }
            final ClassifierDescriptor declarationForUpper = FlexibleTypesKt.upperIfFlexible(type).getConstructor().getDeclarationDescriptor();
            if (!(declarationForUpper instanceof ClassDescriptor)) {
                final int n = 0;
                throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + declarationForUpper + "\" while for lower it's \"" + declaration + '\"').toString());
            }
            final Pair<SimpleType, Boolean> eraseInflexibleBasedOnClassDescriptor = this.eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.lowerIfFlexible(type), (ClassDescriptor)declaration, RawSubstitution.lowerTypeAttr);
            final SimpleType lower = eraseInflexibleBasedOnClassDescriptor.component1();
            final boolean isRawL = eraseInflexibleBasedOnClassDescriptor.component2();
            final Pair<SimpleType, Boolean> eraseInflexibleBasedOnClassDescriptor2 = this.eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.upperIfFlexible(type), (ClassDescriptor)declarationForUpper, RawSubstitution.upperTypeAttr);
            final SimpleType upper = eraseInflexibleBasedOnClassDescriptor2.component1();
            final boolean isRawU = eraseInflexibleBasedOnClassDescriptor2.component2();
            eraseType = ((isRawL || isRawU) ? new RawTypeImpl(lower, upper) : KotlinTypeFactory.flexibleType(lower, upper));
        }
        return eraseType;
    }
    
    static /* synthetic */ KotlinType eraseType$default(final RawSubstitution rawSubstitution, final KotlinType type, JavaTypeAttributes attr, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            attr = new JavaTypeAttributes(TypeUsage.COMMON, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.eraseType(type, attr);
    }
    
    private final Pair<SimpleType, Boolean> eraseInflexibleBasedOnClassDescriptor(final SimpleType type, final ClassDescriptor declaration, final JavaTypeAttributes attr) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //     9: invokeinterface java/util/List.isEmpty:()Z
        //    14: ifeq            26
        //    17: aload_1         /* type */
        //    18: iconst_0       
        //    19: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    25: areturn        
        //    26: aload_1         /* type */
        //    27: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isArray:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    33: ifeq            117
        //    36: aload_1         /* type */
        //    37: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    40: iconst_0       
        //    41: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    46: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    49: astore          componentTypeProjection
        //    51: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //    54: dup            
        //    55: aload           componentTypeProjection
        //    57: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //    62: aload_0         /* this */
        //    63: aload           componentTypeProjection
        //    65: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    70: dup            
        //    71: ldc             "getType(...)"
        //    73: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    76: aload_3         /* attr */
        //    77: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.eraseType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    80: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //    83: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    86: astore          arguments
        //    88: aload_1         /* type */
        //    89: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //    92: aload_1         /* type */
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    96: aload           arguments
        //    98: aload_1         /* type */
        //    99: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   102: aconst_null    
        //   103: bipush          16
        //   105: aconst_null    
        //   106: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   109: iconst_0       
        //   110: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   116: areturn        
        //   117: aload_1         /* type */
        //   118: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   121: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   124: ifeq            160
        //   127: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind.ERROR_RAW_TYPE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;
        //   130: iconst_1       
        //   131: anewarray       Ljava/lang/String;
        //   134: astore          4
        //   136: aload           4
        //   138: iconst_0       
        //   139: aload_1         /* type */
        //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   143: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   146: aastore        
        //   147: aload           4
        //   149: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.createErrorType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;[Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorType;
        //   152: iconst_0       
        //   153: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   156: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   159: areturn        
        //   160: aload_2         /* declaration */
        //   161: aload_0         /* this */
        //   162: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   165: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getMemberScope:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   170: dup            
        //   171: ldc_w           "getMemberScope(...)"
        //   174: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   177: astore          memberScope
        //   179: aload_1         /* type */
        //   180: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   183: aload_2         /* declaration */
        //   184: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   189: dup            
        //   190: ldc_w           "getTypeConstructor(...)"
        //   193: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   196: aload_2         /* declaration */
        //   197: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   202: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   207: dup            
        //   208: ldc_w           "getParameters(...)"
        //   211: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   214: checkcast       Ljava/lang/Iterable;
        //   217: astore          5
        //   219: astore          15
        //   221: astore          14
        //   223: iconst_0       
        //   224: istore          $i$f$map
        //   226: aload           $this$map$iv
        //   228: astore          7
        //   230: new             Ljava/util/ArrayList;
        //   233: dup            
        //   234: aload           $this$map$iv
        //   236: bipush          10
        //   238: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   241: invokespecial   java/util/ArrayList.<init>:(I)V
        //   244: checkcast       Ljava/util/Collection;
        //   247: astore          destination$iv$iv
        //   249: iconst_0       
        //   250: istore          $i$f$mapTo
        //   252: aload           $this$mapTo$iv$iv
        //   254: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   259: astore          10
        //   261: aload           10
        //   263: invokeinterface java/util/Iterator.hasNext:()Z
        //   268: ifeq            335
        //   271: aload           10
        //   273: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   278: astore          item$iv$iv
        //   280: aload           destination$iv$iv
        //   282: aload           item$iv$iv
        //   284: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   287: astore          12
        //   289: astore          16
        //   291: iconst_0       
        //   292: istore          $i$a$-map-RawSubstitution$eraseInflexibleBasedOnClassDescriptor$1
        //   294: aload_0         /* this */
        //   295: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.projectionComputer:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawProjectionComputer;
        //   298: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureProjectionComputer;
        //   301: aload           parameter
        //   303: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   306: aload           parameter
        //   308: aload_3         /* attr */
        //   309: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;
        //   312: aload_0         /* this */
        //   313: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution.typeParameterUpperBoundEraser:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser;
        //   316: aconst_null    
        //   317: bipush          8
        //   319: aconst_null    
        //   320: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureProjectionComputer.computeProjection$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureProjectionComputer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   323: aload           16
        //   325: swap           
        //   326: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   331: pop            
        //   332: goto            261
        //   335: aload           destination$iv$iv
        //   337: checkcast       Ljava/util/List;
        //   340: nop            
        //   341: astore          16
        //   343: aload           14
        //   345: aload           15
        //   347: aload           16
        //   349: aload_1         /* type */
        //   350: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   353: aload           memberScope
        //   355: aload_2         /* declaration */
        //   356: aload_0         /* this */
        //   357: aload_1         /* type */
        //   358: aload_3         /* attr */
        //   359: astore          17
        //   361: astore          18
        //   363: astore          19
        //   365: astore          20
        //   367: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution$$Lambda$0;
        //   370: dup            
        //   371: aload           20
        //   373: aload           19
        //   375: aload           18
        //   377: aload           17
        //   379: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawSubstitution;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)V
        //   382: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   385: iconst_1       
        //   386: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   389: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   392: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/lang/Boolean;>;
        //    StackMapTable: 00 05 1A FB 00 5A 2A FF 00 64 00 10 07 00 02 07 00 6B 07 00 63 07 00 53 07 01 3E 00 00 00 07 01 38 00 07 01 40 00 00 00 07 01 42 07 00 4B 00 00 FF 00 49 00 10 07 00 02 07 00 6B 07 00 63 07 00 53 07 01 3E 00 00 00 07 01 38 00 00 00 00 00 07 01 42 07 00 4B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    private static final SimpleType eraseInflexibleBasedOnClassDescriptor$lambda$2(final ClassDescriptor $declaration, final RawSubstitution this$0, final SimpleType $type, final JavaTypeAttributes $attr, final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter($declaration, "$declaration");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($type, "$type");
        Intrinsics.checkNotNullParameter($attr, "$attr");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final ClassId classId2 = DescriptorUtilsKt.getClassId($declaration);
        if (classId2 == null) {
            return null;
        }
        final ClassId classId = classId2;
        final ClassDescriptor classAcrossModuleDependencies = kotlinTypeRefiner.findClassAcrossModuleDependencies(classId);
        if (classAcrossModuleDependencies == null) {
            return null;
        }
        final ClassDescriptor refinedClassDescriptor = classAcrossModuleDependencies;
        if (Intrinsics.areEqual(refinedClassDescriptor, $declaration)) {
            return null;
        }
        return this$0.eraseInflexibleBasedOnClassDescriptor($type, refinedClassDescriptor, $attr).getFirst();
    }
    
    public RawSubstitution() {
        this(null, 1, null);
    }
    
    static {
        Companion = new Companion(null);
        lowerTypeAttr = JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, true, null, 5, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        upperTypeAttr = JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, true, null, 5, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
