// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;

@SourceDebugExtension({ "SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1557#2:291\n1628#2,3:292\n*S KotlinDebug\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeConstructor\n*L\n271#1:291\n271#1:292,3\n*E\n" })
public final class NewCapturedTypeConstructor implements CapturedTypeConstructor
{
    @NotNull
    private final TypeProjection projection;
    @Nullable
    private Function0<? extends List<? extends UnwrappedType>> supertypesComputation;
    @Nullable
    private final NewCapturedTypeConstructor original;
    @Nullable
    private final TypeParameterDescriptor typeParameter;
    @NotNull
    private final Lazy _supertypes$delegate;
    
    public NewCapturedTypeConstructor(@NotNull final TypeProjection projection, @Nullable final Function0<? extends List<? extends UnwrappedType>> supertypesComputation, @Nullable final NewCapturedTypeConstructor original, @Nullable final TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.projection = projection;
        this.supertypesComputation = supertypesComputation;
        this.original = original;
        this.typeParameter = typeParameter;
        this._supertypes$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new NewCapturedTypeConstructor$$Lambda$0(this));
    }
    
    @NotNull
    @Override
    public TypeProjection getProjection() {
        return this.projection;
    }
    
    public NewCapturedTypeConstructor(@NotNull final TypeProjection projection, @NotNull final List<? extends UnwrappedType> supertypes, @Nullable final NewCapturedTypeConstructor original) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        this(projection, new NewCapturedTypeConstructor$$Lambda$1(supertypes), original, null, 8, null);
    }
    
    private final List<UnwrappedType> get_supertypes() {
        return this._supertypes$delegate.getValue();
    }
    
    public final void initializeSupertypes(@NotNull final List<? extends UnwrappedType> supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        final boolean b = this.supertypesComputation == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Already initialized! oldValue = " + this.supertypesComputation + ", newValue = " + supertypes));
        }
        this.supertypesComputation = new NewCapturedTypeConstructor$$Lambda$2(supertypes);
    }
    
    @NotNull
    @Override
    public List<UnwrappedType> getSupertypes() {
        Object o;
        if ((o = this.get_supertypes()) == null) {
            o = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<UnwrappedType>)o;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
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
        final KotlinType type = this.getProjection().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return TypeUtilsKt.getBuiltIns(type);
    }
    
    @NotNull
    @Override
    public NewCapturedTypeConstructor refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        TypeProjection refine;
        final TypeProjection value = refine = this.getProjection().refine(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(value, "refine(...)");
        NewCapturedTypeConstructor$$Lambda$3 supertypesComputation;
        if (this.supertypesComputation != null) {
            final TypeProjection typeProjection = value;
            final int n = 0;
            supertypesComputation = new NewCapturedTypeConstructor$$Lambda$3(this, kotlinTypeRefiner);
            refine = typeProjection;
        }
        else {
            supertypesComputation = null;
        }
        NewCapturedTypeConstructor original;
        if ((original = this.original) == null) {
            original = this;
        }
        return new NewCapturedTypeConstructor(refine, supertypesComputation, original, this.typeParameter);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(this.getClass(), (other != null) ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        final NewCapturedTypeConstructor newCapturedTypeConstructor = (NewCapturedTypeConstructor)other;
        NewCapturedTypeConstructor original;
        if ((original = this.original) == null) {
            original = this;
        }
        Object original2;
        if ((original2 = ((NewCapturedTypeConstructor)other).original) == null) {
            original2 = other;
        }
        return original == original2;
    }
    
    @Override
    public int hashCode() {
        final NewCapturedTypeConstructor original = this.original;
        return (original != null) ? original.hashCode() : super.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CapturedType(" + this.getProjection() + ')';
    }
    
    private static final List _init_$lambda$0(final List $supertypes) {
        Intrinsics.checkNotNullParameter($supertypes, "$supertypes");
        return $supertypes;
    }
    
    private static final List _supertypes_delegate$lambda$1(final NewCapturedTypeConstructor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final Function0<? extends List<? extends UnwrappedType>> supertypesComputation = this$0.supertypesComputation;
        return (supertypesComputation != null) ? ((List)supertypesComputation.invoke()) : null;
    }
    
    private static final List initializeSupertypes$lambda$3(final List $supertypes) {
        Intrinsics.checkNotNullParameter($supertypes, "$supertypes");
        return $supertypes;
    }
    
    private static final List refine$lambda$6$lambda$5(final NewCapturedTypeConstructor this$0, final KotlinTypeRefiner $kotlinTypeRefiner) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "this$0"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* $kotlinTypeRefiner */
        //     7: ldc             "$kotlinTypeRefiner"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this$0 */
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.getSupertypes:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_2        /* $this$map$iv */
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$map */
        //    22: aload_2         /* $this$map$iv */
        //    23: astore          4
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: aload_2         /* $this$map$iv */
        //    30: bipush          10
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    35: invokespecial   java/util/ArrayList.<init>:(I)V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$mapTo
        //    46: aload           $this$mapTo$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          7
        //    55: aload           7
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            106
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          item$iv$iv
        //    74: aload           destination$iv$iv
        //    76: aload           item$iv$iv
        //    78: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    81: astore          9
        //    83: astore          11
        //    85: iconst_0       
        //    86: istore          $i$a$-map-NewCapturedTypeConstructor$refine$1$1$1
        //    88: aload           it
        //    90: aload_1         /* $kotlinTypeRefiner */
        //    91: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType.refine:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    94: aload           11
        //    96: swap           
        //    97: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   102: pop            
        //   103: goto            55
        //   106: aload           destination$iv$iv
        //   108: checkcast       Ljava/util/List;
        //   111: nop            
        //   112: areturn        
        //    StackMapTable: 00 02 FF 00 37 00 08 00 07 00 FB 00 00 00 07 00 F5 00 07 00 FD 00 00 FF 00 32 00 06 00 00 00 00 00 07 00 F5 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
