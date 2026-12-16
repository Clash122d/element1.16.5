// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeConstructor.kt\norg/jetbrains/kotlin/types/AbstractTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n" })
public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor
{
    @NotNull
    private final NotNullLazyValue<Supertypes> supertypes;
    private final boolean shouldReportCyclicScopeWithCompanionWarning;
    
    public AbstractTypeConstructor(@NotNull final StorageManager storageManager) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.supertypes = storageManager.createLazyValueWithPostCompute((Function0<? extends Supertypes>)new AbstractTypeConstructor$$Lambda$0(this), (Function1<? super Boolean, ? extends Supertypes>)AbstractTypeConstructor$$Lambda$1.INSTANCE, (Function1<? super Supertypes, Unit>)new AbstractTypeConstructor$$Lambda$2(this));
    }
    
    @NotNull
    @Override
    public List<KotlinType> getSupertypes() {
        return this.supertypes.invoke().getSupertypesWithoutCycles();
    }
    
    @NotNull
    @Override
    public TypeConstructor refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return new ModuleViewTypeConstructor(kotlinTypeRefiner);
    }
    
    private final Collection<KotlinType> computeNeighbours(final TypeConstructor $this$computeNeighbours, final boolean useCompanions) {
        final AbstractTypeConstructor abstractTypeConstructor = ($this$computeNeighbours instanceof AbstractTypeConstructor) ? ((AbstractTypeConstructor)$this$computeNeighbours) : null;
        if (abstractTypeConstructor != null) {
            final AbstractTypeConstructor abstractClassifierDescriptor = abstractTypeConstructor;
            final int n = 0;
            final List<Object> plus = CollectionsKt___CollectionsKt.plus((Collection<?>)abstractClassifierDescriptor.supertypes.invoke().getAllSupertypes(), (Iterable<?>)abstractClassifierDescriptor.getAdditionalNeighboursInSupertypeGraph(useCompanions));
            if (plus != null) {
                return (Collection<KotlinType>)plus;
            }
        }
        Collection<KotlinType> supertypes;
        Intrinsics.checkNotNullExpressionValue(supertypes = $this$computeNeighbours.getSupertypes(), "getSupertypes(...)");
        return supertypes;
    }
    
    @NotNull
    protected abstract Collection<KotlinType> computeSupertypes();
    
    @NotNull
    protected abstract SupertypeLoopChecker getSupertypeLoopChecker();
    
    protected void reportSupertypeLoopError(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }
    
    @NotNull
    protected List<KotlinType> processSupertypesWithoutCycles(@NotNull final List<KotlinType> supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        return supertypes;
    }
    
    protected void reportScopesLoopError(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }
    
    protected boolean getShouldReportCyclicScopeWithCompanionWarning() {
        return this.shouldReportCyclicScopeWithCompanionWarning;
    }
    
    @NotNull
    protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(final boolean useCompanions) {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Nullable
    protected KotlinType defaultSupertypeIfEmpty() {
        return null;
    }
    
    private static final Supertypes supertypes$lambda$0(final AbstractTypeConstructor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return new Supertypes(this$0.computeSupertypes());
    }
    
    private static final Supertypes supertypes$lambda$1(final boolean it) {
        return new Supertypes(CollectionsKt__CollectionsJVMKt.listOf(ErrorUtils.INSTANCE.getErrorTypeForLoopInSupertypes()));
    }
    
    private static final Iterable supertypes$lambda$7$lambda$2(final AbstractTypeConstructor this$0, final TypeConstructor it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.computeNeighbours(it, false);
    }
    
    private static final Unit supertypes$lambda$7$lambda$3(final AbstractTypeConstructor this$0, final KotlinType it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.reportSupertypeLoopError(it);
        return Unit.INSTANCE;
    }
    
    private static final Iterable supertypes$lambda$7$lambda$5(final AbstractTypeConstructor this$0, final TypeConstructor it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.computeNeighbours(it, true);
    }
    
    private static final Unit supertypes$lambda$7$lambda$6(final AbstractTypeConstructor this$0, final KotlinType it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.reportScopesLoopError(it);
        return Unit.INSTANCE;
    }
    
    private static final Unit supertypes$lambda$7(final AbstractTypeConstructor this$0, final Supertypes supertypes) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        Collection resultWithoutCycles = this$0.getSupertypeLoopChecker().findLoopsInSupertypesAndDisconnect(this$0, supertypes.getAllSupertypes(), new AbstractTypeConstructor$$Lambda$3(this$0), new AbstractTypeConstructor$$Lambda$4(this$0));
        if (resultWithoutCycles.isEmpty()) {
            final KotlinType defaultSupertypeIfEmpty = this$0.defaultSupertypeIfEmpty();
            List<KotlinType> list;
            Object emptyList;
            if (defaultSupertypeIfEmpty != null) {
                final KotlinType it = defaultSupertypeIfEmpty;
                final int n = 0;
                emptyList = (list = CollectionsKt__CollectionsJVMKt.listOf(it));
            }
            else {
                emptyList = (list = null);
            }
            if (list == null) {
                emptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            resultWithoutCycles = (Collection)emptyList;
        }
        if (this$0.getShouldReportCyclicScopeWithCompanionWarning()) {
            this$0.getSupertypeLoopChecker().findLoopsInSupertypesAndDisconnect(this$0, resultWithoutCycles, new AbstractTypeConstructor$$Lambda$5(this$0), new AbstractTypeConstructor$$Lambda$6(this$0));
        }
        final Collection collection = resultWithoutCycles;
        List<KotlinType> list2 = (collection instanceof List) ? ((List<KotlinType>)collection) : null;
        if (list2 == null) {
            list2 = CollectionsKt___CollectionsKt.toList((Iterable<? extends KotlinType>)resultWithoutCycles);
        }
        supertypes.setSupertypesWithoutCycles(this$0.processSupertypesWithoutCycles(list2));
        return Unit.INSTANCE;
    }
    
    private final class ModuleViewTypeConstructor implements TypeConstructor
    {
        @NotNull
        private final KotlinTypeRefiner kotlinTypeRefiner;
        @NotNull
        private final Lazy refinedSupertypes$delegate;
        
        public ModuleViewTypeConstructor(final KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
            this.kotlinTypeRefiner = kotlinTypeRefiner;
            this.refinedSupertypes$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new AbstractTypeConstructor$ModuleViewTypeConstructor$$Lambda$0(this, AbstractTypeConstructor.this));
        }
        
        private final List<KotlinType> getRefinedSupertypes() {
            return this.refinedSupertypes$delegate.getValue();
        }
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            final List<TypeParameterDescriptor> parameters = AbstractTypeConstructor.this.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            return parameters;
        }
        
        @NotNull
        @Override
        public List<KotlinType> getSupertypes() {
            return this.getRefinedSupertypes();
        }
        
        @Override
        public boolean isDenotable() {
            return AbstractTypeConstructor.this.isDenotable();
        }
        
        @NotNull
        @Override
        public ClassifierDescriptor getDeclarationDescriptor() {
            return AbstractTypeConstructor.this.getDeclarationDescriptor();
        }
        
        @NotNull
        @Override
        public KotlinBuiltIns getBuiltIns() {
            final KotlinBuiltIns builtIns = AbstractTypeConstructor.this.getBuiltIns();
            Intrinsics.checkNotNullExpressionValue(builtIns, "getBuiltIns(...)");
            return builtIns;
        }
        
        @NotNull
        @Override
        public TypeConstructor refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
            return AbstractTypeConstructor.this.refine(kotlinTypeRefiner);
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return AbstractTypeConstructor.this.equals(other);
        }
        
        @Override
        public int hashCode() {
            return AbstractTypeConstructor.this.hashCode();
        }
        
        @NotNull
        @Override
        public String toString() {
            return AbstractTypeConstructor.this.toString();
        }
        
        private static final List refinedSupertypes_delegate$lambda$0(final ModuleViewTypeConstructor this$0, final AbstractTypeConstructor this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            return KotlinTypeRefinerKt.refineTypes(this$0.kotlinTypeRefiner, this$1.getSupertypes());
        }
    }
    
    private static final class Supertypes
    {
        @NotNull
        private final Collection<KotlinType> allSupertypes;
        @NotNull
        private List<? extends KotlinType> supertypesWithoutCycles;
        
        public Supertypes(@NotNull final Collection<? extends KotlinType> allSupertypes) {
            Intrinsics.checkNotNullParameter(allSupertypes, "allSupertypes");
            this.allSupertypes = (Collection<KotlinType>)allSupertypes;
            this.supertypesWithoutCycles = CollectionsKt__CollectionsJVMKt.listOf(ErrorUtils.INSTANCE.getErrorTypeForLoopInSupertypes());
        }
        
        @NotNull
        public final Collection<KotlinType> getAllSupertypes() {
            return this.allSupertypes;
        }
        
        @NotNull
        public final List<KotlinType> getSupertypesWithoutCycles() {
            return (List<KotlinType>)this.supertypesWithoutCycles;
        }
        
        public final void setSupertypesWithoutCycles(@NotNull final List<? extends KotlinType> <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.supertypesWithoutCycles = <set-?>;
        }
    }
}
