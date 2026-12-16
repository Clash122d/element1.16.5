// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.Unit;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.NoWhenBranchMatchedException;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayDeque;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 TypeSystemContext.kt\norg/jetbrains/kotlin/types/model/TypeSystemContextKt\n*L\n1#1,861:1\n1#2:862\n1#2:876\n1#2:928\n1#2:963\n132#3,13:863\n145#3,13:877\n46#3,8:901\n132#3,13:915\n145#3,13:929\n132#3,13:950\n145#3,13:964\n1628#4,3:890\n1557#4:893\n1628#4,3:894\n1557#4:897\n1628#4,3:898\n1734#4,3:909\n1734#4,3:912\n774#4:942\n865#4:943\n866#4:949\n1368#4:977\n1454#4,5:978\n1755#4,3:983\n1755#4,3:986\n609#5,5:944\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n*L\n360#1:876\n648#1:928\n718#1:963\n360#1:863,13\n360#1:877,13\n504#1:901,8\n648#1:915,13\n648#1:929,13\n718#1:950,13\n718#1:964,13\n403#1:890,3\n406#1:893\n406#1:894,3\n419#1:897\n419#1:898,3\n586#1:909,3\n597#1:912,3\n693#1:942\n693#1:943\n693#1:949\n727#1:977\n727#1:978,5\n313#1:983,3\n321#1:986,3\n694#1:944,5\n*E\n" })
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
            final RigidTypeMarker simpleA = $this$equalTypes_u24lambda_u241.lowerBoundIfFlexible(refinedA);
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
    
    private final Boolean checkSubtypeForIntegerLiteralType(final TypeCheckerState state, final RigidTypeMarker subType, final RigidTypeMarker superType) {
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
    
    private final boolean hasNothingSupertype(final TypeCheckerState state, final RigidTypeMarker type) {
        final TypeSystemContext $this$hasNothingSupertype_u24lambda_u2410 = state.getTypeSystemContext();
        final int n = 0;
        final TypeConstructorMarker typeConstructor = $this$hasNothingSupertype_u24lambda_u2410.typeConstructor(type);
        if ($this$hasNothingSupertype_u24lambda_u2410.isClassTypeConstructor(typeConstructor)) {
            return $this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor(typeConstructor);
        }
        final TypeCheckerState this_$iv = state;
        final int $i$f$anySupertype = 0;
        RigidTypeMarker it = type;
        int n2 = 0;
        boolean b;
        if ($this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2410.typeConstructor(it))) {
            b = true;
        }
        else {
            this_$iv.initialize();
            final ArrayDeque<RigidTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            Intrinsics.checkNotNull(supertypesDeque);
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<RigidTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            Intrinsics.checkNotNull(supertypesSet);
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(type);
            while (!deque$iv.isEmpty()) {
                final RigidTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                Intrinsics.checkNotNull(current$iv);
                if (set.add(current$iv)) {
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
                        final RigidTypeMarker newType$iv = it = policy$iv.transformType(this_$iv, supertype$iv);
                        n2 = 0;
                        if ($this$hasNothingSupertype_u24lambda_u2410.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2410.typeConstructor(it))) {
                            this_$iv.clear();
                            b = true;
                            return b;
                        }
                        deque$iv.add(newType$iv);
                    }
                }
            }
            this_$iv.clear();
            b = false;
        }
        return b;
    }
    
    private final boolean isSubtypeOfForSingleClassifierType(final TypeCheckerState state, final RigidTypeMarker subType, final RigidTypeMarker superType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //     4: astore          $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //     6: iconst_0       
        //     7: istore          $i$a$-with-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1
        //     9: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.RUN_SLOW_ASSERTIONS:Z
        //    12: ifeq            183
        //    15: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //    17: aload_2         /* subType */
        //    18: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isSingleClassifierType:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //    23: ifne            55
        //    26: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //    28: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //    30: aload_2         /* subType */
        //    31: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //    36: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isIntersection:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    41: ifne            55
        //    44: aload_1         /* state */
        //    45: aload_2         /* subType */
        //    46: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    49: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.isAllowedTypeVariable:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //    52: ifeq            59
        //    55: iconst_1       
        //    56: goto            60
        //    59: iconst_0       
        //    60: istore          6
        //    62: getstatic       kotlin/_Assertions.ENABLED:Z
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
        //   111: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isSingleClassifierType:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //   116: ifne            130
        //   119: aload_1         /* state */
        //   120: aload_3         /* superType */
        //   121: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   124: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.isAllowedTypeVariable:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   127: ifeq            134
        //   130: iconst_1       
        //   131: goto            135
        //   134: iconst_0       
        //   135: istore          6
        //   137: getstatic       kotlin/_Assertions.ENABLED:Z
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
        //   183: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker;
        //   186: aload_1         /* state */
        //   187: aload_2         /* subType */
        //   188: aload_3         /* superType */
        //   189: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractNullabilityChecker.isPossibleSubtype:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //   192: ifne            197
        //   195: iconst_0       
        //   196: ireturn        
        //   197: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   200: aload_1         /* state */
        //   201: aload_2         /* subType */
        //   202: aload_3         /* superType */
        //   203: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.checkSubtypeForIntegerLiteralType:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Ljava/lang/Boolean;
        //   206: dup            
        //   207: ifnull          237
        //   210: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   213: istore          it
        //   215: iconst_0       
        //   216: istore          $i$a$-let-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$3
        //   218: aload_1         /* state */
        //   219: aload_2         /* subType */
        //   220: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   223: aload_3         /* superType */
        //   224: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   227: iconst_0       
        //   228: iconst_4       
        //   229: aconst_null    
        //   230: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.addSubtypeConstraint$default:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;ZILjava/lang/Object;)Ljava/lang/Boolean;
        //   233: pop            
        //   234: iload           it
        //   236: ireturn        
        //   237: pop            
        //   238: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   240: aload_3         /* superType */
        //   241: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   246: astore          superConstructor
        //   248: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   250: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   252: aload_2         /* subType */
        //   253: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   258: aload           superConstructor
        //   260: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.areEqualTypeConstructors:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //   265: ifeq            282
        //   268: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   270: aload           superConstructor
        //   272: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.parametersCount:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   277: ifne            282
        //   280: iconst_1       
        //   281: ireturn        
        //   282: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   284: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   286: aload_3         /* superType */
        //   287: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   292: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isAnyConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //   297: ifeq            302
        //   300: iconst_1       
        //   301: ireturn        
        //   302: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   305: aload_1         /* state */
        //   306: aload_2         /* subType */
        //   307: aload           superConstructor
        //   309: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.findCorrespondingSupertypes:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //   312: astore          $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   314: iconst_0       
        //   315: istore          $i$a$-with-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$supertypesWithSameConstructor$1
        //   317: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   319: invokeinterface java/util/List.size:()I
        //   324: iconst_1       
        //   325: if_icmple       485
        //   328: aload_1         /* state */
        //   329: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //   332: astore          11
        //   334: aload           11
        //   336: instanceof      Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemInferenceExtensionContext;
        //   339: ifeq            350
        //   342: aload           11
        //   344: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemInferenceExtensionContext;
        //   347: goto            351
        //   350: aconst_null    
        //   351: dup            
        //   352: ifnull          372
        //   355: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemInferenceExtensionContext.isK2:()Z
        //   360: iconst_1       
        //   361: if_icmpne       368
        //   364: iconst_1       
        //   365: goto            374
        //   368: iconst_0       
        //   369: goto            374
        //   372: pop            
        //   373: iconst_0       
        //   374: ifeq            485
        //   377: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   379: checkcast       Ljava/lang/Iterable;
        //   382: astore          12
        //   384: new             Ljava/util/LinkedHashSet;
        //   387: dup            
        //   388: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   391: checkcast       Ljava/util/Set;
        //   394: checkcast       Ljava/util/Collection;
        //   397: astore          11
        //   399: nop            
        //   400: iconst_0       
        //   401: istore          $i$f$mapTo
        //   403: aload           $this$mapTo$iv
        //   405: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   410: astore          14
        //   412: aload           14
        //   414: invokeinterface java/util/Iterator.hasNext:()Z
        //   419: ifeq            480
        //   422: aload           14
        //   424: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   429: astore          item$iv
        //   431: aload           destination$iv
        //   433: aload           item$iv
        //   435: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   438: astore          16
        //   440: astore          17
        //   442: iconst_0       
        //   443: istore          $i$a$-mapTo-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$supertypesWithSameConstructor$1$1
        //   445: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   447: aload_1         /* state */
        //   448: aload           it
        //   450: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   453: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.prepareType:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   456: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asRigidType:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   461: dup            
        //   462: ifnonnull       468
        //   465: pop            
        //   466: aload           it
        //   468: aload           17
        //   470: swap           
        //   471: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   476: pop            
        //   477: goto            412
        //   480: aload           destination$iv
        //   482: goto            607
        //   485: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421_u24lambda_u2416
        //   487: checkcast       Ljava/lang/Iterable;
        //   490: astore          $this$map$iv
        //   492: iconst_0       
        //   493: istore          $i$f$map
        //   495: aload           $this$map$iv
        //   497: astore          13
        //   499: new             Ljava/util/ArrayList;
        //   502: dup            
        //   503: aload           $this$map$iv
        //   505: bipush          10
        //   507: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   510: invokespecial   java/util/ArrayList.<init>:(I)V
        //   513: checkcast       Ljava/util/Collection;
        //   516: astore          destination$iv$iv
        //   518: iconst_0       
        //   519: istore          $i$f$mapTo
        //   521: aload           $this$mapTo$iv$iv
        //   523: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   528: astore          16
        //   530: aload           16
        //   532: invokeinterface java/util/Iterator.hasNext:()Z
        //   537: ifeq            598
        //   540: aload           16
        //   542: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   547: astore          item$iv$iv
        //   549: aload           destination$iv$iv
        //   551: aload           item$iv$iv
        //   553: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   556: astore          19
        //   558: astore          17
        //   560: iconst_0       
        //   561: istore          $i$a$-map-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$supertypesWithSameConstructor$1$2
        //   563: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   565: aload_1         /* state */
        //   566: aload           it
        //   568: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   571: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.prepareType:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   574: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asRigidType:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   579: dup            
        //   580: ifnonnull       586
        //   583: pop            
        //   584: aload           it
        //   586: aload           17
        //   588: swap           
        //   589: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   594: pop            
        //   595: goto            530
        //   598: aload           destination$iv$iv
        //   600: checkcast       Ljava/util/List;
        //   603: nop            
        //   604: checkcast       Ljava/util/Collection;
        //   607: nop            
        //   608: nop            
        //   609: astore          supertypesWithSameConstructor
        //   611: aload           supertypesWithSameConstructor
        //   613: invokeinterface java/util/Collection.size:()I
        //   618: tableswitch {
        //                0: 640
        //                1: 649
        //          default: 676
        //        }
        //   640: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   643: aload_1         /* state */
        //   644: aload_2         /* subType */
        //   645: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.hasNothingSupertype:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //   648: ireturn        
        //   649: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   652: aload_1         /* state */
        //   653: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   655: aload           supertypesWithSameConstructor
        //   657: checkcast       Ljava/lang/Iterable;
        //   660: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   663: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   666: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asArgumentList:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //   671: aload_3         /* superType */
        //   672: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //   675: ireturn        
        //   676: new             Lkotlin/reflect/jvm/internal/impl/types/model/ArgumentList;
        //   679: dup            
        //   680: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   682: aload           superConstructor
        //   684: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.parametersCount:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   689: invokespecial   kotlin/reflect/jvm/internal/impl/types/model/ArgumentList.<init>:(I)V
        //   692: astore          newArguments
        //   694: iconst_0       
        //   695: istore          anyNonOutParameter
        //   697: iconst_0       
        //   698: istore          index
        //   700: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   702: aload           superConstructor
        //   704: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.parametersCount:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)I
        //   709: istore          12
        //   711: iload           index
        //   713: iload           12
        //   715: if_icmpge       1014
        //   718: iload           anyNonOutParameter
        //   720: ifne            747
        //   723: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   725: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   727: aload           superConstructor
        //   729: iload           index
        //   731: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getParameter:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //   736: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   741: getstatic       kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.OUT:Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   744: if_acmpeq       751
        //   747: iconst_1       
        //   748: goto            752
        //   751: iconst_0       
        //   752: istore          anyNonOutParameter
        //   754: iload           anyNonOutParameter
        //   756: ifne            1008
        //   759: aload           supertypesWithSameConstructor
        //   761: checkcast       Ljava/lang/Iterable;
        //   764: astore          $this$map$iv
        //   766: iconst_0       
        //   767: istore          $i$f$map
        //   769: aload           $this$map$iv
        //   771: astore          16
        //   773: new             Ljava/util/ArrayList;
        //   776: dup            
        //   777: aload           $this$map$iv
        //   779: bipush          10
        //   781: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   784: invokespecial   java/util/ArrayList.<init>:(I)V
        //   787: checkcast       Ljava/util/Collection;
        //   790: astore          destination$iv$iv
        //   792: iconst_0       
        //   793: istore          $i$f$mapTo
        //   795: aload           $this$mapTo$iv$iv
        //   797: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   802: astore          19
        //   804: aload           19
        //   806: invokeinterface java/util/Iterator.hasNext:()Z
        //   811: ifeq            971
        //   814: aload           19
        //   816: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   821: astore          item$iv$iv
        //   823: aload           destination$iv$iv
        //   825: aload           item$iv$iv
        //   827: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   830: astore          21
        //   832: astore          22
        //   834: iconst_0       
        //   835: istore          $i$a$-map-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$allProjections$1
        //   837: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   839: aload           it
        //   841: iload           index
        //   843: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getArgumentOrNull:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   848: dup            
        //   849: ifnull          906
        //   852: astore          24
        //   854: aload           24
        //   856: astore          it
        //   858: iconst_0       
        //   859: istore          $i$a$-takeIf-AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$allProjections$1$1
        //   861: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   863: aload           it
        //   865: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getVariance:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   870: getstatic       kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.INV:Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //   873: if_acmpne       880
        //   876: iconst_1       
        //   877: goto            881
        //   880: iconst_0       
        //   881: ifeq            889
        //   884: aload           24
        //   886: goto            890
        //   889: aconst_null    
        //   890: dup            
        //   891: ifnull          906
        //   894: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   896: swap           
        //   897: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   902: dup            
        //   903: ifnonnull       959
        //   906: pop            
        //   907: new             Ljava/lang/IllegalStateException;
        //   910: dup            
        //   911: new             Ljava/lang/StringBuilder;
        //   914: dup            
        //   915: invokespecial   java/lang/StringBuilder.<init>:()V
        //   918: ldc_w           "Incorrect type: "
        //   921: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   924: aload           it
        //   926: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   929: ldc_w           ", subType: "
        //   932: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   935: aload_2         /* subType */
        //   936: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   939: ldc_w           ", superType: "
        //   942: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   945: aload_3         /* superType */
        //   946: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   949: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   952: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   955: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   958: athrow         
        //   959: aload           22
        //   961: swap           
        //   962: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   967: pop            
        //   968: goto            804
        //   971: aload           destination$iv$iv
        //   973: checkcast       Ljava/util/List;
        //   976: nop            
        //   977: astore          allProjections
        //   979: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   981: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //   983: aload           allProjections
        //   985: checkcast       Ljava/util/Collection;
        //   988: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.intersectTypes:(Ljava/util/Collection;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   993: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asTypeArgument:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   998: astore          intersection
        //  1000: aload           newArguments
        //  1002: aload           intersection
        //  1004: invokevirtual   kotlin/reflect/jvm/internal/impl/types/model/ArgumentList.add:(Ljava/lang/Object;)Z
        //  1007: pop            
        //  1008: iinc            index, 1
        //  1011: goto            711
        //  1014: iload           anyNonOutParameter
        //  1016: ifne            1037
        //  1019: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //  1022: aload_1         /* state */
        //  1023: aload           newArguments
        //  1025: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //  1028: aload_3         /* superType */
        //  1029: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.isSubtypeForSameConstructor:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //  1032: ifeq            1037
        //  1035: iconst_1       
        //  1036: ireturn        
        //  1037: aload_1         /* state */
        //  1038: aload           supertypesWithSameConstructor
        //  1040: aload_1         /* state */
        //  1041: aload           $this$isSubtypeOfForSingleClassifierType_u24lambda_u2421
        //  1043: aload_3         /* superType */
        //  1044: astore          27
        //  1046: astore          28
        //  1048: astore          29
        //  1050: astore          30
        //  1052: new             Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker$$Lambda$0;
        //  1055: dup            
        //  1056: aload           30
        //  1058: aload           29
        //  1060: aload           28
        //  1062: aload           27
        //  1064: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker$$Lambda$0.<init>:(Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)V
        //  1067: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.runForkingPoint:(Lkotlin/jvm/functions/Function1;)Z
        //  1070: ireturn        
        //    StackMapTable: 00 2B FF 00 37 00 05 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 00 03 40 01 2F 15 03 40 01 2F 0D 67 07 00 8B FD 00 2C 00 07 01 59 13 FE 00 2F 00 00 07 01 62 40 07 01 68 10 43 07 01 68 41 01 FF 00 25 00 0F 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 00 00 00 00 07 00 D8 00 00 07 00 FA 00 00 FF 00 37 00 12 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 00 00 00 00 07 00 D8 00 00 07 00 FA 00 00 07 00 D8 00 01 07 00 6D FF 00 0B 00 0C 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 00 00 00 00 07 00 D8 00 00 FF 00 04 00 0A 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 00 00 07 01 62 00 00 FF 00 2C 00 11 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 00 00 00 00 00 00 00 07 00 D8 00 07 00 FA 00 00 FF 00 37 00 12 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 00 00 00 00 00 00 00 07 00 D8 00 07 00 FA 07 00 D8 00 01 07 00 6D F8 00 0B FF 00 08 00 07 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 00 01 07 00 D8 FF 00 20 00 03 00 07 00 0F 07 00 6D 00 00 FF 00 08 00 08 00 07 00 0F 00 07 00 6D 07 00 52 00 00 07 00 D8 00 00 FF 00 1A 00 08 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 00 FF 00 22 00 0D 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 07 01 91 01 01 01 00 00 FF 00 23 00 0D 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 07 01 91 00 01 01 00 00 03 40 01 FF 00 33 00 14 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 07 01 91 01 01 01 00 00 00 00 07 00 D8 00 07 00 FA 00 00 FF 00 4B 00 19 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 07 01 91 01 01 01 00 00 00 00 07 00 D8 00 07 00 FA 00 07 00 6D 07 00 D8 00 07 01 AC 00 00 40 01 F9 00 07 40 07 01 AC FF 00 0F 00 16 00 00 07 00 6D 07 00 6D 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 6D 00 01 07 00 04 FF 00 34 00 17 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 07 01 91 01 01 01 00 00 00 00 07 00 D8 00 07 00 FA 00 00 07 00 D8 00 01 07 00 50 FF 00 0B 00 12 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 07 01 91 01 01 01 00 00 00 00 07 00 D8 00 00 FF 00 24 00 0D 00 07 00 0F 07 00 6D 07 00 6D 07 00 52 00 07 01 59 07 00 D8 00 07 01 91 01 01 01 00 00 FF 00 05 00 0B 00 07 00 0F 00 07 00 6D 07 00 52 00 00 07 00 D8 00 07 01 91 01 00 00 F8 00 16
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean isTypeVariableAgainstStarProjectionForSelfType(final TypeSystemContext $this$isTypeVariableAgainstStarProjectionForSelfType, final KotlinTypeMarker subArgumentType, final KotlinTypeMarker superArgumentType, final TypeConstructorMarker selfConstructor) {
        final RigidTypeMarker simpleSubArgumentType = $this$isTypeVariableAgainstStarProjectionForSelfType.asRigidType(subArgumentType);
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
    
    public final boolean isSubtypeForSameConstructor(@NotNull final TypeCheckerState $this$isSubtypeForSameConstructor, @NotNull final TypeArgumentListMarker capturedSubArguments, @NotNull final RigidTypeMarker superType) {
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
            final KotlinTypeMarker type = $this$isSubtypeForSameConstructor_u24lambda_u2425.getType(superProjection);
            if (type != null) {
                final KotlinTypeMarker superArgumentType = type;
                final TypeArgumentMarker it = $this$isSubtypeForSameConstructor_u24lambda_u2425.get(capturedSubArguments, index);
                final int n2 = 0;
                final boolean b = $this$isSubtypeForSameConstructor_u24lambda_u2425.getVariance(it) == TypeVariance.INV;
                if (_Assertions.ENABLED && !b) {
                    final int n3 = 0;
                    throw new AssertionError((Object)("Incorrect sub argument: " + it));
                }
                final KotlinTypeMarker type2 = $this$isSubtypeForSameConstructor_u24lambda_u2425.getType(it);
                Intrinsics.checkNotNull(type2);
                final KotlinTypeMarker subArgumentType = type2;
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
    
    private final boolean isStubTypeSubtypeOfAnother(final TypeSystemContext $this$isStubTypeSubtypeOfAnother, final RigidTypeMarker a, final RigidTypeMarker b) {
        return $this$isStubTypeSubtypeOfAnother.typeConstructor(a) == $this$isStubTypeSubtypeOfAnother.typeConstructor(b) && ($this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(a) || !$this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(b)) && (!$this$isStubTypeSubtypeOfAnother.isMarkedNullable(a) || $this$isStubTypeSubtypeOfAnother.isMarkedNullable(b));
    }
    
    private final Boolean checkSubtypeForSpecialCases(final TypeCheckerState state, final RigidTypeMarker subType, final RigidTypeMarker superType) {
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
            final CapturedTypeMarker capturedTypeUnwrappingDnn;
            final CapturedTypeMarker superTypeCaptured = capturedTypeUnwrappingDnn = $this$checkSubtypeForSpecialCases_u24lambda_u2429.asCapturedTypeUnwrappingDnn(superType);
            final KotlinTypeMarker lowerType = (capturedTypeUnwrappingDnn != null) ? $this$checkSubtypeForSpecialCases_u24lambda_u2429.lowerType(capturedTypeUnwrappingDnn) : null;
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
                    Label_0713: {
                        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                            b = true;
                        }
                        else {
                            for (final Object element$iv : $this$all$iv) {
                                final KotlinTypeMarker it = (KotlinTypeMarker)element$iv;
                                final int n2 = 0;
                                if (!(it instanceof CapturedTypeMarker)) {
                                    b = false;
                                    break Label_0713;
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
                    final boolean areBothTypesCaptured = $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isCapturedType($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.lowerBoundIfFlexible(typeArgument)) && $this$getTypeParameterForArgumentInBaseIfItEqualToTarget.isCapturedType($this$getTypeParameterForArgumentInBaseIfItEqualToTarget.lowerBoundIfFlexible(targetType));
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
    
    private final List<RigidTypeMarker> collectAllSupertypesWithGivenTypeConstructor(final TypeCheckerState state, final RigidTypeMarker subType, final TypeConstructorMarker superConstructor) {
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
            List<RigidTypeMarker> list;
            if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.typeConstructor(subType), superConstructor)) {
                RigidTypeMarker captureFromArguments;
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
        RigidTypeMarker it2 = subType;
        int n3 = 0;
        if (!false) {
            this_$iv.initialize();
            final ArrayDeque<RigidTypeMarker> supertypesDeque = this_$iv.getSupertypesDeque();
            Intrinsics.checkNotNull(supertypesDeque);
            final ArrayDeque deque$iv = supertypesDeque;
            final Set<RigidTypeMarker> supertypesSet = this_$iv.getSupertypesSet();
            Intrinsics.checkNotNull(supertypesSet);
            final Set visitedSupertypes$iv = supertypesSet;
            deque$iv.push(subType);
            while (!deque$iv.isEmpty()) {
                final RigidTypeMarker current$iv = deque$iv.pop();
                final Set set = visitedSupertypes$iv;
                Intrinsics.checkNotNull(current$iv);
                if (set.add(current$iv)) {
                    it2 = current$iv;
                    final int n4 = 0;
                    RigidTypeMarker captureFromArguments2;
                    if ((captureFromArguments2 = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2435.captureFromArguments(it2, CaptureStatus.FOR_SUBTYPING)) == null) {
                        captureFromArguments2 = it2;
                    }
                    final RigidTypeMarker current = captureFromArguments2;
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
                        final RigidTypeMarker newType$iv = it2 = policy$iv.transformType(this_$iv, supertype$iv);
                        n3 = 0;
                        if (false) {
                            this_$iv.clear();
                            return result;
                        }
                        deque$iv.add(newType$iv);
                    }
                }
            }
            this_$iv.clear();
        }
        return result;
    }
    
    private final List<RigidTypeMarker> collectAndFilter(final TypeCheckerState state, final RigidTypeMarker classType, final TypeConstructorMarker constructor) {
        return this.selectOnlyPureKotlinSupertypes(state, this.collectAllSupertypesWithGivenTypeConstructor(state, classType, constructor));
    }
    
    private final List<RigidTypeMarker> selectOnlyPureKotlinSupertypes(final TypeCheckerState state, final List<? extends RigidTypeMarker> supertypes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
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
        //    64: ifeq            213
        //    67: aload           10
        //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    74: astore          element$iv$iv
        //    76: aload           element$iv$iv
        //    78: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //    81: astore          it
        //    83: iconst_0       
        //    84: istore          $i$a$-filter-AbstractTypeChecker$selectOnlyPureKotlinSupertypes$1$allPureSupertypes$1
        //    86: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //    87: aload           it
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asArgumentList:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;
        //    94: astore          $this$all$iv
        //    96: iconst_0       
        //    97: istore          $i$f$all
        //    99: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //   100: astore          $this$all_u24lambda_u241$iv
        //   102: iconst_0       
        //   103: istore          $i$a$-with-TypeSystemContextKt$all$1$iv
        //   105: aload           $this$all_u24lambda_u241$iv
        //   107: aload           $this$all$iv
        //   109: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.size:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;)I
        //   114: istore          18
        //   116: iconst_0       
        //   117: istore          19
        //   119: iload           19
        //   121: iload           18
        //   123: if_icmpge       195
        //   126: iload           19
        //   128: istore          index$iv
        //   130: iconst_0       
        //   131: istore          $i$a$-repeat-TypeSystemContextKt$all$1$1$iv
        //   133: aload           $this$all_u24lambda_u241$iv
        //   135: aload           $this$all$iv
        //   137: iload           index$iv
        //   139: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.get:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;I)Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   144: astore          it
        //   146: iconst_0       
        //   147: istore          $i$a$-all-AbstractTypeChecker$selectOnlyPureKotlinSupertypes$1$allPureSupertypes$1$1
        //   149: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //   150: aload           it
        //   152: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getType:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   157: dup            
        //   158: ifnull          171
        //   161: aload_3         /* $this$selectOnlyPureKotlinSupertypes_u24lambda_u2438 */
        //   162: swap           
        //   163: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.asFlexibleType:(Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/FlexibleTypeMarker;
        //   168: goto            173
        //   171: pop            
        //   172: aconst_null    
        //   173: ifnonnull       180
        //   176: iconst_1       
        //   177: goto            181
        //   180: iconst_0       
        //   181: ifne            188
        //   184: iconst_0       
        //   185: goto            196
        //   188: nop            
        //   189: iinc            19, 1
        //   192: goto            119
        //   195: iconst_1       
        //   196: nop            
        //   197: ifeq            57
        //   200: aload           destination$iv$iv
        //   202: aload           element$iv$iv
        //   204: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   209: pop            
        //   210: goto            57
        //   213: aload           destination$iv$iv
        //   215: checkcast       Ljava/util/List;
        //   218: nop            
        //   219: astore          allPureSupertypes
        //   221: aload           allPureSupertypes
        //   223: checkcast       Ljava/util/Collection;
        //   226: invokeinterface java/util/Collection.isEmpty:()Z
        //   231: ifne            238
        //   234: iconst_1       
        //   235: goto            239
        //   238: iconst_0       
        //   239: ifeq            247
        //   242: aload           allPureSupertypes
        //   244: goto            248
        //   247: aload_2         /* supertypes */
        //   248: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;>;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;>;
        //    StackMapTable: 00 0F FF 00 14 00 04 00 00 07 01 62 07 00 52 00 00 FF 00 24 00 0B 00 00 07 01 62 07 00 52 00 00 00 00 07 00 D8 00 07 00 FA 00 00 FF 00 3D 00 14 00 00 07 01 62 07 00 52 00 00 00 00 07 00 D8 00 07 00 FA 07 00 04 00 00 07 01 C7 00 07 00 52 00 01 01 00 00 73 07 00 50 41 07 02 FD 06 40 01 06 FF 00 06 00 0C 00 00 07 01 62 07 00 52 00 00 00 00 07 00 D8 00 07 00 FA 07 00 04 00 00 40 01 FF 00 10 00 09 00 00 07 01 62 00 00 00 00 00 07 00 D8 00 00 FF 00 18 00 19 00 00 07 01 62 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 62 00 00 40 01 FF 00 07 00 03 00 00 07 01 62 00 00 FF 00 00 00 00 00 01 07 01 62
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final List<RigidTypeMarker> findCorrespondingSupertypes(@NotNull final TypeCheckerState state, @NotNull final RigidTypeMarker subType, @NotNull final TypeConstructorMarker superConstructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "state"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* subType */
        //     7: ldc             "subType"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* superConstructor */
        //    13: ldc_w           "superConstructor"
        //    16: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    19: aload_1         /* state */
        //    20: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //    23: astore          $this$findCorrespondingSupertypes_u24lambda_u2442
        //    25: iconst_0       
        //    26: istore          $i$a$-with-AbstractTypeChecker$findCorrespondingSupertypes$1
        //    28: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //    30: aload_2         /* subType */
        //    31: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isClassType:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //    36: ifeq            49
        //    39: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //    42: aload_1         /* state */
        //    43: aload_2         /* subType */
        //    44: aload_3         /* superConstructor */
        //    45: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAndFilter:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //    48: areturn        
        //    49: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //    51: aload_3         /* superConstructor */
        //    52: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isClassTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    57: ifne            81
        //    60: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //    62: aload_3         /* superConstructor */
        //    63: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isIntegerLiteralTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Z
        //    68: ifne            81
        //    71: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //    74: aload_1         /* state */
        //    75: aload_2         /* subType */
        //    76: aload_3         /* superConstructor */
        //    77: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAllSupertypesWithGivenTypeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //    80: areturn        
        //    81: new             Lkotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    84: dup            
        //    85: invokespecial   kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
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
        //   103: ifne            381
        //   106: aload           this_$iv
        //   108: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.initialize:()V
        //   111: aload           this_$iv
        //   113: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getSupertypesDeque:()Ljava/util/ArrayDeque;
        //   116: dup            
        //   117: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   120: astore          deque$iv
        //   122: aload           this_$iv
        //   124: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getSupertypesSet:()Ljava/util/Set;
        //   127: dup            
        //   128: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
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
        //   157: ifeq            375
        //   160: aload           deque$iv
        //   162: invokevirtual   java/util/ArrayDeque.pop:()Ljava/lang/Object;
        //   165: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   168: astore          current$iv
        //   170: aload           visitedSupertypes$iv
        //   172: aload           current$iv
        //   174: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   177: aload           current$iv
        //   179: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   184: ifeq            139
        //   187: aload           current$iv
        //   189: astore          it
        //   191: iconst_0       
        //   192: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$1$2
        //   194: aload           $this$findCorrespondingSupertypes_u24lambda_u2442
        //   196: aload           it
        //   198: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isClassType:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Z
        //   203: ifeq            223
        //   206: aload           classTypeSupertypes
        //   208: aload           it
        //   210: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/SmartList.add:(Ljava/lang/Object;)Z
        //   213: pop            
        //   214: getstatic       kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None;
        //   217: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy;
        //   220: goto            229
        //   223: getstatic       kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible;
        //   226: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy;
        //   229: nop            
        //   230: astore          14
        //   232: aload           14
        //   234: astore          it$iv
        //   236: iconst_0       
        //   237: istore          $i$a$-takeIf-TypeCheckerState$anySupertype$policy$1$iv
        //   239: aload           it$iv
        //   241: getstatic       kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy$None;
        //   244: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   247: ifne            254
        //   250: iconst_1       
        //   251: goto            255
        //   254: iconst_0       
        //   255: ifeq            263
        //   258: aload           14
        //   260: goto            264
        //   263: aconst_null    
        //   264: dup            
        //   265: ifnonnull       272
        //   268: pop            
        //   269: goto            139
        //   272: astore          policy$iv
        //   274: aload           this_$iv
        //   276: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.getTypeSystemContext:()Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //   279: astore          $this$anySupertype_u24lambda_u243$iv
        //   281: iconst_0       
        //   282: istore          $i$a$-with-TypeCheckerState$anySupertype$supertypes$1$iv
        //   284: aload           $this$anySupertype_u24lambda_u243$iv
        //   286: aload           $this$anySupertype_u24lambda_u243$iv
        //   288: aload           current$iv
        //   290: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   295: invokeinterface kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.supertypes:(Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/Collection;
        //   300: nop            
        //   301: astore          supertypes$iv
        //   303: aload           supertypes$iv
        //   305: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   310: astore          14
        //   312: aload           14
        //   314: invokeinterface java/util/Iterator.hasNext:()Z
        //   319: ifeq            139
        //   322: aload           14
        //   324: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   329: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   332: astore          supertype$iv
        //   334: aload           policy$iv
        //   336: aload           this_$iv
        //   338: aload           supertype$iv
        //   340: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy.transformType:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   343: astore          newType$iv
        //   345: aload           newType$iv
        //   347: astore          it
        //   349: iconst_0       
        //   350: istore          $i$a$-anySupertype-AbstractTypeChecker$findCorrespondingSupertypes$1$1
        //   352: iconst_0       
        //   353: ifeq            364
        //   356: aload           this_$iv
        //   358: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.clear:()V
        //   361: goto            381
        //   364: aload           deque$iv
        //   366: aload           newType$iv
        //   368: invokevirtual   java/util/ArrayDeque.add:(Ljava/lang/Object;)Z
        //   371: pop            
        //   372: goto            312
        //   375: aload           this_$iv
        //   377: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeCheckerState.clear:()V
        //   380: nop            
        //   381: aload           classTypeSupertypes
        //   383: checkcast       Ljava/lang/Iterable;
        //   386: astore          $this$flatMap$iv
        //   388: iconst_0       
        //   389: istore          $i$f$flatMap
        //   391: aload           $this$flatMap$iv
        //   393: astore          9
        //   395: new             Ljava/util/ArrayList;
        //   398: dup            
        //   399: invokespecial   java/util/ArrayList.<init>:()V
        //   402: checkcast       Ljava/util/Collection;
        //   405: astore          destination$iv$iv
        //   407: iconst_0       
        //   408: istore          $i$f$flatMapTo
        //   410: aload           $this$flatMapTo$iv$iv
        //   412: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   417: astore          12
        //   419: aload           12
        //   421: invokeinterface java/util/Iterator.hasNext:()Z
        //   426: ifeq            479
        //   429: aload           12
        //   431: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   436: astore          element$iv$iv
        //   438: aload           element$iv$iv
        //   440: checkcast       Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;
        //   443: astore          it
        //   445: iconst_0       
        //   446: istore          $i$a$-flatMap-AbstractTypeChecker$findCorrespondingSupertypes$1$3
        //   448: getstatic       kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.INSTANCE:Lkotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker;
        //   451: aload_1         /* state */
        //   452: aload           it
        //   454: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   457: aload           it
        //   459: aload_3         /* superConstructor */
        //   460: invokespecial   kotlin/reflect/jvm/internal/impl/types/AbstractTypeChecker.collectAndFilter:(Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //   463: checkcast       Ljava/lang/Iterable;
        //   466: astore          list$iv$iv
        //   468: aload           destination$iv$iv
        //   470: aload           list$iv$iv
        //   472: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   475: pop            
        //   476: goto            419
        //   479: aload           destination$iv$iv
        //   481: checkcast       Ljava/util/List;
        //   484: nop            
        //   485: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState;Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;>;
        //    StackMapTable: 00 12 FF 00 31 00 05 00 07 00 0F 07 00 6D 07 01 59 07 00 52 00 00 1F FF 00 39 00 0D 00 07 00 0F 00 07 01 59 07 00 52 00 07 02 DF 07 00 0F 00 00 00 07 00 D1 07 00 D6 00 00 10 40 01 FC 00 41 07 00 6D 45 07 00 15 FC 00 18 07 00 15 40 01 FA 00 07 40 07 00 15 47 07 00 15 FF 00 27 00 12 00 07 00 0F 00 07 01 59 07 00 52 00 07 02 DF 07 00 0F 00 00 00 07 00 D1 07 00 D6 00 07 00 FA 00 00 07 00 15 00 00 FF 00 33 00 12 00 07 00 0F 00 07 01 59 07 00 52 00 07 02 DF 07 00 0F 00 00 00 07 00 D1 07 00 D6 00 07 00 FA 00 07 00 6D 07 00 15 00 00 FF 00 0A 00 08 00 07 00 0F 00 07 01 59 00 00 07 02 DF 07 00 0F 00 00 FA 00 05 FF 00 25 00 0D 00 07 00 0F 00 07 01 59 00 00 00 00 00 00 07 00 D8 00 07 00 FA 00 00 FF 00 3B 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 D8 00 00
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
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isTypeInIntegerLiteralType(final TypeSystemContext $this_with, final TypeCheckerState $state, final RigidTypeMarker integerLiteralType, final RigidTypeMarker type, final boolean checkSupertypes) {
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
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeInIntersectionComponents(final TypeSystemContext $this_with, final RigidTypeMarker type) {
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
                        final RigidTypeMarker rigidType = $this_with.asRigidType(it);
                        if (rigidType != null && $this_with.isIntegerLiteralType(rigidType)) {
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
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isCapturedIntegerLiteralType(final TypeSystemContext $this_with, final RigidTypeMarker type) {
        if (!(type instanceof CapturedTypeMarker)) {
            return false;
        }
        final TypeArgumentMarker projection = $this_with.projection($this_with.typeConstructor((CapturedTypeMarker)type));
        final KotlinTypeMarker type2 = $this_with.getType(projection);
        if (type2 != null) {
            final RigidTypeMarker upperBoundIfFlexible = $this_with.upperBoundIfFlexible(type2);
            if (upperBoundIfFlexible != null) {
                return $this_with.isIntegerLiteralType(upperBoundIfFlexible);
            }
        }
        return false;
    }
    
    private static final boolean checkSubtypeForIntegerLiteralType$lambda$7$isIntegerLiteralTypeOrCapturedOne(final TypeSystemContext $this_with, final RigidTypeMarker type) {
        return $this_with.isIntegerLiteralType(type) || checkSubtypeForIntegerLiteralType$lambda$7$isCapturedIntegerLiteralType($this_with, type);
    }
    
    private static final boolean isSubtypeOfForSingleClassifierType$lambda$21$lambda$20$lambda$19(final TypeCheckerState $state, final TypeSystemContext $this_with, final RigidTypeMarker $subTypeArguments, final RigidTypeMarker $superType) {
        return AbstractTypeChecker.INSTANCE.isSubtypeForSameConstructor($state, $this_with.asArgumentList($subTypeArguments), $superType);
    }
    
    private static final Unit isSubtypeOfForSingleClassifierType$lambda$21$lambda$20(final Collection $supertypesWithSameConstructor, final TypeCheckerState $state, final TypeSystemContext $this_with, final RigidTypeMarker $superType, final TypeCheckerState.ForkPointContext $this$runForkingPoint) {
        Intrinsics.checkNotNullParameter($this$runForkingPoint, "$this$runForkingPoint");
        for (final RigidTypeMarker subTypeArguments : $supertypesWithSameConstructor) {
            $this$runForkingPoint.fork(new AbstractTypeChecker$$Lambda$1($state, $this_with, subTypeArguments, $superType));
        }
        return Unit.INSTANCE;
    }
    
    static {
        INSTANCE = new AbstractTypeChecker();
    }
}
