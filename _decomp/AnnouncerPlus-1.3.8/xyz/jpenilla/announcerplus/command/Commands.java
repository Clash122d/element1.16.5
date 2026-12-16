// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command;

import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.KoinDefinition;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.InstanceFactory;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.SingleInstanceFactory;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.Kind;
import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.ScopeRegistry;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import xyz.jpenilla.announcerplus.util.Constants;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling.ExceptionContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption.ComponentCaptionFormatter;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension.CommandBuildingExtensionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.MutableCommandBuilder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.context.DefaultContextExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.koin.dsl.ModuleDSLKt;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.CloudBukkitCapabilities;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.MinecraftExceptionHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.ExecutionCoordinator;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.AnnouncerPlus;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.LegacyPaperCommandManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0002J7\u0010\r\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\b0\b0\u000e2\u001f\b\u0002\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H\u0002J7\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018" }, d2 = { "Lxyz/jpenilla/announcerplus/command/Commands;", "", "plugin", "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "<init>", "(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)V", "commandManager", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/paper/LegacyPaperCommandManager;", "Lxyz/jpenilla/announcerplus/command/Commander;", "getCommandManager", "()Lorg/incendo/cloud/paper/LegacyPaperCommandManager;", "registerCommands", "", "rootBuilder", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/kotlin/MutableCommandBuilder;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "lambda", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "registerSubcommand", "literal", "", "registrationPredicate", "", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nCommands.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Commands.kt\nxyz/jpenilla/announcerplus/command/Commands\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n*L\n1#1,99:1\n1863#2,2:100\n103#3,6:102\n109#3,5:129\n200#4,6:108\n206#4:128\n105#5,14:114\n*S KotlinDebug\n*F\n+ 1 Commands.kt\nxyz/jpenilla/announcerplus/command/Commands\n*L\n82#1:100,2\n68#1:102,6\n68#1:129,5\n68#1:108,6\n68#1:128\n68#1:114,14\n*E\n" })
public final class Commands
{
    @NotNull
    private final LegacyPaperCommandManager<Commander> commandManager;
    
    public Commands(@NotNull final AnnouncerPlus plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.commandManager = new LegacyPaperCommandManager<Commander>((Plugin)plugin, ExecutionCoordinator.simpleCoordinator(), SenderMapper.create(Commands::commandManager$lambda$0, Commands::commandManager$lambda$1));
        MinecraftExceptionHandler.createNative().defaultHandlers().decorator(Commands::_init_$lambda$2).registerTo((CommandManager<Audience>)this.commandManager);
        if (this.commandManager.hasCapability(CloudBukkitCapabilities.NATIVE_BRIGADIER)) {
            this.commandManager.registerBrigadier();
        }
        else if (this.commandManager.hasCapability(CloudBukkitCapabilities.ASYNCHRONOUS_COMPLETION)) {
            this.commandManager.registerAsynchronousCompletions();
        }
        DefaultContextExtKt.loadKoinModules(ModuleDSLKt.module$default(false, Commands::_init_$lambda$4, 1, null));
        this.registerCommands();
    }
    
    @NotNull
    public final LegacyPaperCommandManager<Commander> getCommandManager() {
        return this.commandManager;
    }
    
