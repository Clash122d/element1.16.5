// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import java.util.Comparator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;

@SourceDebugExtension({ "SMAP\nIntersectionTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 5 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt$transformComponents$1\n*L\n1#1,120:1\n1#2:121\n1053#3:122\n1557#3:129\n1628#3,2:130\n1630#3:139\n98#4,6:123\n104#4:132\n105#4,5:134\n112#4,7:140\n99#5:133\n*S KotlinDebug\n*F\n+ 1 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructor\n*L\n66#1:122\n89#1:129\n89#1:130,2\n89#1:139\n89#1:123,6\n89#1:132\n89#1:134,5\n89#1:140,7\n89#1:133\n*E\n" })
public final class IntersectionTypeConstructor implements TypeConstructor, IntersectionTypeConstructorMarker
{
    @Nullable
    private KotlinType alternative;
    @NotNull
    private final LinkedHashSet<KotlinType> intersectedTypes;
    private final int hashCode;
    
    public IntersectionTypeConstructor(@NotNull final Collection<? extends KotlinType> typesToIntersect) {
        Intrinsics.checkNotNullParameter(typesToIntersect, "typesToIntersect");
        final boolean b = !typesToIntersect.isEmpty();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)"Attempt to create an empty intersection");
        }
        this.intersectedTypes = new LinkedHashSet<KotlinType>(typesToIntersect);
        this.hashCode = this.intersectedTypes.hashCode();
    }
    
    private IntersectionTypeConstructor(final Collection<? extends KotlinType> typesToIntersect, final KotlinType alternative) {
        this(typesToIntersect);
        this.alternative = alternative;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes() {
        return this.intersectedTypes;
    }
    
    @NotNull
    public final MemberScope createScopeForKotlinType() {
        return TypeIntersectionScope.Companion.create("member scope for intersection type", this.intersectedTypes);
    }
    
    @Override
    public boolean isDenotable() {
        return false;
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getDeclarationDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        final KotlinBuiltIns builtIns = this.intersectedTypes.iterator().next().getConstructor().getBuiltIns();
        Intrinsics.checkNotNullExpressionValue(builtIns, "getBuiltIns(...)");
        return builtIns;
    }
    
    @NotNull
    @Override
    public String toString() {
        return makeDebugNameForIntersectionType$default(this, null, 1, null);
    }
    
    @NotNull
    public final String makeDebugNameForIntersectionType(@NotNull final Function1<? super KotlinType, ?> getProperTypeRelatedToStringify) {
        Intrinsics.checkNotNullParameter(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        final Iterable $this$sortedBy$iv = this.intersectedTypes;
        final int $i$f$sortedBy = 0;
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sortedWith((Iterable<?>)$this$sortedBy$iv, (Comparator<? super Object>)new Comparator<Object>(getProperTypeRelatedToStringify) {
            @Override
            public final int compare(final T a, final T b) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
                //     4: astore_3        /* it */
                //     5: iconst_0       
                //     6: istore          $i$a$-sortedBy-IntersectionTypeConstructor$makeDebugNameForIntersectionType$2
                //     8: aload_0         /* this */
                //     9: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor$makeDebugNameForIntersectionType$$inlined$sortedBy$1.$getProperTypeRelatedToStringify$inlined:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
                //    12: aload_3         /* it */
                //    13: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
                //    16: aload_3         /* it */
                //    17: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
                //    22: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
                //    25: checkcast       Ljava/lang/Comparable;
                //    28: aload_2         /* b */
                //    29: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
                //    32: astore_3       
                //    33: astore          5
                //    35: iconst_0       
                //    36: istore          $i$a$-sortedBy-IntersectionTypeConstructor$makeDebugNameForIntersectionType$2
                //    38: aload_0         /* this */
                //    39: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor$makeDebugNameForIntersectionType$$inlined$sortedBy$1.$getProperTypeRelatedToStringify$inlined:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
                //    42: aload_3         /* it */
                //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
                //    46: aload_3         /* it */
                //    47: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
                //    52: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
                //    55: aload           5
                //    57: swap           
                //    58: checkcast       Ljava/lang/Comparable;
                //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/comparisons/ComparisonsKt.compareValues:(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
                //    64: ireturn        
                //    Signature:
                //  (TT;TT;)I
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        }), " & ", "{", "}", 0, null, new IntersectionTypeConstructor$$Lambda$0(getProperTypeRelatedToStringify), 24, null);
    }
    
    public static /* synthetic */ String makeDebugNameForIntersectionType$default(final IntersectionTypeConstructor intersectionTypeConstructor, Function1 instance, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            instance = IntersectionTypeConstructor$$Lambda$1.INSTANCE;
        }
        return intersectionTypeConstructor.makeDebugNameForIntersectionType(instance);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof IntersectionTypeConstructor && Intrinsics.areEqual(this.intersectedTypes, ((IntersectionTypeConstructor)other).intersectedTypes));
    }
    
    @NotNull
    public final SimpleType createType() {
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(TypeAttributes.Companion.getEmpty(), this, CollectionsKt__CollectionsKt.emptyList(), false, this.createScopeForKotlinType(), new IntersectionTypeConstructor$$Lambda$2(this));
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @NotNull
    @Override
    public IntersectionTypeConstructor refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2        /* $this$transformComponents_u24default$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$transformComponents */
        //    10: iconst_0       
        //    11: istore          changed$iv
        //    13: aload_2         /* $this$transformComponents_u24default$iv */
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    17: checkcast       Ljava/lang/Iterable;
        //    20: astore          $this$map$iv$iv
        //    22: iconst_0       
        //    23: istore          $i$f$map
        //    25: aload           $this$map$iv$iv
        //    27: astore          7
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: aload           $this$map$iv$iv
        //    35: bipush          10
        //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    40: invokespecial   java/util/ArrayList.<init>:(I)V
        //    43: checkcast       Ljava/util/Collection;
        //    46: astore          destination$iv$iv$iv
        //    48: iconst_0       
        //    49: istore          $i$f$mapTo
        //    51: aload           $this$mapTo$iv$iv$iv
        //    53: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    58: astore          10
        //    60: aload           10
        //    62: invokeinterface java/util/Iterator.hasNext:()Z
        //    67: ifeq            142
        //    70: aload           10
        //    72: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    77: astore          item$iv$iv$iv
        //    79: aload           destination$iv$iv$iv
        //    81: aload           item$iv$iv$iv
        //    83: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    86: astore          12
        //    88: astore          13
        //    90: iconst_0       
        //    91: istore          $i$a$-map-IntersectionTypeConstructorKt$transformComponents$newSupertypes$1$iv
        //    93: aload           it$iv
        //    95: astore          15
        //    97: iconst_0       
        //    98: istore          $i$a$-transformComponents-IntersectionTypeConstructorKt$transformComponents$1
        //   100: aload           15
        //   102: astore          it
        //   104: iconst_1       
        //   105: ifeq            127
        //   108: iconst_1       
        //   109: istore          changed$iv
        //   111: aload           it$iv
        //   113: astore          it
        //   115: iconst_0       
        //   116: istore          $i$a$-transformComponents$default-IntersectionTypeConstructor$refine$1
        //   118: aload           it
        //   120: aload_1         /* kotlinTypeRefiner */
        //   121: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.refine:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   124: goto            129
        //   127: aload           it$iv
        //   129: nop            
        //   130: aload           13
        //   132: swap           
        //   133: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   138: pop            
        //   139: goto            60
        //   142: aload           destination$iv$iv$iv
        //   144: checkcast       Ljava/util/List;
        //   147: nop            
        //   148: astore          newSupertypes$iv
        //   150: iload           changed$iv
        //   152: ifne            159
        //   155: aconst_null    
        //   156: goto            229
        //   159: aload_2         /* $this$transformComponents_u24default$iv */
        //   160: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getAlternativeType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   163: dup            
        //   164: ifnull          208
        //   167: astore          alternative$iv
        //   169: iconst_0       
        //   170: istore          $i$a$-let-IntersectionTypeConstructorKt$transformComponents$updatedAlternative$1$iv
        //   172: aload           alternative$iv
        //   174: astore          15
        //   176: iconst_0       
        //   177: istore          $i$a$-transformComponents-IntersectionTypeConstructorKt$transformComponents$1
        //   179: aload           15
        //   181: astore          it
        //   183: iconst_1       
        //   184: ifeq            203
        //   187: aload           alternative$iv
        //   189: astore          it
        //   191: iconst_0       
        //   192: istore          $i$a$-transformComponents$default-IntersectionTypeConstructor$refine$1
        //   194: aload           it
        //   196: aload_1         /* kotlinTypeRefiner */
        //   197: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.refine:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   200: goto            205
        //   203: aload           alternative$iv
        //   205: goto            210
        //   208: pop            
        //   209: aconst_null    
        //   210: astore          updatedAlternative$iv
        //   212: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   215: dup            
        //   216: aload           newSupertypes$iv
        //   218: checkcast       Ljava/util/Collection;
        //   221: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   224: aload           updatedAlternative$iv
        //   226: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.setAlternative:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   229: dup            
        //   230: ifnonnull       235
        //   233: pop            
        //   234: aload_0         /* this */
        //   235: areturn        
        //    StackMapTable: 00 0B FF 00 3C 00 0B 07 00 02 07 00 E8 07 00 02 00 01 00 00 00 07 00 2E 00 07 00 74 00 00 FE 00 42 00 07 00 7A 07 00 2E FF 00 01 00 0E 07 00 02 07 00 E8 07 00 02 00 01 00 00 00 07 00 2E 00 07 00 74 00 00 07 00 2E 00 01 07 00 7A FF 00 0C 00 09 07 00 02 07 00 E8 07 00 02 00 01 00 00 00 07 00 2E 00 00 FF 00 10 00 12 07 00 02 07 00 E8 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 F3 00 00 FF 00 2B 00 12 07 00 02 00 00 00 00 00 00 00 07 00 7A 00 00 00 00 00 00 00 00 07 00 F3 00 00 FF 00 01 00 12 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 F3 00 01 07 00 7A 42 07 00 7A 41 07 00 7A FF 00 12 00 01 07 00 02 00 01 07 00 02 FF 00 05 00 00 00 01 07 00 02
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final IntersectionTypeConstructor setAlternative(@Nullable final KotlinType alternative) {
        return new IntersectionTypeConstructor(this.intersectedTypes, alternative);
    }
    
    @Nullable
    public final KotlinType getAlternativeType() {
        return this.alternative;
    }
    
    private static final String makeDebugNameForIntersectionType$lambda$1(final KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }
    
    private static final CharSequence makeDebugNameForIntersectionType$lambda$3(final Function1 $getProperTypeRelatedToStringify, final KotlinType it) {
        Intrinsics.checkNotNullParameter($getProperTypeRelatedToStringify, "$getProperTypeRelatedToStringify");
        Intrinsics.checkNotNull(it);
        return $getProperTypeRelatedToStringify.invoke(it).toString();
    }
    
    private static final SimpleType createType$lambda$4(final IntersectionTypeConstructor this$0, final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this$0.refine(kotlinTypeRefiner).createType();
    }
}
