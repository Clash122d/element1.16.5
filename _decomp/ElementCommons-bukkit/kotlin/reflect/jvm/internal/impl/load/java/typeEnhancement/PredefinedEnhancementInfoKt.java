// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 3 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder\n*L\n1#1,347:1\n287#1:349\n13#2:348\n293#3:350\n293#3:351\n293#3:352\n293#3:353\n293#3:354\n293#3:355\n293#3:356\n293#3:357\n293#3:358\n293#3:359\n293#3:360\n293#3:361\n293#3:362\n293#3:363\n293#3:364\n293#3:365\n293#3:366\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n*L\n67#1:349\n56#1:348\n68#1:350\n73#1:351\n78#1:352\n93#1:353\n117#1:354\n134#1:355\n154#1:356\n202#1:357\n214#1:358\n234#1:359\n240#1:360\n246#1:361\n253#1:362\n258#1:363\n264#1:364\n270#1:365\n277#1:366\n*E\n" })
public final class PredefinedEnhancementInfoKt
{
    @NotNull
    private static final JavaTypeQualifiers NULLABLE;
    @NotNull
    private static final JavaTypeQualifiers NOT_PLATFORM;
    @NotNull
    private static final JavaTypeQualifiers NOT_NULLABLE;
    @NotNull
    private static final Map<String, PredefinedFunctionEnhancementInfo> PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
    
