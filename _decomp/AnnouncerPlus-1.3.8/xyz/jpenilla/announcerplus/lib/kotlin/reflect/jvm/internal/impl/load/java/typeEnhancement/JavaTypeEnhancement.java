// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.RawType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ntypeEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,262:1\n1#2:263\n3436#3,7:264\n1734#3,3:271\n3436#3,7:274\n*S KotlinDebug\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n*L\n117#1:264,7\n143#1:271,3\n155#1:274,7\n*E\n" })
public final class JavaTypeEnhancement
{
    @NotNull
    private final JavaResolverSettings javaResolverSettings;
    
    public JavaTypeEnhancement(@NotNull final JavaResolverSettings javaResolverSettings) {
        Intrinsics.checkNotNullParameter(javaResolverSettings, "javaResolverSettings");
        this.javaResolverSettings = javaResolverSettings;
    }
    
    @Nullable
    public final KotlinType enhance(@NotNull final KotlinType $this$enhance, @NotNull final Function1<? super Integer, JavaTypeQualifiers> qualifiers, final boolean isSuperTypesEnhancement) {
        Intrinsics.checkNotNullParameter($this$enhance, "<this>");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return this.enhancePossiblyFlexible($this$enhance.unwrap(), qualifiers, 0, isSuperTypesEnhancement).getType();
    }
    
