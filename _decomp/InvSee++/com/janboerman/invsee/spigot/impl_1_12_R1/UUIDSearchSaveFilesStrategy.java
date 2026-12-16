// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.io.IOException;
import java.util.concurrent.CompletionException;
import java.io.InputStream;
import net.minecraft.server.v1_12_R1.NBTCompressedStreamTools;
import java.io.FileInputStream;
import java.util.Objects;
import com.janboerman.invsee.spigot.internal.LogRecord;
import java.util.concurrent.CopyOnWriteArrayList;
import com.janboerman.invsee.spigot.internal.PlayerFileHelper;
import java.io.File;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.resolve.UUIDResolveStrategy;

public class UUIDSearchSaveFilesStrategy implements UUIDResolveStrategy
{
    private final Plugin plugin;
    private final Scheduler scheduler;
    
    public UUIDSearchSaveFilesStrategy(final Plugin plugin, final Scheduler scheduler) {
        this.plugin = plugin;
        this.scheduler = scheduler;
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        com/janboerman/invsee/spigot/impl_1_12_R1/UUIDSearchSaveFilesStrategy.plugin:Lorg/bukkit/plugin/Plugin;
        //     4: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //     9: checkcast       Lorg/bukkit/craftbukkit/v1_12_R1/CraftServer;
        //    12: astore_2        /* craftServer */
        //    13: aload_2         /* craftServer */
        //    14: invokevirtual   org/bukkit/craftbukkit/v1_12_R1/CraftServer.getHandle:()Lnet/minecraft/server/v1_12_R1/DedicatedPlayerList;
        //    17: getfield        net/minecraft/server/v1_12_R1/DedicatedPlayerList.playerFileData:Lnet/minecraft/server/v1_12_R1/IPlayerFileData;
        //    20: checkcast       Lnet/minecraft/server/v1_12_R1/WorldNBTStorage;
        //    23: astore_3        /* worldNBTStorage */
        //    24: aload_3         /* worldNBTStorage */
        //    25: invokestatic    com/janboerman/invsee/spigot/impl_1_12_R1/HybridServerSupport.getPlayerDir:(Lnet/minecraft/server/v1_12_R1/WorldNBTStorage;)Ljava/io/File;
        //    28: astore          playerDirectory
        //    30: aload           playerDirectory
        //    32: invokevirtual   java/io/File.exists:()Z
        //    35: ifeq            46
        //    38: aload           playerDirectory
        //    40: invokevirtual   java/io/File.isDirectory:()Z
        //    43: ifne            50
        //    46: invokestatic    com/janboerman/invsee/spigot/internal/CompletedEmpty.the:()Ljava/util/concurrent/CompletableFuture;
        //    49: areturn        
        //    50: aload_0         /* this */
        //    51: aload           playerDirectory
        //    53: aload_1         /* userName */
        //    54: invokedynamic   BootstrapMethod #0, get:(Lcom/janboerman/invsee/spigot/impl_1_12_R1/UUIDSearchSaveFilesStrategy;Ljava/io/File;Ljava/lang/String;)Ljava/util/function/Supplier;
        //    59: aload_0         /* this */
        //    60: getfield        com/janboerman/invsee/spigot/impl_1_12_R1/UUIDSearchSaveFilesStrategy.scheduler:Lcom/janboerman/invsee/spigot/api/Scheduler;
        //    63: dup            
        //    64: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;)Ljava/lang/Object;
        //    67: pop            
        //    68: invokedynamic   BootstrapMethod #1, execute:(Lcom/janboerman/invsee/spigot/api/Scheduler;)Ljava/util/concurrent/Executor;
        //    73: invokestatic    java/util/concurrent/CompletableFuture.supplyAsync:(Ljava/util/function/Supplier;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;
        //    76: areturn        
        //    Signature:
        //  (Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture<Ljava/util/Optional<Ljava/util/UUID;>;>;
        //    StackMapTable: 00 02 FE 00 2E 07 00 19 07 00 25 07 00 2E 03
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
    
    private static boolean tagHasLastKnownName(final NBTTagCompound compound, final String userName) {
        if (compound.hasKeyOfType("bukkit", 10)) {
            final NBTTagCompound bukkit = compound.getCompound("bukkit");
            if (bukkit.hasKeyOfType("lastKnownName", 8)) {
                final String lastKnownName = bukkit.getString("lastKnownName");
                return lastKnownName.equalsIgnoreCase(userName);
            }
        }
        return false;
    }
    
    private static UUID uuidFromFileName(final String fileName) {
        if (fileName == null || fileName.length() < 36) {
            return null;
        }
        final String uuidChars = fileName.substring(0, 36);
        try {
            return UUID.fromString(uuidChars);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
}
