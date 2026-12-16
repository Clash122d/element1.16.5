// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.commands;

import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.TypedCommandComponent;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.task.BossBarUpdateTask;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar;
import org.bukkit.Material;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.EnumParser;
import xyz.jpenilla.announcerplus.config.message.ToastSettings;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.MaterialParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.IntegerParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlag;
import xyz.jpenilla.announcerplus.util.ExtensionsKt;
import xyz.jpenilla.announcerplus.config.ConfigManager;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.command.argument.WorldPlayers;
import xyz.jpenilla.announcerplus.command.argument.WorldPlayersParserKt;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.MultiplePlayerSelector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector.MultiplePlayerSelectorParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.command.argument.ArgumentsKt;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.MutableCommandBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;
import java.util.UUID;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.task.UpdateTask;
import xyz.jpenilla.announcerplus.task.ActionBarUpdateTask;
import xyz.jpenilla.announcerplus.task.TitleUpdateTask;
import xyz.jpenilla.announcerplus.command.BukkitCommander;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.command.Commands;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.util.DisplayTracker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.command.BaseCommand;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u001c\u0010\u0015\u001a\u00020\u0010*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010\u001f\u001a\u00020\u0010*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010!\u001a\u00020\u0010*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010#\u001a\u00020\u0010*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010%\u001a\u00020\u0010*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010'\u001a\u00020(H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006+" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands;", "Lxyz/jpenilla/announcerplus/command/BaseCommand;", "<init>", "()V", "displayTracker", "Lxyz/jpenilla/announcerplus/util/DisplayTracker;", "getDisplayTracker", "()Lxyz/jpenilla/announcerplus/util/DisplayTracker;", "displayTracker$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "audiences", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/platform/bukkit/BukkitAudiences;", "getAudiences", "()Lnet/kyori/adventure/platform/bukkit/BukkitAudiences;", "audiences$delegate", "register", "", "executeParseAnimation", "ctx", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "Lxyz/jpenilla/announcerplus/command/Commander;", "chatCommand", "Lxyz/jpenilla/announcerplus/command/Commands;", "category", "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$Category;", "description", "", "executeChat", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/execution/CommandExecutionHandler;", "targets", "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor;", "toastCommand", "executeToast", "titleCommand", "executeTitle", "actionBarCommand", "executeActionBar", "bossBarCommand", "executeBossBar", "quotedStringDescription", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/description/Description;", "Category", "TargetExtractor", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nMessageCommands.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageCommands.kt\nxyz/jpenilla/announcerplus/command/commands/MessageCommands\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n+ 3 MutableCommandBuilder.kt\norg/incendo/cloud/kotlin/MutableCommandBuilder\n+ 4 arguments.kt\nxyz/jpenilla/announcerplus/command/argument/ArgumentsKt\n*L\n1#1,261:1\n58#2,6:262\n58#2,6:268\n284#3,3:274\n34#4:277\n34#4:278\n34#4:279\n*S KotlinDebug\n*F\n+ 1 MessageCommands.kt\nxyz/jpenilla/announcerplus/command/commands/MessageCommands\n*L\n63#1:262,6\n64#1:268,6\n80#1:274,3\n139#1:277\n209#1:278\n210#1:279\n*E\n" })
public final class MessageCommands extends BaseCommand
{
    @NotNull
    private final Lazy displayTracker$delegate;
    @NotNull
    private final Lazy audiences$delegate;
    