    private final Result enhancePossiblyFlexible(final UnwrappedType $this$enhancePossiblyFlexible, final Function1<? super Integer, JavaTypeQualifiers> qualifiers, final int index, final boolean isSuperTypesEnhancement) {
        if (KotlinTypeKt.isError($this$enhancePossiblyFlexible)) {
            return new Result(null, 1);
        }
        Result result2;
        if ($this$enhancePossiblyFlexible instanceof FlexibleType) {
            final boolean isRawType = $this$enhancePossiblyFlexible instanceof RawType;
            final SimpleResult lowerResult = this.enhanceInflexible(((FlexibleType)$this$enhancePossiblyFlexible).getLowerBound(), qualifiers, index, TypeComponentPosition.FLEXIBLE_LOWER, isRawType, isSuperTypesEnhancement);
            final SimpleResult upperResult = this.enhanceInflexible(((FlexibleType)$this$enhancePossiblyFlexible).getUpperBound(), qualifiers, index, TypeComponentPosition.FLEXIBLE_UPPER, isRawType, isSuperTypesEnhancement);
            final boolean b = lowerResult.getSubtreeSize() == upperResult.getSubtreeSize();
            if (_Assertions.ENABLED && !b) {
                final int n = 0;
                throw new AssertionError((Object)("Different tree sizes of bounds: lower = (" + ((FlexibleType)$this$enhancePossiblyFlexible).getLowerBound() + ", " + lowerResult.getSubtreeSize() + "), upper = (" + ((FlexibleType)$this$enhancePossiblyFlexible).getUpperBound() + ", " + upperResult.getSubtreeSize() + ')'));
            }
            UnwrappedType unwrappedType;
            if (lowerResult.getType() == null && upperResult.getType() == null) {
                unwrappedType = null;
            }
            else if (lowerResult.getForWarnings() || upperResult.getForWarnings()) {
                final SimpleType type2 = upperResult.getType();
                UnwrappedType flexibleType = null;
                Label_0285: {
                    if (type2 != null) {
                        final SimpleType it = type2;
                        final int n2 = 0;
                        SimpleType type3;
                        if ((type3 = lowerResult.getType()) == null) {
                            type3 = it;
                        }
                        if ((flexibleType = KotlinTypeFactory.flexibleType(type3, it)) != null) {
                            break Label_0285;
                        }
                    }
                    final SimpleType type4 = lowerResult.getType();
                    Intrinsics.checkNotNull(type4);
                    flexibleType = type4;
                }
                final UnwrappedType enhancement = flexibleType;
                unwrappedType = TypeWithEnhancementKt.wrapEnhancement($this$enhancePossiblyFlexible, enhancement);
            }
            else if (isRawType) {
                SimpleType lowerBound;
                if ((lowerBound = lowerResult.getType()) == null) {
                    lowerBound = ((FlexibleType)$this$enhancePossiblyFlexible).getLowerBound();
                }
                SimpleType upperBound;
                if ((upperBound = upperResult.getType()) == null) {
                    upperBound = ((FlexibleType)$this$enhancePossiblyFlexible).getUpperBound();
                }
                unwrappedType = new RawTypeImpl(lowerBound, upperBound);
            }
            else {
                SimpleType lowerBound2;
                if ((lowerBound2 = lowerResult.getType()) == null) {
                    lowerBound2 = ((FlexibleType)$this$enhancePossiblyFlexible).getLowerBound();
                }
                SimpleType upperBound2;
                if ((upperBound2 = upperResult.getType()) == null) {
                    upperBound2 = ((FlexibleType)$this$enhancePossiblyFlexible).getUpperBound();
                }
                unwrappedType = KotlinTypeFactory.flexibleType(lowerBound2, upperBound2);
            }
            final UnwrappedType type = unwrappedType;
            result2 = new Result(type, lowerResult.getSubtreeSize());
        }
        else {
            if (!($this$enhancePossiblyFlexible instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            final SimpleResult result = enhanceInflexible$default(this, (SimpleType)$this$enhancePossiblyFlexible, qualifiers, index, TypeComponentPosition.INFLEXIBLE, false, isSuperTypesEnhancement, 8, null);
            result2 = new Result(result.getForWarnings() ? TypeWithEnhancementKt.wrapEnhancement($this$enhancePossiblyFlexible, result.getType()) : result.getType(), result.getSubtreeSize());
        }
        return result2;
    }
    
    private final SimpleResult enhanceInflexible(final SimpleType $this$enhanceInflexible, final Function1<? super Integer, JavaTypeQualifiers> qualifiers, final int index, final TypeComponentPosition position, final boolean isBoundOfRawType, final boolean isSuperTypesEnhancement) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPositionKt.shouldEnhance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;)Z
        //     5: istore          shouldEnhance
        //     7: iload           isSuperTypesEnhancement
        //     9: ifeq            17
        //    12: iload           isBoundOfRawType
        //    14: ifne            21
        //    17: iconst_1       
        //    18: goto            22
        //    21: iconst_0       
        //    22: istore          shouldEnhanceArguments
        //    24: iload           shouldEnhance
        //    26: ifne            52
        //    29: aload_1         /* $this$enhanceInflexible */
        //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    33: invokeinterface java/util/List.isEmpty:()Z
        //    38: ifeq            52
        //    41: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult;
        //    44: dup            
        //    45: aconst_null    
        //    46: iconst_1       
        //    47: iconst_0       
        //    48: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //    51: areturn        
        //    52: aload_1         /* $this$enhanceInflexible */
        //    53: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    56: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    61: dup            
        //    62: ifnonnull       77
        //    65: pop            
        //    66: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult;
        //    69: dup            
        //    70: aconst_null    
        //    71: iconst_1       
        //    72: iconst_0       
        //    73: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //    76: areturn        
        //    77: astore          originalClass
        //    79: aload_2         /* qualifiers */
        //    80: iload_3         /* index */
        //    81: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    84: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    89: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    92: astore          effectiveQualifiers
        //    94: aload           originalClass
        //    96: aload           effectiveQualifiers
        //    98: aload           position
        //   100: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.access$enhanceMutability:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   103: astore          enhancedClassifier
        //   105: aload           effectiveQualifiers
        //   107: aload           position
        //   109: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.access$getEnhancedNullability:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;)Ljava/lang/Boolean;
        //   112: astore          enhancedNullability
        //   114: aload           enhancedClassifier
        //   116: dup            
        //   117: ifnull          129
        //   120: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   125: dup            
        //   126: ifnonnull       134
        //   129: pop            
        //   130: aload_1         /* $this$enhanceInflexible */
        //   131: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   134: astore          typeConstructor
        //   136: iconst_0       
        //   137: istore          globalArgIndex
        //   139: iload_3         /* index */
        //   140: iconst_1       
        //   141: iadd           
        //   142: istore          globalArgIndex
        //   144: aload_1         /* $this$enhanceInflexible */
        //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //   148: checkcast       Ljava/lang/Iterable;
        //   151: astore          16
        //   153: aload           typeConstructor
        //   155: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   160: dup            
        //   161: ldc_w           "getParameters(...)"
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   167: checkcast       Ljava/lang/Iterable;
        //   170: astore          other$iv
        //   172: iconst_0       
        //   173: istore          $i$f$zip
        //   175: aload           $this$zip$iv
        //   177: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   182: astore          first$iv
        //   184: aload           other$iv
        //   186: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   191: astore          second$iv
        //   193: new             Ljava/util/ArrayList;
        //   196: dup            
        //   197: aload           $this$zip$iv
        //   199: bipush          10
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   204: aload           other$iv
        //   206: bipush          10
        //   208: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   211: invokestatic    java/lang/Math.min:(II)I
        //   214: invokespecial   java/util/ArrayList.<init>:(I)V
        //   217: astore          list$iv
        //   219: aload           first$iv
        //   221: invokeinterface java/util/Iterator.hasNext:()Z
        //   226: ifeq            533
        //   229: aload           second$iv
        //   231: invokeinterface java/util/Iterator.hasNext:()Z
        //   236: ifeq            533
        //   239: aload           list$iv
        //   241: aload           first$iv
        //   243: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   248: aload           second$iv
        //   250: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   255: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   258: astore          22
        //   260: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   263: astore          23
        //   265: astore          28
        //   267: iconst_0       
        //   268: istore          $i$a$-zip-JavaTypeEnhancement$enhanceInflexible$enhancedArguments$1
        //   270: nop            
        //   271: iload           shouldEnhanceArguments
        //   273: ifne            288
        //   276: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result;
        //   279: dup            
        //   280: aconst_null    
        //   281: iconst_0       
        //   282: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;I)V
        //   285: goto            409
        //   288: aload           arg
        //   290: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   295: ifne            320
        //   298: aload_0         /* this */
        //   299: aload           arg
        //   301: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   306: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   309: aload_2         /* qualifiers */
        //   310: iload           globalArgIndex
        //   312: iload           isSuperTypesEnhancement
        //   314: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement.enhancePossiblyFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;IZ)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result;
        //   317: goto            409
        //   320: aload_2         /* qualifiers */
        //   321: iload           globalArgIndex
        //   323: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   326: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   331: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   334: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getNullability:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   337: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.FORCE_FLEXIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   340: if_acmpne       400
        //   343: aload           arg
        //   345: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   350: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   353: astore          it
        //   355: iconst_0       
        //   356: istore          $i$a$-let-JavaTypeEnhancement$enhanceInflexible$enhancedArguments$1$enhanced$1
        //   358: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result;
        //   361: dup            
        //   362: aload           it
        //   364: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   367: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.lowerIfFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   370: iconst_0       
        //   371: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   374: aload           it
        //   376: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   379: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.upperIfFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   382: iconst_1       
        //   383: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   386: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   389: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   392: iconst_1       
        //   393: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;I)V
        //   396: nop            
        //   397: goto            409
        //   400: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result;
        //   403: dup            
        //   404: aconst_null    
        //   405: iconst_1       
        //   406: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;I)V
        //   409: astore          enhanced
        //   411: iload           globalArgIndex
        //   413: aload           enhanced
        //   415: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result.getSubtreeSize:()I
        //   418: iadd           
        //   419: istore          globalArgIndex
        //   421: nop            
        //   422: aload           enhanced
        //   424: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   427: ifnull          457
        //   430: aload           enhanced
        //   432: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$Result.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   435: aload           arg
        //   437: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   442: dup            
        //   443: ldc_w           "getProjectionKind(...)"
        //   446: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   449: aload           parameter
        //   451: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.createProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   454: goto            522
        //   457: aload           enhancedClassifier
        //   459: ifnull          508
        //   462: aload           arg
        //   464: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   469: ifne            508
        //   472: aload           arg
        //   474: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   479: dup            
        //   480: ldc_w           "getType(...)"
        //   483: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   486: aload           arg
        //   488: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   493: dup            
        //   494: ldc_w           "getProjectionKind(...)"
        //   497: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   500: aload           parameter
        //   502: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.createProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   505: goto            522
        //   508: aload           enhancedClassifier
        //   510: ifnull          521
        //   513: aload           parameter
        //   515: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeStarProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   518: goto            522
        //   521: aconst_null    
        //   522: nop            
        //   523: aload           28
        //   525: swap           
        //   526: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   529: pop            
        //   530: goto            219
        //   533: aload           list$iv
        //   535: checkcast       Ljava/util/List;
        //   538: astore          enhancedArguments
        //   540: iload           globalArgIndex
        //   542: iload_3         /* index */
        //   543: isub           
        //   544: istore          subtreeSize
        //   546: aload           enhancedClassifier
        //   548: ifnonnull       662
        //   551: aload           enhancedNullability
        //   553: ifnonnull       662
        //   556: aload           enhancedArguments
        //   558: checkcast       Ljava/lang/Iterable;
        //   561: astore          $this$all$iv
        //   563: iconst_0       
        //   564: istore          $i$f$all
        //   566: aload           $this$all$iv
        //   568: instanceof      Ljava/util/Collection;
        //   571: ifeq            591
        //   574: aload           $this$all$iv
        //   576: checkcast       Ljava/util/Collection;
        //   579: invokeinterface java/util/Collection.isEmpty:()Z
        //   584: ifeq            591
        //   587: iconst_1       
        //   588: goto            647
        //   591: aload           $this$all$iv
        //   593: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   598: astore          19
        //   600: aload           19
        //   602: invokeinterface java/util/Iterator.hasNext:()Z
        //   607: ifeq            646
        //   610: aload           19
        //   612: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   617: astore          element$iv
        //   619: aload           element$iv
        //   621: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   624: astore          it
        //   626: iconst_0       
        //   627: istore          $i$a$-all-JavaTypeEnhancement$enhanceInflexible$1
        //   629: aload           it
        //   631: ifnonnull       638
        //   634: iconst_1       
        //   635: goto            639
        //   638: iconst_0       
        //   639: ifne            600
        //   642: iconst_0       
        //   643: goto            647
        //   646: iconst_1       
        //   647: ifeq            662
        //   650: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult;
        //   653: dup            
        //   654: aconst_null    
        //   655: iload           subtreeSize
        //   657: iconst_0       
        //   658: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //   661: areturn        
        //   662: iconst_3       
        //   663: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   666: astore          18
        //   668: aload           18
        //   670: iconst_0       
        //   671: aload_1         /* $this$enhanceInflexible */
        //   672: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   675: aastore        
        //   676: aload           18
        //   678: iconst_1       
        //   679: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.access$getENHANCED_MUTABILITY_ANNOTATIONS$p:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/EnhancedTypeAnnotations;
        //   682: astore          19
        //   684: aload           19
        //   686: astore          20
        //   688: istore          29
        //   690: astore          28
        //   692: iconst_0       
        //   693: istore          $i$a$-takeIf-JavaTypeEnhancement$enhanceInflexible$newAnnotations$1
        //   695: aload           enhancedClassifier
        //   697: ifnull          704
        //   700: iconst_1       
        //   701: goto            705
        //   704: iconst_0       
        //   705: istore          30
        //   707: aload           28
        //   709: iload           29
        //   711: iload           30
        //   713: ifeq            721
        //   716: aload           19
        //   718: goto            722
        //   721: aconst_null    
        //   722: aastore        
        //   723: aload           18
        //   725: iconst_2       
        //   726: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.getENHANCED_NULLABILITY_ANNOTATIONS:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   729: astore          19
        //   731: aload           19
        //   733: astore          20
        //   735: istore          29
        //   737: astore          28
        //   739: iconst_0       
        //   740: istore          $i$a$-takeIf-JavaTypeEnhancement$enhanceInflexible$newAnnotations$2
        //   742: aload           enhancedNullability
        //   744: ifnull          751
        //   747: iconst_1       
        //   748: goto            752
        //   751: iconst_0       
        //   752: istore          30
        //   754: aload           28
        //   756: iload           29
        //   758: iload           30
        //   760: ifeq            768
        //   763: aload           19
        //   765: goto            769
        //   768: aconst_null    
        //   769: aastore        
        //   770: aload           18
        //   772: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOfNotNull:([Ljava/lang/Object;)Ljava/util/List;
        //   775: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementKt.access$compositeAnnotationsOrSingle:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   778: astore          newAnnotations
        //   780: aload           newAnnotations
        //   782: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributesKt.toDefaultAttributes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   785: aload           typeConstructor
        //   787: aload           enhancedArguments
        //   789: checkcast       Ljava/lang/Iterable;
        //   792: astore          19
        //   794: aload_1         /* $this$enhanceInflexible */
        //   795: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //   798: checkcast       Ljava/lang/Iterable;
        //   801: astore          20
        //   803: astore          29
        //   805: astore          28
        //   807: iconst_0       
        //   808: istore          $i$f$zip
        //   810: aload           $this$zip$iv
        //   812: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   817: astore          first$iv
        //   819: aload           other$iv
        //   821: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   826: astore          second$iv
        //   828: new             Ljava/util/ArrayList;
        //   831: dup            
        //   832: aload           $this$zip$iv
        //   834: bipush          10
        //   836: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   839: aload           other$iv
        //   841: bipush          10
        //   843: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   846: invokestatic    java/lang/Math.min:(II)I
        //   849: invokespecial   java/util/ArrayList.<init>:(I)V
        //   852: astore          list$iv
        //   854: aload           first$iv
        //   856: invokeinterface java/util/Iterator.hasNext:()Z
        //   861: ifeq            924
        //   864: aload           second$iv
        //   866: invokeinterface java/util/Iterator.hasNext:()Z
        //   871: ifeq            924
        //   874: aload           list$iv
        //   876: aload           first$iv
        //   878: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   883: aload           second$iv
        //   885: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   890: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   893: astore          25
        //   895: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   898: astore          26
        //   900: astore          30
        //   902: iconst_0       
        //   903: istore          $i$a$-zip-JavaTypeEnhancement$enhanceInflexible$enhancedType$1
        //   905: aload           enhanced
        //   907: dup            
        //   908: ifnonnull       914
        //   911: pop            
        //   912: aload           original
        //   914: aload           30
        //   916: swap           
        //   917: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   920: pop            
        //   921: goto            854
        //   924: aload           list$iv
        //   926: checkcast       Ljava/util/List;
        //   929: astore          30
        //   931: aload           28
        //   933: aload           29
        //   935: aload           30
        //   937: aload           enhancedNullability
        //   939: dup            
        //   940: ifnull          949
        //   943: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   946: goto            954
        //   949: pop            
        //   950: aload_1         /* $this$enhanceInflexible */
        //   951: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   954: aconst_null    
        //   955: bipush          16
        //   957: aconst_null    
        //   958: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   961: astore          enhancedType
        //   963: aload           effectiveQualifiers
        //   965: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.getDefinitelyNotNull:()Z
        //   968: ifeq            980
        //   971: aload_0         /* this */
        //   972: aload           enhancedType
        //   974: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement.notNullTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   977: goto            982
        //   980: aload           enhancedType
        //   982: astore          enhancement
        //   984: aload           enhancedNullability
        //   986: ifnull          1001
        //   989: aload           effectiveQualifiers
        //   991: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.isNullabilityQualifierForWarning:()Z
        //   994: ifeq            1001
        //   997: iconst_1       
        //   998: goto            1002
        //  1001: iconst_0       
        //  1002: istore          nullabilityForWarning
        //  1004: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult;
        //  1007: dup            
        //  1008: aload           enhancement
        //  1010: iload           subtreeSize
        //  1012: iload           nullabilityForWarning
        //  1014: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;IZ)V
        //  1017: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/Integer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;>;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeComponentPosition;ZZ)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeEnhancement$SimpleResult;
        //    StackMapTable: 00 29 FF 00 11 00 08 07 00 02 07 00 95 07 00 AB 01 07 00 55 00 01 01 00 00 03 40 01 FF 00 1D 00 09 07 00 02 07 00 95 07 00 AB 01 07 00 55 00 01 00 01 00 00 58 07 00 E3 FF 00 33 00 0D 07 00 02 07 00 95 07 00 AB 01 00 00 01 00 01 00 07 00 EF 07 00 E3 07 00 FE 00 01 07 00 04 44 07 00 DD FF 00 54 00 16 07 00 02 07 00 95 07 00 AB 01 00 00 01 00 01 00 07 00 EF 07 00 E3 07 00 FE 07 00 DD 01 00 00 00 00 07 01 1F 07 01 1F 07 01 0E 00 00 FF 00 44 00 1D 07 00 02 07 00 95 07 00 AB 01 00 00 01 00 01 00 07 00 EF 07 00 E3 07 00 FE 07 00 DD 01 00 00 00 00 07 01 1F 07 01 1F 07 01 0E 07 01 28 07 01 2A 00 00 00 00 07 01 0E 00 00 1F FB 00 4F 48 07 00 0F 2F FF 00 32 00 1D 07 00 02 07 00 95 07 00 AB 01 00 00 01 00 01 00 07 00 EF 07 00 E3 07 00 FE 07 00 DD 01 00 00 00 00 07 01 1F 07 01 1F 07 01 0E 07 01 28 00 00 00 00 00 07 01 0E 00 00 FF 00 0C 00 1D 07 00 02 07 00 95 07 00 AB 01 00 00 01 00 01 00 07 00 EF 07 00 E3 07 00 FE 07 00 DD 01 00 00 00 00 07 01 1F 07 01 1F 07 01 0E 00 00 00 00 00 00 07 01 0E 00 00 40 07 01 2A FF 00 0A 00 16 07 00 02 07 00 95 00 01 00 00 00 00 00 00 07 00 EF 07 00 E3 07 00 FE 07 00 DD 01 00 00 00 00 00 00 07 01 0E 00 00 FF 00 39 00 12 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 07 00 E3 07 00 FE 07 00 DD 00 07 00 D1 01 07 01 00 00 00 FF 00 08 00 14 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 07 00 E3 07 00 FE 07 00 DD 00 07 00 D1 01 00 00 07 01 1F 00 00 25 40 01 F8 00 06 40 01 0E FF 00 29 00 1E 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 07 00 DD 00 07 00 D1 01 00 07 01 6D 07 01 6F 00 00 00 00 00 00 00 00 07 01 6D 01 00 00 40 01 FF 00 0F 00 13 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 07 00 DD 00 07 00 D1 01 00 07 01 6D 00 02 07 01 6D 01 FF 00 00 00 13 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 07 00 DD 00 07 00 D1 01 00 07 01 6D 00 03 07 01 6D 01 07 01 6F FF 00 1C 00 1E 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 07 00 DD 00 07 00 D1 01 00 07 01 6D 07 01 63 00 00 00 00 00 00 00 00 07 01 6D 01 00 00 40 01 FF 00 0F 00 13 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 07 00 DD 00 07 00 D1 01 00 07 01 6D 00 02 07 01 6D 01 FF 00 00 00 13 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 07 00 DD 00 07 00 D1 01 00 07 01 6D 00 03 07 01 6D 01 07 01 63 FF 00 54 00 1E 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 00 00 00 01 00 00 00 00 00 07 01 1F 07 01 1F 07 01 0E 00 00 00 07 01 82 07 00 DD 00 00 FF 00 3B 00 1F 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 00 00 00 01 00 00 00 00 00 07 01 1F 07 01 1F 07 01 0E 00 00 00 07 01 82 07 00 DD 07 01 0E 00 01 07 01 2A FF 00 09 00 1E 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 00 00 00 01 00 00 00 00 00 00 00 07 01 0E 00 00 00 07 01 82 07 00 DD 00 00 FF 00 18 00 11 07 00 02 07 00 95 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 00 00 00 01 00 04 07 01 82 07 00 DD 07 00 D1 07 00 FE FF 00 04 00 11 07 00 02 00 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 00 00 00 01 00 04 07 01 82 07 00 DD 07 00 D1 01 FF 00 19 00 13 00 00 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 00 00 00 01 00 07 00 95 00 00 FF 00 01 00 11 00 00 00 00 00 00 00 00 00 00 07 00 EF 00 07 00 FE 00 00 00 01 00 01 07 00 95 FF 00 12 00 14 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 00 07 00 95 00 00 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static /* synthetic */ SimpleResult enhanceInflexible$default(final JavaTypeEnhancement javaTypeEnhancement, final SimpleType $this$enhanceInflexible, final Function1 qualifiers, final int index, final TypeComponentPosition position, boolean isBoundOfRawType, boolean isSuperTypesEnhancement, final int n, final Object o) {
        if ((n & 0x8) != 0x0) {
            isBoundOfRawType = false;
        }
        if ((n & 0x10) != 0x0) {
            isSuperTypesEnhancement = false;
        }
        return javaTypeEnhancement.enhanceInflexible($this$enhanceInflexible, qualifiers, index, position, isBoundOfRawType, isSuperTypesEnhancement);
    }
    
