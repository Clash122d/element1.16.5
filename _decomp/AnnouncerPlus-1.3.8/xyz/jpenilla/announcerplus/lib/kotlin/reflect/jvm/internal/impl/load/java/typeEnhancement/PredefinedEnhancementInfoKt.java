// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 3 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder\n*L\n1#1,254:1\n201#1:256\n13#2:255\n207#3:257\n207#3:258\n207#3:259\n207#3:260\n207#3:261\n207#3:262\n207#3:263\n207#3:264\n207#3:265\n207#3:266\n207#3:267\n207#3:268\n207#3:269\n207#3:270\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n*L\n52#1:256\n41#1:255\n53#1:257\n58#1:258\n63#1:259\n75#1:260\n80#1:261\n128#1:262\n148#1:263\n154#1:264\n160#1:265\n167#1:266\n172#1:267\n178#1:268\n184#1:269\n191#1:270\n*E\n" })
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
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$1$lambda$0(final String $JFConsumer, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JFConsumer, "$JFConsumer");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$3$lambda$2(final SignatureBuildingComponents $this_signatures, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($this_signatures, "$this_signatures");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($this_signatures.javaUtil("Spliterator"), PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$7$lambda$4(final String $JFPredicate, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JFPredicate, "$JFPredicate");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFPredicate, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$7$lambda$5(final String $JUStream, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JUStream, "$JUStream");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$7$lambda$6(final String $JUStream, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JUStream, "$JUStream");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$9$lambda$8(final String $JFUnaryOperator, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JFUnaryOperator, "$JFUnaryOperator");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFUnaryOperator, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$10(final String $JFBiConsumer, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JFBiConsumer, "$JFBiConsumer");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFBiConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$11(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$12(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$13(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$14(final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JFBiFunction, "$JFBiFunction");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$15(final String $JLObject, final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($JFBiFunction, "$JFBiFunction");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$16(final String $JLObject, final String $JFFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($JFFunction, "$JFFunction");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JFFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$17(final String $JLObject, final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($JFBiFunction, "$JFBiFunction");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$19$lambda$18(final String $JLObject, final String $JFBiFunction, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($JFBiFunction, "$JFBiFunction");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        $this$function.parameter($JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$25$lambda$20(final String $JUOptional, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JUOptional, "$JUOptional");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$25$lambda$21(final String $JLObject, final String $JUOptional, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($JUOptional, "$JUOptional");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        $this$function.returns($JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$25$lambda$22(final String $JLObject, final String $JUOptional, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($JUOptional, "$JUOptional");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        $this$function.returns($JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$25$lambda$23(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$25$lambda$24(final String $JFConsumer, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JFConsumer, "$JFConsumer");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$27$lambda$26(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NULLABLE);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$29$lambda$28(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$31$lambda$30(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$33$lambda$32(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$35$lambda$34(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$37$lambda$36(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$39$lambda$38(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
        Intrinsics.checkNotNullParameter($this$function, "$this$function");
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.parameter($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        $this$function.returns($JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
        return Unit.INSTANCE;
    }
    
    private static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$41$lambda$40(final String $JLObject, final SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder $this$function) {
        Intrinsics.checkNotNullParameter($JLObject, "$JLObject");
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
        //     4: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //     7: aconst_null    
        //     8: iconst_0       
        //     9: iconst_0       
        //    10: bipush          8
        //    12: aconst_null    
        //    13: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    16: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NULLABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    19: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    22: dup            
        //    23: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //    26: aconst_null    
        //    27: iconst_0       
        //    28: iconst_0       
        //    29: bipush          8
        //    31: aconst_null    
        //    32: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    35: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NOT_PLATFORM:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    38: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    41: dup            
        //    42: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //    45: aconst_null    
        //    46: iconst_1       
        //    47: iconst_0       
        //    48: bipush          8
        //    50: aconst_null    
        //    51: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    54: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.NOT_NULLABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    57: iconst_0       
        //    58: istore_0        /* $i$f$signatures */
        //    59: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //    62: astore_1        /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //    63: iconst_0       
        //    64: istore_2        /* $i$a$-signatures-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1 */
        //    65: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //    66: ldc             "Object"
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //    71: astore_3        /* JLObject */
        //    72: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //    73: ldc             "Predicate"
        //    75: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    78: astore          JFPredicate
        //    80: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //    81: ldc             "Function"
        //    83: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    86: astore          JFFunction
        //    88: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //    89: ldc             "Consumer"
        //    91: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //    94: astore          JFConsumer
        //    96: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //    97: ldc             "BiFunction"
        //    99: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   102: astore          JFBiFunction
        //   104: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   105: ldc             "BiConsumer"
        //   107: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   110: astore          JFBiConsumer
        //   112: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   113: ldc             "UnaryOperator"
        //   115: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   118: astore          JFUnaryOperator
        //   120: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   121: ldc             "stream/Stream"
        //   123: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   126: astore          JUStream
        //   128: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   129: ldc             "Optional"
        //   131: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   134: astore          JUOptional
        //   136: iconst_0       
        //   137: istore          $i$f$enhancement
        //   139: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;
        //   142: dup            
        //   143: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder.<init>:()V
        //   146: astore          13
        //   148: aload           13
        //   150: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   152: iconst_0       
        //   153: istore          $i$a$-enhancement-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1
        //   155: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   157: astore          16
        //   159: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   160: ldc             "Iterator"
        //   162: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   165: astore          internalName$iv
        //   167: iconst_0       
        //   168: istore          $i$f$forClass
        //   170: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   173: dup            
        //   174: aload           this_$iv
        //   176: aload           internalName$iv
        //   178: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   181: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u241
        //   183: iconst_0       
        //   184: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$1
        //   186: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u241
        //   188: ldc             "forEachRemaining"
        //   190: aload           JFConsumer
        //   192: astore          21
        //   194: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$0;
        //   197: dup            
        //   198: aload           21
        //   200: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$0.<init>:(Ljava/lang/String;)V
        //   203: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   206: nop            
        //   207: nop            
        //   208: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   210: astore          16
        //   212: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   213: ldc             "Iterable"
        //   215: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   218: astore          internalName$iv
        //   220: iconst_0       
        //   221: istore          $i$f$forClass
        //   223: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   226: dup            
        //   227: aload           this_$iv
        //   229: aload           internalName$iv
        //   231: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   234: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u243
        //   236: iconst_0       
        //   237: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$2
        //   239: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u243
        //   241: ldc             "spliterator"
        //   243: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   244: astore          21
        //   246: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$1;
        //   249: dup            
        //   250: aload           21
        //   252: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;)V
        //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   258: nop            
        //   259: nop            
        //   260: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   262: astore          16
        //   264: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   265: ldc             "Collection"
        //   267: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   270: astore          internalName$iv
        //   272: iconst_0       
        //   273: istore          $i$f$forClass
        //   275: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   278: dup            
        //   279: aload           this_$iv
        //   281: aload           internalName$iv
        //   283: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   286: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u247
        //   288: iconst_0       
        //   289: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$3
        //   291: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u247
        //   293: ldc             "removeIf"
        //   295: aload           JFPredicate
        //   297: astore          21
        //   299: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$2;
        //   302: dup            
        //   303: aload           21
        //   305: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$2.<init>:(Ljava/lang/String;)V
        //   308: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   311: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u247
        //   313: ldc             "stream"
        //   315: aload           JUStream
        //   317: astore          21
        //   319: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$3;
        //   322: dup            
        //   323: aload           21
        //   325: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$3.<init>:(Ljava/lang/String;)V
        //   328: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   331: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u247
        //   333: ldc             "parallelStream"
        //   335: aload           JUStream
        //   337: astore          21
        //   339: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$4;
        //   342: dup            
        //   343: aload           21
        //   345: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$4.<init>:(Ljava/lang/String;)V
        //   348: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   351: nop            
        //   352: nop            
        //   353: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   355: astore          16
        //   357: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   358: ldc             "List"
        //   360: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   363: astore          internalName$iv
        //   365: iconst_0       
        //   366: istore          $i$f$forClass
        //   368: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   371: dup            
        //   372: aload           this_$iv
        //   374: aload           internalName$iv
        //   376: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   379: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u249
        //   381: iconst_0       
        //   382: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$4
        //   384: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u249
        //   386: ldc             "replaceAll"
        //   388: aload           JFUnaryOperator
        //   390: astore          21
        //   392: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$5;
        //   395: dup            
        //   396: aload           21
        //   398: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$5.<init>:(Ljava/lang/String;)V
        //   401: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   404: nop            
        //   405: nop            
        //   406: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   408: astore          16
        //   410: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   411: ldc             "Map"
        //   413: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaUtil:(Ljava/lang/String;)Ljava/lang/String;
        //   416: astore          internalName$iv
        //   418: iconst_0       
        //   419: istore          $i$f$forClass
        //   421: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   424: dup            
        //   425: aload           this_$iv
        //   427: aload           internalName$iv
        //   429: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   432: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   434: iconst_0       
        //   435: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$5
        //   437: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   439: ldc             "forEach"
        //   441: aload           JFBiConsumer
        //   443: astore          21
        //   445: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$6;
        //   448: dup            
        //   449: aload           21
        //   451: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$6.<init>:(Ljava/lang/String;)V
        //   454: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   457: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   459: ldc             "putIfAbsent"
        //   461: aload_3         /* JLObject */
        //   462: astore          21
        //   464: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$7;
        //   467: dup            
        //   468: aload           21
        //   470: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$7.<init>:(Ljava/lang/String;)V
        //   473: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   476: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   478: ldc             "replace"
        //   480: aload_3         /* JLObject */
        //   481: astore          21
        //   483: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$8;
        //   486: dup            
        //   487: aload           21
        //   489: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$8.<init>:(Ljava/lang/String;)V
        //   492: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   495: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   497: ldc             "replace"
        //   499: aload_3         /* JLObject */
        //   500: astore          21
        //   502: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$9;
        //   505: dup            
        //   506: aload           21
        //   508: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$9.<init>:(Ljava/lang/String;)V
        //   511: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   514: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   516: ldc             "replaceAll"
        //   518: aload           JFBiFunction
        //   520: astore          21
        //   522: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$10;
        //   525: dup            
        //   526: aload           21
        //   528: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$10.<init>:(Ljava/lang/String;)V
        //   531: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   534: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   536: ldc             "compute"
        //   538: aload_3         /* JLObject */
        //   539: aload           JFBiFunction
        //   541: astore          21
        //   543: astore          22
        //   545: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$11;
        //   548: dup            
        //   549: aload           22
        //   551: aload           21
        //   553: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$11.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   556: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   559: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   561: ldc             "computeIfAbsent"
        //   563: aload_3         /* JLObject */
        //   564: aload           JFFunction
        //   566: astore          21
        //   568: astore          22
        //   570: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$12;
        //   573: dup            
        //   574: aload           22
        //   576: aload           21
        //   578: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$12.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   581: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   584: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   586: ldc_w           "computeIfPresent"
        //   589: aload_3         /* JLObject */
        //   590: aload           JFBiFunction
        //   592: astore          21
        //   594: astore          22
        //   596: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$13;
        //   599: dup            
        //   600: aload           22
        //   602: aload           21
        //   604: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$13.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   607: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   610: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2419
        //   612: ldc_w           "merge"
        //   615: aload_3         /* JLObject */
        //   616: aload           JFBiFunction
        //   618: astore          21
        //   620: astore          22
        //   622: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$14;
        //   625: dup            
        //   626: aload           22
        //   628: aload           21
        //   630: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$14.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   633: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   636: nop            
        //   637: nop            
        //   638: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   640: astore          this_$iv
        //   642: iconst_0       
        //   643: istore          $i$f$forClass
        //   645: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   648: dup            
        //   649: aload           this_$iv
        //   651: aload           JUOptional
        //   653: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   656: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2425
        //   658: iconst_0       
        //   659: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$6
        //   661: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2425
        //   663: ldc_w           "empty"
        //   666: aload           JUOptional
        //   668: astore          21
        //   670: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$15;
        //   673: dup            
        //   674: aload           21
        //   676: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$15.<init>:(Ljava/lang/String;)V
        //   679: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   682: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2425
        //   684: ldc_w           "of"
        //   687: aload_3         /* JLObject */
        //   688: aload           JUOptional
        //   690: astore          21
        //   692: astore          22
        //   694: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$16;
        //   697: dup            
        //   698: aload           22
        //   700: aload           21
        //   702: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$16.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   705: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   708: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2425
        //   710: ldc_w           "ofNullable"
        //   713: aload_3         /* JLObject */
        //   714: aload           JUOptional
        //   716: astore          21
        //   718: astore          22
        //   720: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$17;
        //   723: dup            
        //   724: aload           22
        //   726: aload           21
        //   728: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$17.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   731: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   734: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2425
        //   736: ldc_w           "get"
        //   739: aload_3         /* JLObject */
        //   740: astore          21
        //   742: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$18;
        //   745: dup            
        //   746: aload           21
        //   748: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$18.<init>:(Ljava/lang/String;)V
        //   751: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   754: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2425
        //   756: ldc_w           "ifPresent"
        //   759: aload           JFConsumer
        //   761: astore          21
        //   763: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$19;
        //   766: dup            
        //   767: aload           21
        //   769: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$19.<init>:(Ljava/lang/String;)V
        //   772: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   775: nop            
        //   776: nop            
        //   777: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   779: astore          16
        //   781: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   782: ldc_w           "ref/Reference"
        //   785: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaLang:(Ljava/lang/String;)Ljava/lang/String;
        //   788: astore          internalName$iv
        //   790: iconst_0       
        //   791: istore          $i$f$forClass
        //   793: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   796: dup            
        //   797: aload           this_$iv
        //   799: aload           internalName$iv
        //   801: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   804: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2427
        //   806: iconst_0       
        //   807: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$7
        //   809: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2427
        //   811: ldc_w           "get"
        //   814: aload_3         /* JLObject */
        //   815: astore          21
        //   817: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$20;
        //   820: dup            
        //   821: aload           21
        //   823: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$20.<init>:(Ljava/lang/String;)V
        //   826: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   829: nop            
        //   830: nop            
        //   831: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   833: astore          this_$iv
        //   835: iconst_0       
        //   836: istore          $i$f$forClass
        //   838: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   841: dup            
        //   842: aload           this_$iv
        //   844: aload           JFPredicate
        //   846: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   849: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2429
        //   851: iconst_0       
        //   852: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$8
        //   854: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2429
        //   856: ldc_w           "test"
        //   859: aload_3         /* JLObject */
        //   860: astore          21
        //   862: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$21;
        //   865: dup            
        //   866: aload           21
        //   868: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$21.<init>:(Ljava/lang/String;)V
        //   871: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   874: nop            
        //   875: nop            
        //   876: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   878: astore          16
        //   880: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //   881: ldc_w           "BiPredicate"
        //   884: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //   887: astore          internalName$iv
        //   889: iconst_0       
        //   890: istore          $i$f$forClass
        //   892: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   895: dup            
        //   896: aload           this_$iv
        //   898: aload           internalName$iv
        //   900: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   903: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2431
        //   905: iconst_0       
        //   906: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$9
        //   908: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2431
        //   910: ldc_w           "test"
        //   913: aload_3         /* JLObject */
        //   914: astore          21
        //   916: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$22;
        //   919: dup            
        //   920: aload           21
        //   922: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$22.<init>:(Ljava/lang/String;)V
        //   925: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   928: nop            
        //   929: nop            
        //   930: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   932: astore          this_$iv
        //   934: iconst_0       
        //   935: istore          $i$f$forClass
        //   937: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   940: dup            
        //   941: aload           this_$iv
        //   943: aload           JFConsumer
        //   945: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   948: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2433
        //   950: iconst_0       
        //   951: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$10
        //   953: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2433
        //   955: ldc_w           "accept"
        //   958: aload_3         /* JLObject */
        //   959: astore          21
        //   961: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$23;
        //   964: dup            
        //   965: aload           21
        //   967: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$23.<init>:(Ljava/lang/String;)V
        //   970: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   973: nop            
        //   974: nop            
        //   975: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //   977: astore          this_$iv
        //   979: iconst_0       
        //   980: istore          $i$f$forClass
        //   982: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //   985: dup            
        //   986: aload           this_$iv
        //   988: aload           JFBiConsumer
        //   990: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //   993: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2435
        //   995: iconst_0       
        //   996: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$11
        //   998: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2435
        //  1000: ldc_w           "accept"
        //  1003: aload_3         /* JLObject */
        //  1004: astore          21
        //  1006: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$24;
        //  1009: dup            
        //  1010: aload           21
        //  1012: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$24.<init>:(Ljava/lang/String;)V
        //  1015: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //  1018: nop            
        //  1019: nop            
        //  1020: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //  1022: astore          this_$iv
        //  1024: iconst_0       
        //  1025: istore          $i$f$forClass
        //  1027: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1030: dup            
        //  1031: aload           this_$iv
        //  1033: aload           JFFunction
        //  1035: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1038: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2437
        //  1040: iconst_0       
        //  1041: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$12
        //  1043: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2437
        //  1045: ldc_w           "apply"
        //  1048: aload_3         /* JLObject */
        //  1049: astore          21
        //  1051: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$25;
        //  1054: dup            
        //  1055: aload           21
        //  1057: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$25.<init>:(Ljava/lang/String;)V
        //  1060: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //  1063: nop            
        //  1064: nop            
        //  1065: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //  1067: astore          this_$iv
        //  1069: iconst_0       
        //  1070: istore          $i$f$forClass
        //  1072: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1075: dup            
        //  1076: aload           this_$iv
        //  1078: aload           JFBiFunction
        //  1080: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1083: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2439
        //  1085: iconst_0       
        //  1086: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$13
        //  1088: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2439
        //  1090: ldc_w           "apply"
        //  1093: aload_3         /* JLObject */
        //  1094: astore          21
        //  1096: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$26;
        //  1099: dup            
        //  1100: aload           21
        //  1102: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$26.<init>:(Ljava/lang/String;)V
        //  1105: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //  1108: nop            
        //  1109: nop            
        //  1110: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442
        //  1112: astore          16
        //  1114: aload_1         /* $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443 */
        //  1115: ldc_w           "Supplier"
        //  1118: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.javaFunction:(Ljava/lang/String;)Ljava/lang/String;
        //  1121: astore          internalName$iv
        //  1123: iconst_0       
        //  1124: istore          $i$f$forClass
        //  1126: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
        //  1129: dup            
        //  1130: aload           this_$iv
        //  1132: aload           internalName$iv
        //  1134: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder;Ljava/lang/String;)V
        //  1137: astore          $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441
        //  1139: iconst_0       
        //  1140: istore          $i$a$-forClass-PredefinedEnhancementInfoKt$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$1$1$14
        //  1142: aload           $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441
        //  1144: ldc_w           "get"
        //  1147: aload_3         /* JLObject */
        //  1148: astore          21
        //  1150: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$27;
        //  1153: dup            
        //  1154: aload           21
        //  1156: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt$$Lambda$27.<init>:(Ljava/lang/String;)V
        //  1159: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.function:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //  1162: nop            
        //  1163: nop            
        //  1164: nop            
        //  1165: aload           13
        //  1167: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder.build:()Ljava/util/Map;
        //  1170: nop            
        //  1171: nop            
        //  1172: nop            
        //  1173: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE:Ljava/util/Map;
        //  1176: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
