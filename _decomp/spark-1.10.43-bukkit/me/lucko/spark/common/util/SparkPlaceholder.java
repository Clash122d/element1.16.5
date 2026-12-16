// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import me.lucko.spark.lib.adventure.text.ComponentBuilder;
import me.lucko.spark.common.monitor.tick.TickStatistics;
import me.lucko.spark.common.monitor.cpu.CpuMonitor;
import me.lucko.spark.lib.adventure.text.Component;
import me.lucko.spark.lib.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.Locale;
import me.lucko.spark.lib.adventure.text.TextComponent;
import me.lucko.spark.common.SparkPlatform;
import java.util.function.BiFunction;

public enum SparkPlaceholder
{
    public static final enum SparkPlaceholder TPS;
    public static final enum SparkPlaceholder TICKDURATION;
    public static final enum SparkPlaceholder CPU_SYSTEM;
    public static final enum SparkPlaceholder CPU_PROCESS;
    private final String name;
    private final BiFunction<SparkPlatform, String, TextComponent> function;
    
    private SparkPlaceholder(final BiFunction<SparkPlatform, String, TextComponent> function) {
        this.name = this.name().toLowerCase(Locale.ROOT);
        this.function = function;
    }
    
    public String getName() {
        return this.name;
    }
    
    public TextComponent resolve(final SparkPlatform platform, final String arg) {
        return this.function.apply(platform, arg);
    }
    
    public static TextComponent resolveComponent(final SparkPlatform platform, final String placeholder) {
        final String[] parts = placeholder.split("_");
        if (parts.length == 0) {
            return null;
        }
        final String label = parts[0];
        if (label.equals("tps")) {
            final String arg = (parts.length < 2) ? null : parts[1];
            return SparkPlaceholder.TPS.resolve(platform, arg);
        }
        if (label.equals("tickduration")) {
            final String arg = (parts.length < 2) ? null : parts[1];
            return SparkPlaceholder.TICKDURATION.resolve(platform, arg);
        }
        if (label.equals("cpu") && parts.length >= 2) {
            final String type = parts[1];
            final String arg2 = (parts.length < 3) ? null : parts[2];
            if (type.equals("system")) {
                return SparkPlaceholder.CPU_SYSTEM.resolve(platform, arg2);
            }
            if (type.equals("process")) {
                return SparkPlaceholder.CPU_PROCESS.resolve(platform, arg2);
            }
        }
        return null;
    }
    
    public static String resolveFormattingCode(final SparkPlatform platform, final String placeholder) {
        final TextComponent result = resolveComponent(platform, placeholder);
        if (result == null) {
            return null;
        }
        return LegacyComponentSerializer.legacySection().serialize((Component)result);
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: ldc             "TPS"
        //     6: iconst_0       
        //     7: invokedynamic   BootstrapMethod #0, apply:()Ljava/util/function/BiFunction;
        //    12: invokespecial   me/lucko/spark/common/util/SparkPlaceholder.<init>:(Ljava/lang/String;ILjava/util/function/BiFunction;)V
        //    15: putstatic       me/lucko/spark/common/util/SparkPlaceholder.TPS:Lme/lucko/spark/common/util/SparkPlaceholder;
        //    18: new             Lme/lucko/spark/common/util/SparkPlaceholder;
        //    21: dup            
        //    22: ldc_w           "TICKDURATION"
        //    25: iconst_1       
        //    26: invokedynamic   BootstrapMethod #1, apply:()Ljava/util/function/BiFunction;
        //    31: invokespecial   me/lucko/spark/common/util/SparkPlaceholder.<init>:(Ljava/lang/String;ILjava/util/function/BiFunction;)V
        //    34: putstatic       me/lucko/spark/common/util/SparkPlaceholder.TICKDURATION:Lme/lucko/spark/common/util/SparkPlaceholder;
        //    37: new             Lme/lucko/spark/common/util/SparkPlaceholder;
        //    40: dup            
        //    41: ldc_w           "CPU_SYSTEM"
        //    44: iconst_2       
        //    45: invokedynamic   BootstrapMethod #2, apply:()Ljava/util/function/BiFunction;
        //    50: invokespecial   me/lucko/spark/common/util/SparkPlaceholder.<init>:(Ljava/lang/String;ILjava/util/function/BiFunction;)V
        //    53: putstatic       me/lucko/spark/common/util/SparkPlaceholder.CPU_SYSTEM:Lme/lucko/spark/common/util/SparkPlaceholder;
        //    56: new             Lme/lucko/spark/common/util/SparkPlaceholder;
        //    59: dup            
        //    60: ldc_w           "CPU_PROCESS"
        //    63: iconst_3       
        //    64: invokedynamic   BootstrapMethod #3, apply:()Ljava/util/function/BiFunction;
        //    69: invokespecial   me/lucko/spark/common/util/SparkPlaceholder.<init>:(Ljava/lang/String;ILjava/util/function/BiFunction;)V
        //    72: putstatic       me/lucko/spark/common/util/SparkPlaceholder.CPU_PROCESS:Lme/lucko/spark/common/util/SparkPlaceholder;
        //    75: invokestatic    me/lucko/spark/common/util/SparkPlaceholder.$values:()[Lme/lucko/spark/common/util/SparkPlaceholder;
        //    78: putstatic       me/lucko/spark/common/util/SparkPlaceholder.$VALUES:[Lme/lucko/spark/common/util/SparkPlaceholder;
        //    81: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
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