    private final SimpleType notNullTypeParameter(final SimpleType enhancedType) {
        return this.javaResolverSettings.getCorrectNullabilityForNotNullTypeParameter() ? SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull(enhancedType, true) : new NotNullTypeParameterImpl(enhancedType);
    }
    
    private static final class Result
    {
        @Nullable
        private final KotlinType type;
        private final int subtreeSize;
        
        public Result(@Nullable final KotlinType type, final int subtreeSize) {
            this.type = type;
            this.subtreeSize = subtreeSize;
        }
        
        @Nullable
        public final KotlinType getType() {
            return this.type;
        }
        
        public final int getSubtreeSize() {
            return this.subtreeSize;
        }
    }
    
    private static final class SimpleResult
    {
        @Nullable
        private final SimpleType type;
        private final int subtreeSize;
        private final boolean forWarnings;
        
        public SimpleResult(@Nullable final SimpleType type, final int subtreeSize, final boolean forWarnings) {
            this.type = type;
            this.subtreeSize = subtreeSize;
            this.forWarnings = forWarnings;
        }
        
        @Nullable
        public final SimpleType getType() {
            return this.type;
        }
        
        public final int getSubtreeSize() {
            return this.subtreeSize;
        }
        
        public final boolean getForWarnings() {
            return this.forWarnings;
        }
    }
}
