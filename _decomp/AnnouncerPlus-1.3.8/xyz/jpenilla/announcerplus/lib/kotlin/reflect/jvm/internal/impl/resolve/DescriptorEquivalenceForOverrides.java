// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;

public final class DescriptorEquivalenceForOverrides
{
    @NotNull
    public static final DescriptorEquivalenceForOverrides INSTANCE;
    
    private DescriptorEquivalenceForOverrides() {
    }
    
    public final boolean areEquivalent(@Nullable final DeclarationDescriptor a, @Nullable final DeclarationDescriptor b, final boolean allowCopiesFromTheSameDeclaration, final boolean distinguishExpectsAndNonExpects) {
        return (a instanceof ClassDescriptor && b instanceof ClassDescriptor) ? this.areClassesEquivalent((ClassDescriptor)a, (ClassDescriptor)b) : ((a instanceof TypeParameterDescriptor && b instanceof TypeParameterDescriptor) ? areTypeParametersEquivalent$default(this, (TypeParameterDescriptor)a, (TypeParameterDescriptor)b, allowCopiesFromTheSameDeclaration, null, 8, null) : ((a instanceof CallableDescriptor && b instanceof CallableDescriptor) ? areCallableDescriptorsEquivalent$default(this, (CallableDescriptor)a, (CallableDescriptor)b, allowCopiesFromTheSameDeclaration, distinguishExpectsAndNonExpects, false, KotlinTypeRefiner.Default.INSTANCE, 16, null) : ((a instanceof PackageFragmentDescriptor && b instanceof PackageFragmentDescriptor) ? Intrinsics.areEqual(((PackageFragmentDescriptor)a).getFqName(), ((PackageFragmentDescriptor)b).getFqName()) : Intrinsics.areEqual(a, b))));
    }
    
    public static /* synthetic */ boolean areEquivalent$default(final DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, final DeclarationDescriptor a, final DeclarationDescriptor b, final boolean allowCopiesFromTheSameDeclaration, boolean distinguishExpectsAndNonExpects, final int n, final Object o) {
        if ((n & 0x8) != 0x0) {
            distinguishExpectsAndNonExpects = true;
        }
        return descriptorEquivalenceForOverrides.areEquivalent(a, b, allowCopiesFromTheSameDeclaration, distinguishExpectsAndNonExpects);
    }
    
    private final boolean areClassesEquivalent(final ClassDescriptor a, final ClassDescriptor b) {
        return Intrinsics.areEqual(a.getTypeConstructor(), b.getTypeConstructor());
    }
    
