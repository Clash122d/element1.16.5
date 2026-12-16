// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.antinetherroof;

import kotlin.text.StringsKt;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import net.kyori.adventure.util.Ticks;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.antinetherroof.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.PaperPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0014
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/antinetherroof/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "element-anti-nether-roof" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this) }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0006
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                       J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u000b\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/antinetherroof/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/antinetherroof/configuration/Configuration;", "<init>", "(Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "config", "getConfig", "()Lru/elementcraft/antinetherroof/configuration/Configuration;", "enable", "", "disable", "checkPlayer", "player", "Lorg/bukkit/entity/Player;", "element-anti-nether-roof" })
    @SourceDebugExtension({ """
                            SMAP
                            Main.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 Main.kt
                            ru/elementcraft/antinetherroof/Main$PluginEntryPoint
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,89:1
                            774#2:90
                            865#2,2:91
                            1863#2,2:93
                            *S KotlinDebug
                            *F
                            + 1 Main.kt
                            ru/elementcraft/antinetherroof/Main$PluginEntryPoint
                            *L
                            61#1:90
                            61#1:91,2
                            62#1:93,2
                            *E
                            """ })
    public static final class PluginEntryPoint implements EntryPoint
    {
        @NotNull
        private final Server server;
        @NotNull
        private final Plugin plugin;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        
        @Inject
        public PluginEntryPoint(@NotNull final Server server, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
            Intrinsics.checkNotNullParameter((Object)server, "server");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            this.server = server;
            this.plugin = plugin;
            this.configurationProvider = configurationProvider;
        }
        
        private final Configuration getConfig() {
            return (Configuration)this.configurationProvider.get();
        }
        
        public void enable() {
            this.server.getScheduler().runTaskTimerAsynchronously(this.plugin, PluginEntryPoint::enable$lambda$2, 0L, 20L);
        }
        
        public void disable() {
        }
        
        private final void checkPlayer(final Player player) {
            if (player.getLocation().getY() > 127.0) {
                if (player.hasPermission("ElementAntiNetherRoof.bypass")) {
                    return;
                }
                final Iterator iterator = this.getConfig().getCommandsOnEntry().iterator();
                while (iterator.hasNext()) {
                    final String command = iterator.next();
                    this.server.getScheduler().runTask(this.plugin, PluginEntryPoint::checkPlayer$lambda$3);
                    if (iterator.hasNext()) {
                        Thread.sleep(Ticks.duration(5L).toMillis());
                    }
                }
            }
        }
        
        private static final void enable$lambda$2(final PluginEntryPoint this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/antinetherroof/Main$PluginEntryPoint.server:Lorg/bukkit/Server;
            //     4: invokeinterface org/bukkit/Server.getOnlinePlayers:()Ljava/util/Collection;
            //     9: dup            
            //    10: ldc             "getOnlinePlayers(...)"
            //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    15: checkcast       Ljava/lang/Iterable;
            //    18: astore_1       
            //    19: nop            
            //    20: iconst_0       
            //    21: istore_2        /* $i$f$filter */
            //    22: aload_1         /* $this$filter$iv */
            //    23: astore_3       
            //    24: new             Ljava/util/ArrayList;
            //    27: dup            
            //    28: invokespecial   java/util/ArrayList.<init>:()V
            //    31: checkcast       Ljava/util/Collection;
            //    34: astore          destination$iv$iv
            //    36: iconst_0       
            //    37: istore          $i$f$filterTo
            //    39: aload_3         /* $this$filterTo$iv$iv */
            //    40: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    45: astore          6
            //    47: aload           6
            //    49: invokeinterface java/util/Iterator.hasNext:()Z
            //    54: ifeq            115
            //    57: aload           6
            //    59: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    64: astore          element$iv$iv
            //    66: aload           element$iv$iv
            //    68: checkcast       Lorg/bukkit/entity/Player;
            //    71: astore          it
            //    73: iconst_0       
            //    74: istore          $i$a$-filter-Main$PluginEntryPoint$enable$1$1
            //    76: aload           it
            //    78: invokeinterface org/bukkit/entity/Player.getWorld:()Lorg/bukkit/World;
            //    83: invokeinterface org/bukkit/World.getEnvironment:()Lorg/bukkit/World$Environment;
            //    88: getstatic       org/bukkit/World$Environment.NETHER:Lorg/bukkit/World$Environment;
            //    91: if_acmpne       98
            //    94: iconst_1       
            //    95: goto            99
            //    98: iconst_0       
            //    99: ifeq            47
            //   102: aload           destination$iv$iv
            //   104: aload           element$iv$iv
            //   106: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   111: pop            
            //   112: goto            47
            //   115: aload           destination$iv$iv
            //   117: checkcast       Ljava/util/List;
            //   120: nop            
            //   121: checkcast       Ljava/lang/Iterable;
            //   124: astore_1       
            //   125: nop            
            //   126: iconst_0       
            //   127: istore_2        /* $i$f$forEach */
            //   128: aload_1         /* $this$forEach$iv */
            //   129: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   134: astore_3       
            //   135: aload_3        
            //   136: invokeinterface java/util/Iterator.hasNext:()Z
            //   141: ifeq            177
            //   144: aload_3        
            //   145: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   150: astore          element$iv
            //   152: aload           element$iv
            //   154: checkcast       Lorg/bukkit/entity/Player;
            //   157: astore          it
            //   159: iconst_0       
            //   160: istore          $i$a$-forEach-Main$PluginEntryPoint$enable$1$2
            //   162: aload_0         /* this$0 */
            //   163: aload           it
            //   165: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   168: aload           it
            //   170: invokespecial   ru/elementcraft/antinetherroof/Main$PluginEntryPoint.checkPlayer:(Lorg/bukkit/entity/Player;)V
            //   173: nop            
            //   174: goto            135
            //   177: nop            
            //   178: return         
            //    MethodParameters:
            //  Name    Flags      
            //  ------  ---------
            //  this$0  SYNTHETIC
            //    StackMapTable: 00 06 FF 00 2F 00 07 07 00 02 07 00 CC 01 07 00 CC 07 00 D1 01 07 00 94 00 00 FE 00 32 07 00 04 07 00 74 01 40 01 F8 00 0F FF 00 13 00 05 07 00 02 07 00 CC 01 07 00 94 07 00 04 00 00 29
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
            //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private static final void checkPlayer$lambda$3(final PluginEntryPoint this$0, final String $command, final Player $player) {
            final Server server = this$0.server;
            final CommandSender commandSender = (CommandSender)this$0.server.getConsoleSender();
            final String s = "{player}";
            final String name = $player.getName();
            Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
            server.dispatchCommand(commandSender, StringsKt.replace$default($command, s, name, false, 4, (Object)null));
        }
    }
}
