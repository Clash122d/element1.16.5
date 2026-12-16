// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import java.util.Locale;
import java.util.function.BiFunction;

final class NumericSerializers
{
    private static final float EPSILON = Float.MIN_NORMAL;
    static final ScalarSerializer<Float> FLOAT;
    static final ScalarSerializer<Double> DOUBLE;
    static final ScalarSerializer<Byte> BYTE;
    static final ScalarSerializer<Short> SHORT;
    static final ScalarSerializer<Integer> INTEGER;
    static final ScalarSerializer<Long> LONG;
    
    private NumericSerializers() {
    }
    
    private static boolean canRepresentDoubleAsFloat(final double test) {
        if (test == 0.0 || test == -0.0 || !Double.isFinite(test)) {
            return true;
        }
        final int exponent = Math.getExponent(test);
        return exponent >= -126 && exponent <= 127;
    }
    
    static <T extends Number> T parseNumber(String input, final BiFunction<String, Integer, T> parseFunc, final BiFunction<String, Integer, T> unsignedParseFunc, final String suffix) throws SerializationException {
        boolean unsigned = false;
        boolean negative = false;
        int startIdx = 0;
        int endIdx = input.length();
        if (input.endsWith(suffix) || input.endsWith(suffix.toUpperCase(Locale.ROOT))) {
            --endIdx;
        }
        if (endIdx > 0 && input.charAt(endIdx - 1) == 'u') {
            unsigned = true;
            --endIdx;
        }
        if (endIdx > startIdx && input.charAt(startIdx) == '-') {
            if (unsigned) {
                throw new SerializationException("Negative numbers cannot be unsigned! (both - prefix and u suffix were used)");
            }
            negative = true;
            ++startIdx;
        }
        else if (endIdx > startIdx && input.charAt(startIdx) == '+') {
            ++startIdx;
        }
        int radix = 10;
        if (input.startsWith("0x", startIdx)) {
            radix = 16;
            startIdx += 2;
        }
        else if (input.length() > startIdx && input.charAt(startIdx) == '#') {
            radix = 16;
            ++startIdx;
        }
        else if (input.startsWith("0b", startIdx)) {
            radix = 2;
            startIdx += 2;
        }
        input = input.substring(startIdx, endIdx);
        if (negative) {
            input = "-" + input;
        }
        try {
            return (unsigned ? unsignedParseFunc : parseFunc).apply(input, radix);
        }
        catch (final IllegalArgumentException ex) {
            throw new SerializationException(ex);
        }
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: invokedynamic   BootstrapMethod #6, apply:()Ljava/util/function/BiFunction;
        //     7: invokedynamic   BootstrapMethod #7, apply:()Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;
        //    12: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer.of:(Ljava/lang/Class;Ljava/util/function/BiFunction;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    15: putstatic       ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/NumericSerializers.FLOAT:Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    18: ldc             Ljava/lang/Double;.class
        //    20: invokedynamic   BootstrapMethod #8, apply:()Ljava/util/function/BiFunction;
        //    25: invokedynamic   BootstrapMethod #9, apply:()Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;
        //    30: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer.of:(Ljava/lang/Class;Ljava/util/function/BiFunction;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    33: putstatic       ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/NumericSerializers.DOUBLE:Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    36: ldc_w           Ljava/lang/Byte;.class
        //    39: invokedynamic   BootstrapMethod #10, apply:()Ljava/util/function/BiFunction;
        //    44: invokedynamic   BootstrapMethod #11, apply:()Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;
        //    49: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer.of:(Ljava/lang/Class;Ljava/util/function/BiFunction;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    52: putstatic       ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/NumericSerializers.BYTE:Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    55: ldc_w           Ljava/lang/Short;.class
        //    58: invokedynamic   BootstrapMethod #12, apply:()Ljava/util/function/BiFunction;
        //    63: invokedynamic   BootstrapMethod #13, apply:()Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;
        //    68: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer.of:(Ljava/lang/Class;Ljava/util/function/BiFunction;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    71: putstatic       ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/NumericSerializers.SHORT:Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    74: ldc             Ljava/lang/Integer;.class
        //    76: invokedynamic   BootstrapMethod #14, apply:()Ljava/util/function/BiFunction;
        //    81: invokedynamic   BootstrapMethod #15, apply:()Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;
        //    86: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer.of:(Ljava/lang/Class;Ljava/util/function/BiFunction;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    89: putstatic       ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/NumericSerializers.INTEGER:Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //    92: ldc             Ljava/lang/Long;.class
        //    94: invokedynamic   BootstrapMethod #16, apply:()Ljava/util/function/BiFunction;
        //    99: invokedynamic   BootstrapMethod #17, apply:()Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;
        //   104: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/TypeSerializer.of:(Ljava/lang/Class;Ljava/util/function/BiFunction;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //   107: putstatic       ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/NumericSerializers.LONG:Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/serialize/ScalarSerializer;
        //   110: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
