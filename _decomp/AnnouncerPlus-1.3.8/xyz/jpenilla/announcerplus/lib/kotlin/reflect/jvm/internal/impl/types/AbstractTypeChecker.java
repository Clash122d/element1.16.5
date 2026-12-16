// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayDeque;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 TypeSystemContext.kt\norg/jetbrains/kotlin/types/model/TypeSystemContextKt\n*L\n1#1,860:1\n1#2:861\n1#2:878\n1#2:933\n1#2:971\n132#3,16:862\n148#3,13:879\n46#3,8:903\n132#3,16:917\n148#3,13:934\n132#3,16:955\n148#3,13:972\n1628#4,3:892\n1557#4:895\n1628#4,3:896\n1557#4:899\n1628#4,3:900\n1734#4,3:911\n1734#4,3:914\n774#4:947\n865#4:948\n866#4:954\n1368#4:985\n1454#4,5:986\n1755#4,3:991\n1755#4,3:994\n582#5,5:949\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n*L\n355#1:878\n647#1:933\n717#1:971\n355#1:862,16\n355#1:879,13\n500#1:903,8\n647#1:917,16\n647#1:934,13\n717#1:955,16\n717#1:972,13\n398#1:892,3\n401#1:895\n401#1:896,3\n414#1:899\n414#1:900,3\n586#1:911,3\n597#1:914,3\n692#1:947\n692#1:948\n692#1:954\n726#1:985\n726#1:986,5\n308#1:991,3\n316#1:994,3\n693#1:949,5\n*E\n" })
public final class AbstractTypeChecker
{
    @NotNull
    public static final AbstractTypeChecker INSTANCE;
    @JvmField
    public static boolean RUN_SLOW_ASSERTIONS;
    
    private AbstractTypeChecker() {
    }
    
