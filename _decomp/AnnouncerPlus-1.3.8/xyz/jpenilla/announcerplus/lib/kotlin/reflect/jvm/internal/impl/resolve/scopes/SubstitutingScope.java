// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Iterator;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Substitutable;
import java.util.HashMap;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nSubstitutingScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubstitutingScope.kt\norg/jetbrains/kotlin/resolve/scopes/SubstitutingScope\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n381#2,3:112\n384#2,4:116\n19#3:115\n1#4:120\n*S KotlinDebug\n*F\n+ 1 SubstitutingScope.kt\norg/jetbrains/kotlin/resolve/scopes/SubstitutingScope\n*L\n52#1:112,3\n52#1:116,4\n54#1:115\n*E\n" })
public final class SubstitutingScope implements MemberScope
{
    @NotNull
    private final MemberScope workerScope;
    @NotNull
    private final Lazy substitutor$delegate;
    @NotNull
    private final TypeSubstitutor capturingSubstitutor;
    @Nullable
    private Map<DeclarationDescriptor, DeclarationDescriptor> substitutedDescriptors;
    @NotNull
    private final Lazy _allDescriptors$delegate;
    
    public SubstitutingScope(@NotNull final MemberScope workerScope, @NotNull final TypeSubstitutor givenSubstitutor) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        Intrinsics.checkNotNullParameter(givenSubstitutor, "givenSubstitutor");
        this.workerScope = workerScope;
        this.substitutor$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new SubstitutingScope$$Lambda$0(givenSubstitutor));
        final TypeSubstitution substitution = givenSubstitutor.getSubstitution();
        Intrinsics.checkNotNullExpressionValue(substitution, "getSubstitution(...)");
        this.capturingSubstitutor = CapturedTypeConstructorKt.wrapWithCapturingSubstitution$default(substitution, false, 1, null).buildSubstitutor();
        this._allDescriptors$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new SubstitutingScope$$Lambda$1(this));
    }
    
    private final Collection<DeclarationDescriptor> get_allDescriptors() {
        return this._allDescriptors$delegate.getValue();
    }
    
    private final <D extends DeclarationDescriptor> D substitute(final D descriptor) {
        if (this.capturingSubstitutor.isEmpty()) {
            return descriptor;
        }
        if (this.substitutedDescriptors == null) {
            this.substitutedDescriptors = new HashMap<DeclarationDescriptor, DeclarationDescriptor>();
        }
        final Map<DeclarationDescriptor, DeclarationDescriptor> substitutedDescriptors = this.substitutedDescriptors;
        Intrinsics.checkNotNull(substitutedDescriptors);
        final Map $this$getOrPut$iv = substitutedDescriptors;
        final int $i$f$getOrPut = 0;
        final Object value$iv = $this$getOrPut$iv.get(descriptor);
        Object o2;
        if (value$iv == null) {
            final int n = 0;
            if (!(descriptor instanceof Substitutable)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + descriptor).toString());
            }
            final Object $this$sure$iv = ((Substitutable)descriptor).substitute(this.capturingSubstitutor);
            final int $i$f$sure = 0;
            final Object o = $this$sure$iv;
            if (o == null) {
                final int n2 = 0;
                throw new AssertionError((Object)("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + descriptor + " substitution fails"));
            }
            final Object answer$iv = o;
            $this$getOrPut$iv.put(descriptor, answer$iv);
            o2 = answer$iv;
        }
        else {
            o2 = value$iv;
        }
        final DeclarationDescriptor substituted = (DeclarationDescriptor)o2;
        Intrinsics.checkNotNull(substituted, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return (D)substituted;
    }
    
    private final <D extends DeclarationDescriptor> Collection<D> substitute(final Collection<? extends D> descriptors) {
        if (this.capturingSubstitutor.isEmpty()) {
            return (Collection<D>)descriptors;
        }
        if (descriptors.isEmpty()) {
            return (Collection<D>)descriptors;
        }
        final LinkedHashSet result = CollectionsKt.newLinkedHashSetWithExpectedSize(descriptors.size());
        for (final DeclarationDescriptor descriptor : descriptors) {
            final DeclarationDescriptor substitute = this.substitute(descriptor);
            result.add(substitute);
        }
        return result;
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.substitute(this.workerScope.getContributedVariables(name, location));
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        final ClassifierDescriptor contributedClassifier = this.workerScope.getContributedClassifier(name, location);
        ClassifierDescriptor classifierDescriptor;
        if (contributedClassifier != null) {
            final ClassifierDescriptor it = contributedClassifier;
            final int n = 0;
            classifierDescriptor = this.substitute(it);
        }
        else {
            classifierDescriptor = null;
        }
        return classifierDescriptor;
    }
    
    @NotNull
    @Override
    public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.substitute(this.workerScope.getContributedFunctions(name, location));
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return this.get_allDescriptors();
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.workerScope.getFunctionNames();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.workerScope.getVariableNames();
    }
    
    @Nullable
    @Override
    public Set<Name> getClassifierNames() {
        return this.workerScope.getClassifierNames();
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        DefaultImpls.recordLookup(this, name, location);
    }
    
    private static final TypeSubstitutor substitutor_delegate$lambda$0(final TypeSubstitutor $givenSubstitutor) {
        Intrinsics.checkNotNullParameter($givenSubstitutor, "$givenSubstitutor");
        return $givenSubstitutor.getSubstitution().buildSubstitutor();
    }
    
    private static final Collection _allDescriptors_delegate$lambda$1(final SubstitutingScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.substitute((Collection<? extends DeclarationDescriptor>)ResolutionScope.DefaultImpls.getContributedDescriptors$default(this$0.workerScope, null, null, 3, null));
    }
}
