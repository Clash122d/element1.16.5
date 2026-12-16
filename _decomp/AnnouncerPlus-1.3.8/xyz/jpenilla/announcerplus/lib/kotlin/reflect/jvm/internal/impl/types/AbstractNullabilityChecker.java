// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayDeque;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n+ 2 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n132#2,16:861\n148#2,13:878\n132#2,16:891\n148#2,13:908\n1#3:877\n1#3:907\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n*L\n804#1:861,16\n804#1:878,13\n818#1:891,16\n818#1:908,13\n804#1:877\n818#1:907\n*E\n" })
public final class AbstractNullabilityChecker
{
    @NotNull
    public static final AbstractNullabilityChecker INSTANCE;
    
    private AbstractNullabilityChecker() {
    }
    
    public final boolean isPossibleSubtype(@NotNull final TypeCheckerState state, @NotNull final SimpleTypeMarker subType, @NotNull final SimpleTypeMarker superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return this.runIsPossibleSubtype(state, subType, superType);
    }
    
    private final boolean runIsPossibleSubtype(final TypeCheckerState state, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        final TypeSystemContext $this$runIsPossibleSubtype_u24lambda_u243 = state.getTypeSystemContext();
        final int n = 0;
        if (AbstractTypeChecker.RUN_SLOW_ASSERTIONS) {
            final boolean b = $this$runIsPossibleSubtype_u24lambda_u243.isSingleClassifierType(subType) || $this$runIsPossibleSubtype_u24lambda_u243.isIntersection($this$runIsPossibleSubtype_u24lambda_u243.typeConstructor(subType)) || state.isAllowedTypeVariable(subType);
            if (_Assertions.ENABLED && !b) {
                final int n2 = 0;
                throw new AssertionError((Object)("Not singleClassifierType and not intersection subType: " + subType));
            }
            final boolean b2 = $this$runIsPossibleSubtype_u24lambda_u243.isSingleClassifierType(superType) || state.isAllowedTypeVariable(superType);
            if (_Assertions.ENABLED && !b2) {
                final int n3 = 0;
                throw new AssertionError((Object)("Not singleClassifierType superType: " + superType));
            }
        }
        return $this$runIsPossibleSubtype_u24lambda_u243.isMarkedNullable(superType) || ($this$runIsPossibleSubtype_u24lambda_u243.isDefinitelyNotNullType(subType) || $this$runIsPossibleSubtype_u24lambda_u243.isNotNullTypeParameter(subType)) || (subType instanceof CapturedTypeMarker && $this$runIsPossibleSubtype_u24lambda_u243.isProjectionNotNull((CapturedTypeMarker)subType)) || AbstractNullabilityChecker.INSTANCE.hasNotNullSupertype(state, subType, TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE) || (!$this$runIsPossibleSubtype_u24lambda_u243.isDefinitelyNotNullType(superType) && !AbstractNullabilityChecker.INSTANCE.hasNotNullSupertype(state, superType, TypeCheckerState.SupertypesPolicy.UpperIfFlexible.INSTANCE) && !$this$runIsPossibleSubtype_u24lambda_u243.isClassType(subType) && AbstractNullabilityChecker.INSTANCE.hasPathByNotMarkedNullableNodes(state, subType, $this$runIsPossibleSubtype_u24lambda_u243.typeConstructor(superType)));
    }
    
