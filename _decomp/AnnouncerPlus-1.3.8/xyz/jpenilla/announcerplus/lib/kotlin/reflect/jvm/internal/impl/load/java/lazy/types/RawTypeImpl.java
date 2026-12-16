// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.RawType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleType;

@SourceDebugExtension({ "SMAP\nRawType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1734#2,3:99\n1557#2:102\n1628#2,3:103\n*S KotlinDebug\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n*L\n80#1:99,3\n61#1:102\n61#1:103,3\n*E\n" })
public final class RawTypeImpl extends FlexibleType implements RawType
{
    private RawTypeImpl(final SimpleType lowerBound, final SimpleType upperBound, final boolean disableAssertion) {
        super(lowerBound, upperBound);
        if (!disableAssertion) {
            final boolean subtype = KotlinTypeChecker.DEFAULT.isSubtypeOf(lowerBound, upperBound);
            if (_Assertions.ENABLED && !subtype) {
                final int n = 0;
                throw new AssertionError((Object)("Lower bound " + lowerBound + " of a flexible type must be a subtype of the upper bound " + upperBound));
            }
        }
    }
    
    public RawTypeImpl(@NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        this(lowerBound, upperBound, false);
    }
    
    @NotNull
    @Override
    public SimpleType getDelegate() {
        return this.getLowerBound();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        final ClassifierDescriptor declarationDescriptor = this.getConstructor().getDeclarationDescriptor();
        final ClassDescriptor classDescriptor2 = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
        if (classDescriptor2 == null) {
            throw new IllegalStateException(("Incorrect classifier: " + this.getConstructor().getDeclarationDescriptor()).toString());
        }
        final ClassDescriptor classDescriptor = classDescriptor2;
        final MemberScope memberScope = classDescriptor.getMemberScope(new RawSubstitution(null, 1, null));
        Intrinsics.checkNotNullExpressionValue(memberScope, "getMemberScope(...)");
        return memberScope;
    }
    
    @NotNull
    @Override
    public RawTypeImpl replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new RawTypeImpl(this.getLowerBound().replaceAttributes(newAttributes), this.getUpperBound().replaceAttributes(newAttributes));
    }
    
    @NotNull
    @Override
    public RawTypeImpl makeNullableAsSpecified(final boolean newNullability) {
        return new RawTypeImpl(this.getLowerBound().makeNullableAsSpecified(newNullability), this.getUpperBound().makeNullableAsSpecified(newNullability));
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DescriptorRenderer renderer, @NotNull final DescriptorRendererOptions options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        final String lowerRendered = renderer.renderType(this.getLowerBound());
        final String upperRendered = renderer.renderType(this.getUpperBound());
        if (options.getDebugMode()) {
            return "raw (" + lowerRendered + ".." + upperRendered + ')';
        }
        if (this.getUpperBound().getArguments().isEmpty()) {
            return renderer.renderFlexibleType(lowerRendered, upperRendered, TypeUtilsKt.getBuiltIns(this));
        }
        final List lowerArgs = render$renderArguments(renderer, this.getLowerBound());
        final List upperArgs = render$renderArguments(renderer, this.getUpperBound());
        final String newArgs = CollectionsKt___CollectionsKt.joinToString$default(lowerArgs, ", ", null, null, 0, null, RawTypeImpl$$Lambda$0.INSTANCE, 30, null);
        final Iterable $this$all$iv = CollectionsKt___CollectionsKt.zip((Iterable<?>)lowerArgs, (Iterable<?>)upperArgs);
        final int $i$f$all = 0;
        boolean b = false;
        Label_0273: {
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$all$iv) {
                    final Pair it = (Pair)element$iv;
                    final int n = 0;
                    if (!render$onlyOutDiffers(it.getFirst(), it.getSecond())) {
                        b = false;
                        break Label_0273;
                    }
                }
                b = true;
            }
        }
        final String newUpper = b ? render$replaceArgs(upperRendered, newArgs) : upperRendered;
        final String newLower = render$replaceArgs(lowerRendered, newArgs);
        if (Intrinsics.areEqual(newLower, newUpper)) {
            return newLower;
        }
        return renderer.renderFlexibleType(newLower, newUpper, TypeUtilsKt.getBuiltIns(this));
    }
    
    @NotNull
    @Override
    public FlexibleType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final KotlinType refineType = kotlinTypeRefiner.refineType(this.getLowerBound());
        Intrinsics.checkNotNull(refineType, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        final SimpleType lowerBound = (SimpleType)refineType;
        final KotlinType refineType2 = kotlinTypeRefiner.refineType(this.getUpperBound());
        Intrinsics.checkNotNull(refineType2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawTypeImpl(lowerBound, (SimpleType)refineType2, true);
    }
    
    private static final boolean render$onlyOutDiffers(final String first, final String second) {
        return Intrinsics.areEqual(first, StringsKt__StringsKt.removePrefix(second, "out ")) || Intrinsics.areEqual(second, "*");
    }
    
    private static final List<String> render$renderArguments(final DescriptorRenderer $renderer, final KotlinType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_2        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$map */
        //    10: aload_2         /* $this$map$iv */
        //    11: astore          4
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload_2         /* $this$map$iv */
        //    18: bipush          10
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    23: invokespecial   java/util/ArrayList.<init>:(I)V
        //    26: checkcast       Ljava/util/Collection;
        //    29: astore          destination$iv$iv
        //    31: iconst_0       
        //    32: istore          $i$f$mapTo
        //    34: aload           $this$mapTo$iv$iv
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          7
        //    43: aload           7
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            94
        //    53: aload           7
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          item$iv$iv
        //    62: aload           destination$iv$iv
        //    64: aload           item$iv$iv
        //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    69: astore          9
        //    71: astore          11
        //    73: iconst_0       
        //    74: istore          $i$a$-map-RawTypeImpl$render$renderArguments$1
        //    76: aload_0         /* $renderer */
        //    77: aload           it
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer.renderTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;)Ljava/lang/String;
        //    82: aload           11
        //    84: swap           
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: goto            43
        //    94: aload           destination$iv$iv
        //    96: checkcast       Ljava/util/List;
        //    99: nop            
        //   100: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 2B 00 08 07 00 97 00 00 00 00 07 00 D9 00 07 00 E0 00 00 FF 00 32 00 06 00 00 00 00 00 07 00 D9 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final String render$replaceArgs(final String $this$render_u24replaceArgs, final String newArgs) {
        if (!StringsKt__StringsKt.contains$default($this$render_u24replaceArgs, '<', false, 2, null)) {
            return $this$render_u24replaceArgs;
        }
        return StringsKt__StringsKt.substringBefore$default($this$render_u24replaceArgs, '<', null, 2, null) + '<' + newArgs + '>' + StringsKt__StringsKt.substringAfterLast$default($this$render_u24replaceArgs, '>', null, 2, null);
    }
    
    private static final CharSequence render$lambda$2(final String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "(raw) " + it;
    }
}