    private final void registerCommands() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: anewarray       Lxyz/jpenilla/announcerplus/command/BaseCommand;
        //     4: astore_1       
        //     5: aload_1        
        //     6: iconst_0       
        //     7: new             Lxyz/jpenilla/announcerplus/command/commands/AboutCommand;
        //    10: dup            
        //    11: invokespecial   xyz/jpenilla/announcerplus/command/commands/AboutCommand.<init>:()V
        //    14: aastore        
        //    15: aload_1        
        //    16: iconst_1       
        //    17: new             Lxyz/jpenilla/announcerplus/command/commands/HelpCommand;
        //    20: dup            
        //    21: invokespecial   xyz/jpenilla/announcerplus/command/commands/HelpCommand.<init>:()V
        //    24: aastore        
        //    25: aload_1        
        //    26: iconst_2       
        //    27: new             Lxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands;
        //    30: dup            
        //    31: invokespecial   xyz/jpenilla/announcerplus/command/commands/MessageConfigCommands.<init>:()V
        //    34: aastore        
        //    35: aload_1        
        //    36: iconst_3       
        //    37: new             Lxyz/jpenilla/announcerplus/command/commands/ReloadCommand;
        //    40: dup            
        //    41: invokespecial   xyz/jpenilla/announcerplus/command/commands/ReloadCommand.<init>:()V
        //    44: aastore        
        //    45: aload_1        
        //    46: iconst_4       
        //    47: new             Lxyz/jpenilla/announcerplus/command/commands/MessageCommands;
        //    50: dup            
        //    51: invokespecial   xyz/jpenilla/announcerplus/command/commands/MessageCommands.<init>:()V
        //    54: aastore        
        //    55: aload_1        
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //    59: checkcast       Ljava/lang/Iterable;
        //    62: astore_1       
        //    63: nop            
        //    64: iconst_0       
        //    65: istore_2        /* $i$f$forEach */
        //    66: aload_1         /* $this$forEach$iv */
        //    67: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    72: astore_3       
        //    73: aload_3        
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            111
        //    82: aload_3        
        //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    88: astore          element$iv
        //    90: aload           element$iv
        //    92: checkcast       Lxyz/jpenilla/announcerplus/command/RegistrableCommand;
        //    95: astore          p0
        //    97: iconst_0       
        //    98: istore          $i$a$-forEach-Commands$registerCommands$1
        //   100: aload           p0
        //   102: invokeinterface xyz/jpenilla/announcerplus/command/RegistrableCommand.register:()V
        //   107: nop            
        //   108: goto            73
        //   111: nop            
        //   112: return         
        //    StackMapTable: 00 02 FE 00 49 07 00 D8 01 07 00 DE 25
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final MutableCommandBuilder<Commander> rootBuilder(final Function1<? super MutableCommandBuilder<Commander>, Unit> lambda) {
        return CommandBuildingExtensionsKt.commandBuilder$default(this.commandManager, "ap", null, new String[] { "announcerplus", "announcer" }, lambda, 2, null);
    }
    
    static /* synthetic */ MutableCommandBuilder rootBuilder$default(final Commands commands, Function1 lambda, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            lambda = Commands::rootBuilder$lambda$5;
        }
        return commands.rootBuilder(lambda);
    }
    
    public final void registerSubcommand(@NotNull final String literal, final boolean registrationPredicate, @NotNull final Function1<? super MutableCommandBuilder<Commander>, Unit> lambda) {
        Intrinsics.checkNotNullParameter(literal, "literal");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        if (registrationPredicate) {
            final MutableCommandBuilder<Object> literal$default = MutableCommandBuilder.literal$default(rootBuilder$default(this, null, 1, null), literal, null, new String[0], 2, null);
            lambda.invoke(literal$default);
            literal$default.register();
        }
    }
    
    private static final Commander commandManager$lambda$0(final AnnouncerPlus $plugin, final CommandSender commandSender) {
        Intrinsics.checkNotNullParameter($plugin, "$plugin");
        Intrinsics.checkNotNullParameter(commandSender, "commandSender");
        final BukkitCommander.Companion companion = BukkitCommander.Companion;
        final BukkitAudiences audiences = $plugin.audiences();
        Intrinsics.checkNotNullExpressionValue(audiences, "audiences(...)");
        return companion.create(audiences, commandSender);
    }
    
    private static final CommandSender commandManager$lambda$1(final Commander commander) {
        Intrinsics.checkNotNullParameter(commander, "commander");
        return ((BukkitCommander)commander).getCommandSender();
    }
    
    private static final ComponentLike _init_$lambda$2(final ComponentCaptionFormatter value, final ExceptionContext value2, final Component msg) {
        Intrinsics.checkNotNullParameter(value, "<unused var>");
        Intrinsics.checkNotNullParameter(value2, "<unused var>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return FunctionsKt.ofChildren(Constants.INSTANCE.getCHAT_PREFIX(), msg);
    }
    
    private static final Commands lambda$4$lambda$3(final Commands this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0;
    }
    
    private static final Unit _init_$lambda$4(final Commands this$0, final Module $this$module) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        final Function2 definition$iv = Commands::lambda$4$lambda$3;
        final Qualifier qualifier$iv = null;
        final boolean createdAtStart$iv = false;
        final int $i$f$single = 0;
        final Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        final int $i$f$_singleInstanceFactory = 0;
        final Kind kind$iv$iv$iv = Kind.Singleton;
        final List secondaryTypes$iv$iv$iv = CollectionsKt__CollectionsKt.emptyList();
        final int $i$f$_createDefinition = 0;
        final BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(Commands.class), qualifier$iv, definition$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv);
        final SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(factory$iv);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$module, factory$iv);
        return Unit.INSTANCE;
    }
    
    private static final Unit rootBuilder$lambda$5(final MutableCommandBuilder <this>) {
        Intrinsics.checkNotNullParameter(<this>, "<this>");
        return Unit.INSTANCE;
    }
}