    @JvmOverloads
    public final boolean isSubtypeOf(@NotNull final TypeCheckerState state, @NotNull final KotlinTypeMarker subType, @NotNull final KotlinTypeMarker superType, final boolean isFromNullabilityConstraint) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return subType == superType || (state.customIsSubtypeOf(subType, superType) && this.completeIsSubTypeOf(state, subType, superType, isFromNullabilityConstraint));
    }
    
    public static /* synthetic */ boolean isSubtypeOf$default(final AbstractTypeChecker abstractTypeChecker, final TypeCheckerState state, final KotlinTypeMarker subType, final KotlinTypeMarker superType, boolean isFromNullabilityConstraint, final int n, final Object o) {
        if ((n & 0x8) != 0x0) {
            isFromNullabilityConstraint = false;
        }
        return abstractTypeChecker.isSubtypeOf(state, subType, superType, isFromNullabilityConstraint);
    }
    
    public final boolean equalTypes(@NotNull final TypeCheckerState state, @NotNull final KotlinTypeMarker a, @NotNull final KotlinTypeMarker b) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        final TypeSystemContext $this$equalTypes_u24lambda_u241 = state.getTypeSystemContext();
        final int n = 0;
        if (a == b) {
            return true;
        }
        if (AbstractTypeChecker.INSTANCE.isCommonDenotableType($this$equalTypes_u24lambda_u241, a) && AbstractTypeChecker.INSTANCE.isCommonDenotableType($this$equalTypes_u24lambda_u241, b)) {
            final KotlinTypeMarker refinedA = state.prepareType(state.refineType(a));
            final KotlinTypeMarker refinedB = state.prepareType(state.refineType(b));
            final SimpleTypeMarker simpleA = $this$equalTypes_u24lambda_u241.lowerBoundIfFlexible(refinedA);
            if (!$this$equalTypes_u24lambda_u241.areEqualTypeConstructors($this$equalTypes_u24lambda_u241.typeConstructor(refinedA), $this$equalTypes_u24lambda_u241.typeConstructor(refinedB))) {
                return false;
            }
            if ($this$equalTypes_u24lambda_u241.argumentsCount(simpleA) == 0) {
                return $this$equalTypes_u24lambda_u241.hasFlexibleNullability(refinedA) || $this$equalTypes_u24lambda_u241.hasFlexibleNullability(refinedB) || $this$equalTypes_u24lambda_u241.isMarkedNullable(simpleA) == $this$equalTypes_u24lambda_u241.isMarkedNullable($this$equalTypes_u24lambda_u241.lowerBoundIfFlexible(refinedB));
            }
        }
        return isSubtypeOf$default(AbstractTypeChecker.INSTANCE, state, a, b, false, 8, null) && isSubtypeOf$default(AbstractTypeChecker.INSTANCE, state, b, a, false, 8, null);
    }
    
    private final boolean completeIsSubTypeOf(final TypeCheckerState state, final KotlinTypeMarker subType, final KotlinTypeMarker superType, final boolean isFromNullabilityConstraint) {
        final TypeSystemContext $this$completeIsSubTypeOf_u24lambda_u244 = state.getTypeSystemContext();
        final int n = 0;
        final KotlinTypeMarker preparedSubType = state.prepareType(state.refineType(subType));
        final KotlinTypeMarker preparedSuperType = state.prepareType(state.refineType(superType));
        final Boolean checkSubtypeForSpecialCases = AbstractTypeChecker.INSTANCE.checkSubtypeForSpecialCases(state, $this$completeIsSubTypeOf_u24lambda_u244.lowerBoundIfFlexible(preparedSubType), $this$completeIsSubTypeOf_u24lambda_u244.upperBoundIfFlexible(preparedSuperType));
        if (checkSubtypeForSpecialCases != null) {
            final boolean it = checkSubtypeForSpecialCases;
            final int n2 = 0;
            state.addSubtypeConstraint(preparedSubType, preparedSuperType, isFromNullabilityConstraint);
            return it;
        }
        final Boolean addSubtypeConstraint = state.addSubtypeConstraint(preparedSubType, preparedSuperType, isFromNullabilityConstraint);
        if (addSubtypeConstraint != null) {
            final boolean it = addSubtypeConstraint;
            final int n3 = 0;
            return it;
        }
        return AbstractTypeChecker.INSTANCE.isSubtypeOfForSingleClassifierType(state, $this$completeIsSubTypeOf_u24lambda_u244.lowerBoundIfFlexible(preparedSubType), $this$completeIsSubTypeOf_u24lambda_u244.upperBoundIfFlexible(preparedSuperType));
    }
    
    private final Boolean checkSubtypeForIntegerLiteralType(final TypeCheckerState state, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        final TypeSystemContext $this$checkSubtypeForIntegerLiteralType_u24lambda_u247 = state.getTypeSystemContext();
        final int n = 0;
        if (!$this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(subType) && !$this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(superType)) {
            return null;
        }
        if (checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeOrCapturedOne($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, subType) && checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeOrCapturedOne($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, superType)) {
            return true;
        }
        if ($this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(subType)) {
            if (checkSubtypeForIntegerLiteralType$lambda$7$isTypeInIntegerLiteralType($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, state, subType, superType, false)) {
                return true;
            }
        }
        else if ($this$checkSubtypeForIntegerLiteralType_u24lambda_u247.isIntegerLiteralType(superType) && (checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeInIntersectionComponents($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, subType) || checkSubtypeForIntegerLiteralType$lambda$7$isTypeInIntegerLiteralType($this$checkSubtypeForIntegerLiteralType_u24lambda_u247, state, superType, subType, true))) {
            return true;
        }
        return null;
    }
    
    private final boolean hasNothingSupertype(final TypeCheckerState state, final SimpleTypeMarker type) {
        final TypeSystemContext $this$hasNothingSupertype_u24lambda_u2410 = state.getTypeSystemContext();
        final int n = 0;
        final TypeConstructorMarker typeConstructor = $this$hasNothingSupertype_u24lambda_u2410.typeConstructor(type);
        if ($this$hasNothingSupertype_u24lambda_u2410.isClassTypeConstructor(typeConstructor)) {
            return $this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor(typeConstructor);
        }
        final TypeCheckerState this_$iv = state;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it = type;
        int n2 = 0;
        boolean b;
        if ($this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2410.typeConstructor(it))) {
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
                final TypeCheckerState.SupertypesPolicy it$iv = $this$hasNothingSupertype_u24lambda_u2410.isClassType(it) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : ((TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE);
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
                    if ($this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2410.typeConstructor(it))) {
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
    
    private final boolean isSubtypeOfForSingleClassifierType(final TypeCheckerState state, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //     4: astore          $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //     6: iconst_0       
        //     7: istore          $i$a$-with-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1
        //     9: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.RUN_SLOW_ASSERTIONS:Z
        //    12: ifeq            183
        //    15: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //    17: aload_2         /* subType */
        //    18: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isSingleClassifierType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //    23: ifne            55
        //    26: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //    28: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //    30: aload_2         /* subType */
        //    31: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //    36: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isIntersection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    41: ifne            55
        //    44: aload_1         /* state */
        //    45: aload_2         /* subType */
        //    46: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    49: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.isAllowedTypeVariable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //    52: ifeq            59
        //    55: iconst_1       
        //    56: goto            60
        //    59: iconst_0       
        //    60: istore          6
        //    62: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    65: ifeq            108
        //    68: iload           6
        //    70: ifne            108
        //    73: iconst_0       
        //    74: istore          $i$a$-assert-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$1
        //    76: new             Ljava/lang/StringBuilder;
        //    79: dup            
        //    80: invokespecial   java/lang/StringBuilder.<init>:()V
        //    83: ldc_w           "Not singleClassifierType and not intersection subType: "
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: aload_2         /* subType */
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    93: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    96: astore          null
        //    98: new             Ljava/lang/AssertionError;
        //   101: dup            
        //   102: aload           7
        //   104: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   107: athrow         
        //   108: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   110: aload_3         /* superType */
        //   111: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isSingleClassifierType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   116: ifne            130
        //   119: aload_1         /* state */
        //   120: aload_3         /* superType */
        //   121: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   124: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.isAllowedTypeVariable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   127: ifeq            134
        //   130: iconst_1       
        //   131: goto            135
        //   134: iconst_0       
        //   135: istore          6
        //   137: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //   140: ifeq            183
        //   143: iload           6
        //   145: ifne            183
        //   148: iconst_0       
        //   149: istore          $i$a$-assert-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$2
        //   151: new             Ljava/lang/StringBuilder;
        //   154: dup            
        //   155: invokespecial   java/lang/StringBuilder.<init>:()V
        //   158: ldc_w           "Not singleClassifierType superType: "
        //   161: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   164: aload_3         /* superType */
        //   165: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   168: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   171: astore          null
        //   173: new             Ljava/lang/AssertionError;
        //   176: dup            
        //   177: aload           7
        //   179: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   182: athrow         
        //   183: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker;
        //   186: aload_1         /* state */
        //   187: aload_2         /* subType */
        //   188: aload_3         /* superType */
        //   189: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker.isPossibleSubtype:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   192: ifne            197
        //   195: iconst_0       
        //   196: ireturn        
        //   197: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   200: aload_1         /* state */
        //   201: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   203: aload_2         /* subType */
        //   204: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   207: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.lowerBoundIfFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   212: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   214: aload_3         /* superType */
        //   215: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   218: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.upperBoundIfFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   223: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.checkSubtypeForIntegerLiteralType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Ljava/lang/Boolean;
        //   226: dup            
        //   227: ifnull          257
        //   230: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   233: istore          it
        //   235: iconst_0       
        //   236: istore          $i$a$-let-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$3
        //   238: aload_1         /* state */
        //   239: aload_2         /* subType */
        //   240: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   243: aload_3         /* superType */
        //   244: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   247: iconst_0       
        //   248: iconst_4       
        //   249: aconst_null    
        //   250: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.addSubtypeConstraint$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;ZILjava/lang/Object;)Ljava/lang/Boolean;
        //   253: pop            
        //   254: iload           it
        //   256: ireturn        
        //   257: pop            
        //   258: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   260: aload_3         /* superType */
        //   261: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   266: astore          superConstructor
        //   268: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   270: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   272: aload_2         /* subType */
        //   273: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   278: aload           superConstructor
        //   280: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.areEqualTypeConstructors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //   285: ifeq            302
        //   288: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   290: aload           superConstructor
        //   292: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.parametersCount:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   297: ifne            302
        //   300: iconst_1       
        //   301: ireturn        
        //   302: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   304: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   306: aload_3         /* superType */
        //   307: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   312: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isAnyConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //   317: ifeq            322
        //   320: iconst_1       
        //   321: ireturn        
        //   322: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   325: aload_1         /* state */
        //   326: aload_2         /* subType */
        //   327: aload           superConstructor
        //   329: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.findCorrespondingSupertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //   332: astore          $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   334: iconst_0       
        //   335: istore          $i$a$-with-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$supertypesWithSameConstructor$1
        //   337: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   339: invokeinterface java/util/List.size:()I
        //   344: iconst_1       
        //   345: if_icmple       505
        //   348: aload_1         /* state */
        //   349: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //   352: astore          11
        //   354: aload           11
        //   356: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemInferenceExtensionContext;
        //   359: ifeq            370
        //   362: aload           11
        //   364: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemInferenceExtensionContext;
        //   367: goto            371
        //   370: aconst_null    
        //   371: dup            
        //   372: ifnull          392
        //   375: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemInferenceExtensionContext.isK2:()Z
        //   380: iconst_1       
        //   381: if_icmpne       388
        //   384: iconst_1       
        //   385: goto            394
        //   388: iconst_0       
        //   389: goto            394
        //   392: pop            
        //   393: iconst_0       
        //   394: ifeq            505
        //   397: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   399: checkcast       Ljava/lang/Iterable;
        //   402: astore          12
        //   404: new             Ljava/util/LinkedHashSet;
        //   407: dup            
        //   408: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   411: checkcast       Ljava/util/Set;
        //   414: checkcast       Ljava/util/Collection;
        //   417: astore          11
        //   419: nop            
        //   420: iconst_0       
        //   421: istore          $i$f$mapTo
        //   423: aload           $this$mapTo$iv
        //   425: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   430: astore          14
        //   432: aload           14
        //   434: invokeinterface java/util/Iterator.hasNext:()Z
        //   439: ifeq            500
        //   442: aload           14
        //   444: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   449: astore          item$iv
        //   451: aload           destination$iv
        //   453: aload           item$iv
        //   455: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   458: astore          16
        //   460: astore          17
        //   462: iconst_0       
        //   463: istore          $i$a$-mapTo-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$supertypesWithSameConstructor$1$1
        //   465: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   467: aload_1         /* state */
        //   468: aload           it
        //   470: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   473: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.prepareType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   476: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asSimpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   481: dup            
        //   482: ifnonnull       488
        //   485: pop            
        //   486: aload           it
        //   488: aload           17
        //   490: swap           
        //   491: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   496: pop            
        //   497: goto            432
        //   500: aload           destination$iv
        //   502: goto            627
        //   505: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   507: checkcast       Ljava/lang/Iterable;
        //   510: astore          $this$map$iv
        //   512: iconst_0       
        //   513: istore          $i$f$map
        //   515: aload           $this$map$iv
        //   517: astore          13
        //   519: new             Ljava/util/ArrayList;
        //   522: dup            
        //   523: aload           $this$map$iv
        //   525: bipush          10
        //   527: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   530: invokespecial   java/util/ArrayList.<init>:(I)V
        //   533: checkcast       Ljava/util/Collection;
        //   536: astore          destination$iv$iv
        //   538: iconst_0       
        //   539: istore          $i$f$mapTo
        //   541: aload           $this$mapTo$iv$iv
        //   543: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   548: astore          16
        //   550: aload           16
        //   552: invokeinterface java/util/Iterator.hasNext:()Z
        //   557: ifeq            618
        //   560: aload           16
        //   562: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   567: astore          item$iv$iv
        //   569: aload           destination$iv$iv
        //   571: aload           item$iv$iv
        //   573: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   576: astore          19
        //   578: astore          17
        //   580: iconst_0       
        //   581: istore          $i$a$-map-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$supertypesWithSameConstructor$1$2
        //   583: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   585: aload_1         /* state */
        //   586: aload           it
        //   588: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   591: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.prepareType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   594: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asSimpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   599: dup            
        //   600: ifnonnull       606
        //   603: pop            
        //   604: aload           it
        //   606: aload           17
        //   608: swap           
        //   609: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   614: pop            
        //   615: goto            550
        //   618: aload           destination$iv$iv
        //   620: checkcast       Ljava/util/List;
        //   623: nop            
        //   624: checkcast       Ljava/util/Collection;
        //   627: nop            
        //   628: nop            
        //   629: astore          supertypesWithSameConstructor
        //   631: aload           supertypesWithSameConstructor
        //   633: invokeinterface java/util/Collection.size:()I
        //   638: tableswitch {
        //                0: 660
        //                1: 669
        //          default: 696
        //        }
        //   660: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   663: aload_1         /* state */
        //   664: aload_2         /* subType */
        //   665: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.hasNothingSupertype:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   668: ireturn        
        //   669: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   672: aload_1         /* state */
        //   673: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   675: aload           supertypesWithSameConstructor
        //   677: checkcast       Ljava/lang/Iterable;
        //   680: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.first:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   683: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   686: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asArgumentList:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //   691: aload_3         /* superType */
        //   692: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   695: ireturn        
        //   696: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/ArgumentList;
        //   699: dup            
        //   700: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   702: aload           superConstructor
        //   704: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.parametersCount:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   709: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/ArgumentList.<init>:(I)V
        //   712: astore          newArguments
        //   714: iconst_0       
        //   715: istore          anyNonOutParameter
        //   717: iconst_0       
        //   718: istore          index
        //   720: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   722: aload           superConstructor
        //   724: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.parametersCount:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   729: istore          12
        //   731: iload           index
        //   733: iload           12
        //   735: if_icmpge       1031
        //   738: iload           anyNonOutParameter
        //   740: ifne            767
        //   743: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   745: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   747: aload           superConstructor
        //   749: iload           index
        //   751: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //   756: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getVariance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   761: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.OUT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   764: if_acmpeq       771
        //   767: iconst_1       
        //   768: goto            772
        //   771: iconst_0       
        //   772: istore          anyNonOutParameter
        //   774: iload           anyNonOutParameter
        //   776: ifne            1025
        //   779: aload           supertypesWithSameConstructor
        //   781: checkcast       Ljava/lang/Iterable;
        //   784: astore          $this$map$iv
        //   786: iconst_0       
        //   787: istore          $i$f$map
        //   789: aload           $this$map$iv
        //   791: astore          16
        //   793: new             Ljava/util/ArrayList;
        //   796: dup            
        //   797: aload           $this$map$iv
        //   799: bipush          10
        //   801: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   804: invokespecial   java/util/ArrayList.<init>:(I)V
        //   807: checkcast       Ljava/util/Collection;
        //   810: astore          destination$iv$iv
        //   812: iconst_0       
        //   813: istore          $i$f$mapTo
        //   815: aload           $this$mapTo$iv$iv
        //   817: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   822: astore          19
        //   824: aload           19
        //   826: invokeinterface java/util/Iterator.hasNext:()Z
        //   831: ifeq            991
        //   834: aload           19
        //   836: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   841: astore          item$iv$iv
        //   843: aload           destination$iv$iv
        //   845: aload           item$iv$iv
        //   847: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   850: astore          21
        //   852: astore          22
        //   854: iconst_0       
        //   855: istore          $i$a$-map-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$allProjections$1
        //   857: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   859: aload           it
        //   861: iload           index
        //   863: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getArgumentOrNull:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   868: dup            
        //   869: ifnull          926
        //   872: astore          24
        //   874: aload           24
        //   876: astore          it
        //   878: iconst_0       
        //   879: istore          $i$a$-takeIf-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$allProjections$1$1
        //   881: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   883: aload           it
        //   885: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getVariance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   890: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.INV:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   893: if_acmpne       900
        //   896: iconst_1       
        //   897: goto            901
        //   900: iconst_0       
        //   901: ifeq            909
        //   904: aload           24
        //   906: goto            910
        //   909: aconst_null    
        //   910: dup            
        //   911: ifnull          926
        //   914: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   916: swap           
        //   917: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   922: dup            
        //   923: ifnonnull       979
        //   926: pop            
        //   927: new             Ljava/lang/IllegalStateException;
        //   930: dup            
        //   931: new             Ljava/lang/StringBuilder;
        //   934: dup            
        //   935: invokespecial   java/lang/StringBuilder.<init>:()V
        //   938: ldc_w           "Incorrect type: "
        //   941: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   944: aload           it
        //   946: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   949: ldc_w           ", subType: "
        //   952: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   955: aload_2         /* subType */
        //   956: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   959: ldc_w           ", superType: "
        //   962: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   965: aload_3         /* superType */
        //   966: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   969: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   972: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   975: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   978: athrow         
        //   979: aload           22
        //   981: swap           
        //   982: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   987: pop            
        //   988: goto            824
        //   991: aload           destination$iv$iv
        //   993: checkcast       Ljava/util/List;
        //   996: nop            
        //   997: astore          allProjections
        //   999: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //  1001: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //  1003: aload           allProjections
        //  1005: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.intersectTypes:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //  1010: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asTypeArgument:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //  1015: astore          intersection
        //  1017: aload           newArguments
        //  1019: aload           intersection
        //  1021: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/ArgumentList.add:(Ljava/lang/Object;)Z
        //  1024: pop            
        //  1025: iinc            index, 1
        //  1028: goto            731
        //  1031: iload           anyNonOutParameter
        //  1033: ifne            1054
        //  1036: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //  1039: aload_1         /* state */
        //  1040: aload           newArguments
        //  1042: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //  1045: aload_3         /* superType */
        //  1046: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //  1049: ifeq            1054
        //  1052: iconst_1       
        //  1053: ireturn        
        //  1054: aload_1         /* state */
        //  1055: aload           supertypesWithSameConstructor
        //  1057: aload_1         /* state */
        //  1058: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //  1060: aload_3         /* superType */
        //  1061: astore          27
        //  1063: astore          28
        //  1065: astore          29
        //  1067: astore          30
        //  1069: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker$$Lambda$0;
        //  1072: dup            
        //  1073: aload           30
        //  1075: aload           29
        //  1077: aload           28
        //  1079: aload           27
        //  1081: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker$$Lambda$0.<init>:(Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)V
        //  1084: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.runForkingPoint:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Z
        //  1087: ireturn        
        //    StackMapTable: 00 2B FF 00 37 00 05 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 00 03 40 01 2F 15 03 40 01 2F 0D 7B 07 00 8C FD 00 2C 00 07 01 6F 13 FE 00 2F 00 00 07 01 78 40 07 01 7B 10 43 07 01 7B 41 01 FF 00 25 00 0F 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 00 00 00 00 07 00 D8 00 00 07 01 1E 00 00 FF 00 37 00 12 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 00 00 00 00 07 00 D8 00 00 07 01 1E 00 00 07 00 D8 00 01 07 00 6D FF 00 0B 00 0C 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 00 00 00 00 07 00 D8 00 00 FF 00 04 00 0A 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 00 00 07 01 78 00 00 FF 00 2C 00 11 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 00 00 00 00 00 00 00 07 00 D8 00 07 01 1E 00 00 FF 00 37 00 12 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 00 00 00 00 00 00 00 07 00 D8 00 07 01 1E 07 00 D8 00 01 07 00 6D F8 00 0B FF 00 08 00 07 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 00 01 07 00 D8 FF 00 20 00 03 00 07 00 0F 07 00 6D 00 00 FF 00 08 00 08 00 07 00 0F 00 07 00 6D 07 00 52 00 00 07 00 D8 00 00 FF 00 1A 00 08 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 00 FF 00 22 00 0D 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 07 01 A0 01 01 01 00 00 FF 00 23 00 0D 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 07 01 A0 00 01 01 00 00 03 40 01 FF 00 33 00 14 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 07 01 A0 01 01 01 00 00 00 00 07 00 D8 00 07 01 1E 00 00 FF 00 4B 00 19 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 07 01 A0 01 01 01 00 00 00 00 07 00 D8 00 07 01 1E 00 07 00 6D 07 00 D8 00 07 01 BB 00 00 40 01 F9 00 07 40 07 01 BB FF 00 0F 00 16 00 00 07 00 6D 07 00 6D 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 6D 00 01 07 00 04 FF 00 34 00 17 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 07 01 A0 01 01 01 00 00 00 00 07 00 D8 00 07 01 1E 00 00 07 00 D8 00 01 07 00 50 FF 00 0B 00 12 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 07 01 A0 01 01 01 00 00 00 00 07 00 D8 00 00 FF 00 21 00 0D 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 6F 07 00 D8 00 07 01 A0 01 01 01 00 00 FF 00 05 00 0B 00 07 00 0F 00 07 00 6D 07 00 52 00 00 07 00 D8 00 07 01 A0 01 00 00 F8 00 16
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean isTypeVariableAgainstStarProjectionForSelfType(final TypeSystemContext $this$isTypeVariableAgainstStarProjectionForSelfType, final KotlinTypeMarker subArgumentType, final KotlinTypeMarker superArgumentType, final TypeConstructorMarker selfConstructor) {
        final SimpleTypeMarker simpleSubArgumentType = $this$isTypeVariableAgainstStarProjectionForSelfType.asSimpleType(subArgumentType);
        if (!(simpleSubArgumentType instanceof CapturedTypeMarker) || $this$isTypeVariableAgainstStarProjectionForSelfType.isOldCapturedType((CapturedTypeMarker)simpleSubArgumentType) || !$this$isTypeVariableAgainstStarProjectionForSelfType.isStarProjection($this$isTypeVariableAgainstStarProjectionForSelfType.projection($this$isTypeVariableAgainstStarProjectionForSelfType.typeConstructor((CapturedTypeMarker)simpleSubArgumentType)))) {
            return false;
        }
        if ($this$isTypeVariableAgainstStarProjectionForSelfType.captureStatus((CapturedTypeMarker)simpleSubArgumentType) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        final TypeConstructorMarker typeConstructor = $this$isTypeVariableAgainstStarProjectionForSelfType.typeConstructor(superArgumentType);
        final TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker = (typeConstructor instanceof TypeVariableTypeConstructorMarker) ? ((TypeVariableTypeConstructorMarker)typeConstructor) : null;
        if (typeVariableTypeConstructorMarker == null) {
            return false;
        }
        final TypeVariableTypeConstructorMarker typeVariableConstructor = typeVariableTypeConstructorMarker;
        final TypeParameterMarker typeParameter = $this$isTypeVariableAgainstStarProjectionForSelfType.getTypeParameter(typeVariableConstructor);
        return typeParameter != null && $this$isTypeVariableAgainstStarProjectionForSelfType.hasRecursiveBounds(typeParameter, selfConstructor);
    }
    
    public final boolean isSubtypeForSameConstructor(@NotNull final TypeCheckerState $this$isSubtypeForSameConstructor, @NotNull final TypeArgumentListMarker capturedSubArguments, @NotNull final SimpleTypeMarker superType) {
        Intrinsics.checkNotNullParameter($this$isSubtypeForSameConstructor, "<this>");
        Intrinsics.checkNotNullParameter(capturedSubArguments, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(superType, "superType");
        final TypeSystemContext $this$isSubtypeForSameConstructor_u24lambda_u2425 = $this$isSubtypeForSameConstructor.getTypeSystemContext();
        final int n = 0;
        final TypeConstructorMarker superTypeConstructor = $this$isSubtypeForSameConstructor_u24lambda_u2425.typeConstructor(superType);
        final int argumentsCount = $this$isSubtypeForSameConstructor_u24lambda_u2425.size(capturedSubArguments);
        final int parametersCount = $this$isSubtypeForSameConstructor_u24lambda_u2425.parametersCount(superTypeConstructor);
        if (argumentsCount != parametersCount || argumentsCount != $this$isSubtypeForSameConstructor_u24lambda_u2425.argumentsCount(superType)) {
            return false;
        }
        for (int index = 0; index < parametersCount; ++index) {
            final TypeArgumentMarker superProjection = $this$isSubtypeForSameConstructor_u24lambda_u2425.getArgument(superType, index);
            if (!$this$isSubtypeForSameConstructor_u24lambda_u2425.isStarProjection(superProjection)) {
                final KotlinTypeMarker superArgumentType = $this$isSubtypeForSameConstructor_u24lambda_u2425.getType(superProjection);
                final TypeArgumentMarker it = $this$isSubtypeForSameConstructor_u24lambda_u2425.get(capturedSubArguments, index);
                final int n2 = 0;
                final boolean b = $this$isSubtypeForSameConstructor_u24lambda_u2425.getVariance(it) == TypeVariance.INV;
                if (_Assertions.ENABLED && !b) {
                    final int n3 = 0;
                    throw new AssertionError((Object)("Incorrect sub argument: " + it));
                }
                final KotlinTypeMarker subArgumentType = $this$isSubtypeForSameConstructor_u24lambda_u2425.getType(it);
                final TypeVariance effectiveVariance = AbstractTypeChecker.INSTANCE.effectiveVariance($this$isSubtypeForSameConstructor_u24lambda_u2425.getVariance($this$isSubtypeForSameConstructor_u24lambda_u2425.getParameter(superTypeConstructor, index)), $this$isSubtypeForSameConstructor_u24lambda_u2425.getVariance(superProjection));
                if (effectiveVariance == null) {
                    return $this$isSubtypeForSameConstructor.isErrorTypeEqualsToAnything();
                }
                final TypeVariance variance = effectiveVariance;
                final boolean isTypeVariableAgainstStarProjectionForSelfType = variance == TypeVariance.INV && (AbstractTypeChecker.INSTANCE.isTypeVariableAgainstStarProjectionForSelfType($this$isSubtypeForSameConstructor_u24lambda_u2425, subArgumentType, superArgumentType, superTypeConstructor) || AbstractTypeChecker.INSTANCE.isTypeVariableAgainstStarProjectionForSelfType($this$isSubtypeForSameConstructor_u24lambda_u2425, superArgumentType, subArgumentType, superTypeConstructor));
                if (!isTypeVariableAgainstStarProjectionForSelfType) {
                    final TypeCheckerState this_$iv = $this$isSubtypeForSameConstructor;
                    final int $i$f$runWithArgumentsSettings$compiler_common = 0;
                    if (TypeCheckerState.access$getArgumentsDepth(this_$iv) > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + subArgumentType).toString());
                    }
                    TypeCheckerState.access$setArgumentsDepth(this_$iv, TypeCheckerState.access$getArgumentsDepth(this_$iv) + 1);
                    final TypeCheckerState $this$isSubtypeForSameConstructor_u24lambda_u2425_u24lambda_u2424 = this_$iv;
                    final int n4 = 0;
                    final boolean result$iv = switch (WhenMappings.$EnumSwitchMapping$0[variance.ordinal()]) {
                        case 1 -> AbstractTypeChecker.INSTANCE.equalTypes($this$isSubtypeForSameConstructor_u24lambda_u2425_u24lambda_u2424, subArgumentType, superArgumentType);
                        case 2 -> isSubtypeOf$default(AbstractTypeChecker.INSTANCE, $this$isSubtypeForSameConstructor_u24lambda_u2425_u24lambda_u2424, subArgumentType, superArgumentType, false, 8, null);
                        case 3 -> isSubtypeOf$default(AbstractTypeChecker.INSTANCE, $this$isSubtypeForSameConstructor_u24lambda_u2425_u24lambda_u2424, superArgumentType, subArgumentType, false, 8, null);
                        default -> throw new NoWhenBranchMatchedException();
                    };
                    TypeCheckerState.access$setArgumentsDepth(this_$iv, TypeCheckerState.access$getArgumentsDepth(this_$iv) - 1);
                    final boolean correctArgument = result$iv;
                    if (!correctArgument) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    private final boolean isCommonDenotableType(final TypeSystemContext $this$isCommonDenotableType, final KotlinTypeMarker type) {
        return $this$isCommonDenotableType.isDenotable($this$isCommonDenotableType.typeConstructor(type)) && !$this$isCommonDenotableType.isDynamic(type) && !$this$isCommonDenotableType.isDefinitelyNotNullType(type) && !$this$isCommonDenotableType.isNotNullTypeParameter(type) && !$this$isCommonDenotableType.isFlexibleWithDifferentTypeConstructors(type);
    }
    
    @Nullable
    public final TypeVariance effectiveVariance(@NotNull final TypeVariance declared, @NotNull final TypeVariance useSite) {
        Intrinsics.checkNotNullParameter(declared, "declared");
        Intrinsics.checkNotNullParameter(useSite, "useSite");
        if (declared == TypeVariance.INV) {
            return useSite;
        }
        if (useSite == TypeVariance.INV) {
            return declared;
        }
        if (declared == useSite) {
            return declared;
        }
        return null;
    }
    
    private final boolean isStubTypeSubtypeOfAnother(final TypeSystemContext $this$isStubTypeSubtypeOfAnother, final SimpleTypeMarker a, final SimpleTypeMarker b) {
        final DefinitelyNotNullTypeMarker definitelyNotNullType = $this$isStubTypeSubtypeOfAnother.asDefinitelyNotNullType(a);
        SimpleTypeMarker original;
        if (definitelyNotNullType == null || (original = $this$isStubTypeSubtypeOfAnother.original(definitelyNotNullType)) == null) {
            original = a;
        }
        final SimpleTypeMarker originalA = original;
        final DefinitelyNotNullTypeMarker definitelyNotNullType2 = $this$isStubTypeSubtypeOfAnother.asDefinitelyNotNullType(b);
        SimpleTypeMarker original2;
        if (definitelyNotNullType2 == null || (original2 = $this$isStubTypeSubtypeOfAnother.original(definitelyNotNullType2)) == null) {
            original2 = b;
        }
        final SimpleTypeMarker originalB = original2;
        return $this$isStubTypeSubtypeOfAnother.typeConstructor(originalA) == $this$isStubTypeSubtypeOfAnother.typeConstructor(originalB) && ($this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(a) || !$this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(b)) && (!$this$isStubTypeSubtypeOfAnother.isMarkedNullable(a) || $this$isStubTypeSubtypeOfAnother.isMarkedNullable(b));
    }
    
    private final Boolean checkSubtypeForSpecialCases(final TypeCheckerState state, final SimpleTypeMarker subType, final SimpleTypeMarker superType) {
        final TypeSystemContext $this$checkSubtypeForSpecialCases_u24lambda_u2429 = state.getTypeSystemContext();
        final int n = 0;
        if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isError(subType) || $this$checkSubtypeForSpecialCases_u24lambda_u2429.isError(superType)) {
            if (state.isErrorTypeEqualsToAnything()) {
                return true;
            }
            if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(subType) && !$this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(superType)) {
                return false;
            }
            return AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes($this$checkSubtypeForSpecialCases_u24lambda_u2429, $this$checkSubtypeForSpecialCases_u24lambda_u2429.withNullability(subType, false), $this$checkSubtypeForSpecialCases_u24lambda_u2429.withNullability(superType, false));
        }
        else {
            if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubTypeForBuilderInference(subType) && $this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubTypeForBuilderInference(superType)) {
                return AbstractTypeChecker.INSTANCE.isStubTypeSubtypeOfAnother($this$checkSubtypeForSpecialCases_u24lambda_u2429, subType, superType) || state.isStubTypeEqualsToAnything();
            }
            if ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubType(subType) || $this$checkSubtypeForSpecialCases_u24lambda_u2429.isStubType(superType)) {
                return state.isStubTypeEqualsToAnything();
            }
            final DefinitelyNotNullTypeMarker definitelyNotNullType = $this$checkSubtypeForSpecialCases_u24lambda_u2429.asDefinitelyNotNullType(superType);
            SimpleTypeMarker original;
            if (definitelyNotNullType == null || (original = $this$checkSubtypeForSpecialCases_u24lambda_u2429.original(definitelyNotNullType)) == null) {
                original = superType;
            }
            final SimpleTypeMarker superOriginalType = original;
            final CapturedTypeMarker capturedType;
            final CapturedTypeMarker superTypeCaptured = capturedType = $this$checkSubtypeForSpecialCases_u24lambda_u2429.asCapturedType(superOriginalType);
            final KotlinTypeMarker lowerType = (capturedType != null) ? $this$checkSubtypeForSpecialCases_u24lambda_u2429.lowerType(capturedType) : null;
            if (superTypeCaptured != null && lowerType != null) {
                final KotlinTypeMarker nullableLowerType = $this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(superType) ? $this$checkSubtypeForSpecialCases_u24lambda_u2429.withNullability(lowerType, true) : ($this$checkSubtypeForSpecialCases_u24lambda_u2429.isDefinitelyNotNullType(superType) ? $this$checkSubtypeForSpecialCases_u24lambda_u2429.makeDefinitelyNotNullOrNotNull(lowerType) : lowerType);
                switch (WhenMappings.$EnumSwitchMapping$1[state.getLowerCapturedTypePolicy(subType, superTypeCaptured).ordinal()]) {
                    case 1: {
                        return isSubtypeOf$default(AbstractTypeChecker.INSTANCE, state, subType, nullableLowerType, false, 8, null);
                    }
                    case 2: {
                        if (isSubtypeOf$default(AbstractTypeChecker.INSTANCE, state, subType, nullableLowerType, false, 8, null)) {
                            return true;
                        }
                        break;
                    }
                    case 3: {
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            final TypeConstructorMarker superTypeConstructor = $this$checkSubtypeForSpecialCases_u24lambda_u2429.typeConstructor(superType);
            if (!$this$checkSubtypeForSpecialCases_u24lambda_u2429.isIntersection(superTypeConstructor)) {
                final TypeConstructorMarker subTypeConstructor = $this$checkSubtypeForSpecialCases_u24lambda_u2429.typeConstructor(subType);
                if (!(subType instanceof CapturedTypeMarker)) {
                    if (!$this$checkSubtypeForSpecialCases_u24lambda_u2429.isIntersection(subTypeConstructor)) {
                        return null;
                    }
                    final Iterable $this$all$iv = $this$checkSubtypeForSpecialCases_u24lambda_u2429.supertypes(subTypeConstructor);
                    final int $i$f$all = 0;
                    boolean b = false;
                    Label_0734: {
                        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                            b = true;
                        }
                        else {
                            for (final Object element$iv : $this$all$iv) {
                                final KotlinTypeMarker it = (KotlinTypeMarker)element$iv;
                                final int n2 = 0;
                                if (!(it instanceof CapturedTypeMarker)) {
                                    b = false;
                                    break Label_0734;
                                }
                            }
                            b = true;
                        }
                    }
                    if (!b) {
                        return null;
                    }
                }
                final TypeParameterMarker typeParameter = AbstractTypeChecker.INSTANCE.getTypeParameterForArgumentInBaseIfItEqualToTarget(state.getTypeSystemContext(), superType, subType);
                if (typeParameter != null && $this$checkSubtypeForSpecialCases_u24lambda_u2429.hasRecursiveBounds(typeParameter, $this$checkSubtypeForSpecialCases_u24lambda_u2429.typeConstructor(superType))) {
                    return true;
                }
                return null;
            }
            final boolean b2 = !$this$checkSubtypeForSpecialCases_u24lambda_u2429.isMarkedNullable(superType);
            if (_Assertions.ENABLED && !b2) {
                final int n3 = 0;
                throw new AssertionError((Object)("Intersection type should not be marked nullable!: " + superType));
            }
            final Iterable $this$all$iv2 = $this$checkSubtypeForSpecialCases_u24lambda_u2429.supertypes(superTypeConstructor);
            final int $i$f$all2 = 0;
            boolean b3;
            if ($this$all$iv2 instanceof Collection && ((Collection)$this$all$iv2).isEmpty()) {
                b3 = true;
            }
            else {
                for (final Object element$iv2 : $this$all$iv2) {
                    final KotlinTypeMarker it2 = (KotlinTypeMarker)element$iv2;
                    final int n4 = 0;
                    if (!isSubtypeOf$default(AbstractTypeChecker.INSTANCE, state, subType, it2, false, 8, null)) {
                        b3 = false;
                        return b3;
                    }
                }
                b3 = true;
            }
            return b3;
        }
    }
    
    private final TypeParameterMarker getTypeParameterForArgumentInBaseIfItEqualToTarget(final TypeSystemContext $this$getTypeParameterForArgumentInBaseIfItEqualToTarget, final KotlinTypeMarker baseType, final KotlinTypeMarker targetType) {
        for (int i = 0; i < $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.argumentsCount(baseType); ++i) {
            final TypeArgumentMarker it = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.getArgument(baseType, i);
            final int n = 0;
            final TypeArgumentMarker typeArgumentMarker = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isStarProjection(it) ? null : it;
            if (typeArgumentMarker != null) {
                final KotlinTypeMarker type = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.getType(typeArgumentMarker);
                if (type != null) {
                    final KotlinTypeMarker typeArgument = type;
                    final boolean areBothTypesCaptured = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isCapturedType($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.originalIfDefinitelyNotNullable($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.lowerBoundIfFlexible(typeArgument))) && $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isCapturedType($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.originalIfDefinitelyNotNullable($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.lowerBoundIfFlexible(targetType)));
                    if (Intrinsics.areEqual(typeArgument, targetType) || (areBothTypesCaptured && Intrinsics.areEqual($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.typeConstructor(typeArgument), $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.typeConstructor(targetType)))) {
                        return $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.getParameter($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.typeConstructor(baseType), i);
                    }
                    final TypeParameterMarker typeParameterForArgumentInBaseIfItEqualToTarget = this.getTypeParameterForArgumentInBaseIfItEqualToTarget($this$getTypeParameterForArgumentInBaseIfItEqualToTarget, typeArgument, targetType);
                    if (typeParameterForArgumentInBaseIfItEqualToTarget != null) {
                        final TypeParameterMarker it2 = typeParameterForArgumentInBaseIfItEqualToTarget;
                        final int n2 = 0;
                        return it2;
                    }
                }
            }
        }
        return null;
    }
    
    private final List<SimpleTypeMarker> collectAllSupertypesWithGivenTypeConstructor(final TypeCheckerState state, final SimpleTypeMarker subType, final TypeConstructorMarker superConstructor) {
        final TypeSystemContext $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435 = state.getTypeSystemContext();
        final int n = 0;
        final List<SimpleTypeMarker> fastCorrespondingSupertypes = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.fastCorrespondingSupertypes(subType, superConstructor);
        if (fastCorrespondingSupertypes != null) {
            final List it = fastCorrespondingSupertypes;
            final int n2 = 0;
            return it;
        }
        if (!$this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.isClassTypeConstructor(superConstructor) && $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.isClassType(subType)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.isCommonFinalClassConstructor(superConstructor)) {
            List<SimpleTypeMarker> list;
            if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.typeConstructor(subType), superConstructor)) {
                SimpleTypeMarker captureFromArguments;
                if ((captureFromArguments = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.captureFromArguments(subType, CaptureStatus.FOR_SUBTYPING)) == null) {
                    captureFromArguments = subType;
                }
                list = CollectionsKt__CollectionsJVMKt.listOf(captureFromArguments);
            }
            else {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            return list;
        }
        final List result = new SmartList();
        final TypeCheckerState this_$iv = state;
        final int $i$f$anySupertype = 0;
        SimpleTypeMarker it2 = subType;
        int n3 = 0;
        if (!false) {
            this_$iv.initialize();
            final ArrayDeque<SimpleTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            Intrinsics.checkNotNull(supertypesDeque);
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<SimpleTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            Intrinsics.checkNotNull(supertypesSet);
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(subType);
            while (!deque$iv.isEmpty()) {
                if (visitedSupertypes$iv.size() > 1000) {
                    throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + CollectionsKt___CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null)).toString());
                }
                final SimpleTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                Intrinsics.checkNotNull(current$iv);
                if (!set.add(current$iv)) {
                    continue;
                }
                it2 = current$iv;
                final int n4 = 0;
                SimpleTypeMarker captureFromArguments2;
                if ((captureFromArguments2 = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.captureFromArguments(it2, CaptureStatus.FOR_SUBTYPING)) == null) {
                    captureFromArguments2 = it2;
                }
                final SimpleTypeMarker current = captureFromArguments2;
                TypeCheckerState.SupertypesPolicy supertypesPolicy;
                if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.typeConstructor(current), superConstructor)) {
                    result.add(current);
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                }
                else {
                    supertypesPolicy = (($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.argumentsCount(current) == 0) ? TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE : state.getTypeSystemContext().substitutionSupertypePolicy(current));
                }
                final TypeCheckerState.SupertypesPolicy it$iv = supertypesPolicy;
                final int n5 = 0;
                final TypeCheckerState.SupertypesPolicy supertypesPolicy2 = Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ? null : it$iv;
                if (supertypesPolicy2 == null) {
                    continue;
                }
                final TypeCheckerState.SupertypesPolicy policy$iv = supertypesPolicy2;
                final TypeSystemContext $this$anySupertype_u24lambda_u243$iv = this_$iv.getTypeSystemContext();
                final int n6 = 0;
                final Collection supertypes$iv = $this$anySupertype_u24lambda_u243$iv.supertypes($this$anySupertype_u24lambda_u243$iv.typeConstructor(current$iv));
                for (final KotlinTypeMarker supertype$iv : supertypes$iv) {
                    final SimpleTypeMarker newType$iv = it2 = policy$iv.transformType(this_$iv, supertype$iv);
                    n3 = 0;
                    if (false) {
                        this_$iv.clear();
                        return result;
                    }
                    deque$iv.add(newType$iv);
                }
            }
            this_$iv.clear();
        }
        return result;
    }
    
    private final List<SimpleTypeMarker> collectAndFilter(final TypeCheckerState state, final SimpleTypeMarker classType, final TypeConstructorMarker constructor) {
        return this.selectOnlyPureKotlinSupertypes(state, this.collectAllSupertypesWithGivenTypeConstructor(state, classType, constructor));
    }
    
    private final List<SimpleTypeMarker> selectOnlyPureKotlinSupertypes(final TypeCheckerState state, final List<? extends SimpleTypeMarker> supertypes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //     4: astore_3        /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //     5: iconst_0       
        //     6: istore          $i$a$-with-AbstractTypeChecker$selectOnlyPureKotlinSupertypes$1
        //     8: aload_2         /* supertypes */
        //     9: invokeinterface java/util/List.size:()I
        //    14: iconst_2       
        //    15: if_icmpge       20
        //    18: aload_2         /* supertypes */
        //    19: areturn        
        //    20: aload_2         /* supertypes */
        //    21: checkcast       Ljava/lang/Iterable;
        //    24: astore          $this$filter$iv
        //    26: iconst_0       
        //    27: istore          $i$f$filter
        //    29: aload           $this$filter$iv
        //    31: astore          7
        //    33: new             Ljava/util/ArrayList;
        //    36: dup            
        //    37: invokespecial   java/util/ArrayList.<init>:()V
        //    40: checkcast       Ljava/util/Collection;
        //    43: astore          destination$iv$iv
        //    45: iconst_0       
        //    46: istore          $i$f$filterTo
        //    48: aload           $this$filterTo$iv$iv
        //    50: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    55: astore          10
        //    57: aload           10
        //    59: invokeinterface java/util/Iterator.hasNext:()Z
        //    64: ifeq            203
        //    67: aload           10
        //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    74: astore          element$iv$iv
        //    76: aload           element$iv$iv
        //    78: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //    81: astore          it
        //    83: iconst_0       
        //    84: istore          $i$a$-filter-AbstractTypeChecker$selectOnlyPureKotlinSupertypes$1$allPureSupertypes$1
        //    86: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //    87: aload           it
        //    89: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asArgumentList:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //    94: astore          $this$all$iv
        //    96: iconst_0       
        //    97: istore          $i$f$all
        //    99: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //   100: astore          $this$all_u24lambda_u241$iv
        //   102: iconst_0       
        //   103: istore          $i$a$-with-TypeSystemContextKt$all$1$iv
        //   105: aload           $this$all_u24lambda_u241$iv
        //   107: aload           $this$all$iv
        //   109: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.size:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;)I
        //   114: istore          18
        //   116: iconst_0       
        //   117: istore          19
        //   119: iload           19
        //   121: iload           18
        //   123: if_icmpge       185
        //   126: iload           19
        //   128: istore          index$iv
        //   130: iconst_0       
        //   131: istore          $i$a$-repeat-TypeSystemContextKt$all$1$1$iv
        //   133: aload           $this$all_u24lambda_u241$iv
        //   135: aload           $this$all$iv
        //   137: iload           index$iv
        //   139: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   144: astore          it
        //   146: iconst_0       
        //   147: istore          $i$a$-all-AbstractTypeChecker$selectOnlyPureKotlinSupertypes$1$allPureSupertypes$1$1
        //   149: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //   150: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //   151: aload           it
        //   153: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   158: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asFlexibleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/FlexibleTypeMarker;
        //   163: ifnonnull       170
        //   166: iconst_1       
        //   167: goto            171
        //   170: iconst_0       
        //   171: ifne            178
        //   174: iconst_0       
        //   175: goto            186
        //   178: nop            
        //   179: iinc            19, 1
        //   182: goto            119
        //   185: iconst_1       
        //   186: nop            
        //   187: ifeq            57
        //   190: aload           destination$iv$iv
        //   192: aload           element$iv$iv
        //   194: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   199: pop            
        //   200: goto            57
        //   203: aload           destination$iv$iv
        //   205: checkcast       Ljava/util/List;
        //   208: nop            
        //   209: astore          allPureSupertypes
        //   211: aload           allPureSupertypes
        //   213: checkcast       Ljava/util/Collection;
        //   216: invokeinterface java/util/Collection.isEmpty:()Z
        //   221: ifne            228
        //   224: iconst_1       
        //   225: goto            229
        //   228: iconst_0       
        //   229: ifeq            237
        //   232: aload           allPureSupertypes
        //   234: goto            238
        //   237: aload_2         /* supertypes */
        //   238: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>;
        //    StackMapTable: 00 0D FF 00 14 00 04 00 00 07 01 78 07 00 52 00 00 FF 00 24 00 0B 00 00 07 01 78 07 00 52 00 00 00 00 07 00 D8 00 07 01 1E 00 00 FF 00 3D 00 14 00 00 07 01 78 07 00 52 00 00 00 00 07 00 D8 00 07 01 1E 07 00 04 00 00 07 01 D0 00 07 00 52 00 01 01 00 00 32 40 01 06 FF 00 06 00 0C 00 00 07 01 78 07 00 52 00 00 00 00 07 00 D8 00 07 01 1E 07 00 04 00 00 40 01 FF 00 10 00 09 00 00 07 01 78 00 00 00 00 00 07 00 D8 00 00 FF 00 18 00 19 00 00 07 01 78 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 78 00 00 40 01 FF 00 07 00 03 00 00 07 01 78 00 00 FF 00 00 00 00 00 01 07 01 78
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final List<SimpleTypeMarker> findCorrespondingSupertypes(@NotNull final TypeCheckerState state, @NotNull final SimpleTypeMarker subType, @NotNull final TypeConstructorMarker superConstructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "state"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* subType */
        //     7: ldc             "subType"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* superConstructor */
        //    13: ldc_w           "superConstructor"
        //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    19: aload_1         /* state */
        //    20: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //    23: astore          $this$findCorrespondingSupertypes_u24lambda_u2442
        //    25: iconst_0       
        //    26: istore          $i$a$-with-AbstractTypeChecker$findCorrespondingSupertypes$1
        //    28: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //    30: aload_2         /* subType */
        //    31: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isClassType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //    36: ifeq            49
        //    39: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //    42: aload_1         /* state */
        //    43: aload_2         /* subType */
        //    44: aload_3         /* superConstructor */
        //    45: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAndFilter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //    48: areturn        
        //    49: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //    51: aload_3         /* superConstructor */
        //    52: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isClassTypeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    57: ifne            81
        //    60: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //    62: aload_3         /* superConstructor */
        //    63: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isIntegerLiteralTypeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    68: ifne            81
        //    71: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //    74: aload_1         /* state */
        //    75: aload_2         /* subType */
        //    76: aload_3         /* superConstructor */
        //    77: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAllSupertypesWithGivenTypeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //    80: areturn        
        //    81: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    84: dup            
        //    85: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
        //    88: astore          classTypeSupertypes
        //    90: aload_1         /* state */
        //    91: astore          this_$iv
        //    93: iconst_0       
        //    94: istore          $i$f$anySupertype
        //    96: aload_2         /* subType */
        //    97: astore          it
        //    99: iconst_0       
        //   100: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$1$1
        //   102: iconst_0       
        //   103: ifne            449
        //   106: aload           this_$iv
        //   108: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.initialize:()V
        //   111: aload           this_$iv
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getSupertypesDeque:()Ljava/util/ArrayDeque;
        //   116: dup            
        //   117: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   120: astore          deque$iv
        //   122: aload           this_$iv
        //   124: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getSupertypesSet:()Ljava/util/Set;
        //   127: dup            
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   131: astore          visitedSupertypes$iv
        //   133: aload           deque$iv
        //   135: aload_2         /* subType */
        //   136: invokevirtual   java/util/ArrayDeque.push:(Ljava/lang/Object;)V
        //   139: aload           deque$iv
        //   141: checkcast       Ljava/util/Collection;
        //   144: invokeinterface java/util/Collection.isEmpty:()Z
        //   149: ifne            156
        //   152: iconst_1       
        //   153: goto            157
        //   156: iconst_0       
        //   157: ifeq            443
        //   160: aload           visitedSupertypes$iv
        //   162: invokeinterface java/util/Set.size:()I
        //   167: sipush          1000
        //   170: if_icmple       228
        //   173: new             Ljava/lang/IllegalStateException;
        //   176: dup            
        //   177: new             Ljava/lang/StringBuilder;
        //   180: dup            
        //   181: invokespecial   java/lang/StringBuilder.<init>:()V
        //   184: ldc             "Too many supertypes for type: "
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   189: aload_2         /* subType */
        //   190: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   193: ldc             ". Supertypes = "
        //   195: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   198: aload           visitedSupertypes$iv
        //   200: checkcast       Ljava/lang/Iterable;
        //   203: aconst_null    
        //   204: aconst_null    
        //   205: aconst_null    
        //   206: iconst_0       
        //   207: aconst_null    
        //   208: aconst_null    
        //   209: bipush          63
        //   211: aconst_null    
        //   212: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   215: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   218: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   221: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   224: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   227: athrow         
        //   228: aload           deque$iv
        //   230: invokevirtual   java/util/ArrayDeque.pop:()Ljava/lang/Object;
        //   233: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   236: astore          current$iv
        //   238: aload           visitedSupertypes$iv
        //   240: aload           current$iv
        //   242: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   245: aload           current$iv
        //   247: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   252: ifeq            139
        //   255: aload           current$iv
        //   257: astore          it
        //   259: iconst_0       
        //   260: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$1$2
        //   262: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //   264: aload           it
        //   266: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isClassType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Z
        //   271: ifeq            291
        //   274: aload           classTypeSupertypes
        //   276: aload           it
        //   278: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.add:(Ljava/lang/Object;)Z
        //   281: pop            
        //   282: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None;
        //   285: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy;
        //   288: goto            297
        //   291: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible;
        //   294: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy;
        //   297: nop            
        //   298: astore          14
        //   300: aload           14
        //   302: astore          it$iv
        //   304: iconst_0       
        //   305: istore          $i$a$-takeIf-TypeCheckerState$anySupertype$policy$1$iv
        //   307: aload           it$iv
        //   309: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None;
        //   312: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   315: ifne            322
        //   318: iconst_1       
        //   319: goto            323
        //   322: iconst_0       
        //   323: ifeq            331
        //   326: aload           14
        //   328: goto            332
        //   331: aconst_null    
        //   332: dup            
        //   333: ifnonnull       340
        //   336: pop            
        //   337: goto            139
        //   340: astore          policy$iv
        //   342: aload           this_$iv
        //   344: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //   347: astore          $this$anySupertype_u24lambda_u243$iv
        //   349: iconst_0       
        //   350: istore          $i$a$-with-TypeCheckerState$anySupertype$supertypes$1$iv
        //   352: aload           $this$anySupertype_u24lambda_u243$iv
        //   354: aload           $this$anySupertype_u24lambda_u243$iv
        //   356: aload           current$iv
        //   358: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   363: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.supertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/Collection;
        //   368: nop            
        //   369: astore          supertypes$iv
        //   371: aload           supertypes$iv
        //   373: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   378: astore          14
        //   380: aload           14
        //   382: invokeinterface java/util/Iterator.hasNext:()Z
        //   387: ifeq            139
        //   390: aload           14
        //   392: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   397: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   400: astore          supertype$iv
        //   402: aload           policy$iv
        //   404: aload           this_$iv
        //   406: aload           supertype$iv
        //   408: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy.transformType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   411: astore          newType$iv
        //   413: aload           newType$iv
        //   415: astore          it
        //   417: iconst_0       
        //   418: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$1$1
        //   420: iconst_0       
        //   421: ifeq            432
        //   424: aload           this_$iv
        //   426: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.clear:()V
        //   429: goto            449
        //   432: aload           deque$iv
        //   434: aload           newType$iv
        //   436: invokevirtual   java/util/ArrayDeque.add:(Ljava/lang/Object;)Z
        //   439: pop            
        //   440: goto            380
        //   443: aload           this_$iv
        //   445: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.clear:()V
        //   448: nop            
        //   449: aload           classTypeSupertypes
        //   451: checkcast       Ljava/lang/Iterable;
        //   454: astore          $this$flatMap$iv
        //   456: iconst_0       
        //   457: istore          $i$f$flatMap
        //   459: aload           $this$flatMap$iv
        //   461: astore          9
        //   463: new             Ljava/util/ArrayList;
        //   466: dup            
        //   467: invokespecial   java/util/ArrayList.<init>:()V
        //   470: checkcast       Ljava/util/Collection;
        //   473: astore          destination$iv$iv
        //   475: iconst_0       
        //   476: istore          $i$f$flatMapTo
        //   478: aload           $this$flatMapTo$iv$iv
        //   480: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   485: astore          12
        //   487: aload           12
        //   489: invokeinterface java/util/Iterator.hasNext:()Z
        //   494: ifeq            547
        //   497: aload           12
        //   499: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   504: astore          element$iv$iv
        //   506: aload           element$iv$iv
        //   508: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;
        //   511: astore          it
        //   513: iconst_0       
        //   514: istore          $i$a$-flatMap-AbstractTypeChecker$findCorrespondingSupertypes$1$3
        //   516: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   519: aload_1         /* state */
        //   520: aload           it
        //   522: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   525: aload           it
        //   527: aload_3         /* superConstructor */
        //   528: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAndFilter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //   531: checkcast       Ljava/lang/Iterable;
        //   534: astore          list$iv$iv
        //   536: aload           destination$iv$iv
        //   538: aload           list$iv$iv
        //   540: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   543: pop            
        //   544: goto            487
        //   547: aload           destination$iv$iv
        //   549: checkcast       Ljava/util/List;
        //   552: nop            
        //   553: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;>;
        //    StackMapTable: 00 13 FF 00 31 00 05 00 07 00 0F 07 00 6D 07 01 6F 07 00 52 00 00 1F FF 00 39 00 0D 00 07 00 0F 07 00 6D 07 01 6F 07 00 52 00 07 02 F5 07 00 0F 00 00 00 07 00 D1 07 00 D6 00 00 10 40 01 FB 00 46 FC 00 3E 07 00 6D 45 07 00 15 FC 00 18 07 00 15 40 01 FA 00 07 40 07 00 15 47 07 00 15 FF 00 27 00 12 00 07 00 0F 07 00 6D 07 01 6F 07 00 52 00 07 02 F5 07 00 0F 00 00 00 07 00 D1 07 00 D6 00 07 01 1E 00 00 07 00 15 00 00 FF 00 33 00 12 00 07 00 0F 07 00 6D 07 01 6F 07 00 52 00 07 02 F5 07 00 0F 00 00 00 07 00 D1 07 00 D6 00 07 01 1E 00 07 00 6D 07 00 15 00 00 FF 00 0A 00 08 00 07 00 0F 00 07 01 6F 00 00 07 02 F5 07 00 0F 00 00 FA 00 05 FF 00 25 00 0D 00 07 00 0F 00 07 01 6F 00 00 00 00 00 00 07 00 D8 00 07 01 1E 00 00 FF 00 3B 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 D8 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @JvmOverloads
    public final boolean isSubtypeOf(@NotNull final TypeCheckerState state, @NotNull final KotlinTypeMarker subType, @NotNull final KotlinTypeMarker superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return isSubtypeOf$default(this, state, subType, superType, false, 8, null);
    }
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isTypeInIntegerLiteralType(final TypeSystemContext $this_with, final TypeCheckerState $state, final SimpleTypeMarker integerLiteralType, final SimpleTypeMarker type, final boolean checkSupertypes) {
        final Iterable $this$any$iv = $this_with.possibleIntegerTypes(integerLiteralType);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final KotlinTypeMarker possibleType = (KotlinTypeMarker)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual($this_with.typeConstructor(possibleType), $this_with.typeConstructor(type)) || (checkSupertypes && isSubtypeOf$default(AbstractTypeChecker.INSTANCE, $state, type, possibleType, false, 8, null))) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeInIntersectionComponents(final TypeSystemContext $this_with, final SimpleTypeMarker type) {
        final TypeConstructorMarker typeConstructor = $this_with.typeConstructor(type);
        if (typeConstructor instanceof IntersectionTypeConstructorMarker) {
            final Iterable $this$any$iv = $this_with.supertypes(typeConstructor);
            final int $i$f$any = 0;
            boolean b = false;
            Label_0130: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final KotlinTypeMarker it = (KotlinTypeMarker)element$iv;
                        final int n = 0;
                        final SimpleTypeMarker simpleType = $this_with.asSimpleType(it);
                        if (simpleType != null && $this_with.isIntegerLiteralType(simpleType)) {
                            b = true;
                            break Label_0130;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isCapturedIntegerLiteralType(final TypeSystemContext $this_with, final SimpleTypeMarker type) {
        if (!(type instanceof CapturedTypeMarker)) {
            return false;
        }
        final TypeArgumentMarker projection = $this_with.projection($this_with.typeConstructor((CapturedTypeMarker)type));
        return !$this_with.isStarProjection(projection) && $this_with.isIntegerLiteralType($this_with.upperBoundIfFlexible($this_with.getType(projection)));
    }
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeOrCapturedOne(final TypeSystemContext $this_with, final SimpleTypeMarker type) {
        return $this_with.isIntegerLiteralType(type) || checkSubtypeForIntegerLiteralType$lambda$7$isCapturedIntegerLiteralType($this_with, type);
    }
    
    private static final boolean isSubtypeOfForSingleClassifierType$lambda$21$lambda$20$lambda$19(final TypeCheckerState $state, final TypeSystemContext $this_with, final SimpleTypeMarker $subTypeArguments, final SimpleTypeMarker $superType) {
        Intrinsics.checkNotNullParameter($state, "$state");
        Intrinsics.checkNotNullParameter($this_with, "$this_with");
        Intrinsics.checkNotNullParameter($subTypeArguments, "$subTypeArguments");
        Intrinsics.checkNotNullParameter($superType, "$superType");
        return AbstractTypeChecker.INSTANCE.isSubtypeForSameConstructor($state, $this_with.asArgumentList($subTypeArguments), $superType);
    }
    
    private static final Unit isSubtypeOfForSingleClassifierType$lambda$21$lambda$20(final Collection $supertypesWithSameConstructor, final TypeCheckerState $state, final TypeSystemContext $this_with, final SimpleTypeMarker $superType, final TypeCheckerState.ForkPointContext $this$runForkingPoint) {
        Intrinsics.checkNotNullParameter($supertypesWithSameConstructor, "$supertypesWithSameConstructor");
        Intrinsics.checkNotNullParameter($state, "$state");
        Intrinsics.checkNotNullParameter($this_with, "$this_with");
        Intrinsics.checkNotNullParameter($superType, "$superType");
        Intrinsics.checkNotNullParameter($this$runForkingPoint, "$this$runForkingPoint");
        for (final SimpleTypeMarker subTypeArguments : $supertypesWithSameConstructor) {
            $this$runForkingPoint.fork(new AbstractTypeChecker$$Lambda$1($state, $this_with, subTypeArguments, $superType));
        }
        return Unit.INSTANCE;
    }
    
    static {
        INSTANCE = new AbstractTypeChecker();
    }
}
