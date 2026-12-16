// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import java.util.ServiceLoader;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.ListIterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Iterator;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import java.util.List;

public class OverridingUtil
{
    private static final List<ExternalOverridabilityCondition> EXTERNAL_CONDITIONS;
    public static final OverridingUtil DEFAULT;
    private static final KotlinTypeChecker.TypeConstructorEquality DEFAULT_TYPE_CONSTRUCTOR_EQUALITY;
    private final KotlinTypeRefiner kotlinTypeRefiner;
    private final KotlinTypePreparator kotlinTypePreparator;
    private final KotlinTypeChecker.TypeConstructorEquality equalityAxioms;
    private final Function2<KotlinType, KotlinType, Boolean> customSubtype;
    
    @NotNull
    public static OverridingUtil createWithTypeRefiner(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(0);
        }
        return new OverridingUtil(OverridingUtil.DEFAULT_TYPE_CONSTRUCTOR_EQUALITY, kotlinTypeRefiner, KotlinTypePreparator.Default.INSTANCE, null);
    }
    
    @NotNull
    public static OverridingUtil create(@NotNull final KotlinTypeRefiner kotlinTypeRefiner, @NotNull final KotlinTypeChecker.TypeConstructorEquality equalityAxioms) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(3);
        }
        if (equalityAxioms == null) {
            $$$reportNull$$$0(4);
        }
        return new OverridingUtil(equalityAxioms, kotlinTypeRefiner, KotlinTypePreparator.Default.INSTANCE, null);
    }
    
    private OverridingUtil(@NotNull final KotlinTypeChecker.TypeConstructorEquality axioms, @NotNull final KotlinTypeRefiner kotlinTypeRefiner, @NotNull final KotlinTypePreparator kotlinTypePreparator, @Nullable final Function2<KotlinType, KotlinType, Boolean> customSubtype) {
        if (axioms == null) {
            $$$reportNull$$$0(5);
        }
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(6);
        }
        if (kotlinTypePreparator == null) {
            $$$reportNull$$$0(7);
        }
        this.equalityAxioms = axioms;
        this.kotlinTypeRefiner = kotlinTypeRefiner;
        this.kotlinTypePreparator = kotlinTypePreparator;
        this.customSubtype = customSubtype;
    }
    
    @NotNull
    public static <D extends CallableDescriptor> Set<D> filterOutOverridden(@NotNull final Set<D> candidateSet) {
        if (candidateSet == null) {
            $$$reportNull$$$0(8);
        }
        final boolean allowDescriptorCopies = !candidateSet.isEmpty() && DescriptorUtilsKt.isTypeRefinementEnabled(DescriptorUtilsKt.getModule(candidateSet.iterator().next()));
        return filterOverrides(candidateSet, allowDescriptorCopies, null, new Function2<D, D, Pair<CallableDescriptor, CallableDescriptor>>() {
            @Override
            public Pair<CallableDescriptor, CallableDescriptor> invoke(final D a, final D b) {
                return new Pair<CallableDescriptor, CallableDescriptor>(a, b);
            }
        });
    }
    
    @NotNull
    public static <D> Set<D> filterOverrides(@NotNull final Set<D> candidateSet, final boolean allowDescriptorCopies, @Nullable final Function0<?> cancellationCallback, @NotNull final Function2<? super D, ? super D, Pair<CallableDescriptor, CallableDescriptor>> transformFirst) {
        if (candidateSet == null) {
            $$$reportNull$$$0(9);
        }
        if (transformFirst == null) {
            $$$reportNull$$$0(10);
        }
        if (candidateSet.size() <= 1) {
            if (candidateSet == null) {
                $$$reportNull$$$0(11);
            }
            return candidateSet;
        }
        final Set<D> result = new LinkedHashSet<D>();
    Label_0056:
        for (final D meD : candidateSet) {
            if (cancellationCallback != null) {
                cancellationCallback.invoke();
            }
            final Iterator<D> iterator = result.iterator();
            while (iterator.hasNext()) {
                final D otherD = iterator.next();
                final Pair<CallableDescriptor, CallableDescriptor> meAndOther = transformFirst.invoke((Object)meD, (Object)otherD);
                final CallableDescriptor me = meAndOther.component1();
                final CallableDescriptor other = meAndOther.component2();
                if (overrides(me, other, allowDescriptorCopies, true)) {
                    iterator.remove();
                }
                else {
                    if (overrides(other, me, allowDescriptorCopies, true)) {
                        continue Label_0056;
                    }
                    continue;
                }
            }
            result.add(meD);
        }
        assert !result.isEmpty() : "All candidates filtered out from " + candidateSet;
        final Set<D> set = result;
        if (set == null) {
            $$$reportNull$$$0(12);
        }
        return set;
    }
    
    public static <D extends CallableDescriptor> boolean overrides(@NotNull final D f, @NotNull final D g, final boolean allowDeclarationCopies, final boolean distinguishExpectsAndNonExpects) {
        if (f == null) {
            $$$reportNull$$$0(13);
        }
        if (g == null) {
            $$$reportNull$$$0(14);
        }
        if (!f.equals(g) && DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(f.getOriginal(), g.getOriginal(), allowDeclarationCopies, distinguishExpectsAndNonExpects)) {
            return true;
        }
        final CallableDescriptor originalG = g.getOriginal();
        for (final D overriddenFunction : DescriptorUtils.getAllOverriddenDescriptors(f)) {
            if (DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(originalG, overriddenFunction, allowDeclarationCopies, distinguishExpectsAndNonExpects)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public static Set<CallableMemberDescriptor> getOverriddenDeclarations(@NotNull final CallableMemberDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(15);
        }
        final Set<CallableMemberDescriptor> result = new LinkedHashSet<CallableMemberDescriptor>();
        collectOverriddenDeclarations(descriptor, result);
        final Set<CallableMemberDescriptor> set = result;
        if (set == null) {
            $$$reportNull$$$0(16);
        }
        return set;
    }
    
    private static void collectOverriddenDeclarations(@NotNull final CallableMemberDescriptor descriptor, @NotNull final Set<CallableMemberDescriptor> result) {
        if (descriptor == null) {
            $$$reportNull$$$0(17);
        }
        if (result == null) {
            $$$reportNull$$$0(18);
        }
        if (descriptor.getKind().isReal()) {
            result.add(descriptor);
        }
        else {
            if (descriptor.getOverriddenDescriptors().isEmpty()) {
                throw new IllegalStateException("No overridden descriptors found for (fake override) " + descriptor);
            }
            for (final CallableMemberDescriptor overridden : descriptor.getOverriddenDescriptors()) {
                collectOverriddenDeclarations(overridden, result);
            }
        }
    }
    
    @NotNull
    public OverrideCompatibilityInfo isOverridableBy(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(19);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(20);
        }
        final OverrideCompatibilityInfo overridableBy = this.isOverridableBy(superDescriptor, subDescriptor, subClassDescriptor, false);
        if (overridableBy == null) {
            $$$reportNull$$$0(21);
        }
        return overridableBy;
    }
    
    @NotNull
    public OverrideCompatibilityInfo isOverridableBy(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor, final boolean checkReturnType) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(22);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(23);
        }
        final OverrideCompatibilityInfo basicResult = this.isOverridableByWithoutExternalConditions(superDescriptor, subDescriptor, checkReturnType);
        boolean wasSuccess = basicResult.getResult() == OverrideCompatibilityInfo.Result.OVERRIDABLE;
        for (final ExternalOverridabilityCondition externalCondition : OverridingUtil.EXTERNAL_CONDITIONS) {
            if (externalCondition.getContract() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                continue;
            }
            if (wasSuccess && externalCondition.getContract() == ExternalOverridabilityCondition.Contract.SUCCESS_ONLY) {
                continue;
            }
            final ExternalOverridabilityCondition.Result result = externalCondition.isOverridable(superDescriptor, subDescriptor, subClassDescriptor);
            switch (result) {
                case OVERRIDABLE: {
                    wasSuccess = true;
                    continue;
                }
                case INCOMPATIBLE: {
                    final OverrideCompatibilityInfo incompatible = OverrideCompatibilityInfo.incompatible("External condition");
                    if (incompatible == null) {
                        $$$reportNull$$$0(24);
                    }
                    return incompatible;
                }
            }
        }
        if (!wasSuccess) {
            final OverrideCompatibilityInfo overrideCompatibilityInfo = basicResult;
            if (overrideCompatibilityInfo == null) {
                $$$reportNull$$$0(25);
            }
            return overrideCompatibilityInfo;
        }
        for (final ExternalOverridabilityCondition externalCondition : OverridingUtil.EXTERNAL_CONDITIONS) {
            if (externalCondition.getContract() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                continue;
            }
            final ExternalOverridabilityCondition.Result result = externalCondition.isOverridable(superDescriptor, subDescriptor, subClassDescriptor);
            switch (result) {
                case INCOMPATIBLE: {
                    final OverrideCompatibilityInfo incompatible2 = OverrideCompatibilityInfo.incompatible("External condition");
                    if (incompatible2 == null) {
                        $$$reportNull$$$0(26);
                    }
                    return incompatible2;
                }
                case OVERRIDABLE: {
                    throw new IllegalStateException("Contract violation in " + externalCondition.getClass().getName() + " condition. It's not supposed to end with success");
                }
                default: {
                    continue;
                }
            }
        }
        final OverrideCompatibilityInfo success = OverrideCompatibilityInfo.success();
        if (success == null) {
            $$$reportNull$$$0(27);
        }
        return success;
    }
    
    @NotNull
    public OverrideCompatibilityInfo isOverridableByWithoutExternalConditions(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, final boolean checkReturnType) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(28);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(29);
        }
        final OverrideCompatibilityInfo basicOverridability = getBasicOverridabilityProblem(superDescriptor, subDescriptor);
        if (basicOverridability != null) {
            final OverrideCompatibilityInfo overrideCompatibilityInfo = basicOverridability;
            if (overrideCompatibilityInfo == null) {
                $$$reportNull$$$0(30);
            }
            return overrideCompatibilityInfo;
        }
        final List<KotlinType> superValueParameters = compiledValueParameters(superDescriptor);
        final List<KotlinType> subValueParameters = compiledValueParameters(subDescriptor);
        final List<TypeParameterDescriptor> superTypeParameters = superDescriptor.getTypeParameters();
        final List<TypeParameterDescriptor> subTypeParameters = subDescriptor.getTypeParameters();
        if (superTypeParameters.size() != subTypeParameters.size()) {
            for (int i = 0; i < superValueParameters.size(); ++i) {
                if (!KotlinTypeChecker.DEFAULT.equalTypes(superValueParameters.get(i), subValueParameters.get(i))) {
                    final OverrideCompatibilityInfo incompatible = OverrideCompatibilityInfo.incompatible("Type parameter number mismatch");
                    if (incompatible == null) {
                        $$$reportNull$$$0(31);
                    }
                    return incompatible;
                }
            }
            final OverrideCompatibilityInfo conflict = OverrideCompatibilityInfo.conflict("Type parameter number mismatch");
            if (conflict == null) {
                $$$reportNull$$$0(32);
            }
            return conflict;
        }
        final TypeCheckerState typeCheckerState = this.createTypeCheckerState(superTypeParameters, subTypeParameters);
        for (int j = 0; j < superTypeParameters.size(); ++j) {
            if (!areTypeParametersEquivalent(superTypeParameters.get(j), subTypeParameters.get(j), typeCheckerState)) {
                final OverrideCompatibilityInfo incompatible2 = OverrideCompatibilityInfo.incompatible("Type parameter bounds mismatch");
                if (incompatible2 == null) {
                    $$$reportNull$$$0(33);
                }
                return incompatible2;
            }
        }
        for (int j = 0; j < superValueParameters.size(); ++j) {
            if (!areTypesEquivalent(superValueParameters.get(j), subValueParameters.get(j), typeCheckerState)) {
                final OverrideCompatibilityInfo incompatible3 = OverrideCompatibilityInfo.incompatible("Value parameter type mismatch");
                if (incompatible3 == null) {
                    $$$reportNull$$$0(34);
                }
                return incompatible3;
            }
        }
        if (superDescriptor instanceof FunctionDescriptor && subDescriptor instanceof FunctionDescriptor && ((FunctionDescriptor)superDescriptor).isSuspend() != ((FunctionDescriptor)subDescriptor).isSuspend()) {
            final OverrideCompatibilityInfo conflict2 = OverrideCompatibilityInfo.conflict("Incompatible suspendability");
            if (conflict2 == null) {
                $$$reportNull$$$0(35);
            }
            return conflict2;
        }
        if (checkReturnType) {
            final KotlinType superReturnType = superDescriptor.getReturnType();
            final KotlinType subReturnType = subDescriptor.getReturnType();
            if (superReturnType != null && subReturnType != null) {
                final boolean bothErrors = KotlinTypeKt.isError(subReturnType) && KotlinTypeKt.isError(superReturnType);
                if (!bothErrors && !AbstractTypeChecker.INSTANCE.isSubtypeOf(typeCheckerState, subReturnType.unwrap(), superReturnType.unwrap())) {
                    final OverrideCompatibilityInfo conflict3 = OverrideCompatibilityInfo.conflict("Return type mismatch");
                    if (conflict3 == null) {
                        $$$reportNull$$$0(36);
                    }
                    return conflict3;
                }
            }
        }
        final OverrideCompatibilityInfo success = OverrideCompatibilityInfo.success();
        if (success == null) {
            $$$reportNull$$$0(37);
        }
        return success;
    }
    
    @Nullable
    public static OverrideCompatibilityInfo getBasicOverridabilityProblem(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor) {
        if (superDescriptor == null) {
            $$$reportNull$$$0(38);
        }
        if (subDescriptor == null) {
            $$$reportNull$$$0(39);
        }
        if ((superDescriptor instanceof FunctionDescriptor && !(subDescriptor instanceof FunctionDescriptor)) || (superDescriptor instanceof PropertyDescriptor && !(subDescriptor instanceof PropertyDescriptor))) {
            return OverrideCompatibilityInfo.incompatible("Member kind mismatch");
        }
        if (!(superDescriptor instanceof FunctionDescriptor) && !(superDescriptor instanceof PropertyDescriptor)) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + superDescriptor);
        }
        if (!superDescriptor.getName().equals(subDescriptor.getName())) {
            return OverrideCompatibilityInfo.incompatible("Name mismatch");
        }
        final OverrideCompatibilityInfo receiverAndParameterResult = checkReceiverAndParameterCount(superDescriptor, subDescriptor);
        if (receiverAndParameterResult != null) {
            return receiverAndParameterResult;
        }
        return null;
    }
    
    @NotNull
    private TypeCheckerState createTypeCheckerState(@NotNull final List<TypeParameterDescriptor> firstParameters, @NotNull final List<TypeParameterDescriptor> secondParameters) {
        if (firstParameters == null) {
            $$$reportNull$$$0(40);
        }
        if (secondParameters == null) {
            $$$reportNull$$$0(41);
        }
        assert firstParameters.size() == secondParameters.size() : "Should be the same number of type parameters: " + firstParameters + " vs " + secondParameters;
        if (firstParameters.isEmpty()) {
            final TypeCheckerState typeCheckerState = new OverridingUtilTypeSystemContext(null, this.equalityAxioms, this.kotlinTypeRefiner, this.kotlinTypePreparator, this.customSubtype).newTypeCheckerState(true, true);
            if (typeCheckerState == null) {
                $$$reportNull$$$0(42);
            }
            return typeCheckerState;
        }
        final Map<TypeConstructor, TypeConstructor> matchingTypeConstructors = new HashMap<TypeConstructor, TypeConstructor>();
        for (int i = 0; i < firstParameters.size(); ++i) {
            matchingTypeConstructors.put(firstParameters.get(i).getTypeConstructor(), secondParameters.get(i).getTypeConstructor());
        }
        final TypeCheckerState typeCheckerState2 = new OverridingUtilTypeSystemContext(matchingTypeConstructors, this.equalityAxioms, this.kotlinTypeRefiner, this.kotlinTypePreparator, this.customSubtype).newTypeCheckerState(true, true);
        if (typeCheckerState2 == null) {
            $$$reportNull$$$0(43);
        }
        return typeCheckerState2;
    }
    
    @Nullable
    private static OverrideCompatibilityInfo checkReceiverAndParameterCount(final CallableDescriptor superDescriptor, final CallableDescriptor subDescriptor) {
        if (superDescriptor.getExtensionReceiverParameter() == null != (subDescriptor.getExtensionReceiverParameter() == null)) {
            return OverrideCompatibilityInfo.incompatible("Receiver presence mismatch");
        }
        if (superDescriptor.getValueParameters().size() != subDescriptor.getValueParameters().size()) {
            return OverrideCompatibilityInfo.incompatible("Value parameter number mismatch");
        }
        return null;
    }
    
    private static boolean areTypesEquivalent(@NotNull final KotlinType typeInSuper, @NotNull final KotlinType typeInSub, @NotNull final TypeCheckerState typeCheckerState) {
        if (typeInSuper == null) {
            $$$reportNull$$$0(44);
        }
        if (typeInSub == null) {
            $$$reportNull$$$0(45);
        }
        if (typeCheckerState == null) {
            $$$reportNull$$$0(46);
        }
        final boolean bothErrors = KotlinTypeKt.isError(typeInSuper) && KotlinTypeKt.isError(typeInSub);
        return bothErrors || AbstractTypeChecker.INSTANCE.equalTypes(typeCheckerState, typeInSuper.unwrap(), typeInSub.unwrap());
    }
    
    private static boolean areTypeParametersEquivalent(@NotNull final TypeParameterDescriptor superTypeParameter, @NotNull final TypeParameterDescriptor subTypeParameter, @NotNull final TypeCheckerState typeCheckerState) {
        if (superTypeParameter == null) {
            $$$reportNull$$$0(47);
        }
        if (subTypeParameter == null) {
            $$$reportNull$$$0(48);
        }
        if (typeCheckerState == null) {
            $$$reportNull$$$0(49);
        }
        final List<KotlinType> superBounds = superTypeParameter.getUpperBounds();
        final List<KotlinType> subBounds = new ArrayList<KotlinType>(subTypeParameter.getUpperBounds());
        if (superBounds.size() != subBounds.size()) {
            return false;
        }
    Label_0075:
        for (final KotlinType superBound : superBounds) {
            final ListIterator<KotlinType> it = subBounds.listIterator();
            while (it.hasNext()) {
                final KotlinType subBound = it.next();
                if (areTypesEquivalent(superBound, subBound, typeCheckerState)) {
                    it.remove();
                    continue Label_0075;
                }
            }
            return false;
        }
        return true;
    }
    
    private static List<KotlinType> compiledValueParameters(final CallableDescriptor callableDescriptor) {
        final ReceiverParameterDescriptor receiverParameter = callableDescriptor.getExtensionReceiverParameter();
        final List<KotlinType> parameters = new ArrayList<KotlinType>();
        if (receiverParameter != null) {
            parameters.add(receiverParameter.getType());
        }
        for (final ValueParameterDescriptor valueParameterDescriptor : callableDescriptor.getValueParameters()) {
            parameters.add(valueParameterDescriptor.getType());
        }
        return parameters;
    }
    
    public void generateOverridesInFunctionGroup(@NotNull final Name name, @NotNull final Collection<? extends CallableMemberDescriptor> membersFromSupertypes, @NotNull final Collection<? extends CallableMemberDescriptor> membersFromCurrent, @NotNull final ClassDescriptor current, @NotNull final OverridingStrategy strategy) {
        if (name == null) {
            $$$reportNull$$$0(50);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(51);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(52);
        }
        if (current == null) {
            $$$reportNull$$$0(53);
        }
        if (strategy == null) {
            $$$reportNull$$$0(54);
        }
        final Collection<CallableMemberDescriptor> notOverridden = new LinkedHashSet<CallableMemberDescriptor>(membersFromSupertypes);
        for (final CallableMemberDescriptor fromCurrent : membersFromCurrent) {
            final Collection<CallableMemberDescriptor> bound = this.extractAndBindOverridesForMember(fromCurrent, membersFromSupertypes, current, strategy);
            notOverridden.removeAll(bound);
        }
        createAndBindFakeOverrides(current, notOverridden, strategy);
    }
    
    public static boolean isVisibleForOverride(@NotNull final MemberDescriptor overriding, @NotNull final MemberDescriptor fromSuper, final boolean useSpecialRulesForPrivateSealedConstructors) {
        if (overriding == null) {
            $$$reportNull$$$0(55);
        }
        if (fromSuper == null) {
            $$$reportNull$$$0(56);
        }
        return !DescriptorVisibilities.isPrivate(fromSuper.getVisibility()) && DescriptorVisibilities.isVisibleIgnoringReceiver(fromSuper, overriding, useSpecialRulesForPrivateSealedConstructors);
    }
    
    private Collection<CallableMemberDescriptor> extractAndBindOverridesForMember(@NotNull final CallableMemberDescriptor fromCurrent, @NotNull final Collection<? extends CallableMemberDescriptor> descriptorsFromSuper, @NotNull final ClassDescriptor current, @NotNull final OverridingStrategy strategy) {
        if (fromCurrent == null) {
            $$$reportNull$$$0(57);
        }
        if (descriptorsFromSuper == null) {
            $$$reportNull$$$0(58);
        }
        if (current == null) {
            $$$reportNull$$$0(59);
        }
        if (strategy == null) {
            $$$reportNull$$$0(60);
        }
        final Collection<CallableMemberDescriptor> bound = new ArrayList<CallableMemberDescriptor>(descriptorsFromSuper.size());
        final Collection<CallableMemberDescriptor> overridden = (Collection<CallableMemberDescriptor>)SmartSet.create();
        for (final CallableMemberDescriptor fromSupertype : descriptorsFromSuper) {
            final OverrideCompatibilityInfo.Result result = this.isOverridableBy(fromSupertype, fromCurrent, current).getResult();
            final boolean isVisibleForOverride = isVisibleForOverride(fromCurrent, fromSupertype, false);
            switch (result) {
                case OVERRIDABLE: {
                    if (isVisibleForOverride) {
                        overridden.add(fromSupertype);
                    }
                    bound.add(fromSupertype);
                    continue;
                }
                case CONFLICT: {
                    if (isVisibleForOverride) {
                        strategy.overrideConflict(fromSupertype, fromCurrent);
                    }
                    bound.add(fromSupertype);
                    continue;
                }
            }
        }
        strategy.setOverriddenDescriptors(fromCurrent, overridden);
        return bound;
    }
    
    private static boolean allHasSameContainingDeclaration(@NotNull final Collection<CallableMemberDescriptor> notOverridden) {
        if (notOverridden == null) {
            $$$reportNull$$$0(61);
        }
        if (notOverridden.size() < 2) {
            return true;
        }
        final DeclarationDescriptor containingDeclaration = notOverridden.iterator().next().getContainingDeclaration();
        return CollectionsKt___CollectionsKt.all((Iterable<?>)notOverridden, (Function1<? super Object, Boolean>)new Function1<CallableMemberDescriptor, Boolean>() {
            @Override
            public Boolean invoke(final CallableMemberDescriptor descriptor) {
                return descriptor.getContainingDeclaration() == containingDeclaration;
            }
        });
    }
    
    private static void createAndBindFakeOverrides(@NotNull final ClassDescriptor current, @NotNull final Collection<CallableMemberDescriptor> notOverridden, @NotNull final OverridingStrategy strategy) {
        if (current == null) {
            $$$reportNull$$$0(62);
        }
        if (notOverridden == null) {
            $$$reportNull$$$0(63);
        }
        if (strategy == null) {
            $$$reportNull$$$0(64);
        }
        if (allHasSameContainingDeclaration(notOverridden)) {
            for (final CallableMemberDescriptor descriptor : notOverridden) {
                createAndBindFakeOverride(Collections.singleton(descriptor), current, strategy);
            }
            return;
        }
        final Queue<CallableMemberDescriptor> fromSuperQueue = new LinkedList<CallableMemberDescriptor>(notOverridden);
        while (!fromSuperQueue.isEmpty()) {
            final CallableMemberDescriptor notOverriddenFromSuper = VisibilityUtilKt.findMemberWithMaxVisibility(fromSuperQueue);
            final Collection<CallableMemberDescriptor> overridables = extractMembersOverridableInBothWays(notOverriddenFromSuper, fromSuperQueue, strategy);
            createAndBindFakeOverride(overridables, current, strategy);
        }
    }
    
    public static boolean isMoreSpecific(@NotNull final CallableDescriptor a, @NotNull final CallableDescriptor b) {
        if (a == null) {
            $$$reportNull$$$0(65);
        }
        if (b == null) {
            $$$reportNull$$$0(66);
        }
        final KotlinType aReturnType = a.getReturnType();
        final KotlinType bReturnType = b.getReturnType();
        assert aReturnType != null : "Return type of " + a + " is null";
        assert bReturnType != null : "Return type of " + b + " is null";
        if (!isVisibilityMoreSpecific(a, b)) {
            return false;
        }
        final TypeCheckerState checkerState = OverridingUtil.DEFAULT.createTypeCheckerState(a.getTypeParameters(), b.getTypeParameters());
        if (a instanceof FunctionDescriptor) {
            assert b instanceof FunctionDescriptor : "b is " + b.getClass();
            return isReturnTypeMoreSpecific(a, aReturnType, b, bReturnType, checkerState);
        }
        else {
            if (!(a instanceof PropertyDescriptor)) {
                throw new IllegalArgumentException("Unexpected callable: " + a.getClass());
            }
            assert b instanceof PropertyDescriptor : "b is " + b.getClass();
            final PropertyDescriptor pa = (PropertyDescriptor)a;
            final PropertyDescriptor pb = (PropertyDescriptor)b;
            if (!isAccessorMoreSpecific(pa.getSetter(), pb.getSetter())) {
                return false;
            }
            if (pa.isVar() && pb.isVar()) {
                return AbstractTypeChecker.INSTANCE.equalTypes(checkerState, aReturnType.unwrap(), bReturnType.unwrap());
            }
            return (pa.isVar() || !pb.isVar()) && isReturnTypeMoreSpecific(a, aReturnType, b, bReturnType, checkerState);
        }
    }
    
    private static boolean isVisibilityMoreSpecific(@NotNull final DeclarationDescriptorWithVisibility a, @NotNull final DeclarationDescriptorWithVisibility b) {
        if (a == null) {
            $$$reportNull$$$0(67);
        }
        if (b == null) {
            $$$reportNull$$$0(68);
        }
        final Integer result = DescriptorVisibilities.compare(a.getVisibility(), b.getVisibility());
        return result == null || result >= 0;
    }
    
    private static boolean isAccessorMoreSpecific(@Nullable final PropertyAccessorDescriptor a, @Nullable final PropertyAccessorDescriptor b) {
        return a == null || b == null || isVisibilityMoreSpecific(a, b);
    }
    
    private static boolean isMoreSpecificThenAllOf(@NotNull final CallableDescriptor candidate, @NotNull final Collection<CallableDescriptor> descriptors) {
        if (candidate == null) {
            $$$reportNull$$$0(69);
        }
        if (descriptors == null) {
            $$$reportNull$$$0(70);
        }
        for (final CallableDescriptor descriptor : descriptors) {
            if (!isMoreSpecific(candidate, descriptor)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean isReturnTypeMoreSpecific(@NotNull final CallableDescriptor a, @NotNull final KotlinType aReturnType, @NotNull final CallableDescriptor b, @NotNull final KotlinType bReturnType, @NotNull final TypeCheckerState typeCheckerState) {
        if (a == null) {
            $$$reportNull$$$0(71);
        }
        if (aReturnType == null) {
            $$$reportNull$$$0(72);
        }
        if (b == null) {
            $$$reportNull$$$0(73);
        }
        if (bReturnType == null) {
            $$$reportNull$$$0(74);
        }
        if (typeCheckerState == null) {
            $$$reportNull$$$0(75);
        }
        return AbstractTypeChecker.INSTANCE.isSubtypeOf(typeCheckerState, aReturnType.unwrap(), bReturnType.unwrap());
    }
    
    @NotNull
    public static <H> H selectMostSpecificMember(@NotNull final Collection<H> overridables, @NotNull final Function1<H, CallableDescriptor> descriptorByHandle) {
        if (overridables == null) {
            $$$reportNull$$$0(76);
        }
        if (descriptorByHandle == null) {
            $$$reportNull$$$0(77);
        }
        assert !overridables.isEmpty() : "Should have at least one overridable descriptor";
        if (overridables.size() == 1) {
            final Object first = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)overridables);
            if (first == null) {
                $$$reportNull$$$0(78);
            }
            return (H)first;
        }
        final Collection<H> candidates = new ArrayList<H>(2);
        final List<CallableDescriptor> callableMemberDescriptors = CollectionsKt___CollectionsKt.map((Iterable<?>)overridables, (Function1<? super Object, ? extends CallableDescriptor>)descriptorByHandle);
        H transitivelyMostSpecific = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)overridables);
        final CallableDescriptor transitivelyMostSpecificDescriptor = descriptorByHandle.invoke(transitivelyMostSpecific);
        for (final H overridable : overridables) {
            final CallableDescriptor descriptor = descriptorByHandle.invoke(overridable);
            if (isMoreSpecificThenAllOf(descriptor, callableMemberDescriptors)) {
                candidates.add(overridable);
            }
            if (isMoreSpecific(descriptor, transitivelyMostSpecificDescriptor) && !isMoreSpecific(transitivelyMostSpecificDescriptor, descriptor)) {
                transitivelyMostSpecific = overridable;
            }
        }
        if (candidates.isEmpty()) {
            final H h = transitivelyMostSpecific;
            if (h == null) {
                $$$reportNull$$$0(79);
            }
            return h;
        }
        if (candidates.size() == 1) {
            final Object first2 = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)candidates);
            if (first2 == null) {
                $$$reportNull$$$0(80);
            }
            return (H)first2;
        }
        H firstNonFlexible = null;
        for (final H candidate : candidates) {
            if (!FlexibleTypesKt.isFlexible(descriptorByHandle.invoke(candidate).getReturnType())) {
                firstNonFlexible = candidate;
                break;
            }
        }
        if (firstNonFlexible != null) {
            final H h2 = firstNonFlexible;
            if (h2 == null) {
                $$$reportNull$$$0(81);
            }
            return h2;
        }
        final Object first3 = CollectionsKt___CollectionsKt.first((Iterable<? extends H>)candidates);
        if (first3 == null) {
            $$$reportNull$$$0(82);
        }
        return (H)first3;
    }
    
    private static void createAndBindFakeOverride(@NotNull final Collection<CallableMemberDescriptor> overridables, @NotNull final ClassDescriptor current, @NotNull final OverridingStrategy strategy) {
        if (overridables == null) {
            $$$reportNull$$$0(83);
        }
        if (current == null) {
            $$$reportNull$$$0(84);
        }
        if (strategy == null) {
            $$$reportNull$$$0(85);
        }
        final Collection<CallableMemberDescriptor> visibleOverridables = filterVisibleFakeOverrides(current, overridables);
        final boolean allInvisible = visibleOverridables.isEmpty();
        final Collection<CallableMemberDescriptor> effectiveOverridden = allInvisible ? overridables : visibleOverridables;
        final Modality modality = determineModalityForFakeOverride(effectiveOverridden, current);
        final DescriptorVisibility visibility = allInvisible ? DescriptorVisibilities.INVISIBLE_FAKE : DescriptorVisibilities.INHERITED;
        final CallableMemberDescriptor mostSpecific = selectMostSpecificMember(effectiveOverridden, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
            @Override
            public CallableMemberDescriptor invoke(final CallableMemberDescriptor descriptor) {
                return descriptor;
            }
        });
        final CallableMemberDescriptor fakeOverride = mostSpecific.copy(current, modality, visibility, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);
        strategy.setOverriddenDescriptors(fakeOverride, effectiveOverridden);
        assert !fakeOverride.getOverriddenDescriptors().isEmpty() : "Overridden descriptors should be set for " + CallableMemberDescriptor.Kind.FAKE_OVERRIDE;
        strategy.addFakeOverride(fakeOverride);
    }
    
    @NotNull
    private static Modality determineModalityForFakeOverride(@NotNull final Collection<CallableMemberDescriptor> descriptors, @NotNull final ClassDescriptor current) {
        if (descriptors == null) {
            $$$reportNull$$$0(86);
        }
        if (current == null) {
            $$$reportNull$$$0(87);
        }
        boolean hasOpen = false;
        boolean hasAbstract = false;
        for (final CallableMemberDescriptor descriptor : descriptors) {
            switch (descriptor.getModality()) {
                case FINAL: {
                    final Modality final1 = Modality.FINAL;
                    if (final1 == null) {
                        $$$reportNull$$$0(88);
                    }
                    return final1;
                }
                case SEALED: {
                    throw new IllegalStateException("Member cannot have SEALED modality: " + descriptor);
                }
                case OPEN: {
                    hasOpen = true;
                    continue;
                }
                case ABSTRACT: {
                    hasAbstract = true;
                    continue;
                }
            }
        }
        final boolean transformAbstractToClassModality = current.isExpect() && current.getModality() != Modality.ABSTRACT && current.getModality() != Modality.SEALED;
        if (hasOpen && !hasAbstract) {
            final Modality open = Modality.OPEN;
            if (open == null) {
                $$$reportNull$$$0(89);
            }
            return open;
        }
        if (!hasOpen && hasAbstract) {
            final Modality modality = transformAbstractToClassModality ? current.getModality() : Modality.ABSTRACT;
            if (modality == null) {
                $$$reportNull$$$0(90);
            }
            return modality;
        }
        final Set<CallableMemberDescriptor> allOverriddenDeclarations = new HashSet<CallableMemberDescriptor>();
        for (final CallableMemberDescriptor descriptor2 : descriptors) {
            allOverriddenDeclarations.addAll(getOverriddenDeclarations(descriptor2));
        }
        return getMinimalModality(filterOutOverridden(allOverriddenDeclarations), transformAbstractToClassModality, current.getModality());
    }
    
    @NotNull
    private static Modality getMinimalModality(@NotNull final Collection<CallableMemberDescriptor> descriptors, final boolean transformAbstractToClassModality, @NotNull final Modality classModality) {
        if (descriptors == null) {
            $$$reportNull$$$0(91);
        }
        if (classModality == null) {
            $$$reportNull$$$0(92);
        }
        Modality result = Modality.ABSTRACT;
        for (final CallableMemberDescriptor descriptor : descriptors) {
            final Modality effectiveModality = (transformAbstractToClassModality && descriptor.getModality() == Modality.ABSTRACT) ? classModality : descriptor.getModality();
            if (effectiveModality.compareTo(result) < 0) {
                result = effectiveModality;
            }
        }
        final Modality modality = result;
        if (modality == null) {
            $$$reportNull$$$0(93);
        }
        return modality;
    }
    
    @NotNull
    public static Collection<CallableMemberDescriptor> filterVisibleFakeOverrides(@NotNull final ClassDescriptor current, @NotNull final Collection<CallableMemberDescriptor> toFilter) {
        if (current == null) {
            $$$reportNull$$$0(94);
        }
        if (toFilter == null) {
            $$$reportNull$$$0(95);
        }
        final List<Object> filter = CollectionsKt___CollectionsKt.filter((Iterable<?>)toFilter, (Function1<? super Object, Boolean>)new Function1<CallableMemberDescriptor, Boolean>() {
            @Override
            public Boolean invoke(final CallableMemberDescriptor descriptor) {
                return !DescriptorVisibilities.isPrivate(descriptor.getVisibility()) && DescriptorVisibilities.isVisibleIgnoringReceiver(descriptor, current, false);
            }
        });
        if (filter == null) {
            $$$reportNull$$$0(96);
        }
        return (Collection<CallableMemberDescriptor>)filter;
    }
    
    @NotNull
    public static <H> Collection<H> extractMembersOverridableInBothWays(@NotNull final H overrider, @NotNull final Collection<H> extractFrom, @NotNull final Function1<H, CallableDescriptor> descriptorByHandle, @NotNull final Function1<H, Unit> onConflict) {
        if (overrider == null) {
            $$$reportNull$$$0(97);
        }
        if (extractFrom == null) {
            $$$reportNull$$$0(98);
        }
        if (descriptorByHandle == null) {
            $$$reportNull$$$0(99);
        }
        if (onConflict == null) {
            $$$reportNull$$$0(100);
        }
        final Collection<H> overridable = new ArrayList<H>();
        overridable.add(overrider);
        final CallableDescriptor overriderDescriptor = descriptorByHandle.invoke(overrider);
        final Iterator<H> iterator = extractFrom.iterator();
        while (iterator.hasNext()) {
            final H candidate = iterator.next();
            final CallableDescriptor candidateDescriptor = descriptorByHandle.invoke(candidate);
            if (overrider == candidate) {
                iterator.remove();
            }
            else {
                final OverrideCompatibilityInfo.Result finalResult = getBothWaysOverridability(overriderDescriptor, candidateDescriptor);
                if (finalResult == OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                    overridable.add(candidate);
                    iterator.remove();
                }
                else {
                    if (finalResult != OverrideCompatibilityInfo.Result.CONFLICT) {
                        continue;
                    }
                    onConflict.invoke(candidate);
                    iterator.remove();
                }
            }
        }
        final Collection<H> collection = overridable;
        if (collection == null) {
            $$$reportNull$$$0(101);
        }
        return collection;
    }
    
    @Nullable
    public static OverrideCompatibilityInfo.Result getBothWaysOverridability(final CallableDescriptor overriderDescriptor, final CallableDescriptor candidateDescriptor) {
        final OverrideCompatibilityInfo.Result result1 = OverridingUtil.DEFAULT.isOverridableBy(candidateDescriptor, overriderDescriptor, null).getResult();
        final OverrideCompatibilityInfo.Result result2 = OverridingUtil.DEFAULT.isOverridableBy(overriderDescriptor, candidateDescriptor, null).getResult();
        return (result1 == OverrideCompatibilityInfo.Result.OVERRIDABLE && result2 == OverrideCompatibilityInfo.Result.OVERRIDABLE) ? OverrideCompatibilityInfo.Result.OVERRIDABLE : ((result1 == OverrideCompatibilityInfo.Result.CONFLICT || result2 == OverrideCompatibilityInfo.Result.CONFLICT) ? OverrideCompatibilityInfo.Result.CONFLICT : OverrideCompatibilityInfo.Result.INCOMPATIBLE);
    }
    
    @NotNull
    private static Collection<CallableMemberDescriptor> extractMembersOverridableInBothWays(@NotNull final CallableMemberDescriptor overrider, @NotNull final Queue<CallableMemberDescriptor> extractFrom, @NotNull final OverridingStrategy strategy) {
        if (overrider == null) {
            $$$reportNull$$$0(102);
        }
        if (extractFrom == null) {
            $$$reportNull$$$0(103);
        }
        if (strategy == null) {
            $$$reportNull$$$0(104);
        }
        return extractMembersOverridableInBothWays(overrider, extractFrom, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
            @Override
            public CallableDescriptor invoke(final CallableMemberDescriptor descriptor) {
                return descriptor;
            }
        }, new Function1<CallableMemberDescriptor, Unit>() {
            @Override
            public Unit invoke(final CallableMemberDescriptor descriptor) {
                strategy.inheritanceConflict(overrider, descriptor);
                return Unit.INSTANCE;
            }
        });
    }
    
    public static void resolveUnknownVisibilityForMember(@NotNull final CallableMemberDescriptor memberDescriptor, @Nullable final Function1<CallableMemberDescriptor, Unit> cannotInferVisibility) {
        if (memberDescriptor == null) {
            $$$reportNull$$$0(105);
        }
        for (final CallableMemberDescriptor descriptor : memberDescriptor.getOverriddenDescriptors()) {
            if (descriptor.getVisibility() == DescriptorVisibilities.INHERITED) {
                resolveUnknownVisibilityForMember(descriptor, cannotInferVisibility);
            }
        }
        if (memberDescriptor.getVisibility() != DescriptorVisibilities.INHERITED) {
            return;
        }
        final DescriptorVisibility maxVisibility = computeVisibilityToInherit(memberDescriptor);
        DescriptorVisibility visibilityToInherit;
        if (maxVisibility == null) {
            if (cannotInferVisibility != null) {
                cannotInferVisibility.invoke(memberDescriptor);
            }
            visibilityToInherit = DescriptorVisibilities.PUBLIC;
        }
        else {
            visibilityToInherit = maxVisibility;
        }
        if (memberDescriptor instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl)memberDescriptor).setVisibility(visibilityToInherit);
            for (final PropertyAccessorDescriptor accessor : ((PropertyDescriptor)memberDescriptor).getAccessors()) {
                resolveUnknownVisibilityForMember(accessor, (maxVisibility == null) ? null : cannotInferVisibility);
            }
        }
        else if (memberDescriptor instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl)memberDescriptor).setVisibility(visibilityToInherit);
        }
        else {
            assert memberDescriptor instanceof PropertyAccessorDescriptorImpl;
            final PropertyAccessorDescriptorImpl propertyAccessorDescriptor = (PropertyAccessorDescriptorImpl)memberDescriptor;
            propertyAccessorDescriptor.setVisibility(visibilityToInherit);
            if (visibilityToInherit != propertyAccessorDescriptor.getCorrespondingProperty().getVisibility()) {
                propertyAccessorDescriptor.setDefault(false);
            }
        }
    }
    
    @Nullable
    private static DescriptorVisibility computeVisibilityToInherit(@NotNull final CallableMemberDescriptor memberDescriptor) {
        if (memberDescriptor == null) {
            $$$reportNull$$$0(106);
        }
        final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = memberDescriptor.getOverriddenDescriptors();
        final DescriptorVisibility maxVisibility = findMaxVisibility(overriddenDescriptors);
        if (maxVisibility == null) {
            return null;
        }
        if (memberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            for (final CallableMemberDescriptor overridden : overriddenDescriptors) {
                if (overridden.getModality() != Modality.ABSTRACT && !overridden.getVisibility().equals(maxVisibility)) {
                    return null;
                }
            }
            return maxVisibility;
        }
        return maxVisibility.normalize();
    }
    
    @Nullable
    public static DescriptorVisibility findMaxVisibility(@NotNull final Collection<? extends CallableMemberDescriptor> descriptors) {
        if (descriptors == null) {
            $$$reportNull$$$0(107);
        }
        if (descriptors.isEmpty()) {
            return DescriptorVisibilities.DEFAULT_VISIBILITY;
        }
        DescriptorVisibility maxVisibility = null;
        for (final CallableMemberDescriptor descriptor : descriptors) {
            final DescriptorVisibility visibility = descriptor.getVisibility();
            assert visibility != DescriptorVisibilities.INHERITED : "Visibility should have been computed for " + descriptor;
            if (maxVisibility == null) {
                maxVisibility = visibility;
            }
            else {
                final Integer compareResult = DescriptorVisibilities.compare(visibility, maxVisibility);
                if (compareResult == null) {
                    maxVisibility = null;
                }
                else {
                    if (compareResult <= 0) {
                        continue;
                    }
                    maxVisibility = visibility;
                }
            }
        }
        if (maxVisibility == null) {
            return null;
        }
        for (final CallableMemberDescriptor descriptor : descriptors) {
            final Integer compareResult2 = DescriptorVisibilities.compare(maxVisibility, descriptor.getVisibility());
            if (compareResult2 == null || compareResult2 < 0) {
                return null;
            }
        }
        return maxVisibility;
    }
    
    static {
        EXTERNAL_CONDITIONS = CollectionsKt___CollectionsKt.toList((Iterable<? extends ExternalOverridabilityCondition>)ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));
        DEFAULT_TYPE_CONSTRUCTOR_EQUALITY = new KotlinTypeChecker.TypeConstructorEquality() {
            @Override
            public boolean equals(@NotNull final TypeConstructor a, @NotNull final TypeConstructor b) {
                if (a == null) {
                    $$$reportNull$$$0(0);
                }
                if (b == null) {
                    $$$reportNull$$$0(1);
                }
                return a.equals(b);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "a";
                        break;
                    }
                    case 1: {
                        args[0] = "b";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
                args[2] = "equals";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        DEFAULT = new OverridingUtil(OverridingUtil.DEFAULT_TYPE_CONSTRUCTOR_EQUALITY, KotlinTypeRefiner.Default.INSTANCE, KotlinTypePreparator.Default.INSTANCE, null);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 11,  12,  16,  21,  24,  25,  26,  27,  
                 30,  31,  32,  33,  34,  35,  36,  37,  
                 42,  43,  78,  79,  80,  81,  82,  88,  
                 89,  90,  93,  96,  101 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner";
                break;
            }
            case 1:
            case 7: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinTypePreparator";
                break;
            }
            case 2: {
                args[0] = "customSubtype";
                break;
            }
            case 4: {
                args[0] = "equalityAxioms";
                break;
            }
            case 5: {
                args[0] = "axioms";
                break;
            }
            case 8:
            case 9: {
                args[0] = "candidateSet";
                break;
            }
            case 10: {
                args[0] = "transformFirst";
                break;
            }
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            }
            case 13: {
                args[0] = "f";
                break;
            }
            case 14: {
                args[0] = "g";
                break;
            }
            case 15:
            case 17: {
                args[0] = "descriptor";
                break;
            }
            case 18: {
                args[0] = "result";
                break;
            }
            case 19:
            case 22:
            case 28:
            case 38: {
                args[0] = "superDescriptor";
                break;
            }
            case 20:
            case 23:
            case 29:
            case 39: {
                args[0] = "subDescriptor";
                break;
            }
            case 40: {
                args[0] = "firstParameters";
                break;
            }
            case 41: {
                args[0] = "secondParameters";
                break;
            }
            case 44: {
                args[0] = "typeInSuper";
                break;
            }
            case 45: {
                args[0] = "typeInSub";
                break;
            }
            case 46:
            case 49:
            case 75: {
                args[0] = "typeCheckerState";
                break;
            }
            case 47: {
                args[0] = "superTypeParameter";
                break;
            }
            case 48: {
                args[0] = "subTypeParameter";
                break;
            }
            case 50: {
                args[0] = "name";
                break;
            }
            case 51: {
                args[0] = "membersFromSupertypes";
                break;
            }
            case 52: {
                args[0] = "membersFromCurrent";
                break;
            }
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94: {
                args[0] = "current";
                break;
            }
            case 54:
            case 60:
            case 64:
            case 85:
            case 104: {
                args[0] = "strategy";
                break;
            }
            case 55: {
                args[0] = "overriding";
                break;
            }
            case 56: {
                args[0] = "fromSuper";
                break;
            }
            case 57: {
                args[0] = "fromCurrent";
                break;
            }
            case 58: {
                args[0] = "descriptorsFromSuper";
                break;
            }
            case 61:
            case 63: {
                args[0] = "notOverridden";
                break;
            }
            case 65:
            case 67:
            case 71: {
                args[0] = "a";
                break;
            }
            case 66:
            case 68:
            case 73: {
                args[0] = "b";
                break;
            }
            case 69: {
                args[0] = "candidate";
                break;
            }
            case 70:
            case 86:
            case 91:
            case 107: {
                args[0] = "descriptors";
                break;
            }
            case 72: {
                args[0] = "aReturnType";
                break;
            }
            case 74: {
                args[0] = "bReturnType";
                break;
            }
            case 76:
            case 83: {
                args[0] = "overridables";
                break;
            }
            case 77:
            case 99: {
                args[0] = "descriptorByHandle";
                break;
            }
            case 92: {
                args[0] = "classModality";
                break;
            }
            case 95: {
                args[0] = "toFilter";
                break;
            }
            case 97:
            case 102: {
                args[0] = "overrider";
                break;
            }
            case 98:
            case 103: {
                args[0] = "extractFrom";
                break;
            }
            case 100: {
                args[0] = "onConflict";
                break;
            }
            case 105:
            case 106: {
                args[0] = "memberDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            }
            case 11:
            case 12: {
                args[1] = "filterOverrides";
                break;
            }
            case 16: {
                args[1] = "getOverriddenDeclarations";
                break;
            }
            case 21:
            case 24:
            case 25:
            case 26:
            case 27: {
                args[1] = "isOverridableBy";
                break;
            }
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37: {
                args[1] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 42:
            case 43: {
                args[1] = "createTypeCheckerState";
                break;
            }
            case 78:
            case 79:
            case 80:
            case 81:
            case 82: {
                args[1] = "selectMostSpecificMember";
                break;
            }
            case 88:
            case 89:
            case 90: {
                args[1] = "determineModalityForFakeOverride";
                break;
            }
            case 93: {
                args[1] = "getMinimalModality";
                break;
            }
            case 96: {
                args[1] = "filterVisibleFakeOverrides";
                break;
            }
            case 101: {
                args[1] = "extractMembersOverridableInBothWays";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "createWithTypeRefiner";
                break;
            }
            case 1:
            case 2: {
                args[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            }
            case 3:
            case 4: {
                args[2] = "create";
                break;
            }
            case 5:
            case 6:
            case 7: {
                args[2] = "<init>";
                break;
            }
            case 8: {
                args[2] = "filterOutOverridden";
                break;
            }
            case 9:
            case 10: {
                args[2] = "filterOverrides";
                break;
            }
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101: {
                break;
            }
            case 13:
            case 14: {
                args[2] = "overrides";
                break;
            }
            case 15: {
                args[2] = "getOverriddenDeclarations";
                break;
            }
            case 17:
            case 18: {
                args[2] = "collectOverriddenDeclarations";
                break;
            }
            case 19:
            case 20:
            case 22:
            case 23: {
                args[2] = "isOverridableBy";
                break;
            }
            case 28:
            case 29: {
                args[2] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 38:
            case 39: {
                args[2] = "getBasicOverridabilityProblem";
                break;
            }
            case 40:
            case 41: {
                args[2] = "createTypeCheckerState";
                break;
            }
            case 44:
            case 45:
            case 46: {
                args[2] = "areTypesEquivalent";
                break;
            }
            case 47:
            case 48:
            case 49: {
                args[2] = "areTypeParametersEquivalent";
                break;
            }
            case 50:
            case 51:
            case 52:
            case 53:
            case 54: {
                args[2] = "generateOverridesInFunctionGroup";
                break;
            }
            case 55:
            case 56: {
                args[2] = "isVisibleForOverride";
                break;
            }
            case 57:
            case 58:
            case 59:
            case 60: {
                args[2] = "extractAndBindOverridesForMember";
                break;
            }
            case 61: {
                args[2] = "allHasSameContainingDeclaration";
                break;
            }
            case 62:
            case 63:
            case 64: {
                args[2] = "createAndBindFakeOverrides";
                break;
            }
            case 65:
            case 66: {
                args[2] = "isMoreSpecific";
                break;
            }
            case 67:
            case 68: {
                args[2] = "isVisibilityMoreSpecific";
                break;
            }
            case 69:
            case 70: {
                args[2] = "isMoreSpecificThenAllOf";
                break;
            }
            case 71:
            case 72:
            case 73:
            case 74:
            case 75: {
                args[2] = "isReturnTypeMoreSpecific";
                break;
            }
            case 76:
            case 77: {
                args[2] = "selectMostSpecificMember";
                break;
            }
            case 83:
            case 84:
            case 85: {
                args[2] = "createAndBindFakeOverride";
                break;
            }
            case 86:
            case 87: {
                args[2] = "determineModalityForFakeOverride";
                break;
            }
            case 91:
            case 92: {
                args[2] = "getMinimalModality";
                break;
            }
            case 94:
            case 95: {
                args[2] = "filterVisibleFakeOverrides";
                break;
            }
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104: {
                args[2] = "extractMembersOverridableInBothWays";
                break;
            }
            case 105: {
                args[2] = "resolveUnknownVisibilityForMember";
                break;
            }
            case 106: {
                args[2] = "computeVisibilityToInherit";
                break;
            }
            case 107: {
                args[2] = "findMaxVisibility";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 11,  12,  16,  21,  24,  25,  26,  27,  
                 30,  31,  32,  33,  34,  35,  36,  37,  
                 42,  43,  78,  79,  80,  81,  82,  88,  
                 89,  90,  93,  96,  101 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 11,  12,  16,  21,  24,  25,  26,  27,  
                 30,  31,  32,  33,  34,  35,  36,  37,  
                 42,  43,  78,  79,  80,  81,  82,  88,  
                 89,  90,  93,  96,  101 -> new IllegalStateException(format2);
        };
    }
    
    public static class OverrideCompatibilityInfo
    {
        private static final OverrideCompatibilityInfo SUCCESS;
        private final Result overridable;
        private final String debugMessage;
        
        @NotNull
        public static OverrideCompatibilityInfo success() {
            final OverrideCompatibilityInfo success = OverrideCompatibilityInfo.SUCCESS;
            if (success == null) {
                $$$reportNull$$$0(0);
            }
            return success;
        }
        
        @NotNull
        public static OverrideCompatibilityInfo incompatible(@NotNull final String debugMessage) {
            if (debugMessage == null) {
                $$$reportNull$$$0(1);
            }
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, debugMessage);
        }
        
        @NotNull
        public static OverrideCompatibilityInfo conflict(@NotNull final String debugMessage) {
            if (debugMessage == null) {
                $$$reportNull$$$0(2);
            }
            return new OverrideCompatibilityInfo(Result.CONFLICT, debugMessage);
        }
        
        public OverrideCompatibilityInfo(@NotNull final Result success, @NotNull final String debugMessage) {
            if (success == null) {
                $$$reportNull$$$0(3);
            }
            if (debugMessage == null) {
                $$$reportNull$$$0(4);
            }
            this.overridable = success;
            this.debugMessage = debugMessage;
        }
        
        @NotNull
        public Result getResult() {
            final Result overridable = this.overridable;
            if (overridable == null) {
                $$$reportNull$$$0(5);
            }
            return overridable;
        }
        
        @Override
        public String toString() {
            return this.overridable + ": " + this.debugMessage;
        }
        
        static {
            SUCCESS = new OverrideCompatibilityInfo(Result.OVERRIDABLE, "SUCCESS");
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 2;
                case 1,  2,  3,  4 -> 3;
            }];
            switch (n) {
                default: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                }
                case 1:
                case 2:
                case 4: {
                    args[0] = "debugMessage";
                    break;
                }
                case 3: {
                    args[0] = "success";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "success";
                    break;
                }
                case 1:
                case 2:
                case 3:
                case 4: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                }
                case 5: {
                    args[1] = "getResult";
                    break;
                }
                case 6: {
                    args[1] = "getDebugMessage";
                    break;
                }
            }
            switch (n) {
                case 1: {
                    args[2] = "incompatible";
                    break;
                }
                case 2: {
                    args[2] = "conflict";
                    break;
                }
                case 3:
                case 4: {
                    args[2] = "<init>";
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "@NotNull method %s.%s must not return null";
                case 1,  2,  3,  4 -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            }, args);
            throw switch (n) {
                default -> new IllegalStateException(format2);
                case 1,  2,  3,  4 -> new IllegalArgumentException(format2);
            };
        }
        
        public enum Result
        {
            OVERRIDABLE, 
            INCOMPATIBLE, 
            CONFLICT;
        }
    }
}
