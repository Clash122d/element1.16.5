// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.function.BiConsumer;
import org.bukkit.plugin.Plugin;

public final class UpdateChecker
{
    private static final String API_URL = "https://api.spigotmc.org/legacy/update.php?resource=%s";
    private final Plugin plugin;
    private final int id;
    
    public UpdateChecker(final Plugin plugin, final int id) {
        this.plugin = plugin;
        this.id = id;
    }
    
    public void check(final BiConsumer<Boolean, String> callback) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        me/realized/duels/util/UpdateChecker.plugin:Lorg/bukkit/plugin/Plugin;
        //     4: invokeinterface org/bukkit/plugin/Plugin.getDescription:()Lorg/bukkit/plugin/PluginDescriptionFile;
        //     9: invokevirtual   org/bukkit/plugin/PluginDescriptionFile.getVersion:()Ljava/lang/String;
        //    12: astore_2        /* currentVersion */
        //    13: aload_0         /* this */
        //    14: getfield        me/realized/duels/util/UpdateChecker.plugin:Lorg/bukkit/plugin/Plugin;
        //    17: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //    22: invokeinterface org/bukkit/Server.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //    27: aload_0         /* this */
        //    28: getfield        me/realized/duels/util/UpdateChecker.plugin:Lorg/bukkit/plugin/Plugin;
        //    31: aload_0         /* this */
        //    32: aload_2         /* currentVersion */
        //    33: aload_1         /* callback */
        //    34: invokedynamic   BootstrapMethod #0, run:(Lme/realized/duels/util/UpdateChecker;Ljava/lang/String;Ljava/util/function/BiConsumer;)Ljava/lang/Runnable;
        //    39: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskAsynchronously:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //    44: pop            
        //    45: return         
        //    Signature:
        //  (Ljava/util/function/BiConsumer<Ljava/lang/Boolean;Ljava/lang/String;>;)V
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  callback  FINAL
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
