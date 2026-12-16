// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.profiles;

import java.io.IOException;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.InputStreamReader;
import java.net.URL;
import me.lucko.helper.utils.UndashedUuids;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.UUID;
import me.lucko.helper.promise.Promise;

@Deprecated
public final class MojangApi
{
    public static final String PROFILES_URL = "https://api.mojang.com/users/profiles/minecraft/%s";
    public static final String NAME_HISTORY_URL = "https://api.mojang.com/user/profiles/%s/names";
    
    public static Promise<UUID> usernameToUuid(final String username) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "username"
        //     3: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
        //     6: pop            
        //     7: aload_0         /* username */
        //     8: invokevirtual   java/lang/String.isEmpty:()Z
        //    11: ifeq            24
        //    14: new             Ljava/lang/IllegalArgumentException;
        //    17: dup            
        //    18: ldc             "empty"
        //    20: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    23: athrow         
        //    24: invokestatic    me/lucko/helper/Schedulers.async:()Lme/lucko/helper/scheduler/Scheduler;
        //    27: aload_0         /* username */
        //    28: invokedynamic   BootstrapMethod #0, get:(Ljava/lang/String;)Ljava/util/function/Supplier;
        //    33: invokeinterface me/lucko/helper/scheduler/Scheduler.supply:(Ljava/util/function/Supplier;)Lme/lucko/helper/promise/Promise;
        //    38: areturn        
        //    Signature:
        //  (Ljava/lang/String;)Lme/lucko/helper/promise/Promise<Ljava/util/UUID;>;
        //    StackMapTable: 00 01 18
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
    
    public static Promise<String> uuidToUsername(final UUID uuid) {
        return getUsernameHistory(uuid).thenApplyAsync(names -> names.isEmpty() ? null : names.get(names.size() - 1));
    }
    
    public static Promise<List<String>> getUsernameHistory(final UUID uuid) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "uuid"
        //     3: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
        //     6: pop            
        //     7: invokestatic    me/lucko/helper/Schedulers.async:()Lme/lucko/helper/scheduler/Scheduler;
        //    10: aload_0         /* uuid */
        //    11: invokedynamic   BootstrapMethod #2, get:(Ljava/util/UUID;)Ljava/util/function/Supplier;
        //    16: invokeinterface me/lucko/helper/scheduler/Scheduler.supply:(Ljava/util/function/Supplier;)Lme/lucko/helper/promise/Promise;
        //    21: areturn        
        //    Signature:
        //  (Ljava/util/UUID;)Lme/lucko/helper/promise/Promise<Ljava/util/List<Ljava/lang/String;>;>;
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
    
    private MojangApi() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
