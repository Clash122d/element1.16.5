// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin._Assertions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;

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
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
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
        return $supertypes;
    }
    
    private static final List _supertypes_delegate$lambda$1(final NewCapturedTypeConstructor this$0) {
        final Function0<? extends List<? extends UnwrappedType>> supertypesComputation = this$0.supertypesComputation;
        return (supertypesComputation != null) ? ((List)supertypesComputation.invoke()) : null;
    }
    
    private static final List initializeSupertypes$lambda$3(final List $supertypes) {
        return $supertypes;
    }
    
    private static final List refine$lambda$6$lambda$5(final NewCapturedTypeConstructor this$0, final KotlinTypeRefiner $kotlinTypeRefiner) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.getSupertypes:()Ljava/util/List;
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
        //    20: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //    66: checkcast       Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    69: astore          9
        //    71: astore          11
        //    73: iconst_0       
        //    74: istore          $i$a$-map-NewCapturedTypeConstructor$refine$1$1$1
        //    76: aload           it
        //    78: aload_1         /* $kotlinTypeRefiner */
        //    79: invokevirtual   kotlin/reflect/jvm/internal/impl/types/UnwrappedType.refine:(Lkotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    82: aload           11
        //    84: swap           
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: goto            43
        //    94: aload           destination$iv$iv
        //    96: checkcast       Ljava/util/List;
        //    99: nop            
        //   100: areturn        
        //    StackMapTable: 00 02 FF 00 2B 00 08 00 07 00 F6 00 00 00 07 00 F0 00 07 00 F8 00 00 FF 00 32 00 06 00 00 00 00 00 07 00 F0 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
