// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import java.util.ArrayDeque;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n" })
public class TypeCheckerState
{
    private final boolean isErrorTypeEqualsToAnything;
    private final boolean isStubTypeEqualsToAnything;
    private final boolean allowedTypeVariable;
    @NotNull
    private final TypeSystemContext typeSystemContext;
    @NotNull
    private final AbstractTypePreparator kotlinTypePreparator;
    @NotNull
    private final AbstractTypeRefiner kotlinTypeRefiner;
    private int argumentsDepth;
    private boolean supertypesLocked;
    @Nullable
    private ArrayDeque<SimpleTypeMarker> supertypesDeque;
    @Nullable
    private Set<SimpleTypeMarker> supertypesSet;
    
    public TypeCheckerState(final boolean isErrorTypeEqualsToAnything, final boolean isStubTypeEqualsToAnything, final boolean allowedTypeVariable, @NotNull final TypeSystemContext typeSystemContext, @NotNull final AbstractTypePreparator kotlinTypePreparator, @NotNull final AbstractTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "xyz.jpenilla.announcerplus.lib.kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        this.isErrorTypeEqualsToAnything = isErrorTypeEqualsToAnything;
        this.isStubTypeEqualsToAnything = isStubTypeEqualsToAnything;
        this.allowedTypeVariable = allowedTypeVariable;
        this.typeSystemContext = typeSystemContext;
        this.kotlinTypePreparator = kotlinTypePreparator;
        this.kotlinTypeRefiner = kotlinTypeRefiner;
    }
    
    public final boolean isErrorTypeEqualsToAnything() {
        return this.isErrorTypeEqualsToAnything;
    }
    
    public final boolean isStubTypeEqualsToAnything() {
        return this.isStubTypeEqualsToAnything;
    }
    
    @NotNull
    public final TypeSystemContext getTypeSystemContext() {
        return this.typeSystemContext;
    }
    
    @NotNull
    public final KotlinTypeMarker refineType(@NotNull final KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.kotlinTypeRefiner.refineType(type);
    }
    
    @NotNull
    public final KotlinTypeMarker prepareType(@NotNull final KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.kotlinTypePreparator.prepareType(type);
    }
    
    public boolean customIsSubtypeOf(@NotNull final KotlinTypeMarker subType, @NotNull final KotlinTypeMarker superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return true;
    }
    
    @NotNull
    public LowerCapturedTypePolicy getLowerCapturedTypePolicy(@NotNull final SimpleTypeMarker subType, @NotNull final CapturedTypeMarker superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
    }
    
    @Nullable
    public Boolean addSubtypeConstraint(@NotNull final KotlinTypeMarker subType, @NotNull final KotlinTypeMarker superType, final boolean isFromNullabilityConstraint) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return null;
    }
    
    public boolean runForkingPoint(@NotNull final Function1<? super ForkPointContext, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final ForkPointContext.Default $this$runForkingPoint_u24lambda_u240 = new ForkPointContext.Default();
        final int n = 0;
        block.invoke($this$runForkingPoint_u24lambda_u240);
        return $this$runForkingPoint_u24lambda_u240.getResult();
    }
    
    @Nullable
    public final ArrayDeque<SimpleTypeMarker> getSupertypesDeque() {
        return this.supertypesDeque;
    }
    
    @Nullable
    public final Set<SimpleTypeMarker> getSupertypesSet() {
        return this.supertypesSet;
    }
    
    public final void initialize() {
        final boolean b = !this.supertypesLocked;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Supertypes were locked for " + Reflection.getOrCreateKotlinClass(this.getClass())));
        }
        this.supertypesLocked = true;
        if (this.supertypesDeque == null) {
            this.supertypesDeque = new ArrayDeque<SimpleTypeMarker>(4);
        }
        if (this.supertypesSet == null) {
            this.supertypesSet = (Set)SmartSet.Companion.create();
        }
    }
    
    public final void clear() {
        final ArrayDeque<SimpleTypeMarker> supertypesDeque = this.supertypesDeque;
        Intrinsics.checkNotNull(supertypesDeque);
        supertypesDeque.clear();
        final Set<SimpleTypeMarker> supertypesSet = this.supertypesSet;
        Intrinsics.checkNotNull(supertypesSet);
        supertypesSet.clear();
        this.supertypesLocked = false;
    }
    
    public final boolean isAllowedTypeVariable(@NotNull final KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.allowedTypeVariable) {
            final TypeSystemContext $this$isAllowedTypeVariable_u24lambda_u244 = this.typeSystemContext;
            final int n = 0;
            if ($this$isAllowedTypeVariable_u24lambda_u244.isTypeVariableType(type)) {
                return true;
            }
        }
        return false;
    }
    
    public enum LowerCapturedTypePolicy
    {
        CHECK_ONLY_LOWER, 
        CHECK_SUBTYPE_AND_LOWER, 
        SKIP_LOWER;
        
        private static final /* synthetic */ LowerCapturedTypePolicy[] $VALUES;
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])LowerCapturedTypePolicy.$VALUES);
        }
    }
    
    public abstract static class SupertypesPolicy
    {
        private SupertypesPolicy() {
        }
        
        @NotNull
        public abstract SimpleTypeMarker transformType(@NotNull final TypeCheckerState p0, @NotNull final KotlinTypeMarker p1);
        
        public static final class None extends SupertypesPolicy
        {
            @NotNull
            public static final None INSTANCE;
            
            private None() {
                super(null);
            }
            
            @NotNull
            public Void transformType(@NotNull final TypeCheckerState state, @NotNull final KotlinTypeMarker type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
            
            static {
                INSTANCE = new None();
            }
        }
        
        @SourceDebugExtension({ "SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$UpperIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n" })
        public static final class UpperIfFlexible extends SupertypesPolicy
        {
            @NotNull
            public static final UpperIfFlexible INSTANCE;
            
            private UpperIfFlexible() {
                super(null);
            }
            
            @NotNull
            @Override
            public SimpleTypeMarker transformType(@NotNull final TypeCheckerState state, @NotNull final KotlinTypeMarker type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                final TypeSystemContext $this$transformType_u24lambda_u240 = state.getTypeSystemContext();
                final int n = 0;
                return $this$transformType_u24lambda_u240.upperBoundIfFlexible(type);
            }
            
            static {
                INSTANCE = new UpperIfFlexible();
            }
        }
        
        @SourceDebugExtension({ "SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n" })
        public static final class LowerIfFlexible extends SupertypesPolicy
        {
            @NotNull
            public static final LowerIfFlexible INSTANCE;
            
            private LowerIfFlexible() {
                super(null);
            }
            
            @NotNull
            @Override
            public SimpleTypeMarker transformType(@NotNull final TypeCheckerState state, @NotNull final KotlinTypeMarker type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                final TypeSystemContext $this$transformType_u24lambda_u240 = state.getTypeSystemContext();
                final int n = 0;
                return $this$transformType_u24lambda_u240.lowerBoundIfFlexible(type);
            }
            
            static {
                INSTANCE = new LowerIfFlexible();
            }
        }
        
        public abstract static class DoCustomTransform extends SupertypesPolicy
        {
            public DoCustomTransform() {
                super(null);
            }
        }
    }
    
    public interface ForkPointContext
    {
        void fork(@NotNull final Function0<Boolean> p0);
        
        public static final class Default implements ForkPointContext
        {
            private boolean result;
            
            public final boolean getResult() {
                return this.result;
            }
            
            @Override
            public void fork(@NotNull final Function0<Boolean> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                if (this.result) {
                    return;
                }
                this.result = block.invoke();
            }
        }
    }
}