    @JvmOverloads
    public final boolean areTypeParametersEquivalent(@NotNull final TypeParameterDescriptor a, @NotNull final TypeParameterDescriptor b, final boolean allowCopiesFromTheSameDeclaration, @NotNull final Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> equivalentCallables) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(equivalentCallables, "equivalentCallables");
        return Intrinsics.areEqual(a, b) || (!Intrinsics.areEqual(a.getContainingDeclaration(), b.getContainingDeclaration()) && this.ownersEquivalent(a, b, equivalentCallables, allowCopiesFromTheSameDeclaration) && a.getIndex() == b.getIndex());
    }
    
    public static /* synthetic */ boolean areTypeParametersEquivalent$default(final DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, final TypeParameterDescriptor a, final TypeParameterDescriptor b, final boolean allowCopiesFromTheSameDeclaration, Function2 instance, final int n, final Object o) {
        if ((n & 0x8) != 0x0) {
            instance = DescriptorEquivalenceForOverrides$$Lambda$0.INSTANCE;
        }
        return descriptorEquivalenceForOverrides.areTypeParametersEquivalent(a, b, allowCopiesFromTheSameDeclaration, instance);
    }
    
    private final SourceElement singleSource(CallableDescriptor $this$singleSource) {
        DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides = this;
        while ($this$singleSource instanceof CallableMemberDescriptor && ((CallableMemberDescriptor)$this$singleSource).getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = ((CallableMemberDescriptor)$this$singleSource).getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
            final CallableMemberDescriptor callableMemberDescriptor = CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends CallableMemberDescriptor>)overriddenDescriptors);
            if (callableMemberDescriptor == null) {
                return null;
            }
            descriptorEquivalenceForOverrides = descriptorEquivalenceForOverrides;
            $this$singleSource = callableMemberDescriptor;
        }
        return $this$singleSource.getSource();
    }
    
    public final boolean areCallableDescriptorsEquivalent(@NotNull final CallableDescriptor a, @NotNull final CallableDescriptor b, final boolean allowCopiesFromTheSameDeclaration, final boolean distinguishExpectsAndNonExpects, final boolean ignoreReturnType, @NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        if (Intrinsics.areEqual(a, b)) {
            return true;
        }
        if (!Intrinsics.areEqual(a.getName(), b.getName())) {
            return false;
        }
        if (distinguishExpectsAndNonExpects && a instanceof MemberDescriptor && b instanceof MemberDescriptor && ((MemberDescriptor)a).isExpect() != ((MemberDescriptor)b).isExpect()) {
            return false;
        }
        if (Intrinsics.areEqual(a.getContainingDeclaration(), b.getContainingDeclaration())) {
            if (!allowCopiesFromTheSameDeclaration) {
                return false;
            }
            if (!Intrinsics.areEqual(this.singleSource(a), this.singleSource(b))) {
                return false;
            }
        }
        if (DescriptorUtils.isLocal(a) || DescriptorUtils.isLocal(b)) {
            return false;
        }
        if (!this.ownersEquivalent(a, b, DescriptorEquivalenceForOverrides$$Lambda$1.INSTANCE, allowCopiesFromTheSameDeclaration)) {
            return false;
        }
        final OverridingUtil create = OverridingUtil.create(kotlinTypeRefiner, (KotlinTypeChecker.TypeConstructorEquality)new DescriptorEquivalenceForOverrides$$Lambda$2(allowCopiesFromTheSameDeclaration, a, b));
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        final OverridingUtil overridingUtil = create;
        return overridingUtil.isOverridableBy(a, b, null, !ignoreReturnType).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && overridingUtil.isOverridableBy(b, a, null, !ignoreReturnType).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
    }
    
    public static /* synthetic */ boolean areCallableDescriptorsEquivalent$default(final DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, final CallableDescriptor a, final CallableDescriptor b, final boolean allowCopiesFromTheSameDeclaration, boolean distinguishExpectsAndNonExpects, boolean ignoreReturnType, final KotlinTypeRefiner kotlinTypeRefiner, final int n, final Object o) {
        if ((n & 0x8) != 0x0) {
            distinguishExpectsAndNonExpects = true;
        }
        if ((n & 0x10) != 0x0) {
            ignoreReturnType = false;
        }
        return descriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent(a, b, allowCopiesFromTheSameDeclaration, distinguishExpectsAndNonExpects, ignoreReturnType, kotlinTypeRefiner);
    }
    
    private final boolean ownersEquivalent(final DeclarationDescriptor a, final DeclarationDescriptor b, final Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> equivalentCallables, final boolean allowCopiesFromTheSameDeclaration) {
        final DeclarationDescriptor aOwner = a.getContainingDeclaration();
        final DeclarationDescriptor bOwner = b.getContainingDeclaration();
        return (aOwner instanceof CallableMemberDescriptor || bOwner instanceof CallableMemberDescriptor) ? equivalentCallables.invoke(aOwner, bOwner) : areEquivalent$default(this, aOwner, bOwner, allowCopiesFromTheSameDeclaration, false, 8, null);
    }
    
    @JvmOverloads
    public final boolean areTypeParametersEquivalent(@NotNull final TypeParameterDescriptor a, @NotNull final TypeParameterDescriptor b, final boolean allowCopiesFromTheSameDeclaration) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return areTypeParametersEquivalent$default(this, a, b, allowCopiesFromTheSameDeclaration, null, 8, null);
    }
    
    private static final boolean areTypeParametersEquivalent$lambda$0(final DeclarationDescriptor declarationDescriptor, final DeclarationDescriptor declarationDescriptor2) {
        return false;
    }
    
    private static final boolean areCallableDescriptorsEquivalent$lambda$1(final DeclarationDescriptor declarationDescriptor, final DeclarationDescriptor declarationDescriptor2) {
        return false;
    }
    
    private static final boolean areCallableDescriptorsEquivalent$lambda$3$lambda$2(final CallableDescriptor $a, final CallableDescriptor $b, final DeclarationDescriptor x, final DeclarationDescriptor y) {
        Intrinsics.checkNotNullParameter($a, "$a");
        Intrinsics.checkNotNullParameter($b, "$b");
        return Intrinsics.areEqual(x, $a) && Intrinsics.areEqual(y, $b);
    }
    
    private static final boolean areCallableDescriptorsEquivalent$lambda$3(final boolean $allowCopiesFromTheSameDeclaration, final CallableDescriptor $a, final CallableDescriptor $b, final TypeConstructor c1, final TypeConstructor c2) {
        Intrinsics.checkNotNullParameter($a, "$a");
        Intrinsics.checkNotNullParameter($b, "$b");
        Intrinsics.checkNotNullParameter(c1, "c1");
        Intrinsics.checkNotNullParameter(c2, "c2");
        if (Intrinsics.areEqual(c1, c2)) {
            return true;
        }
        final ClassifierDescriptor d1 = c1.getDeclarationDescriptor();
        final ClassifierDescriptor d2 = c2.getDeclarationDescriptor();
        return d1 instanceof TypeParameterDescriptor && d2 instanceof TypeParameterDescriptor && DescriptorEquivalenceForOverrides.INSTANCE.areTypeParametersEquivalent((TypeParameterDescriptor)d1, (TypeParameterDescriptor)d2, $allowCopiesFromTheSameDeclaration, new DescriptorEquivalenceForOverrides$$Lambda$3($a, $b));
    }
    
    static {
        INSTANCE = new DescriptorEquivalenceForOverrides();
    }
}