    @NotNull
    public static final Map<String, PredefinedFunctionEnhancementInfo> getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE() {
        return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$1$lambda$0(final String $JFConsumer, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$3$lambda$2(final SignatureBuildingComponents $this_signatures, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($this_signatures.javaUtil("Spliterator"), PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$4(final String $JFPredicate, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFPredicate, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$5(final String $JUStream, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$6(final String $JUStream, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$8(final String $JFUnaryOperator, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFUnaryOperator, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$9(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$10(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$11(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$12(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$14(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$15(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$16(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$17(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$19(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$20(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$21(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$22(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$23(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$24(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$26(final String $JFBiConsumer, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFBiConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$27(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$28(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$29(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$30(final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$31(final String $JLObject, final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$32(final String $JLObject, final String $JFFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JFFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$33(final String $JLObject, final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$34(final String $JLObject, final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$38$lambda$36(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$38$lambda$37(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$39(final String $JUOptional, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$40(final String $JLObject, final String $JUOptional, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        $this$function.returns($JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$41(final String $JLObject, final String $JUOptional, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$42(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$43(final String $JFConsumer, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$46$lambda$45(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$48$lambda$47(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$50$lambda$49(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$52$lambda$51(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$54$lambda$53(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$56$lambda$55(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$58$lambda$57(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$60$lambda$59(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //     7: aconst_null    
        //     8: iconst_0       
        //     9: iconst_0       
        //    10: bipush          8
        //    12: aconst_null    
        //    13: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    16: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    19: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    22: dup            
        //    23: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //    26: aconst_null    
        //    27: iconst_0       
        //    28: iconst_0       
        //    29: bipush          8
        //    31: aconst_null    
        //    32: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    35: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NOT_PLATFORM:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    38: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    41: dup            
        //    42: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //    45: aconst_null    
        //    46: iconst_1       
        //    47: iconst_0       
        //    48: bipush          8
        //    50: aconst_null    
        //    51: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    54: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NOT_NULLABLE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    57: iconst_0       
        //    58: istore_0        /* $i$f$signatures */
        //    59: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //    62: astore_1        /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //    63: iconst_0       
        //    64: istore_2        /* $i$a$-signatures-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1 */
        //    65: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //    66: ldc             "Object"
        //    68: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //    71: astore_3        /* JLObject */
        //    72: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //    73: ldc             "Predicate"
        //    75: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    78: astore          JFPredicate
        //    80: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //    81: ldc             "Function"
        //    83: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    86: astore          JFFunction
        //    88: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //    89: ldc             "Consumer"
        //    91: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    94: astore          JFConsumer
        //    96: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //    97: ldc             "BiFunction"
        //    99: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   102: astore          JFBiFunction
        //   104: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   105: ldc             "BiConsumer"
        //   107: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   110: astore          JFBiConsumer
        //   112: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   113: ldc             "UnaryOperator"
        //   115: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   118: astore          JFUnaryOperator
        //   120: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   121: ldc             "stream/Stream"
        //   123: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   126: astore          JUStream
        //   128: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   129: ldc             "Optional"
        //   131: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   134: astore          JUOptional
        //   136: iconst_0       
        //   137: istore          $i$f$enhancement
        //   139: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;
        //   142: dup            
        //   143: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder.<init>:()V
        //   146: astore          13
        //   148: aload           13
        //   150: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   152: iconst_0       
        //   153: istore          $i$a$-enhancement-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1
        //   155: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   157: astore          16
        //   159: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   160: ldc             "Iterator"
        //   162: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   165: astore          internalName$iv
        //   167: iconst_0       
        //   168: istore          $i$f$forClass
        //   170: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   173: dup            
        //   174: aload           this_$iv
        //   176: aload           internalName$iv
        //   178: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   181: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u241
        //   183: iconst_0       
        //   184: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$1
        //   186: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u241
        //   188: ldc             "forEachRemaining"
        //   190: aconst_null    
        //   191: aload           JFConsumer
        //   193: astore          21
        //   195: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$0;
        //   198: dup            
        //   199: aload           21
        //   201: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$0.<init>:(Ljava/lang/String;)V
        //   204: iconst_2       
        //   205: aconst_null    
        //   206: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   209: nop            
        //   210: nop            
        //   211: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   213: astore          16
        //   215: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   216: ldc             "Iterable"
        //   218: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   221: astore          internalName$iv
        //   223: iconst_0       
        //   224: istore          $i$f$forClass
        //   226: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   229: dup            
        //   230: aload           this_$iv
        //   232: aload           internalName$iv
        //   234: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   237: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u243
        //   239: iconst_0       
        //   240: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$2
        //   242: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u243
        //   244: ldc             "spliterator"
        //   246: aconst_null    
        //   247: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   248: astore          21
        //   250: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$1;
        //   253: dup            
        //   254: aload           21
        //   256: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$1.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;)V
        //   259: iconst_2       
        //   260: aconst_null    
        //   261: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   264: nop            
        //   265: nop            
        //   266: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   268: astore          16
        //   270: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   271: ldc             "Collection"
        //   273: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   276: astore          internalName$iv
        //   278: iconst_0       
        //   279: istore          $i$f$forClass
        //   281: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   284: dup            
        //   285: aload           this_$iv
        //   287: aload           internalName$iv
        //   289: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   292: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247
        //   294: iconst_0       
        //   295: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3
        //   297: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247
        //   299: ldc             "removeIf"
        //   301: aconst_null    
        //   302: aload           JFPredicate
        //   304: astore          21
        //   306: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$2;
        //   309: dup            
        //   310: aload           21
        //   312: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$2.<init>:(Ljava/lang/String;)V
        //   315: iconst_2       
        //   316: aconst_null    
        //   317: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   320: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247
        //   322: ldc             "stream"
        //   324: aconst_null    
        //   325: aload           JUStream
        //   327: astore          21
        //   329: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$3;
        //   332: dup            
        //   333: aload           21
        //   335: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$3.<init>:(Ljava/lang/String;)V
        //   338: iconst_2       
        //   339: aconst_null    
        //   340: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   343: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247
        //   345: ldc             "parallelStream"
        //   347: aconst_null    
        //   348: aload           JUStream
        //   350: astore          21
        //   352: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$4;
        //   355: dup            
        //   356: aload           21
        //   358: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$4.<init>:(Ljava/lang/String;)V
        //   361: iconst_2       
        //   362: aconst_null    
        //   363: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   366: nop            
        //   367: nop            
        //   368: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   370: astore          16
        //   372: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   373: ldc             "List"
        //   375: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   378: astore          internalName$iv
        //   380: iconst_0       
        //   381: istore          $i$f$forClass
        //   383: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   386: dup            
        //   387: aload           this_$iv
        //   389: aload           internalName$iv
        //   391: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   394: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413
        //   396: iconst_0       
        //   397: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$4
        //   399: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413
        //   401: ldc             "replaceAll"
        //   403: aconst_null    
        //   404: aload           JFUnaryOperator
        //   406: astore          21
        //   408: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$5;
        //   411: dup            
        //   412: aload           21
        //   414: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$5.<init>:(Ljava/lang/String;)V
        //   417: iconst_2       
        //   418: aconst_null    
        //   419: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   422: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413
        //   424: ldc             "addFirst"
        //   426: ldc             "2.1"
        //   428: aload_3         /* JLObject */
        //   429: astore          21
        //   431: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$6;
        //   434: dup            
        //   435: aload           21
        //   437: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$6.<init>:(Ljava/lang/String;)V
        //   440: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   443: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413
        //   445: ldc             "addLast"
        //   447: ldc             "2.1"
        //   449: aload_3         /* JLObject */
        //   450: astore          21
        //   452: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$7;
        //   455: dup            
        //   456: aload           21
        //   458: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$7.<init>:(Ljava/lang/String;)V
        //   461: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   464: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413
        //   466: ldc             "removeFirst"
        //   468: ldc             "2.1"
        //   470: aload_3         /* JLObject */
        //   471: astore          21
        //   473: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$8;
        //   476: dup            
        //   477: aload           21
        //   479: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$8.<init>:(Ljava/lang/String;)V
        //   482: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   485: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413
        //   487: ldc             "removeLast"
        //   489: ldc             "2.1"
        //   491: aload_3         /* JLObject */
        //   492: astore          21
        //   494: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$9;
        //   497: dup            
        //   498: aload           21
        //   500: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$9.<init>:(Ljava/lang/String;)V
        //   503: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   506: nop            
        //   507: nop            
        //   508: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   510: astore          16
        //   512: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   513: ldc             "LinkedList"
        //   515: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   518: astore          internalName$iv
        //   520: iconst_0       
        //   521: istore          $i$f$forClass
        //   523: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   526: dup            
        //   527: aload           this_$iv
        //   529: aload           internalName$iv
        //   531: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   534: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418
        //   536: iconst_0       
        //   537: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5
        //   539: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418
        //   541: ldc             "addFirst"
        //   543: ldc             "2.1"
        //   545: aload_3         /* JLObject */
        //   546: astore          21
        //   548: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$10;
        //   551: dup            
        //   552: aload           21
        //   554: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$10.<init>:(Ljava/lang/String;)V
        //   557: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   560: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418
        //   562: ldc             "addLast"
        //   564: ldc             "2.1"
        //   566: aload_3         /* JLObject */
        //   567: astore          21
        //   569: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$11;
        //   572: dup            
        //   573: aload           21
        //   575: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$11.<init>:(Ljava/lang/String;)V
        //   578: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   581: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418
        //   583: ldc             "removeFirst"
        //   585: ldc             "2.1"
        //   587: aload_3         /* JLObject */
        //   588: astore          21
        //   590: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$12;
        //   593: dup            
        //   594: aload           21
        //   596: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$12.<init>:(Ljava/lang/String;)V
        //   599: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   602: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418
        //   604: ldc             "removeLast"
        //   606: ldc             "2.1"
        //   608: aload_3         /* JLObject */
        //   609: astore          21
        //   611: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$13;
        //   614: dup            
        //   615: aload           21
        //   617: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$13.<init>:(Ljava/lang/String;)V
        //   620: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   623: nop            
        //   624: nop            
        //   625: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   627: astore          16
        //   629: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   630: ldc_w           "LinkedHashSet"
        //   633: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   636: astore          internalName$iv
        //   638: iconst_0       
        //   639: istore          $i$f$forClass
        //   641: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   644: dup            
        //   645: aload           this_$iv
        //   647: aload           internalName$iv
        //   649: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   652: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425
        //   654: iconst_0       
        //   655: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6
        //   657: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425
        //   659: ldc             "addFirst"
        //   661: ldc_w           "2.2"
        //   664: aload_3         /* JLObject */
        //   665: astore          21
        //   667: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$14;
        //   670: dup            
        //   671: aload           21
        //   673: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$14.<init>:(Ljava/lang/String;)V
        //   676: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   679: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425
        //   681: ldc             "addLast"
        //   683: ldc_w           "2.2"
        //   686: aload_3         /* JLObject */
        //   687: astore          21
        //   689: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$15;
        //   692: dup            
        //   693: aload           21
        //   695: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$15.<init>:(Ljava/lang/String;)V
        //   698: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   701: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425
        //   703: ldc             "removeFirst"
        //   705: ldc_w           "2.2"
        //   708: aload_3         /* JLObject */
        //   709: astore          21
        //   711: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$16;
        //   714: dup            
        //   715: aload           21
        //   717: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$16.<init>:(Ljava/lang/String;)V
        //   720: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   723: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425
        //   725: ldc             "removeLast"
        //   727: ldc_w           "2.2"
        //   730: aload_3         /* JLObject */
        //   731: astore          21
        //   733: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$17;
        //   736: dup            
        //   737: aload           21
        //   739: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$17.<init>:(Ljava/lang/String;)V
        //   742: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   745: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425
        //   747: ldc_w           "getFirst"
        //   750: ldc_w           "2.2"
        //   753: aload_3         /* JLObject */
        //   754: astore          21
        //   756: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$18;
        //   759: dup            
        //   760: aload           21
        //   762: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$18.<init>:(Ljava/lang/String;)V
        //   765: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   768: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425
        //   770: ldc_w           "getLast"
        //   773: ldc_w           "2.2"
        //   776: aload_3         /* JLObject */
        //   777: astore          21
        //   779: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$19;
        //   782: dup            
        //   783: aload           21
        //   785: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$19.<init>:(Ljava/lang/String;)V
        //   788: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //   791: nop            
        //   792: nop            
        //   793: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //   795: astore          16
        //   797: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //   798: ldc_w           "Map"
        //   801: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   804: astore          internalName$iv
        //   806: iconst_0       
        //   807: istore          $i$f$forClass
        //   809: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   812: dup            
        //   813: aload           this_$iv
        //   815: aload           internalName$iv
        //   817: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   820: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   822: iconst_0       
        //   823: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$7
        //   825: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   827: ldc_w           "forEach"
        //   830: aconst_null    
        //   831: aload           JFBiConsumer
        //   833: astore          21
        //   835: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$20;
        //   838: dup            
        //   839: aload           21
        //   841: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$20.<init>:(Ljava/lang/String;)V
        //   844: iconst_2       
        //   845: aconst_null    
        //   846: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   849: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   851: ldc_w           "putIfAbsent"
        //   854: aconst_null    
        //   855: aload_3         /* JLObject */
        //   856: astore          21
        //   858: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$21;
        //   861: dup            
        //   862: aload           21
        //   864: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$21.<init>:(Ljava/lang/String;)V
        //   867: iconst_2       
        //   868: aconst_null    
        //   869: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   872: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   874: ldc_w           "replace"
        //   877: aconst_null    
        //   878: aload_3         /* JLObject */
        //   879: astore          21
        //   881: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$22;
        //   884: dup            
        //   885: aload           21
        //   887: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$22.<init>:(Ljava/lang/String;)V
        //   890: iconst_2       
        //   891: aconst_null    
        //   892: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   895: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   897: ldc_w           "replace"
        //   900: aconst_null    
        //   901: aload_3         /* JLObject */
        //   902: astore          21
        //   904: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$23;
        //   907: dup            
        //   908: aload           21
        //   910: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$23.<init>:(Ljava/lang/String;)V
        //   913: iconst_2       
        //   914: aconst_null    
        //   915: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   918: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   920: ldc             "replaceAll"
        //   922: aconst_null    
        //   923: aload           JFBiFunction
        //   925: astore          21
        //   927: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$24;
        //   930: dup            
        //   931: aload           21
        //   933: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$24.<init>:(Ljava/lang/String;)V
        //   936: iconst_2       
        //   937: aconst_null    
        //   938: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   941: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   943: ldc_w           "compute"
        //   946: aconst_null    
        //   947: aload_3         /* JLObject */
        //   948: aload           JFBiFunction
        //   950: astore          21
        //   952: astore          22
        //   954: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$25;
        //   957: dup            
        //   958: aload           22
        //   960: aload           21
        //   962: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$25.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   965: iconst_2       
        //   966: aconst_null    
        //   967: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   970: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //   972: ldc_w           "computeIfAbsent"
        //   975: aconst_null    
        //   976: aload_3         /* JLObject */
        //   977: aload           JFFunction
        //   979: astore          21
        //   981: astore          22
        //   983: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$26;
        //   986: dup            
        //   987: aload           22
        //   989: aload           21
        //   991: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$26.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   994: iconst_2       
        //   995: aconst_null    
        //   996: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //   999: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //  1001: ldc_w           "computeIfPresent"
        //  1004: aconst_null    
        //  1005: aload_3         /* JLObject */
        //  1006: aload           JFBiFunction
        //  1008: astore          21
        //  1010: astore          22
        //  1012: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$27;
        //  1015: dup            
        //  1016: aload           22
        //  1018: aload           21
        //  1020: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$27.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //  1023: iconst_2       
        //  1024: aconst_null    
        //  1025: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1028: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435
        //  1030: ldc_w           "merge"
        //  1033: aconst_null    
        //  1034: aload_3         /* JLObject */
        //  1035: aload           JFBiFunction
        //  1037: astore          21
        //  1039: astore          22
        //  1041: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$28;
        //  1044: dup            
        //  1045: aload           22
        //  1047: aload           21
        //  1049: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$28.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //  1052: iconst_2       
        //  1053: aconst_null    
        //  1054: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1057: nop            
        //  1058: nop            
        //  1059: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1061: astore          16
        //  1063: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //  1064: ldc_w           "LinkedHashMap"
        //  1067: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //  1070: astore          internalName$iv
        //  1072: iconst_0       
        //  1073: istore          $i$f$forClass
        //  1075: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1078: dup            
        //  1079: aload           this_$iv
        //  1081: aload           internalName$iv
        //  1083: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1086: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2438
        //  1088: iconst_0       
        //  1089: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$8
        //  1091: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2438
        //  1093: ldc_w           "putFirst"
        //  1096: ldc_w           "2.2"
        //  1099: aload_3         /* JLObject */
        //  1100: astore          21
        //  1102: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$29;
        //  1105: dup            
        //  1106: aload           21
        //  1108: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$29.<init>:(Ljava/lang/String;)V
        //  1111: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1114: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2438
        //  1116: ldc_w           "putLast"
        //  1119: ldc_w           "2.2"
        //  1122: aload_3         /* JLObject */
        //  1123: astore          21
        //  1125: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$30;
        //  1128: dup            
        //  1129: aload           21
        //  1131: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$30.<init>:(Ljava/lang/String;)V
        //  1134: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
        //  1137: nop            
        //  1138: nop            
        //  1139: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1141: astore          this_$iv
        //  1143: iconst_0       
        //  1144: istore          $i$f$forClass
        //  1146: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1149: dup            
        //  1150: aload           this_$iv
        //  1152: aload           JUOptional
        //  1154: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1157: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444
        //  1159: iconst_0       
        //  1160: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$9
        //  1162: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444
        //  1164: ldc_w           "empty"
        //  1167: aconst_null    
        //  1168: aload           JUOptional
        //  1170: astore          21
        //  1172: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$31;
        //  1175: dup            
        //  1176: aload           21
        //  1178: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$31.<init>:(Ljava/lang/String;)V
        //  1181: iconst_2       
        //  1182: aconst_null    
        //  1183: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1186: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444
        //  1188: ldc_w           "of"
        //  1191: aconst_null    
        //  1192: aload_3         /* JLObject */
        //  1193: aload           JUOptional
        //  1195: astore          21
        //  1197: astore          22
        //  1199: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$32;
        //  1202: dup            
        //  1203: aload           22
        //  1205: aload           21
        //  1207: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$32.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //  1210: iconst_2       
        //  1211: aconst_null    
        //  1212: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1215: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444
        //  1217: ldc_w           "ofNullable"
        //  1220: aconst_null    
        //  1221: aload_3         /* JLObject */
        //  1222: aload           JUOptional
        //  1224: astore          21
        //  1226: astore          22
        //  1228: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$33;
        //  1231: dup            
        //  1232: aload           22
        //  1234: aload           21
        //  1236: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$33.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //  1239: iconst_2       
        //  1240: aconst_null    
        //  1241: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1244: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444
        //  1246: ldc_w           "get"
        //  1249: aconst_null    
        //  1250: aload_3         /* JLObject */
        //  1251: astore          21
        //  1253: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$34;
        //  1256: dup            
        //  1257: aload           21
        //  1259: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$34.<init>:(Ljava/lang/String;)V
        //  1262: iconst_2       
        //  1263: aconst_null    
        //  1264: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1267: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444
        //  1269: ldc_w           "ifPresent"
        //  1272: aconst_null    
        //  1273: aload           JFConsumer
        //  1275: astore          21
        //  1277: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$35;
        //  1280: dup            
        //  1281: aload           21
        //  1283: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$35.<init>:(Ljava/lang/String;)V
        //  1286: iconst_2       
        //  1287: aconst_null    
        //  1288: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1291: nop            
        //  1292: nop            
        //  1293: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1295: astore          16
        //  1297: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //  1298: ldc_w           "ref/Reference"
        //  1301: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //  1304: astore          internalName$iv
        //  1306: iconst_0       
        //  1307: istore          $i$f$forClass
        //  1309: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1312: dup            
        //  1313: aload           this_$iv
        //  1315: aload           internalName$iv
        //  1317: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1320: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2446
        //  1322: iconst_0       
        //  1323: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$10
        //  1325: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2446
        //  1327: ldc_w           "get"
        //  1330: aconst_null    
        //  1331: aload_3         /* JLObject */
        //  1332: astore          21
        //  1334: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$36;
        //  1337: dup            
        //  1338: aload           21
        //  1340: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$36.<init>:(Ljava/lang/String;)V
        //  1343: iconst_2       
        //  1344: aconst_null    
        //  1345: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1348: nop            
        //  1349: nop            
        //  1350: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1352: astore          this_$iv
        //  1354: iconst_0       
        //  1355: istore          $i$f$forClass
        //  1357: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1360: dup            
        //  1361: aload           this_$iv
        //  1363: aload           JFPredicate
        //  1365: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1368: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2448
        //  1370: iconst_0       
        //  1371: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$11
        //  1373: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2448
        //  1375: ldc_w           "test"
        //  1378: aconst_null    
        //  1379: aload_3         /* JLObject */
        //  1380: astore          21
        //  1382: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$37;
        //  1385: dup            
        //  1386: aload           21
        //  1388: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$37.<init>:(Ljava/lang/String;)V
        //  1391: iconst_2       
        //  1392: aconst_null    
        //  1393: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1396: nop            
        //  1397: nop            
        //  1398: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1400: astore          16
        //  1402: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //  1403: ldc_w           "BiPredicate"
        //  1406: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //  1409: astore          internalName$iv
        //  1411: iconst_0       
        //  1412: istore          $i$f$forClass
        //  1414: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1417: dup            
        //  1418: aload           this_$iv
        //  1420: aload           internalName$iv
        //  1422: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1425: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2450
        //  1427: iconst_0       
        //  1428: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$12
        //  1430: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2450
        //  1432: ldc_w           "test"
        //  1435: aconst_null    
        //  1436: aload_3         /* JLObject */
        //  1437: astore          21
        //  1439: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$38;
        //  1442: dup            
        //  1443: aload           21
        //  1445: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$38.<init>:(Ljava/lang/String;)V
        //  1448: iconst_2       
        //  1449: aconst_null    
        //  1450: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1453: nop            
        //  1454: nop            
        //  1455: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1457: astore          this_$iv
        //  1459: iconst_0       
        //  1460: istore          $i$f$forClass
        //  1462: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1465: dup            
        //  1466: aload           this_$iv
        //  1468: aload           JFConsumer
        //  1470: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1473: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2452
        //  1475: iconst_0       
        //  1476: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$13
        //  1478: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2452
        //  1480: ldc_w           "accept"
        //  1483: aconst_null    
        //  1484: aload_3         /* JLObject */
        //  1485: astore          21
        //  1487: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$39;
        //  1490: dup            
        //  1491: aload           21
        //  1493: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$39.<init>:(Ljava/lang/String;)V
        //  1496: iconst_2       
        //  1497: aconst_null    
        //  1498: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1501: nop            
        //  1502: nop            
        //  1503: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1505: astore          this_$iv
        //  1507: iconst_0       
        //  1508: istore          $i$f$forClass
        //  1510: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1513: dup            
        //  1514: aload           this_$iv
        //  1516: aload           JFBiConsumer
        //  1518: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1521: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2454
        //  1523: iconst_0       
        //  1524: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$14
        //  1526: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2454
        //  1528: ldc_w           "accept"
        //  1531: aconst_null    
        //  1532: aload_3         /* JLObject */
        //  1533: astore          21
        //  1535: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$40;
        //  1538: dup            
        //  1539: aload           21
        //  1541: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$40.<init>:(Ljava/lang/String;)V
        //  1544: iconst_2       
        //  1545: aconst_null    
        //  1546: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1549: nop            
        //  1550: nop            
        //  1551: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1553: astore          this_$iv
        //  1555: iconst_0       
        //  1556: istore          $i$f$forClass
        //  1558: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1561: dup            
        //  1562: aload           this_$iv
        //  1564: aload           JFFunction
        //  1566: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1569: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2456
        //  1571: iconst_0       
        //  1572: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$15
        //  1574: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2456
        //  1576: ldc_w           "apply"
        //  1579: aconst_null    
        //  1580: aload_3         /* JLObject */
        //  1581: astore          21
        //  1583: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$41;
        //  1586: dup            
        //  1587: aload           21
        //  1589: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$41.<init>:(Ljava/lang/String;)V
        //  1592: iconst_2       
        //  1593: aconst_null    
        //  1594: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1597: nop            
        //  1598: nop            
        //  1599: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1601: astore          this_$iv
        //  1603: iconst_0       
        //  1604: istore          $i$f$forClass
        //  1606: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1609: dup            
        //  1610: aload           this_$iv
        //  1612: aload           JFBiFunction
        //  1614: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1617: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2458
        //  1619: iconst_0       
        //  1620: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$16
        //  1622: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2458
        //  1624: ldc_w           "apply"
        //  1627: aconst_null    
        //  1628: aload_3         /* JLObject */
        //  1629: astore          21
        //  1631: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$42;
        //  1634: dup            
        //  1635: aload           21
        //  1637: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$42.<init>:(Ljava/lang/String;)V
        //  1640: iconst_2       
        //  1641: aconst_null    
        //  1642: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1645: nop            
        //  1646: nop            
        //  1647: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461
        //  1649: astore          16
        //  1651: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 */
        //  1652: ldc_w           "Supplier"
        //  1655: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //  1658: astore          internalName$iv
        //  1660: iconst_0       
        //  1661: istore          $i$f$forClass
        //  1663: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1666: dup            
        //  1667: aload           this_$iv
        //  1669: aload           internalName$iv
        //  1671: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1674: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460
        //  1676: iconst_0       
        //  1677: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$17
        //  1679: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460
        //  1681: ldc_w           "get"
        //  1684: aconst_null    
        //  1685: aload_3         /* JLObject */
        //  1686: astore          21
        //  1688: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$43;
        //  1691: dup            
        //  1692: aload           21
        //  1694: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$43.<init>:(Ljava/lang/String;)V
        //  1697: iconst_2       
        //  1698: aconst_null    
        //  1699: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
        //  1702: nop            
        //  1703: nop            
        //  1704: nop            
        //  1705: aload           13
        //  1707: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder.build:()Ljava/util/Map;
        //  1710: nop            
        //  1711: nop            
        //  1712: nop            
        //  1713: putstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE:Ljava/util/Map;
        //  1716: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