    public final boolean hasNotNullSupertype(@NotNull final TypeCheckerState $this$hasNotNullSupertype, @NotNull final SimpleTypeMarker type, @NotNull final TypeCheckerState.SupertypesPolicy supertypesPolicy) {
        Intrinsics.checkNotNullParameter($this$hasNotNullSupertype, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        final TypeSystemContext $this$hasNotNullSupertype_u24lambda_u246 = $this$hasNotNullSupertype.getTypeSystemContext();
        final int n = 0;
        final TypeCheckerState this_$iv = $this$hasNotNullSupertype;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it = type;
        int n2 = 0;
        boolean b;
        if (($this$hasNotNullSupertype_u24lambda_u246.isClassType(it) && !$this$hasNotNullSupertype_u24lambda_u246.isMarkedNullable(it)) || $this$hasNotNullSupertype_u24lambda_u246.isDefinitelyNotNullType(it)) {
            b = true;
        }
        else {
            this_$iv.initialize();
            final ArrayDeque<SimpleTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            Intrinsics.checkNotNull(supertypesDeque);
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<SimpleTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            Intrinsics.checkNotNull(supertypesSet);
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(type);
            while (!deque$iv.isEmpty()) {
                if (visitedSupertypes$iv.size() > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt___CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null)).toString());
                }
                final SimpleTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                Intrinsics.checkNotNull(current$iv);
                if (!set.add(current$iv)) {
                    continue;
                }
                it = current$iv;
                final int n3 = 0;
                final TypeCheckerState.SupertypesPolicy it$iv = $this$hasNotNullSupertype_u24lambda_u246.isMarkedNullable(it) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : supertypesPolicy;
                final int n4 = 0;
                final TypeCheckerState.SupertypesPolicy supertypesPolicy2 = Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ? null : it$iv;
                if (supertypesPolicy2 == null) {
                    continue;
                }
                final TypeCheckerState.SupertypesPolicy policy$iv = supertypesPolicy2;
                final TypeSystemContext $this$anySupertype_u24lambda_u243$iv = this_$iv.getTypeSystemContext();
                final int n5 = 0;
                final Collection supertypes$iv = $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv));
                for (final KotlinTypeMarker supertype$iv : supertypes$iv) {
                    final SimpleTypeMarker newType$iv = it = policy$iv.transformType(this_$iv, supertype$iv);
                    n2 = 0;
                    if (($this$hasNotNullSupertype_u24lambda_u246.isClassType(it) && !$this$hasNotNullSupertype_u24lambda_u246.isMarkedNullable(it)) || $this$hasNotNullSupertype_u24lambda_u246.isDefinitelyNotNullType(it)) {
                        this_$iv.clear();
                        b = true;
                        return b;
                    }
                    deque$iv.add(newType$iv);
                }
            }
            this_$iv.clear();
            b = false;
        }
        return b;
    }
    
    public final boolean hasPathByNotMarkedNullableNodes(@NotNull final TypeCheckerState state, @NotNull final SimpleTypeMarker start, @NotNull final TypeConstructorMarker end) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        final TypeSystemContext $this$hasPathByNotMarkedNullableNodes_u24lambda_u249 = state.getTypeSystemContext();
        final int n = 0;
        final TypeCheckerState this_$iv = state;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it = start;
        int n2 = 0;
        boolean b;
        if (AbstractNullabilityChecker.INSTANCE.isApplicableAsEndNode(state, it, end)) {
            b = true;
        }
        else {
            this_$iv.initialize();
            final ArrayDeque<SimpleTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            Intrinsics.checkNotNull(supertypesDeque);
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<SimpleTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            Intrinsics.checkNotNull(supertypesSet);
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(start);
            while (!deque$iv.isEmpty()) {
                if (visitedSupertypes$iv.size() > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + CollectionsKt___CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null)).toString());
                }
                final SimpleTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                Intrinsics.checkNotNull(current$iv);
                if (!set.add(current$iv)) {
                    continue;
                }
                it = current$iv;
                final int n3 = 0;
                final TypeCheckerState.SupertypesPolicy it$iv = $this$hasPathByNotMarkedNullableNodes_u24lambda_u249.isMarkedNullable(it) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : ((TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE);
                final int n4 = 0;
                final TypeCheckerState.SupertypesPolicy supertypesPolicy = Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ? null : it$iv;
                if (supertypesPolicy == null) {
                    continue;
                }
                final TypeCheckerState.SupertypesPolicy policy$iv = supertypesPolicy;
                final TypeSystemContext $this$anySupertype_u24lambda_u243$iv = this_$iv.getTypeSystemContext();
                final int n5 = 0;
                final Collection supertypes$iv = $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv));
                for (final KotlinTypeMarker supertype$iv : supertypes$iv) {
                    final SimpleTypeMarker newType$iv = it = policy$iv.transformType(this_$iv, supertype$iv);
                    n2 = 0;
                    if (AbstractNullabilityChecker.INSTANCE.isApplicableAsEndNode(state, it, end)) {
                        this_$iv.clear();
                        b = true;
                        return b;
                    }
                    deque$iv.add(newType$iv);
                }
            }
            this_$iv.clear();
            b = false;
        }
        return b;
    }
    
    private final boolean isApplicableAsEndNode(final TypeCheckerState state, final SimpleTypeMarker type, final TypeConstructorMarker end) {
        final TypeSystemContext $this$isApplicableAsEndNode_u24lambda_u2410 = state.getTypeSystemContext();
        final int n = 0;
        return $this$isApplicableAsEndNode_u24lambda_u2410.isNothing(type) || (!$this$isApplicableAsEndNode_u24lambda_u2410.isMarkedNullable(type) && ((state.isStubTypeEqualsToAnything() && $this$isApplicableAsEndNode_u24lambda_u2410.isStubType(type)) || $this$isApplicableAsEndNode_u24lambda_u2410.areEqualTypeConstructors($this$isApplicableAsEndNode_u24lambda_u2410.typeConstructor(type), end)));
    }
    
    static {
        INSTANCE = new AbstractNullabilityChecker();
    }
}