    public MessageCommands() {
        KoinComponent $this$inject_u24default$iv = this;
        Qualifier qualifier$iv = null;
        LazyThreadSafetyMode mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        Function0 parameters$iv = null;
        int $i$f$inject = 0;
        this.displayTracker$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<DisplayTracker>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final DisplayTracker invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/command/commands/MessageCommands$special$$inlined$inject$default$1.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/command/commands/MessageCommands$special$$inlined$inject$default$1.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/command/commands/MessageCommands$special$$inlined$inject$default$1.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
                //    14: astore_3        /* parameters$iv */
                //    15: iconst_0       
                //    16: istore          $i$f$get
                //    18: aload_1         /* $this$get$iv */
                //    19: instanceof      Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    22: ifeq            54
                //    25: aload_1         /* $this$get$iv */
                //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    29: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent.getScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    34: astore          this_$iv$iv
                //    36: iconst_0       
                //    37: istore          $i$f$get
                //    39: aload           this_$iv$iv
                //    41: ldc             Lxyz/jpenilla/announcerplus/util/DisplayTracker;.class
                //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    46: aload_2         /* qualifier$iv */
                //    47: aload_3         /* parameters$iv */
                //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    51: goto            91
                //    54: aload_1         /* $this$get$iv */
                //    55: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent.getKoin:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;
                //    60: astore          this_$iv$iv
                //    62: iconst_0       
                //    63: istore          $i$f$get
                //    65: aload           this_$iv$iv
                //    67: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/Koin.getScopeRegistry:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry;
                //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.getRootScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    73: astore          this_$iv$iv$iv
                //    75: iconst_0       
                //    76: istore          $i$f$get
                //    78: aload           this_$iv$iv$iv
                //    80: ldc             Lxyz/jpenilla/announcerplus/util/DisplayTracker;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/util/DisplayTracker;
                //    StackMapTable: 00 02 FF 00 36 00 05 07 00 02 07 00 4C 07 00 4E 07 00 07 01 00 00 FF 00 24 00 07 07 00 02 07 00 4C 07 00 4E 07 00 07 01 07 00 5F 01 00 01 07 00 5F
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        });
        $this$inject_u24default$iv = this;
        qualifier$iv = null;
        mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        parameters$iv = null;
        $i$f$inject = 0;
        this.audiences$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<BukkitAudiences>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final BukkitAudiences invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/command/commands/MessageCommands$special$$inlined$inject$default$2.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/command/commands/MessageCommands$special$$inlined$inject$default$2.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/command/commands/MessageCommands$special$$inlined$inject$default$2.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
                //    14: astore_3        /* parameters$iv */
                //    15: iconst_0       
                //    16: istore          $i$f$get
                //    18: aload_1         /* $this$get$iv */
                //    19: instanceof      Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    22: ifeq            54
                //    25: aload_1         /* $this$get$iv */
                //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    29: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent.getScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    34: astore          this_$iv$iv
                //    36: iconst_0       
                //    37: istore          $i$f$get
                //    39: aload           this_$iv$iv
                //    41: ldc             Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/platform/bukkit/BukkitAudiences;.class
                //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    46: aload_2         /* qualifier$iv */
                //    47: aload_3         /* parameters$iv */
                //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    51: goto            91
                //    54: aload_1         /* $this$get$iv */
                //    55: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent.getKoin:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;
                //    60: astore          this_$iv$iv
                //    62: iconst_0       
                //    63: istore          $i$f$get
                //    65: aload           this_$iv$iv
                //    67: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/Koin.getScopeRegistry:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry;
                //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.getRootScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    73: astore          this_$iv$iv$iv
                //    75: iconst_0       
                //    76: istore          $i$f$get
                //    78: aload           this_$iv$iv$iv
                //    80: ldc             Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/platform/bukkit/BukkitAudiences;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/platform/bukkit/BukkitAudiences;
                //    StackMapTable: 00 02 FF 00 36 00 05 07 00 02 07 00 4C 07 00 4E 07 00 07 01 00 00 FF 00 24 00 07 07 00 02 07 00 4C 07 00 4E 07 00 07 01 07 00 5F 01 00 01 07 00 5F
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        });
    }
    
    private final DisplayTracker getDisplayTracker() {
        return this.displayTracker$delegate.getValue();
    }
    
    private final BukkitAudiences getAudiences() {
        return this.audiences$delegate.getValue();
    }
    
    @Override
    public void register() {
        final Category parse = new Category("parse", (TargetExtractor)MessageCommands$register$parse.MessageCommands$register$parse$1.INSTANCE, null, Reflection.getOrCreateKotlinClass(Commander.Player.class), 4, null);
        this.chatCommand(this.getCommands(), Category.copy$default(parse, null, null, null, null, 7, null), "Parses a chat message and echoes it back.");
        this.toastCommand(this.getCommands(), parse, "Helps to test a toast by displaying it to yourself.");
        this.titleCommand(this.getCommands(), parse, "Helps to test a title by displaying it to yourself.");
        this.actionBarCommand(this.getCommands(), parse, "Helps to test an action bar by displaying it to yourself.");
        this.bossBarCommand(this.getCommands(), parse, "Helps to test a boss bar by displaying it to yourself.");
        Commands.registerSubcommand$default(this.getCommands(), "parseanimation", false, MessageCommands::register$lambda$0, 2, null);
        final Category send = new Category("send", (TargetExtractor)MessageCommands$register$send.MessageCommands$register$send$1.INSTANCE, MessageCommands::register$lambda$1, null, 8, null);
        this.chatCommand(this.getCommands(), send, "Broadcasts a chat message to the specified players.");
        this.toastCommand(this.getCommands(), send, "Broadcasts a toast to the specified players.");
        this.titleCommand(this.getCommands(), send, "Broadcasts a title to the specified players.");
        this.actionBarCommand(this.getCommands(), send, "Broadcasts an action bar to the specified players.");
        this.bossBarCommand(this.getCommands(), send, "Broadcasts a boss bar to the specified players.");
        final Category broadcast = new Category("broadcast", (TargetExtractor)MessageCommands$register$broadcast.MessageCommands$register$broadcast$1.INSTANCE, MessageCommands::register$lambda$2, null, 8, null);
        this.chatCommand(this.getCommands(), broadcast, "Broadcasts a chat message to players in the specified world or all worlds.");
        this.toastCommand(this.getCommands(), broadcast, "Broadcasts a toast to players in the specified world or all worlds.");
        this.titleCommand(this.getCommands(), broadcast, "Broadcasts a title to players in the specified world or all worlds.");
        this.actionBarCommand(this.getCommands(), broadcast, "Broadcasts an action bar to players in the specified world or all worlds.");
        this.bossBarCommand(this.getCommands(), broadcast, "Broadcasts a boss bar to players in the specified world or all worlds.");
    }
    
    private final void executeParseAnimation(final CommandContext<Commander> ctx) {
        final BukkitCommander.Player sender = ctx.sender();
        Intrinsics.checkNotNull(sender, "null cannot be cast to non-null type xyz.jpenilla.announcerplus.command.BukkitCommander.Player");
        final Player player = sender.getPlayer();
        final Number value = ctx.get("seconds");
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        final int seconds = value.intValue();
        final String value2 = ctx.get("message");
        Intrinsics.checkNotNullExpressionValue(value2, "get(...)");
        final String message = value2;
        final TitleUpdateTask titleTask = new TitleUpdateTask(player, 0, seconds, 0, message, message);
        final ActionBarUpdateTask actionBarTask = new ActionBarUpdateTask(player, seconds * 20L, false, message);
        final DisplayTracker displayTracker = this.getDisplayTracker();
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
        displayTracker.startAndTrack(uniqueId, titleTask);
        final DisplayTracker displayTracker2 = this.getDisplayTracker();
        final UUID uniqueId2 = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId2, "getUniqueId(...)");
        displayTracker2.startAndTrack(uniqueId2, actionBarTask);
    }
    
    private final void chatCommand(final Commands $this$chatCommand, final Category category, final String description) {
        Commands.registerSubcommand$default($this$chatCommand, category.getPrefix(), false, MessageCommands::chatCommand$lambda$3, 2, null);
    }
    
    private final CommandExecutionHandler<Commander> executeChat(final TargetExtractor targets) {
        return MessageCommands::executeChat$lambda$5;
    }
    
    private final void toastCommand(final Commands $this$toastCommand, final Category category, final String description) {
        $this$toastCommand.registerSubcommand(category.getPrefix() + "toast", this.getAnnouncerPlus().getToastTask() != null, MessageCommands::toastCommand$lambda$9);
    }
    
    private final CommandExecutionHandler<Commander> executeToast(final TargetExtractor targets) {
        return MessageCommands::executeToast$lambda$10;
    }
    
    private final void titleCommand(final Commands $this$titleCommand, final Category category, final String description) {
        Commands.registerSubcommand$default($this$titleCommand, category.getPrefix() + "title", false, MessageCommands::titleCommand$lambda$13, 2, null);
    }
    
    private final CommandExecutionHandler<Commander> executeTitle(final TargetExtractor targets) {
        return MessageCommands::executeTitle$lambda$14;
    }
    
    private final void actionBarCommand(final Commands $this$actionBarCommand, final Category category, final String description) {
        Commands.registerSubcommand$default($this$actionBarCommand, category.getPrefix() + "actionbar", false, MessageCommands::actionBarCommand$lambda$15, 2, null);
    }
    
    private final CommandExecutionHandler<Commander> executeActionBar(final TargetExtractor targets) {
        return MessageCommands::executeActionBar$lambda$16;
    }
    
    private final void bossBarCommand(final Commands $this$bossBarCommand, final Category category, final String description) {
        Commands.registerSubcommand$default($this$bossBarCommand, category.getPrefix() + "bossbar", false, MessageCommands::bossBarCommand$lambda$18, 2, null);
    }
    
    private final CommandExecutionHandler<Commander> executeBossBar(final TargetExtractor targets) {
        return MessageCommands::executeBossBar$lambda$19;
    }
    
    private final Description quotedStringDescription() {
        final Description description = Description.description("Can be quoted to allow for spaces");
        Intrinsics.checkNotNullExpressionValue(description, "description(...)");
        return description;
    }
    
    private static final Unit register$lambda$0(final MessageCommands this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $this$registerSubcommand.setPermission("announcerplus.command.parse.animation");
        final MutableCommandBuilder this_$iv = $this$registerSubcommand;
        final int $i$f$senderType = 0;
        this_$iv.mutate((Function1)MessageCommands$register$lambda$0$$inlined$senderType.MessageCommands$register$lambda$0$$inlined$senderType$1.INSTANCE);
        final CommandDescription commandDescription = CommandDescription.commandDescription("Helps to test a message with animations.");
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        $this$registerSubcommand.commandDescription(commandDescription);
        MutableCommandBuilder.required$default($this$registerSubcommand, "seconds", ArgumentsKt.positiveInteger(), null, 4, null);
        final String s = "message";
        final ParserDescriptor<Object, String> greedyStringParser = StringParser.greedyStringParser();
        Intrinsics.checkNotNullExpressionValue(greedyStringParser, "greedyStringParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s, greedyStringParser, null, 4, null);
        $this$registerSubcommand.handler(this$0::executeParseAnimation);
        return Unit.INSTANCE;
    }
    
    private static final CommandComponent.Builder register$lambda$1() {
        final CommandComponent.Builder<Object, MultiplePlayerSelector> builder = CommandComponent.builder("players", MultiplePlayerSelectorParser.multiplePlayerSelectorParser());
        Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
        return builder;
    }
    
    private static final CommandComponent.Builder register$lambda$2() {
        final CommandComponent.Builder<Object, WorldPlayers> builder = CommandComponent.builder("world", (ParserDescriptor<? super Object, WorldPlayers>)WorldPlayersParserKt.worldPlayersParser());
        Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
        return builder;
    }
    
    private static final Unit chatCommand$lambda$3(final Category $category, final String $description, final MessageCommands this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter($category, "$category");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $category.applyFirst($this$registerSubcommand, "chat");
        CommandDescription.commandDescription($description);
        final String s = "message";
        final ParserDescriptor<Object, String> greedyStringParser = StringParser.greedyStringParser();
        Intrinsics.checkNotNullExpressionValue(greedyStringParser, "greedyStringParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s, greedyStringParser, null, 4, null);
        $this$registerSubcommand.handler(this$0.executeChat($category.getTargetExtractor()));
        return Unit.INSTANCE;
    }
    
    private static final void executeChat$lambda$5$lambda$4(final TargetExtractor $targets, final CommandContext $ctx, final MessageCommands this$0) {
        Intrinsics.checkNotNullParameter($targets, "$targets");
        Intrinsics.checkNotNullParameter($ctx, "$ctx");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (final CommandSender target : $targets.extract($ctx)) {
            final Audience sender = this$0.getAudiences().sender(target);
            final ConfigManager configManager = this$0.getConfigManager();
            final CommandSender commandSender = target;
            final Object value = $ctx.get("message");
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            sender.sendMessage(FunctionsKt.miniMessage(configManager.parse(commandSender, (String)value)));
        }
    }
    
    private static final void executeChat$lambda$5(final MessageCommands this$0, final TargetExtractor $targets, final CommandContext ctx) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($targets, "$targets");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ExtensionsKt.scheduleAsync$default(this$0.getAnnouncerPlus(), 0L, MessageCommands::executeChat$lambda$5$lambda$4, 1, null);
    }
    
    private static final Unit toastCommand$lambda$9$lambda$6(final MessageCommands this$0, final CommandComponent.Builder $this$required) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$required, "$this$required");
        $this$required.description(this$0.quotedStringDescription());
        return Unit.INSTANCE;
    }
    
    private static final Unit toastCommand$lambda$9$lambda$7(final MessageCommands this$0, final CommandComponent.Builder $this$required) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$required, "$this$required");
        $this$required.description(this$0.quotedStringDescription());
        return Unit.INSTANCE;
    }
    
    private static final CommandFlag.Builder toastCommand$lambda$9$lambda$8(final CommandFlag.Builder $this$flag) {
        Intrinsics.checkNotNullParameter($this$flag, "$this$flag");
        final CommandFlag.Builder<Object, Integer> withComponent = $this$flag.withComponent(CommandComponent.builder("value", IntegerParser.integerParser()));
        Intrinsics.checkNotNullExpressionValue(withComponent, "withComponent(...)");
        return withComponent;
    }
    
    private static final Unit toastCommand$lambda$9(final Category $category, final String $description, final MessageCommands this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter($category, "$category");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $category.applyFirst($this$registerSubcommand, "toast");
        CommandDescription.commandDescription($description);
        final String s = "icon";
        final ParserDescriptor<Object, Material> materialParser = MaterialParser.materialParser();
        Intrinsics.checkNotNullExpressionValue(materialParser, "materialParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s, materialParser, null, 4, null);
        final String s2 = "frame";
        final int $i$f$enum = 0;
        final ParserDescriptor<Object, ToastSettings.FrameType> enumParser = EnumParser.enumParser(ToastSettings.FrameType.class);
        Intrinsics.checkNotNullExpressionValue(enumParser, "enumParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s2, enumParser, null, 4, null);
        final String name = "header";
        final ParserDescriptor<Object, String> quotedStringParser = StringParser.quotedStringParser();
        Intrinsics.checkNotNullExpressionValue(quotedStringParser, "quotedStringParser(...)");
        $this$registerSubcommand.required(name, quotedStringParser, MessageCommands::toastCommand$lambda$9$lambda$6);
        final String name2 = "body";
        final ParserDescriptor<Object, String> quotedStringParser2 = StringParser.quotedStringParser();
        Intrinsics.checkNotNullExpressionValue(quotedStringParser2, "quotedStringParser(...)");
        $this$registerSubcommand.required(name2, quotedStringParser2, MessageCommands::toastCommand$lambda$9$lambda$7);
        MutableCommandBuilder.flag$default($this$registerSubcommand, "enchant", new String[] { "e" }, null, 4, null);
        MutableCommandBuilder.flag$default($this$registerSubcommand, "custom-model-data", new String[] { "m" }, null, MessageCommands::toastCommand$lambda$9$lambda$8, 4, null);
        $this$registerSubcommand.handler(this$0.executeToast($category.getTargetExtractor()));
        return Unit.INSTANCE;
    }
    
    private static final void executeToast$lambda$10(final TargetExtractor $targets, final CommandContext ctx) {
        Intrinsics.checkNotNullParameter($targets, "$targets");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Integer customModelData = ctx.flags().getValue("custom-model-data").orElse(-1);
        final Object value = ctx.get("icon");
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        final Material icon = (Material)value;
        final Object value2 = ctx.get("frame");
        Intrinsics.checkNotNullExpressionValue(value2, "get(...)");
        final ToastSettings.FrameType frameType = (ToastSettings.FrameType)value2;
        final Object value3 = ctx.get("header");
        Intrinsics.checkNotNullExpressionValue(value3, "get(...)");
        final String header = (String)value3;
        final Object value4 = ctx.get("body");
        Intrinsics.checkNotNullExpressionValue(value4, "get(...)");
        final String footer = (String)value4;
        final boolean present = ctx.flags().isPresent("enchant");
        Intrinsics.checkNotNull(customModelData);
        final ToastSettings toast = new ToastSettings(icon, frameType, header, footer, present, customModelData);
        for (final Player target : $targets.extractPlayers(ctx)) {
            toast.displayIfEnabled(target);
        }
    }
    
    private static final Unit titleCommand$lambda$13$lambda$11(final MessageCommands this$0, final CommandComponent.Builder $this$required) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$required, "$this$required");
        $this$required.description(this$0.quotedStringDescription());
        return Unit.INSTANCE;
    }
    
    private static final Unit titleCommand$lambda$13$lambda$12(final MessageCommands this$0, final CommandComponent.Builder $this$required) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$required, "$this$required");
        $this$required.description(this$0.quotedStringDescription());
        return Unit.INSTANCE;
    }
    
    private static final Unit titleCommand$lambda$13(final Category $category, final String $description, final MessageCommands this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter($category, "$category");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $category.applyFirst($this$registerSubcommand, "title");
        CommandDescription.commandDescription($description);
        final String s = "fade_in";
        final ParserDescriptor<Object, Integer> integerParser = IntegerParser.integerParser(0);
        Intrinsics.checkNotNullExpressionValue(integerParser, "integerParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s, integerParser, null, 4, null);
        final String s2 = "stay";
        final ParserDescriptor<Object, Integer> integerParser2 = IntegerParser.integerParser(0);
        Intrinsics.checkNotNullExpressionValue(integerParser2, "integerParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s2, integerParser2, null, 4, null);
        final String s3 = "fade_out";
        final ParserDescriptor<Object, Integer> integerParser3 = IntegerParser.integerParser(0);
        Intrinsics.checkNotNullExpressionValue(integerParser3, "integerParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s3, integerParser3, null, 4, null);
        final String name = "title";
        final ParserDescriptor<Object, String> quotedStringParser = StringParser.quotedStringParser();
        Intrinsics.checkNotNullExpressionValue(quotedStringParser, "quotedStringParser(...)");
        $this$registerSubcommand.required(name, quotedStringParser, MessageCommands::titleCommand$lambda$13$lambda$11);
        final String name2 = "subtitle";
        final ParserDescriptor<Object, String> quotedStringParser2 = StringParser.quotedStringParser();
        Intrinsics.checkNotNullExpressionValue(quotedStringParser2, "quotedStringParser(...)");
        $this$registerSubcommand.required(name2, quotedStringParser2, MessageCommands::titleCommand$lambda$13$lambda$12);
        $this$registerSubcommand.handler(this$0.executeTitle($category.getTargetExtractor()));
        return Unit.INSTANCE;
    }
    
    private static final void executeTitle$lambda$14(final TargetExtractor $targets, final MessageCommands this$0, final CommandContext ctx) {
        Intrinsics.checkNotNullParameter($targets, "$targets");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        for (final Player player : $targets.extractPlayers(ctx)) {
            final Player target = player;
            final Object value = ctx.get("fade_in");
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            final int intValue = ((Number)value).intValue();
            final Object value2 = ctx.get("stay");
            Intrinsics.checkNotNullExpressionValue(value2, "get(...)");
            final int intValue2 = ((Number)value2).intValue();
            final Object value3 = ctx.get("fade_out");
            Intrinsics.checkNotNullExpressionValue(value3, "get(...)");
            final int intValue3 = ((Number)value3).intValue();
            final Object value4 = ctx.get("title");
            Intrinsics.checkNotNullExpressionValue(value4, "get(...)");
            final String title = (String)value4;
            final Object value5 = ctx.get("subtitle");
            Intrinsics.checkNotNullExpressionValue(value5, "get(...)");
            final TitleUpdateTask task = new TitleUpdateTask(player, intValue, intValue2, intValue3, title, (String)value5);
            final DisplayTracker displayTracker = this$0.getDisplayTracker();
            final UUID uniqueId = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
            displayTracker.startAndTrack(uniqueId, task);
        }
    }
    
    private static final Unit actionBarCommand$lambda$15(final Category $category, final String $description, final MessageCommands this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter($category, "$category");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $category.applyFirst($this$registerSubcommand, "actionbar");
        CommandDescription.commandDescription($description);
        MutableCommandBuilder.required$default($this$registerSubcommand, "seconds", ArgumentsKt.positiveInteger(), null, 4, null);
        final String s = "text";
        final ParserDescriptor<Object, String> greedyStringParser = StringParser.greedyStringParser();
        Intrinsics.checkNotNullExpressionValue(greedyStringParser, "greedyStringParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s, greedyStringParser, null, 4, null);
        $this$registerSubcommand.handler(this$0.executeActionBar($category.getTargetExtractor()));
        return Unit.INSTANCE;
    }
    
    private static final void executeActionBar$lambda$16(final TargetExtractor $targets, final MessageCommands this$0, final CommandContext ctx) {
        Intrinsics.checkNotNullParameter($targets, "$targets");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        for (final Player player : $targets.extractPlayers(ctx)) {
            final Player target = player;
            final long lifeTime = ((Number)ctx.get("seconds")).longValue() * 20L;
            final boolean shouldFade = true;
            final Object value = ctx.get("text");
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            final ActionBarUpdateTask task = new ActionBarUpdateTask(player, lifeTime, shouldFade, (String)value);
            final DisplayTracker displayTracker = this$0.getDisplayTracker();
            final UUID uniqueId = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
            displayTracker.startAndTrack(uniqueId, task);
        }
    }
    
    private static final Unit bossBarCommand$lambda$18$lambda$17(final MessageCommands this$0, final CommandComponent.Builder $this$required) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$required, "$this$required");
        final Set<String> keys = BossBar.Color.NAMES.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        $this$required.suggestionProvider(SuggestionProvider.suggestingStrings((Iterable<String>)CollectionsKt___CollectionsKt.toList((Iterable<?>)keys)));
        $this$required.description(this$0.quotedStringDescription());
        return Unit.INSTANCE;
    }
    
    private static final Unit bossBarCommand$lambda$18(final Category $category, final String $description, final MessageCommands this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter($category, "$category");
        Intrinsics.checkNotNullParameter($description, "$description");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $category.applyFirst($this$registerSubcommand, "bossbar");
        CommandDescription.commandDescription($description);
        MutableCommandBuilder.required$default($this$registerSubcommand, "seconds", ArgumentsKt.positiveInteger(), null, 4, null);
        final String s = "overlay";
        int $i$f$enum = 0;
        final ParserDescriptor<Object, BossBar.Overlay> enumParser = EnumParser.enumParser(BossBar.Overlay.class);
        Intrinsics.checkNotNullExpressionValue(enumParser, "enumParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s, enumParser, null, 4, null);
        final String s2 = "fillmode";
        $i$f$enum = 0;
        final ParserDescriptor<Object, BossBarUpdateTask.FillMode> enumParser2 = EnumParser.enumParser(BossBarUpdateTask.FillMode.class);
        Intrinsics.checkNotNullExpressionValue(enumParser2, "enumParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s2, enumParser2, null, 4, null);
        final String name = "color";
        final ParserDescriptor<Object, String> quotedStringParser = StringParser.quotedStringParser();
        Intrinsics.checkNotNullExpressionValue(quotedStringParser, "quotedStringParser(...)");
        $this$registerSubcommand.required(name, quotedStringParser, MessageCommands::bossBarCommand$lambda$18$lambda$17);
        final String s3 = "text";
        final ParserDescriptor<Object, String> greedyStringParser = StringParser.greedyStringParser();
        Intrinsics.checkNotNullExpressionValue(greedyStringParser, "greedyStringParser(...)");
        MutableCommandBuilder.required$default($this$registerSubcommand, s3, greedyStringParser, null, 4, null);
        $this$registerSubcommand.handler(this$0.executeBossBar($category.getTargetExtractor()));
        return Unit.INSTANCE;
    }
    
    private static final void executeBossBar$lambda$19(final TargetExtractor $targets, final MessageCommands this$0, final CommandContext ctx) {
        Intrinsics.checkNotNullParameter($targets, "$targets");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        for (final Player player : $targets.extractPlayers(ctx)) {
            final Player target = player;
            final Object value = ctx.get("seconds");
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            final int intValue = ((Number)value).intValue();
            final Object value2 = ctx.get("overlay");
            Intrinsics.checkNotNullExpressionValue(value2, "get(...)");
            final BossBar.Overlay overlay = (BossBar.Overlay)value2;
            final Object value3 = ctx.get("fillmode");
            Intrinsics.checkNotNullExpressionValue(value3, "get(...)");
            final BossBarUpdateTask.FillMode fillMode = (BossBarUpdateTask.FillMode)value3;
            final Object value4 = ctx.get("color");
            Intrinsics.checkNotNullExpressionValue(value4, "get(...)");
            final String color = (String)value4;
            final Object value5 = ctx.get("text");
            Intrinsics.checkNotNullExpressionValue(value5, "get(...)");
            final BossBarUpdateTask task = new BossBarUpdateTask(player, intValue, overlay, fillMode, color, (String)value5);
            final DisplayTracker displayTracker = this$0.getDisplayTracker();
            final UUID uniqueId = target.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(uniqueId, "getUniqueId(...)");
            displayTracker.startAndTrack(uniqueId, task);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u00030\b\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\u0006\u0010\u001a\u001a\u00020\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\u001b\u0010\u001d\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u00030\b\u0018\u00010\u0007H\u00c6\u0003J\u0013\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000bH\u00c6\u0003JM\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u00030\b\u0018\u00010\u00072\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000bH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0006\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u00030\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006&" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$Category;", "", "prefix", "", "targetExtractor", "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor;", "targetArgument", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/CommandComponent$Builder;", "Lxyz/jpenilla/announcerplus/command/Commander;", "senderType", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "<init>", "(Ljava/lang/String;Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor;Lkotlin/jvm/functions/Function0;Lkotlin/reflect/KClass;)V", "getPrefix", "()Ljava/lang/String;", "getTargetExtractor", "()Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor;", "getTargetArgument", "()Lkotlin/jvm/functions/Function0;", "getSenderType", "()Lkotlin/reflect/KClass;", "applyFirst", "", "builder", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/kotlin/MutableCommandBuilder;", "type", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AnnouncerPlus" })
    @SourceDebugExtension({ "SMAP\nMessageCommands.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageCommands.kt\nxyz/jpenilla/announcerplus/command/commands/MessageCommands$Category\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n1#2:262\n*E\n" })
    public static final class Category
    {
        @NotNull
        private final String prefix;
        @NotNull
        private final TargetExtractor targetExtractor;
        @Nullable
        private final Function0<CommandComponent.Builder<Commander, ?>> targetArgument;
        @Nullable
        private final KClass<? extends Commander> senderType;
        
        public Category(@NotNull final String prefix, @NotNull final TargetExtractor targetExtractor, @Nullable final Function0<? extends CommandComponent.Builder<Commander, ?>> targetArgument, @Nullable final KClass<? extends Commander> senderType) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(targetExtractor, "targetExtractor");
            this.prefix = prefix;
            this.targetExtractor = targetExtractor;
            this.targetArgument = (Function0<CommandComponent.Builder<Commander, ?>>)targetArgument;
            this.senderType = senderType;
        }
        
        @NotNull
        public final String getPrefix() {
            return this.prefix;
        }
        
        @NotNull
        public final TargetExtractor getTargetExtractor() {
            return this.targetExtractor;
        }
        
        @Nullable
        public final Function0<CommandComponent.Builder<Commander, ?>> getTargetArgument() {
            return this.targetArgument;
        }
        
        @Nullable
        public final KClass<? extends Commander> getSenderType() {
            return this.senderType;
        }
        
        public final void applyFirst(@NotNull final MutableCommandBuilder<Commander> builder, @NotNull final String type) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(type, "type");
            builder.setPermission("announcerplus.command." + this.prefix + '.' + type);
            final Function0<CommandComponent.Builder<Commander, ?>> targetArgument = this.targetArgument;
            if (targetArgument != null) {
                final Function0 it = targetArgument;
                final int n = 0;
                final TypedCommandComponent build = it.invoke().build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                builder.argument(build);
            }
            final KClass<? extends Commander> senderType = this.senderType;
            if (senderType != null) {
                final KClass it2 = senderType;
                final int n2 = 0;
                builder.senderType(it2);
            }
        }
        
        @NotNull
        public final String component1() {
            return this.prefix;
        }
        
        @NotNull
        public final TargetExtractor component2() {
            return this.targetExtractor;
        }
        
        @Nullable
        public final Function0<CommandComponent.Builder<Commander, ?>> component3() {
            return this.targetArgument;
        }
        
        @Nullable
        public final KClass<? extends Commander> component4() {
            return this.senderType;
        }
        
        @NotNull
        public final Category copy(@NotNull final String prefix, @NotNull final TargetExtractor targetExtractor, @Nullable final Function0<? extends CommandComponent.Builder<Commander, ?>> targetArgument, @Nullable final KClass<? extends Commander> senderType) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(targetExtractor, "targetExtractor");
            return new Category(prefix, targetExtractor, targetArgument, senderType);
        }
        
        public static /* synthetic */ Category copy$default(final Category category, String prefix, TargetExtractor targetExtractor, Function0 targetArgument, KClass senderType, final int n, final Object o) {
            if ((n & 0x1) != 0x0) {
                prefix = category.prefix;
            }
            if ((n & 0x2) != 0x0) {
                targetExtractor = category.targetExtractor;
            }
            if ((n & 0x4) != 0x0) {
                targetArgument = category.targetArgument;
            }
            if ((n & 0x8) != 0x0) {
                senderType = category.senderType;
            }
            return category.copy(prefix, targetExtractor, targetArgument, senderType);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Category(prefix=" + this.prefix + ", targetExtractor=" + this.targetExtractor + ", targetArgument=" + this.targetArgument + ", senderType=" + this.senderType + ')';
        }
        
        @Override
        public int hashCode() {
            int result = this.prefix.hashCode();
            result = result * 31 + this.targetExtractor.hashCode();
            result = result * 31 + ((this.targetArgument == null) ? 0 : this.targetArgument.hashCode());
            result = result * 31 + ((this.senderType == null) ? 0 : this.senderType.hashCode());
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Category)) {
                return false;
            }
            final Category category = (Category)other;
            return Intrinsics.areEqual(this.prefix, category.prefix) && Intrinsics.areEqual(this.targetExtractor, category.targetExtractor) && Intrinsics.areEqual(this.targetArgument, category.targetArgument) && Intrinsics.areEqual(this.senderType, category.senderType);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\nJ\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor;", "", "extract", "", "Lorg/bukkit/command/CommandSender;", "ctx", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "Lxyz/jpenilla/announcerplus/command/Commander;", "extractPlayers", "Lorg/bukkit/entity/Player;", "Single", "AnnouncerPlus" })
    public interface TargetExtractor
    {
        @NotNull
        Collection<CommandSender> extract(@NotNull final CommandContext<Commander> p0);
        
        @NotNull
        Collection<Player> extractPlayers(@NotNull final CommandContext<Commander> p0);
        
        @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
        @SourceDebugExtension({ "SMAP\nMessageCommands.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageCommands.kt\nxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor$DefaultImpls\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n1557#2:262\n1628#2,3:263\n*S KotlinDebug\n*F\n+ 1 MessageCommands.kt\nxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor$DefaultImpls\n*L\n252#1:262\n252#1:263,3\n*E\n" })
        public static final class DefaultImpls
        {
            @NotNull
            public static Collection<Player> extractPlayers(@NotNull final TargetExtractor $this, @NotNull final CommandContext<Commander> ctx) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: ldc             "ctx"
                //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
                //     6: aload_0         /* $this */
                //     7: aload_1         /* ctx */
                //     8: invokeinterface xyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor.extract:(Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;)Ljava/util/Collection;
                //    13: checkcast       Ljava/lang/Iterable;
                //    16: astore_2        /* $this$map$iv */
                //    17: iconst_0       
                //    18: istore_3        /* $i$f$map */
                //    19: aload_2         /* $this$map$iv */
                //    20: astore          4
                //    22: new             Ljava/util/ArrayList;
                //    25: dup            
                //    26: aload_2         /* $this$map$iv */
                //    27: bipush          10
                //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //    32: invokespecial   java/util/ArrayList.<init>:(I)V
                //    35: checkcast       Ljava/util/Collection;
                //    38: astore          destination$iv$iv
                //    40: iconst_0       
                //    41: istore          $i$f$mapTo
                //    43: aload           $this$mapTo$iv$iv
                //    45: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //    50: astore          7
                //    52: aload           7
                //    54: invokeinterface java/util/Iterator.hasNext:()Z
                //    59: ifeq            109
                //    62: aload           7
                //    64: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //    69: astore          item$iv$iv
                //    71: aload           destination$iv$iv
                //    73: aload           item$iv$iv
                //    75: checkcast       Lorg/bukkit/command/CommandSender;
                //    78: astore          9
                //    80: astore          11
                //    82: iconst_0       
                //    83: istore          $i$a$-map-MessageCommands$TargetExtractor$extractPlayers$1
                //    85: aload           it
                //    87: ldc             "null cannot be cast to non-null type org.bukkit.entity.Player"
                //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    92: aload           it
                //    94: checkcast       Lorg/bukkit/entity/Player;
                //    97: aload           11
                //    99: swap           
                //   100: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   105: pop            
                //   106: goto            52
                //   109: aload           destination$iv$iv
                //   111: checkcast       Ljava/util/List;
                //   114: nop            
                //   115: checkcast       Ljava/util/Collection;
                //   118: areturn        
                //    Signature:
                //  (Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor;Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext<Lxyz/jpenilla/announcerplus/command/Commander;>;)Ljava/util/Collection<Lorg/bukkit/entity/Player;>;
                //    StackMapTable: 00 02 FF 00 34 00 08 07 00 12 07 00 3C 07 00 28 01 07 00 28 07 00 36 01 07 00 3E 00 00 38
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor$Single;", "Lxyz/jpenilla/announcerplus/command/commands/MessageCommands$TargetExtractor;", "extractSingle", "Lorg/bukkit/command/CommandSender;", "ctx", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "Lxyz/jpenilla/announcerplus/command/Commander;", "extract", "", "AnnouncerPlus" })
        public interface Single extends TargetExtractor
        {
            @NotNull
            CommandSender extractSingle(@NotNull final CommandContext<Commander> p0);
            
            @NotNull
            Collection<CommandSender> extract(@NotNull final CommandContext<Commander> p0);
            
            @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
            public static final class DefaultImpls
            {
                @NotNull
                public static Collection<CommandSender> extract(@NotNull final Single $this, @NotNull final CommandContext<Commander> ctx) {
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    return CollectionsKt__CollectionsJVMKt.listOf($this.extractSingle(ctx));
                }
                
                @NotNull
                public static Collection<Player> extractPlayers(@NotNull final Single $this, @NotNull final CommandContext<Commander> ctx) {
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    return TargetExtractor.DefaultImpls.extractPlayers($this, ctx);
                }
            }
        }
    }
}
