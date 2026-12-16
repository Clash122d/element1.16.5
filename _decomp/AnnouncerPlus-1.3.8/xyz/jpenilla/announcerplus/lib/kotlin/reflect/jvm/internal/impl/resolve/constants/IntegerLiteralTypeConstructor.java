// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import java.util.Iterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

@SourceDebugExtension({ "SMAP\nIntegerLiteralTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1734#2,3:182\n1755#2,3:185\n*S KotlinDebug\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor\n*L\n132#1:182,3\n176#1:185,3\n*E\n" })
public final class IntegerLiteralTypeConstructor implements TypeConstructor
{
    @NotNull
    public static final Companion Companion;
    private final long value;
    @NotNull
    private final ModuleDescriptor module;
    @NotNull
    private final Set<KotlinType> possibleTypes;
    @NotNull
    private final SimpleType type;
    @NotNull
    private final Lazy supertypes$delegate;
    
    @NotNull
    public final Set<KotlinType> getPossibleTypes() {
        return this.possibleTypes;
    }
    
    private IntegerLiteralTypeConstructor(final long value, final ModuleDescriptor module, final Set<? extends KotlinType> possibleTypes) {
        this.type = KotlinTypeFactory.integerLiteralType(TypeAttributes.Companion.getEmpty(), this, false);
        this.supertypes$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new IntegerLiteralTypeConstructor$$Lambda$0(this));
        this.value = value;
        this.module = module;
        this.possibleTypes = (Set<KotlinType>)possibleTypes;
    }
    
    private final boolean isContainsOnlyUnsignedTypes() {
        final Iterable $this$all$iv = PrimitiveTypeUtilKt.getAllSignedLiteralTypes(this.module);
        final int $i$f$all = 0;
        boolean b;
        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            b = true;
        }
        else {
            for (final Object element$iv : $this$all$iv) {
                final KotlinType it = (KotlinType)element$iv;
                final int n = 0;
                if (this.possibleTypes.contains(it)) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    private final List<KotlinType> getSupertypes() {
        return this.supertypes$delegate.getValue();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes() {
        return this.getSupertypes();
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
        return this.module.getBuiltIns();
    }
    
    @NotNull
    @Override
    public TypeConstructor refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "IntegerLiteralType" + this.valueToString();
    }
    
    private final String valueToString() {
        return '[' + CollectionsKt___CollectionsKt.joinToString$default(this.possibleTypes, ",", null, null, 0, null, IntegerLiteralTypeConstructor$$Lambda$1.INSTANCE, 30, null) + ']';
    }
    
    private static final List supertypes_delegate$lambda$2(final IntegerLiteralTypeConstructor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final SimpleType[] elements = { null };
        final int n = 0;
        final SimpleType defaultType = this$0.getBuiltIns().getComparable().getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        elements[n] = TypeSubstitutionKt.replace$default(defaultType, CollectionsKt__CollectionsJVMKt.listOf(new TypeProjectionImpl(Variance.IN_VARIANCE, this$0.type)), null, 2, null);
        final List result = CollectionsKt__CollectionsKt.mutableListOf(elements);
        if (!this$0.isContainsOnlyUnsignedTypes()) {
            result.add(this$0.getBuiltIns().getNumberType());
        }
        return result;
    }
    
    private static final CharSequence valueToString$lambda$4(final KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }
    
    public static final /* synthetic */ long access$getValue$p(final IntegerLiteralTypeConstructor $this) {
        return $this.value;
    }
    
    public static final /* synthetic */ ModuleDescriptor access$getModule$p(final IntegerLiteralTypeConstructor $this) {
        return $this.module;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nIntegerLiteralTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n2669#2,7:182\n*S KotlinDebug\n*F\n+ 1 IntegerLiteralTypeConstructor.kt\norg/jetbrains/kotlin/resolve/constants/IntegerLiteralTypeConstructor$Companion\n*L\n40#1:182,7\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final SimpleType findIntersectionType(@NotNull final Collection<? extends SimpleType> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return this.findCommonSuperTypeOrIntersectionType(types, Mode.INTERSECTION_TYPE);
        }
        
        private final SimpleType findCommonSuperTypeOrIntersectionType(final Collection<? extends SimpleType> types, final Mode mode) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokeinterface java/util/Collection.isEmpty:()Z
            //     6: ifeq            11
            //     9: aconst_null    
            //    10: areturn        
            //    11: aload_1         /* types */
            //    12: checkcast       Ljava/lang/Iterable;
            //    15: astore_3        /* $this$reduce$iv */
            //    16: iconst_0       
            //    17: istore          $i$f$reduce
            //    19: aload_3         /* $this$reduce$iv */
            //    20: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    25: astore          iterator$iv
            //    27: aload           iterator$iv
            //    29: invokeinterface java/util/Iterator.hasNext:()Z
            //    34: ifne            47
            //    37: new             Ljava/lang/UnsupportedOperationException;
            //    40: dup            
            //    41: ldc             "Empty collection can't be reduced."
            //    43: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
            //    46: athrow         
            //    47: aload           iterator$iv
            //    49: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    54: astore          accumulator$iv
            //    56: aload           iterator$iv
            //    58: invokeinterface java/util/Iterator.hasNext:()Z
            //    63: ifeq            104
            //    66: aload           accumulator$iv
            //    68: aload           iterator$iv
            //    70: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    75: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    78: astore          7
            //    80: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    83: astore          left
            //    85: iconst_0       
            //    86: istore          $i$a$-reduce-IntegerLiteralTypeConstructor$Companion$findCommonSuperTypeOrIntersectionType$1
            //    88: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion;
            //    91: aload           left
            //    93: aload           right
            //    95: aload_2         /* mode */
            //    96: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion.fold:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion$Mode;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    99: astore          accumulator$iv
            //   101: goto            56
            //   104: aload           accumulator$iv
            //   106: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   109: areturn        
            //    Signature:
            //  (Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion$Mode;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    StackMapTable: 00 04 FF 00 0B 00 03 00 07 00 34 07 00 0D 00 00 FF 00 23 00 06 00 00 07 00 0D 00 00 07 00 40 00 00 FC 00 08 07 00 04 FF 00 2F 00 07 00 00 00 00 00 00 07 00 04 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final SimpleType fold(final SimpleType left, final SimpleType right, final Mode mode) {
            if (left == null || right == null) {
                return null;
            }
            final TypeConstructor leftConstructor = left.getConstructor();
            final TypeConstructor rightConstructor = right.getConstructor();
            return (leftConstructor instanceof IntegerLiteralTypeConstructor && rightConstructor instanceof IntegerLiteralTypeConstructor) ? this.fold((IntegerLiteralTypeConstructor)leftConstructor, (IntegerLiteralTypeConstructor)rightConstructor, mode) : ((leftConstructor instanceof IntegerLiteralTypeConstructor) ? this.fold((IntegerLiteralTypeConstructor)leftConstructor, right) : ((rightConstructor instanceof IntegerLiteralTypeConstructor) ? this.fold((IntegerLiteralTypeConstructor)rightConstructor, left) : null));
        }
        
        private final SimpleType fold(final IntegerLiteralTypeConstructor left, final IntegerLiteralTypeConstructor right, final Mode mode) {
            final Set possibleTypes = switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
                case 1 -> CollectionsKt___CollectionsKt.intersect((Iterable<?>)left.getPossibleTypes(), (Iterable<?>)right.getPossibleTypes());
                case 2 -> CollectionsKt___CollectionsKt.union((Iterable<?>)left.getPossibleTypes(), (Iterable<?>)right.getPossibleTypes());
                default -> throw new NoWhenBranchMatchedException();
            };
            final IntegerLiteralTypeConstructor constructor = new IntegerLiteralTypeConstructor(IntegerLiteralTypeConstructor.access$getValue$p(left), IntegerLiteralTypeConstructor.access$getModule$p(left), possibleTypes, null);
            return KotlinTypeFactory.integerLiteralType(TypeAttributes.Companion.getEmpty(), constructor, false);
        }
        
        private final SimpleType fold(final IntegerLiteralTypeConstructor left, final SimpleType right) {
            return left.getPossibleTypes().contains(right) ? right : null;
        }
        
        private enum Mode
        {
            COMMON_SUPER_TYPE, 
            INTERSECTION_TYPE;
            
            private static final /* synthetic */ Mode[] $VALUES;
            
            static {
                $VALUES = $values();
                $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Mode.$VALUES);
            }
        }
    }
}
