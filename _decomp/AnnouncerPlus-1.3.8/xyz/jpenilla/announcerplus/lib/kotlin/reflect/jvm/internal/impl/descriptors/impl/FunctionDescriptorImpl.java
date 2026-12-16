// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import java.util.Iterator;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor
{
    private List<TypeParameterDescriptor> typeParameters;
    private List<ValueParameterDescriptor> unsubstitutedValueParameters;
    private KotlinType unsubstitutedReturnType;
    private List<ReceiverParameterDescriptor> contextReceiverParameters;
    private ReceiverParameterDescriptor extensionReceiverParameter;
    private ReceiverParameterDescriptor dispatchReceiverParameter;
    private Modality modality;
    private DescriptorVisibility visibility;
    private boolean isOperator;
    private boolean isInfix;
    private boolean isExternal;
    private boolean isInline;
    private boolean isTailrec;
    private boolean isExpect;
    private boolean isActual;
    private boolean isHiddenToOvercomeSignatureClash;
    private boolean isHiddenForResolutionEverywhereBesideSupercalls;
    private boolean isSuspend;
    private boolean hasStableParameterNames;
    private boolean hasSynthesizedParameterNames;
    private Collection<? extends FunctionDescriptor> overriddenFunctions;
    private volatile Function0<Collection<FunctionDescriptor>> lazyOverriddenFunctionsTask;
    private final FunctionDescriptor original;
    private final CallableMemberDescriptor.Kind kind;
    @Nullable
    private FunctionDescriptor initialSignatureDescriptor;
    protected Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;
    
    protected FunctionDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @Nullable final FunctionDescriptor original, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (kind == null) {
            $$$reportNull$$$0(3);
        }
        if (source == null) {
            $$$reportNull$$$0(4);
        }
        super(containingDeclaration, annotations, name, source);
        this.visibility = DescriptorVisibilities.UNKNOWN;
        this.isOperator = false;
        this.isInfix = false;
        this.isExternal = false;
        this.isInline = false;
        this.isTailrec = false;
        this.isExpect = false;
        this.isActual = false;
        this.isHiddenToOvercomeSignatureClash = false;
        this.isHiddenForResolutionEverywhereBesideSupercalls = false;
        this.isSuspend = false;
        this.hasStableParameterNames = true;
        this.hasSynthesizedParameterNames = false;
        this.overriddenFunctions = null;
        this.lazyOverriddenFunctionsTask = null;
        this.initialSignatureDescriptor = null;
        this.userDataMap = null;
        this.original = ((original == null) ? this : original);
        this.kind = kind;
    }
    
    @NotNull
    public FunctionDescriptorImpl initialize(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @NotNull final List<ReceiverParameterDescriptor> contextReceiverParameters, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @Nullable final KotlinType unsubstitutedReturnType, @Nullable final Modality modality, @NotNull final DescriptorVisibility visibility) {
        if (contextReceiverParameters == null) {
            $$$reportNull$$$0(5);
        }
        if (typeParameters == null) {
            $$$reportNull$$$0(6);
        }
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(7);
        }
        if (visibility == null) {
            $$$reportNull$$$0(8);
        }
        this.typeParameters = CollectionsKt___CollectionsKt.toList((Iterable<? extends TypeParameterDescriptor>)typeParameters);
        this.unsubstitutedValueParameters = CollectionsKt___CollectionsKt.toList((Iterable<? extends ValueParameterDescriptor>)unsubstitutedValueParameters);
        this.unsubstitutedReturnType = unsubstitutedReturnType;
        this.modality = modality;
        this.visibility = visibility;
        this.extensionReceiverParameter = extensionReceiverParameter;
        this.dispatchReceiverParameter = dispatchReceiverParameter;
        this.contextReceiverParameters = contextReceiverParameters;
        for (int i = 0; i < typeParameters.size(); ++i) {
            final TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)typeParameters.get(i);
            if (typeParameterDescriptor.getIndex() != i) {
                throw new IllegalStateException(typeParameterDescriptor + " index is " + typeParameterDescriptor.getIndex() + " but position is " + i);
            }
        }
        for (int i = 0; i < unsubstitutedValueParameters.size(); ++i) {
            final int firstValueParameterOffset = 0;
            final ValueParameterDescriptor valueParameterDescriptor = unsubstitutedValueParameters.get(i);
            if (valueParameterDescriptor.getIndex() != i + firstValueParameterOffset) {
                throw new IllegalStateException(valueParameterDescriptor + "index is " + valueParameterDescriptor.getIndex() + " but position is " + i);
            }
        }
        if (this == null) {
            $$$reportNull$$$0(9);
        }
        return this;
    }
    
    public void setVisibility(@NotNull final DescriptorVisibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        this.visibility = visibility;
    }
    
    public void setOperator(final boolean isOperator) {
        this.isOperator = isOperator;
    }
    
    public void setInfix(final boolean isInfix) {
        this.isInfix = isInfix;
    }
    
    public void setExternal(final boolean isExternal) {
        this.isExternal = isExternal;
    }
    
    public void setInline(final boolean isInline) {
        this.isInline = isInline;
    }
    
    public void setTailrec(final boolean isTailrec) {
        this.isTailrec = isTailrec;
    }
    
    public void setExpect(final boolean isExpect) {
        this.isExpect = isExpect;
    }
    
    public void setActual(final boolean isActual) {
        this.isActual = isActual;
    }
    
    private void setHiddenToOvercomeSignatureClash(final boolean hiddenToOvercomeSignatureClash) {
        this.isHiddenToOvercomeSignatureClash = hiddenToOvercomeSignatureClash;
    }
    
    private void setHiddenForResolutionEverywhereBesideSupercalls(final boolean hiddenForResolutionEverywhereBesideSupercalls) {
        this.isHiddenForResolutionEverywhereBesideSupercalls = hiddenForResolutionEverywhereBesideSupercalls;
    }
    
    public void setSuspend(final boolean suspend) {
        this.isSuspend = suspend;
    }
    
    public void setReturnType(@NotNull final KotlinType unsubstitutedReturnType) {
        if (unsubstitutedReturnType == null) {
            $$$reportNull$$$0(11);
        }
        if (this.unsubstitutedReturnType != null) {}
        this.unsubstitutedReturnType = unsubstitutedReturnType;
    }
    
    public void setHasStableParameterNames(final boolean hasStableParameterNames) {
        this.hasStableParameterNames = hasStableParameterNames;
    }
    
    public void setHasSynthesizedParameterNames(final boolean hasSynthesizedParameterNames) {
        this.hasSynthesizedParameterNames = hasSynthesizedParameterNames;
    }
    
    @NotNull
    @Override
    public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
        final List<ReceiverParameterDescriptor> contextReceiverParameters = this.contextReceiverParameters;
        if (contextReceiverParameters == null) {
            $$$reportNull$$$0(13);
        }
        return contextReceiverParameters;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return this.extensionReceiverParameter;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return this.dispatchReceiverParameter;
    }
    
    @NotNull
    @Override
    public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
        this.performOverriddenLazyCalculationIfNeeded();
        final Object o = (this.overriddenFunctions != null) ? this.overriddenFunctions : Collections.emptyList();
        if (o == null) {
            $$$reportNull$$$0(14);
        }
        return (Collection<? extends FunctionDescriptor>)o;
    }
    
    private void performOverriddenLazyCalculationIfNeeded() {
        final Function0<Collection<FunctionDescriptor>> overriddenTask = this.lazyOverriddenFunctionsTask;
        if (overriddenTask != null) {
            this.overriddenFunctions = overriddenTask.invoke();
            this.lazyOverriddenFunctionsTask = null;
        }
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(15);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        final DescriptorVisibility visibility = this.visibility;
        if (visibility == null) {
            $$$reportNull$$$0(16);
        }
        return visibility;
    }
    
    @Override
    public boolean isOperator() {
        if (this.isOperator) {
            return true;
        }
        for (final FunctionDescriptor descriptor : this.getOriginal().getOverriddenDescriptors()) {
            if (descriptor.isOperator()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isInfix() {
        if (this.isInfix) {
            return true;
        }
        for (final FunctionDescriptor descriptor : this.getOriginal().getOverriddenDescriptors()) {
            if (descriptor.isInfix()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isExternal() {
        return this.isExternal;
    }
    
    @Override
    public boolean isInline() {
        return this.isInline;
    }
    
    @Override
    public boolean isTailrec() {
        return this.isTailrec;
    }
    
    @Override
    public boolean isSuspend() {
        return this.isSuspend;
    }
    
    @Override
    public boolean isExpect() {
        return this.isExpect;
    }
    
    @Override
    public boolean isActual() {
        return this.isActual;
    }
    
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        if (this.userDataMap == null) {
            return null;
        }
        return (V)this.userDataMap.get(key);
    }
    
    @Override
    public boolean isHiddenToOvercomeSignatureClash() {
        return this.isHiddenToOvercomeSignatureClash;
    }
    
    @Override
    public void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(17);
        }
        this.overriddenFunctions = (Collection<? extends FunctionDescriptor>)overriddenDescriptors;
        for (final FunctionDescriptor function : this.overriddenFunctions) {
            if (function.isHiddenForResolutionEverywhereBesideSupercalls()) {
                this.isHiddenForResolutionEverywhereBesideSupercalls = true;
                break;
            }
        }
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<TypeParameterDescriptor> parameters = this.typeParameters;
        if (parameters == null) {
            throw new IllegalStateException("typeParameters == null for " + this);
        }
        final List<TypeParameterDescriptor> list = parameters;
        if (list == null) {
            $$$reportNull$$$0(18);
        }
        return list;
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        final List<ValueParameterDescriptor> unsubstitutedValueParameters = this.unsubstitutedValueParameters;
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(19);
        }
        return unsubstitutedValueParameters;
    }
    
    public boolean hasStableParameterNames() {
        return this.hasStableParameterNames;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        return this.hasSynthesizedParameterNames;
    }
    
    @Override
    public KotlinType getReturnType() {
        return this.unsubstitutedReturnType;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor getOriginal() {
        FunctionDescriptor functionDescriptor;
        FunctionDescriptorImpl original;
        if (this.original == this) {
            functionDescriptor = this;
            original = this;
        }
        else {
            functionDescriptor = (original = (FunctionDescriptorImpl)this.original.getOriginal());
        }
        if (original == null) {
            $$$reportNull$$$0(20);
        }
        return functionDescriptor;
    }
    
    @NotNull
    @Override
    public CallableMemberDescriptor.Kind getKind() {
        final CallableMemberDescriptor.Kind kind = this.kind;
        if (kind == null) {
            $$$reportNull$$$0(21);
        }
        return kind;
    }
    
    @Override
    public FunctionDescriptor substitute(@NotNull final TypeSubstitutor originalSubstitutor) {
        if (originalSubstitutor == null) {
            $$$reportNull$$$0(22);
        }
        if (originalSubstitutor.isEmpty()) {
            return this;
        }
        return this.newCopyBuilder(originalSubstitutor).setOriginal((CallableMemberDescriptor)this.getOriginal()).setPreserveSourceElement().setJustForTypeSubstitution(true).build();
    }
    
    @Override
    public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
        return this.isHiddenForResolutionEverywhereBesideSupercalls;
    }
    
    @NotNull
    @Override
    public CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
        final CopyConfiguration copyBuilder = this.newCopyBuilder(TypeSubstitutor.EMPTY);
        if (copyBuilder == null) {
            $$$reportNull$$$0(23);
        }
        return copyBuilder;
    }
    
    @NotNull
    protected CopyConfiguration newCopyBuilder(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(24);
        }
        return new CopyConfiguration(substitutor.getSubstitution(), this.getContainingDeclaration(), this.getModality(), this.getVisibility(), this.getKind(), this.getValueParameters(), this.getContextReceiverParameters(), this.getExtensionReceiverParameter(), this.getReturnType(), null);
    }
    
    @Nullable
    protected FunctionDescriptor doSubstitute(@NotNull final CopyConfiguration configuration) {
        if (configuration == null) {
            $$$reportNull$$$0(25);
        }
        final boolean[] wereChanges = { false };
        final Annotations resultAnnotations = (configuration.additionalAnnotations != null) ? AnnotationsKt.composeAnnotations(this.getAnnotations(), configuration.additionalAnnotations) : this.getAnnotations();
        final FunctionDescriptorImpl substitutedDescriptor = this.createSubstitutedCopy(configuration.newOwner, configuration.original, configuration.kind, configuration.name, resultAnnotations, this.getSourceToUseForCopy(configuration.preserveSourceElement, configuration.original));
        final List<TypeParameterDescriptor> unsubstitutedTypeParameters = (configuration.newTypeParameters == null) ? this.getTypeParameters() : configuration.newTypeParameters;
        final boolean[] array = wereChanges;
        final int n = 0;
        array[n] |= !unsubstitutedTypeParameters.isEmpty();
        final List<TypeParameterDescriptor> substitutedTypeParameters = new ArrayList<TypeParameterDescriptor>(unsubstitutedTypeParameters.size());
        final TypeSubstitutor substitutor = DescriptorSubstitutor.substituteTypeParameters(unsubstitutedTypeParameters, configuration.substitution, substitutedDescriptor, substitutedTypeParameters, wereChanges);
        if (substitutor == null) {
            return null;
        }
        final List<ReceiverParameterDescriptor> substitutedContextReceiverParameters = new ArrayList<ReceiverParameterDescriptor>();
        if (!configuration.newContextReceiverParameters.isEmpty()) {
            int index = 0;
            for (final ReceiverParameterDescriptor newContextReceiverParameter : configuration.newContextReceiverParameters) {
                final KotlinType substitutedContextReceiverType = substitutor.substitute(newContextReceiverParameter.getType(), Variance.IN_VARIANCE);
                if (substitutedContextReceiverType == null) {
                    return null;
                }
                final ReceiverParameterDescriptor substitutedContextReceiverParameter = DescriptorFactory.createContextReceiverParameterForCallable(substitutedDescriptor, substitutedContextReceiverType, ((ImplicitContextReceiver)newContextReceiverParameter.getValue()).getCustomLabelName(), newContextReceiverParameter.getAnnotations(), index++);
                substitutedContextReceiverParameters.add(substitutedContextReceiverParameter);
                final boolean[] array2 = wereChanges;
                final int n2 = 0;
                array2[n2] |= (substitutedContextReceiverType != newContextReceiverParameter.getType());
            }
        }
        ReceiverParameterDescriptor substitutedReceiverParameter = null;
        if (configuration.newExtensionReceiverParameter != null) {
            final KotlinType substitutedExtensionReceiverType = substitutor.substitute(configuration.newExtensionReceiverParameter.getType(), Variance.IN_VARIANCE);
            if (substitutedExtensionReceiverType == null) {
                return null;
            }
            substitutedReceiverParameter = new ReceiverParameterDescriptorImpl(substitutedDescriptor, new ExtensionReceiver(substitutedDescriptor, substitutedExtensionReceiverType, configuration.newExtensionReceiverParameter.getValue()), configuration.newExtensionReceiverParameter.getAnnotations());
            final boolean[] array3 = wereChanges;
            final int n3 = 0;
            array3[n3] |= (substitutedExtensionReceiverType != configuration.newExtensionReceiverParameter.getType());
        }
        ReceiverParameterDescriptor substitutedExpectedThis = null;
        if (configuration.dispatchReceiverParameter != null) {
            substitutedExpectedThis = configuration.dispatchReceiverParameter.substitute(substitutor);
            if (substitutedExpectedThis == null) {
                return null;
            }
            final boolean[] array4 = wereChanges;
            final int n4 = 0;
            array4[n4] |= (substitutedExpectedThis != configuration.dispatchReceiverParameter);
        }
        final List<ValueParameterDescriptor> substitutedValueParameters = getSubstitutedValueParameters(substitutedDescriptor, configuration.newValueParameterDescriptors, substitutor, configuration.dropOriginalInContainingParts, configuration.preserveSourceElement, wereChanges);
        if (substitutedValueParameters == null) {
            return null;
        }
        final KotlinType substitutedReturnType = substitutor.substitute(configuration.newReturnType, Variance.OUT_VARIANCE);
        if (substitutedReturnType == null) {
            return null;
        }
        final boolean[] array5 = wereChanges;
        final int n5 = 0;
        array5[n5] |= (substitutedReturnType != configuration.newReturnType);
        if (!wereChanges[0] && configuration.justForTypeSubstitution) {
            return this;
        }
        substitutedDescriptor.initialize(substitutedReceiverParameter, substitutedExpectedThis, substitutedContextReceiverParameters, substitutedTypeParameters, substitutedValueParameters, substitutedReturnType, configuration.newModality, configuration.newVisibility);
        substitutedDescriptor.setOperator(this.isOperator);
        substitutedDescriptor.setInfix(this.isInfix);
        substitutedDescriptor.setExternal(this.isExternal);
        substitutedDescriptor.setInline(this.isInline);
        substitutedDescriptor.setTailrec(this.isTailrec);
        substitutedDescriptor.setSuspend(this.isSuspend);
        substitutedDescriptor.setExpect(this.isExpect);
        substitutedDescriptor.setActual(this.isActual);
        substitutedDescriptor.setHasStableParameterNames(this.hasStableParameterNames);
        substitutedDescriptor.setHiddenToOvercomeSignatureClash(configuration.isHiddenToOvercomeSignatureClash);
        substitutedDescriptor.setHiddenForResolutionEverywhereBesideSupercalls(configuration.isHiddenForResolutionEverywhereBesideSupercalls);
        substitutedDescriptor.setHasSynthesizedParameterNames((configuration.newHasSynthesizedParameterNames != null) ? ((boolean)configuration.newHasSynthesizedParameterNames) : this.hasSynthesizedParameterNames);
        if (!configuration.userDataMap.isEmpty() || this.userDataMap != null) {
            final Map<CallableDescriptor.UserDataKey<?>, Object> newMap = configuration.userDataMap;
            if (this.userDataMap != null) {
                for (final Map.Entry<CallableDescriptor.UserDataKey<?>, Object> entry : this.userDataMap.entrySet()) {
                    if (!newMap.containsKey(entry.getKey())) {
                        newMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (newMap.size() == 1) {
                substitutedDescriptor.userDataMap = Collections.singletonMap(newMap.keySet().iterator().next(), newMap.values().iterator().next());
            }
            else {
                substitutedDescriptor.userDataMap = newMap;
            }
        }
        if (configuration.signatureChange || this.getInitialSignatureDescriptor() != null) {
            final FunctionDescriptor initialSignature = (this.getInitialSignatureDescriptor() != null) ? this.getInitialSignatureDescriptor() : this;
            final FunctionDescriptor initialSignatureSubstituted = initialSignature.substitute(substitutor);
            substitutedDescriptor.setInitialSignatureDescriptor(initialSignatureSubstituted);
        }
        if (configuration.copyOverrides && !this.getOriginal().getOverriddenDescriptors().isEmpty()) {
            if (configuration.substitution.isEmpty()) {
                final Function0<Collection<FunctionDescriptor>> overriddenFunctionsTask = this.lazyOverriddenFunctionsTask;
                if (overriddenFunctionsTask != null) {
                    substitutedDescriptor.lazyOverriddenFunctionsTask = overriddenFunctionsTask;
                }
                else {
                    substitutedDescriptor.setOverriddenDescriptors(this.getOverriddenDescriptors());
                }
            }
            else {
                substitutedDescriptor.lazyOverriddenFunctionsTask = new Function0<Collection<FunctionDescriptor>>() {
                    @Override
                    public Collection<FunctionDescriptor> invoke() {
                        final Collection<FunctionDescriptor> result = new SmartList<FunctionDescriptor>();
                        for (final FunctionDescriptor overriddenFunction : FunctionDescriptorImpl.this.getOverriddenDescriptors()) {
                            result.add(overriddenFunction.substitute(substitutor));
                        }
                        return result;
                    }
                };
            }
        }
        return substitutedDescriptor;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final DescriptorVisibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        final FunctionDescriptor build = (FunctionDescriptor)this.newCopyBuilder().setOwner(newOwner).setModality(modality).setVisibility(visibility).setKind(kind).setCopyOverrides(copyOverrides).build();
        if (build == null) {
            $$$reportNull$$$0(26);
        }
        return build;
    }
    
    @NotNull
    protected abstract FunctionDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor p0, @Nullable final FunctionDescriptor p1, @NotNull final CallableMemberDescriptor.Kind p2, @Nullable final Name p3, @NotNull final Annotations p4, @NotNull final SourceElement p5);
    
    @NotNull
    private SourceElement getSourceToUseForCopy(final boolean preserveSource, @Nullable final FunctionDescriptor original) {
        final SourceElement sourceElement = preserveSource ? ((original != null) ? original : this.getOriginal()).getSource() : SourceElement.NO_SOURCE;
        if (sourceElement == null) {
            $$$reportNull$$$0(27);
        }
        return sourceElement;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitFunctionDescriptor(this, data);
    }
    
    @Nullable
    public static List<ValueParameterDescriptor> getSubstitutedValueParameters(final FunctionDescriptor substitutedDescriptor, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @NotNull final TypeSubstitutor substitutor) {
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(28);
        }
        if (substitutor == null) {
            $$$reportNull$$$0(29);
        }
        return getSubstitutedValueParameters(substitutedDescriptor, unsubstitutedValueParameters, substitutor, false, false, null);
    }
    
    @Nullable
    public static List<ValueParameterDescriptor> getSubstitutedValueParameters(final FunctionDescriptor substitutedDescriptor, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @NotNull final TypeSubstitutor substitutor, final boolean dropOriginal, final boolean preserveSourceElement, @Nullable final boolean[] wereChanges) {
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(30);
        }
        if (substitutor == null) {
            $$$reportNull$$$0(31);
        }
        final List<ValueParameterDescriptor> result = new ArrayList<ValueParameterDescriptor>(unsubstitutedValueParameters.size());
        for (final ValueParameterDescriptor unsubstitutedValueParameter : unsubstitutedValueParameters) {
            final KotlinType substitutedType = substitutor.substitute(unsubstitutedValueParameter.getType(), Variance.IN_VARIANCE);
            final KotlinType varargElementType = unsubstitutedValueParameter.getVarargElementType();
            final KotlinType substituteVarargElementType = (varargElementType == null) ? null : substitutor.substitute(varargElementType, Variance.IN_VARIANCE);
            if (substitutedType == null) {
                return null;
            }
            if ((substitutedType != unsubstitutedValueParameter.getType() || varargElementType != substituteVarargElementType) && wereChanges != null) {
                wereChanges[0] = true;
            }
            Function0<List<VariableDescriptor>> destructuringVariablesAction = null;
            if (unsubstitutedValueParameter instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration) {
                final List<VariableDescriptor> destructuringVariables = ((ValueParameterDescriptorImpl.WithDestructuringDeclaration)unsubstitutedValueParameter).getDestructuringVariables();
                destructuringVariablesAction = new Function0<List<VariableDescriptor>>() {
                    @Override
                    public List<VariableDescriptor> invoke() {
                        return destructuringVariables;
                    }
                };
            }
            result.add(ValueParameterDescriptorImpl.createWithDestructuringDeclarations(substitutedDescriptor, dropOriginal ? null : unsubstitutedValueParameter, unsubstitutedValueParameter.getIndex(), unsubstitutedValueParameter.getAnnotations(), unsubstitutedValueParameter.getName(), substitutedType, unsubstitutedValueParameter.declaresDefaultValue(), unsubstitutedValueParameter.isCrossinline(), unsubstitutedValueParameter.isNoinline(), substituteVarargElementType, preserveSourceElement ? unsubstitutedValueParameter.getSource() : SourceElement.NO_SOURCE, destructuringVariablesAction));
        }
        return result;
    }
    
    @Nullable
    @Override
    public FunctionDescriptor getInitialSignatureDescriptor() {
        return this.initialSignatureDescriptor;
    }
    
    private void setInitialSignatureDescriptor(@Nullable final FunctionDescriptor initialSignatureDescriptor) {
        this.initialSignatureDescriptor = initialSignatureDescriptor;
    }
    
    public <V> void putInUserDataMap(final CallableDescriptor.UserDataKey<V> key, final Object value) {
        if (this.userDataMap == null) {
            this.userDataMap = new LinkedHashMap<CallableDescriptor.UserDataKey<?>, Object>();
        }
        this.userDataMap.put(key, value);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 9,  13,  14,  15,  16,  18,  19,  20,  
                 21,  23,  26,  27 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1: {
                args[0] = "annotations";
                break;
            }
            case 2: {
                args[0] = "name";
                break;
            }
            case 3: {
                args[0] = "kind";
                break;
            }
            case 4: {
                args[0] = "source";
                break;
            }
            case 5: {
                args[0] = "contextReceiverParameters";
                break;
            }
            case 6: {
                args[0] = "typeParameters";
                break;
            }
            case 7:
            case 28:
            case 30: {
                args[0] = "unsubstitutedValueParameters";
                break;
            }
            case 8:
            case 10: {
                args[0] = "visibility";
                break;
            }
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            }
            case 11: {
                args[0] = "unsubstitutedReturnType";
                break;
            }
            case 12: {
                args[0] = "extensionReceiverParameter";
                break;
            }
            case 17: {
                args[0] = "overriddenDescriptors";
                break;
            }
            case 22: {
                args[0] = "originalSubstitutor";
                break;
            }
            case 24:
            case 29:
            case 31: {
                args[0] = "substitutor";
                break;
            }
            case 25: {
                args[0] = "configuration";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            }
            case 9: {
                args[1] = "initialize";
                break;
            }
            case 13: {
                args[1] = "getContextReceiverParameters";
                break;
            }
            case 14: {
                args[1] = "getOverriddenDescriptors";
                break;
            }
            case 15: {
                args[1] = "getModality";
                break;
            }
            case 16: {
                args[1] = "getVisibility";
                break;
            }
            case 18: {
                args[1] = "getTypeParameters";
                break;
            }
            case 19: {
                args[1] = "getValueParameters";
                break;
            }
            case 20: {
                args[1] = "getOriginal";
                break;
            }
            case 21: {
                args[1] = "getKind";
                break;
            }
            case 23: {
                args[1] = "newCopyBuilder";
                break;
            }
            case 26: {
                args[1] = "copy";
                break;
            }
            case 27: {
                args[1] = "getSourceToUseForCopy";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 5:
            case 6:
            case 7:
            case 8: {
                args[2] = "initialize";
                break;
            }
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27: {
                break;
            }
            case 10: {
                args[2] = "setVisibility";
                break;
            }
            case 11: {
                args[2] = "setReturnType";
                break;
            }
            case 12: {
                args[2] = "setExtensionReceiverParameter";
                break;
            }
            case 17: {
                args[2] = "setOverriddenDescriptors";
                break;
            }
            case 22: {
                args[2] = "substitute";
                break;
            }
            case 24: {
                args[2] = "newCopyBuilder";
                break;
            }
            case 25: {
                args[2] = "doSubstitute";
                break;
            }
            case 28:
            case 29:
            case 30:
            case 31: {
                args[2] = "getSubstitutedValueParameters";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 9,  13,  14,  15,  16,  18,  19,  20,  
                 21,  23,  26,  27 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 9,  13,  14,  15,  16,  18,  19,  20,  
                 21,  23,  26,  27 -> new IllegalStateException(format2);
        };
    }
    
    public class CopyConfiguration implements CopyBuilder<FunctionDescriptor>
    {
        @NotNull
        protected TypeSubstitution substitution;
        @NotNull
        protected DeclarationDescriptor newOwner;
        @NotNull
        protected Modality newModality;
        @NotNull
        protected DescriptorVisibility newVisibility;
        @Nullable
        protected FunctionDescriptor original;
        @NotNull
        protected CallableMemberDescriptor.Kind kind;
        @NotNull
        protected List<ValueParameterDescriptor> newValueParameterDescriptors;
        @NotNull
        protected List<ReceiverParameterDescriptor> newContextReceiverParameters;
        @Nullable
        protected ReceiverParameterDescriptor newExtensionReceiverParameter;
        @Nullable
        protected ReceiverParameterDescriptor dispatchReceiverParameter;
        @NotNull
        protected KotlinType newReturnType;
        @Nullable
        protected Name name;
        protected boolean copyOverrides;
        protected boolean signatureChange;
        protected boolean preserveSourceElement;
        protected boolean dropOriginalInContainingParts;
        private boolean isHiddenToOvercomeSignatureClash;
        private List<TypeParameterDescriptor> newTypeParameters;
        private Annotations additionalAnnotations;
        private boolean isHiddenForResolutionEverywhereBesideSupercalls;
        private Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;
        private Boolean newHasSynthesizedParameterNames;
        protected boolean justForTypeSubstitution;
        
        public CopyConfiguration(@NotNull final TypeSubstitution substitution, @NotNull final DeclarationDescriptor newOwner, @NotNull final Modality newModality, @NotNull final DescriptorVisibility newVisibility, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final List<ValueParameterDescriptor> newValueParameterDescriptors, @Nullable final List<ReceiverParameterDescriptor> newContextReceiverParameters, @NotNull final ReceiverParameterDescriptor newExtensionReceiverParameter, @Nullable final KotlinType newReturnType, final Name name) {
            if (substitution == null) {
                $$$reportNull$$$0(0);
            }
            if (newOwner == null) {
                $$$reportNull$$$0(1);
            }
            if (newModality == null) {
                $$$reportNull$$$0(2);
            }
            if (newVisibility == null) {
                $$$reportNull$$$0(3);
            }
            if (kind == null) {
                $$$reportNull$$$0(4);
            }
            if (newValueParameterDescriptors == null) {
                $$$reportNull$$$0(5);
            }
            if (newContextReceiverParameters == null) {
                $$$reportNull$$$0(6);
            }
            if (newReturnType == null) {
                $$$reportNull$$$0(7);
            }
            this.original = null;
            this.dispatchReceiverParameter = FunctionDescriptorImpl.this.dispatchReceiverParameter;
            this.copyOverrides = true;
            this.signatureChange = false;
            this.preserveSourceElement = false;
            this.dropOriginalInContainingParts = false;
            this.isHiddenToOvercomeSignatureClash = FunctionDescriptorImpl.this.isHiddenToOvercomeSignatureClash();
            this.newTypeParameters = null;
            this.additionalAnnotations = null;
            this.isHiddenForResolutionEverywhereBesideSupercalls = FunctionDescriptorImpl.this.isHiddenForResolutionEverywhereBesideSupercalls();
            this.userDataMap = new LinkedHashMap<CallableDescriptor.UserDataKey<?>, Object>();
            this.newHasSynthesizedParameterNames = null;
            this.justForTypeSubstitution = false;
            this.substitution = substitution;
            this.newOwner = newOwner;
            this.newModality = newModality;
            this.newVisibility = newVisibility;
            this.kind = kind;
            this.newValueParameterDescriptors = newValueParameterDescriptors;
            this.newContextReceiverParameters = newContextReceiverParameters;
            this.newExtensionReceiverParameter = newExtensionReceiverParameter;
            this.newReturnType = newReturnType;
            this.name = name;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setOwner(@NotNull final DeclarationDescriptor owner) {
            if (owner == null) {
                $$$reportNull$$$0(8);
            }
            this.newOwner = owner;
            if (this == null) {
                $$$reportNull$$$0(9);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setModality(@NotNull final Modality modality) {
            if (modality == null) {
                $$$reportNull$$$0(10);
            }
            this.newModality = modality;
            if (this == null) {
                $$$reportNull$$$0(11);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setVisibility(@NotNull final DescriptorVisibility visibility) {
            if (visibility == null) {
                $$$reportNull$$$0(12);
            }
            this.newVisibility = visibility;
            if (this == null) {
                $$$reportNull$$$0(13);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setKind(@NotNull final CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                $$$reportNull$$$0(14);
            }
            this.kind = kind;
            if (this == null) {
                $$$reportNull$$$0(15);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setCopyOverrides(final boolean copyOverrides) {
            this.copyOverrides = copyOverrides;
            if (this == null) {
                $$$reportNull$$$0(16);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setName(@NotNull final Name name) {
            if (name == null) {
                $$$reportNull$$$0(17);
            }
            this.name = name;
            if (this == null) {
                $$$reportNull$$$0(18);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setValueParameters(@NotNull final List<ValueParameterDescriptor> parameters) {
            if (parameters == null) {
                $$$reportNull$$$0(19);
            }
            this.newValueParameterDescriptors = parameters;
            if (this == null) {
                $$$reportNull$$$0(20);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setTypeParameters(@NotNull final List<TypeParameterDescriptor> parameters) {
            if (parameters == null) {
                $$$reportNull$$$0(21);
            }
            this.newTypeParameters = parameters;
            if (this == null) {
                $$$reportNull$$$0(22);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setReturnType(@NotNull final KotlinType type) {
            if (type == null) {
                $$$reportNull$$$0(23);
            }
            this.newReturnType = type;
            if (this == null) {
                $$$reportNull$$$0(24);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setExtensionReceiverParameter(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter) {
            this.newExtensionReceiverParameter = extensionReceiverParameter;
            if (this == null) {
                $$$reportNull$$$0(27);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setDispatchReceiverParameter(@Nullable final ReceiverParameterDescriptor dispatchReceiverParameter) {
            this.dispatchReceiverParameter = dispatchReceiverParameter;
            if (this == null) {
                $$$reportNull$$$0(28);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setOriginal(@Nullable final CallableMemberDescriptor original) {
            this.original = (FunctionDescriptor)original;
            if (this == null) {
                $$$reportNull$$$0(29);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setSignatureChange() {
            this.signatureChange = true;
            if (this == null) {
                $$$reportNull$$$0(30);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setPreserveSourceElement() {
            this.preserveSourceElement = true;
            if (this == null) {
                $$$reportNull$$$0(31);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setDropOriginalInContainingParts() {
            this.dropOriginalInContainingParts = true;
            if (this == null) {
                $$$reportNull$$$0(32);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setHiddenToOvercomeSignatureClash() {
            this.isHiddenToOvercomeSignatureClash = true;
            if (this == null) {
                $$$reportNull$$$0(33);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setHiddenForResolutionEverywhereBesideSupercalls() {
            this.isHiddenForResolutionEverywhereBesideSupercalls = true;
            if (this == null) {
                $$$reportNull$$$0(34);
            }
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setAdditionalAnnotations(@NotNull final Annotations additionalAnnotations) {
            if (additionalAnnotations == null) {
                $$$reportNull$$$0(35);
            }
            this.additionalAnnotations = additionalAnnotations;
            if (this == null) {
                $$$reportNull$$$0(36);
            }
            return this;
        }
        
        public CopyConfiguration setHasSynthesizedParameterNames(final boolean value) {
            this.newHasSynthesizedParameterNames = value;
            return this;
        }
        
        @NotNull
        @Override
        public CopyConfiguration setSubstitution(@NotNull final TypeSubstitution substitution) {
            if (substitution == null) {
                $$$reportNull$$$0(37);
            }
            this.substitution = substitution;
            if (this == null) {
                $$$reportNull$$$0(38);
            }
            return this;
        }
        
        @NotNull
        @Override
        public <V> CopyBuilder<FunctionDescriptor> putUserData(@NotNull final CallableDescriptor.UserDataKey<V> userDataKey, final V value) {
            if (userDataKey == null) {
                $$$reportNull$$$0(39);
            }
            this.userDataMap.put(userDataKey, value);
            if (this == null) {
                $$$reportNull$$$0(40);
            }
            return this;
        }
        
        @Nullable
        @Override
        public FunctionDescriptor build() {
            return FunctionDescriptorImpl.this.doSubstitute(this);
        }
        
        @NotNull
        public CopyConfiguration setJustForTypeSubstitution(final boolean value) {
            this.justForTypeSubstitution = value;
            if (this == null) {
                $$$reportNull$$$0(42);
            }
            return this;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 9,  11,  13,  15,  16,  18,  20,  22,  
                     24,  26,  27,  28,  29,  30,  31,  32,  
                     33,  34,  36,  38,  40,  41,  42 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "substitution";
                    break;
                }
                case 1: {
                    args[0] = "newOwner";
                    break;
                }
                case 2: {
                    args[0] = "newModality";
                    break;
                }
                case 3: {
                    args[0] = "newVisibility";
                    break;
                }
                case 4:
                case 14: {
                    args[0] = "kind";
                    break;
                }
                case 5: {
                    args[0] = "newValueParameterDescriptors";
                    break;
                }
                case 6: {
                    args[0] = "newContextReceiverParameters";
                    break;
                }
                case 7: {
                    args[0] = "newReturnType";
                    break;
                }
                case 8: {
                    args[0] = "owner";
                    break;
                }
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                }
                case 10: {
                    args[0] = "modality";
                    break;
                }
                case 12: {
                    args[0] = "visibility";
                    break;
                }
                case 17: {
                    args[0] = "name";
                    break;
                }
                case 19:
                case 21: {
                    args[0] = "parameters";
                    break;
                }
                case 23: {
                    args[0] = "type";
                    break;
                }
                case 25: {
                    args[0] = "contextReceiverParameters";
                    break;
                }
                case 35: {
                    args[0] = "additionalAnnotations";
                    break;
                }
                case 39: {
                    args[0] = "userDataKey";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                }
                case 9: {
                    args[1] = "setOwner";
                    break;
                }
                case 11: {
                    args[1] = "setModality";
                    break;
                }
                case 13: {
                    args[1] = "setVisibility";
                    break;
                }
                case 15: {
                    args[1] = "setKind";
                    break;
                }
                case 16: {
                    args[1] = "setCopyOverrides";
                    break;
                }
                case 18: {
                    args[1] = "setName";
                    break;
                }
                case 20: {
                    args[1] = "setValueParameters";
                    break;
                }
                case 22: {
                    args[1] = "setTypeParameters";
                    break;
                }
                case 24: {
                    args[1] = "setReturnType";
                    break;
                }
                case 26: {
                    args[1] = "setContextReceiverParameters";
                    break;
                }
                case 27: {
                    args[1] = "setExtensionReceiverParameter";
                    break;
                }
                case 28: {
                    args[1] = "setDispatchReceiverParameter";
                    break;
                }
                case 29: {
                    args[1] = "setOriginal";
                    break;
                }
                case 30: {
                    args[1] = "setSignatureChange";
                    break;
                }
                case 31: {
                    args[1] = "setPreserveSourceElement";
                    break;
                }
                case 32: {
                    args[1] = "setDropOriginalInContainingParts";
                    break;
                }
                case 33: {
                    args[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                }
                case 34: {
                    args[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                }
                case 36: {
                    args[1] = "setAdditionalAnnotations";
                    break;
                }
                case 38: {
                    args[1] = "setSubstitution";
                    break;
                }
                case 40: {
                    args[1] = "putUserData";
                    break;
                }
                case 41: {
                    args[1] = "getSubstitution";
                    break;
                }
                case 42: {
                    args[1] = "setJustForTypeSubstitution";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 8: {
                    args[2] = "setOwner";
                    break;
                }
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42: {
                    break;
                }
                case 10: {
                    args[2] = "setModality";
                    break;
                }
                case 12: {
                    args[2] = "setVisibility";
                    break;
                }
                case 14: {
                    args[2] = "setKind";
                    break;
                }
                case 17: {
                    args[2] = "setName";
                    break;
                }
                case 19: {
                    args[2] = "setValueParameters";
                    break;
                }
                case 21: {
                    args[2] = "setTypeParameters";
                    break;
                }
                case 23: {
                    args[2] = "setReturnType";
                    break;
                }
                case 25: {
                    args[2] = "setContextReceiverParameters";
                    break;
                }
                case 35: {
                    args[2] = "setAdditionalAnnotations";
                    break;
                }
                case 37: {
                    args[2] = "setSubstitution";
                    break;
                }
                case 39: {
                    args[2] = "putUserData";
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 9,  11,  13,  15,  16,  18,  20,  22,  
                     24,  26,  27,  28,  29,  30,  31,  32,  
                     33,  34,  36,  38,  40,  41,  42 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 9,  11,  13,  15,  16,  18,  20,  22,  
                     24,  26,  27,  28,  29,  30,  31,  32,  
                     33,  34,  36,  38,  40,  41,  42 -> new IllegalStateException(format2);
            };
        }
    }
}
