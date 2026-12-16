// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus;

import xyz.jpenilla.announcerplus.lib.org.koin.core.KoinApplication;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.util.ExtensionsKt;
import java.nio.file.Path;
import xyz.jpenilla.announcerplus.util.Constants;
import java.util.logging.Logger;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.Chat;
import xyz.jpenilla.announcerplus.util.DisplayTracker;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import org.bukkit.plugin.RegisteredServiceProvider;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.config.message.MessageConfig;
import xyz.jpenilla.announcerplus.lib.org.bstats.charts.SimplePie;
import xyz.jpenilla.announcerplus.lib.org.bstats.charts.CustomChart;
import xyz.jpenilla.announcerplus.lib.org.bstats.bukkit.Metrics;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import xyz.jpenilla.announcerplus.util.UpdateChecker;
import xyz.jpenilla.announcerplus.listener.JoinQuitListener;
import org.bukkit.event.Listener;
import xyz.jpenilla.announcerplus.lib.org.koin.core.context.DefaultContextExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.koin.dsl.ModuleDSLKt;
import java.util.concurrent.Executors;
import xyz.jpenilla.announcerplus.util.AsyncTasksThreadFactory;
import java.util.concurrent.ThreadFactory;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.PaperLib;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.config.ConfigManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import com.google.gson.GsonBuilder;
import xyz.jpenilla.announcerplus.command.Commands;
import java.util.concurrent.ScheduledExecutorService;
import xyz.jpenilla.announcerplus.task.ToastTask;
import xyz.jpenilla.announcerplus.compatibility.EssentialsHook;
import org.jetbrains.annotations.Nullable;
import net.milkbowl.vault.permission.Permission;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import com.google.gson.Gson;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.PluginBase;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020&H\u0002J\u0006\u0010*\u001a\u00020&J\b\u0010+\u001a\u00020&H\u0016J\u0006\u0010!\u001a\u00020\"J\b\u0010,\u001a\u00020-H\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000¨\u0006." }, d2 = { "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/PluginBase;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "configManager", "Lxyz/jpenilla/announcerplus/config/ConfigManager;", "getConfigManager", "()Lxyz/jpenilla/announcerplus/config/ConfigManager;", "configManager$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "perms", "Lnet/milkbowl/vault/permission/Permission;", "getPerms", "()Lnet/milkbowl/vault/permission/Permission;", "setPerms", "(Lnet/milkbowl/vault/permission/Permission;)V", "essentials", "Lxyz/jpenilla/announcerplus/compatibility/EssentialsHook;", "getEssentials", "()Lxyz/jpenilla/announcerplus/compatibility/EssentialsHook;", "setEssentials", "(Lxyz/jpenilla/announcerplus/compatibility/EssentialsHook;)V", "toastTask", "Lxyz/jpenilla/announcerplus/task/ToastTask;", "getToastTask", "()Lxyz/jpenilla/announcerplus/task/ToastTask;", "setToastTask", "(Lxyz/jpenilla/announcerplus/task/ToastTask;)V", "asyncExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "commands", "Lxyz/jpenilla/announcerplus/command/Commands;", "enable", "", "setupMetrics", "initToastTask", "broadcast", "reload", "disable", "setupPermissions", "", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nAnnouncerPlus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnouncerPlus.kt\nxyz/jpenilla/announcerplus/AnnouncerPlus\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Scope.kt\norg/koin/core/scope/Scope\n+ 6 Module.kt\norg/koin/core/module/Module\n+ 7 Module.kt\norg/koin/core/module/ModuleKt\n+ 8 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n*L\n1#1,177:1\n58#2,6:178\n1863#3,2:184\n1#4:186\n132#5,5:187\n103#6,6:192\n109#6,5:219\n103#6,6:224\n109#6,5:251\n103#6,6:256\n109#6,5:283\n103#6,6:288\n109#6,5:315\n103#6,6:320\n109#6,5:347\n103#6,6:352\n109#6,5:379\n103#6,6:384\n109#6,5:411\n103#6,6:416\n109#6,5:443\n103#6,6:448\n109#6,5:475\n200#7,6:198\n206#7:218\n200#7,6:230\n206#7:250\n200#7,6:262\n206#7:282\n200#7,6:294\n206#7:314\n200#7,6:326\n206#7:346\n200#7,6:358\n206#7:378\n200#7,6:390\n206#7:410\n200#7,6:422\n206#7:442\n200#7,6:454\n206#7:474\n105#8,14:204\n105#8,14:236\n105#8,14:268\n105#8,14:300\n105#8,14:332\n105#8,14:364\n105#8,14:396\n105#8,14:428\n105#8,14:460\n*S KotlinDebug\n*F\n+ 1 AnnouncerPlus.kt\nxyz/jpenilla/announcerplus/AnnouncerPlus\n*L\n58#1:178,6\n138#1:184,2\n85#1:187,5\n80#1:192,6\n80#1:219,5\n81#1:224,6\n81#1:251,5\n82#1:256,6\n82#1:283,5\n83#1:288,6\n83#1:315,5\n84#1:320,6\n84#1:347,5\n85#1:352,6\n85#1:379,5\n86#1:384,6\n86#1:411,5\n87#1:416,6\n87#1:443,5\n88#1:448,6\n88#1:475,5\n80#1:198,6\n80#1:218\n81#1:230,6\n81#1:250\n82#1:262,6\n82#1:282\n83#1:294,6\n83#1:314\n84#1:326,6\n84#1:346\n85#1:358,6\n85#1:378\n86#1:390,6\n86#1:410\n87#1:422,6\n87#1:442\n88#1:454,6\n88#1:474\n80#1:204,14\n81#1:236,14\n82#1:268,14\n83#1:300,14\n84#1:332,14\n85#1:364,14\n86#1:396,14\n87#1:428,14\n88#1:460,14\n*E\n" })
public final class AnnouncerPlus extends PluginBase implements KoinComponent
{
    @NotNull
    private final Gson gson;
    @NotNull
    private final Lazy configManager$delegate;
    @Nullable
    private Permission perms;
    @Nullable
    private EssentialsHook essentials;
    @Nullable
    private ToastTask toastTask;
    @Nullable
    private ScheduledExecutorService asyncExecutor;
    private Commands commands;
    
    public AnnouncerPlus() {
        final Gson create = new GsonBuilder().create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        this.gson = create;
        final KoinComponent $this$inject_u24default$iv = this;
        final Qualifier qualifier$iv = null;
        final LazyThreadSafetyMode mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Function0 parameters$iv = null;
        final int $i$f$inject = 0;
        this.configManager$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<ConfigManager>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final ConfigManager invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/AnnouncerPlus$special$$inlined$inject$default$1.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/AnnouncerPlus$special$$inlined$inject$default$1.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/AnnouncerPlus$special$$inlined$inject$default$1.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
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
                //    41: ldc             Lxyz/jpenilla/announcerplus/config/ConfigManager;.class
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
                //    80: ldc             Lxyz/jpenilla/announcerplus/config/ConfigManager;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/config/ConfigManager;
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
    
    @NotNull
    public final Gson getGson() {
        return this.gson;
    }
    
    @NotNull
    public final ConfigManager getConfigManager() {
        return this.configManager$delegate.getValue();
    }
    
    @Nullable
    public final Permission getPerms() {
        return this.perms;
    }
    
    public final void setPerms(@Nullable final Permission <set-?>) {
        this.perms = <set-?>;
    }
    
    @Nullable
    public final EssentialsHook getEssentials() {
        return this.essentials;
    }
    
    public final void setEssentials(@Nullable final EssentialsHook <set-?>) {
        this.essentials = <set-?>;
    }
    
    @Nullable
    public final ToastTask getToastTask() {
        return this.toastTask;
    }
    
    public final void setToastTask(@Nullable final ToastTask <set-?>) {
        this.toastTask = <set-?>;
    }
    
    @Override
    public void enable() {
        if (!this.setupPermissions()) {
            this.getLogger().warning("Permissions plugin not found. AnnouncerPlus will not work.");
            this.setEnabled(false);
            return;
        }
        PaperLib.suggestPaper((Plugin)this, Level.WARNING);
        if (this.getServer().getPluginManager().isPluginEnabled("Essentials")) {
            this.essentials = new EssentialsHook();
        }
        this.asyncExecutor = Executors.newScheduledThreadPool(4, new AsyncTasksThreadFactory());
        final Module module = ModuleDSLKt.module$default(false, AnnouncerPlus::enable$lambda$9, 1, null);
        DefaultContextExtKt.startKoin(AnnouncerPlus::enable$lambda$10);
        this.initToastTask();
        this.commands = new Commands(this);
        this.getServer().getPluginManager().registerEvents((Listener)new JoinQuitListener(), (Plugin)this);
        this.broadcast();
        if (this.getConfigManager().getMainConfig().getCheckForUpdates()) {
            new UpdateChecker(this, "jpenilla/AnnouncerPlus").run();
        }
        this.setupMetrics();
    }
    
    private final void setupMetrics() {
        final Metrics metrics = new Metrics(this, 8067);
        metrics.addCustomChart(new SimplePie("join_quit_configs", AnnouncerPlus::setupMetrics$lambda$11));
        metrics.addCustomChart(new SimplePie("message_configs", AnnouncerPlus::setupMetrics$lambda$12));
    }
    
    private final void initToastTask() {
        if (PaperLib.getMinecraftVersion() < 12) {
            this.getLogger().info("Sorry, but Toast/Advancement style messages do not work on this version. Update to 1.12 or newer to use this feature.");
            return;
        }
        if (PaperLib.getMinecraftVersion() > 16) {
            if (PaperLib.isPaper()) {
                try {
                    this.toastTask = new ToastTask();
                }
                catch (final ExceptionInInitializerError e) {
                    this.getSLF4JLogger().info("Failed to initialize toast/advancement message support", (Throwable)e);
                }
            }
            else {
                this.getLogger().info("Toast/Advancement style messages require Paper in order to function on this version, consider using Paper if you want to take advantage of this feature!");
            }
            return;
        }
        this.toastTask = new ToastTask();
    }
    
    private final void broadcast() {
        if (this.getConfigManager().getMainConfig().getEnableBroadcasts()) {
            final Collection<MessageConfig> values = this.getConfigManager().getMessageConfigs().values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            final Iterable $this$forEach$iv = values;
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final MessageConfig p0 = (MessageConfig)element$iv;
                final int n = 0;
                MessageConfig.broadcast$default(p0, false, 1, null);
            }
        }
    }
    
    public final synchronized void reload() {
        if (this.toastTask != null) {
            final ToastTask toastTask = this.toastTask;
            if (toastTask != null) {
                toastTask.cancel();
            }
            this.toastTask = new ToastTask();
        }
        this.getConfigManager().reload();
        this.broadcast();
    }
    
    @Override
    public void disable() {
        final ToastTask toastTask = this.toastTask;
        if (toastTask != null) {
            toastTask.cancel();
        }
        DefaultContextExtKt.stopKoin();
        final ScheduledExecutorService asyncExecutor = this.asyncExecutor;
        if (asyncExecutor != null) {
            final ScheduledExecutorService it = asyncExecutor;
            final int n = 0;
            it.shutdown();
            if (!it.awaitTermination(1L, TimeUnit.SECONDS)) {
                it.shutdownNow();
            }
        }
        this.asyncExecutor = null;
    }
    
    @NotNull
    public final ScheduledExecutorService asyncExecutor() {
        final ScheduledExecutorService asyncExecutor = this.asyncExecutor;
        if (asyncExecutor == null) {
            final int n = 0;
            throw new IllegalArgumentException("Async Executor not initialized".toString());
        }
        return asyncExecutor;
    }
    
    private final boolean setupPermissions() {
        final RegisteredServiceProvider rsp = this.getServer().getServicesManager().getRegistration((Class)Permission.class);
        if (rsp != null) {
            this.perms = (Permission)rsp.getProvider();
        }
        return this.perms != null;
    }
    
    @NotNull
    @Override
    public Koin getKoin() {
        return DefaultImpls.getKoin(this);
    }
    
    private static final AnnouncerPlus enable$lambda$9$lambda$0(final AnnouncerPlus this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0;
    }
    
    private static final BukkitAudiences enable$lambda$9$lambda$1(final AnnouncerPlus this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.audiences();
    }
    
    private static final MiniMessage enable$lambda$9$lambda$2(final AnnouncerPlus this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.miniMessage();
    }
    
    private static final DisplayTracker enable$lambda$9$lambda$3(final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DisplayTracker();
    }
    
    private static final Chat enable$lambda$9$lambda$4(final AnnouncerPlus this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.chat();
    }
    
    private static final ConfigManager enable$lambda$9$lambda$5(final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        Qualifier qualifier$iv = null;
        Function0 parameters$iv = null;
        int $i$f$get = 0;
        final AnnouncerPlus announcerPlus = $this$single.get(Reflection.getOrCreateKotlinClass(AnnouncerPlus.class), qualifier$iv, parameters$iv);
        qualifier$iv = null;
        parameters$iv = null;
        $i$f$get = 0;
        final Logger logger = $this$single.get(Reflection.getOrCreateKotlinClass(Logger.class), qualifier$iv, parameters$iv);
        qualifier$iv = Constants.INSTANCE.getDATA_PATH();
        parameters$iv = null;
        $i$f$get = 0;
        return new ConfigManager(announcerPlus, logger, $this$single.get(Reflection.getOrCreateKotlinClass(Path.class), qualifier$iv, parameters$iv));
    }
    
    private static final Gson enable$lambda$9$lambda$6(final AnnouncerPlus this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.gson;
    }
    
    private static final Logger enable$lambda$9$lambda$7(final AnnouncerPlus this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.getLogger();
    }
    
    private static final Path enable$lambda$9$lambda$8(final AnnouncerPlus this$0, final Scope $this$single, final ParametersHolder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return ExtensionsKt.getDataPath((Plugin)this$0);
    }
    
    private static final Unit enable$lambda$9(final AnnouncerPlus this$0, final Module $this$module) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* $this$module */
        //     8: ldc_w           "$this$module"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this$0 */
        //    15: invokedynamic   BootstrapMethod #4, invoke:(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //    20: astore          definition$iv
        //    22: aconst_null    
        //    23: astore_2        /* qualifier$iv */
        //    24: iconst_0       
        //    25: istore_3        /* createdAtStart$iv */
        //    26: iconst_0       
        //    27: istore          $i$f$single
        //    29: nop            
        //    30: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //    36: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //    39: astore          scopeQualifier$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$_singleInstanceFactory
        //    44: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //    47: astore          kind$iv$iv$iv
        //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    52: astore          secondaryTypes$iv$iv$iv
        //    54: iconst_0       
        //    55: istore          $i$f$_createDefinition
        //    57: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //    60: dup            
        //    61: aload           scopeQualifier$iv$iv
        //    63: ldc             Lxyz/jpenilla/announcerplus/AnnouncerPlus;.class
        //    65: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    68: aload_2         /* qualifier$iv */
        //    69: aload           definition$iv
        //    71: aload           kind$iv$iv$iv
        //    73: aload           secondaryTypes$iv$iv$iv
        //    75: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //    78: astore          def$iv$iv
        //    80: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //    83: dup            
        //    84: aload           def$iv$iv
        //    86: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //    89: astore          factory$iv
        //    91: aload_1         /* $this$module */
        //    92: aload           factory$iv
        //    94: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //    97: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   100: aload_1         /* $this$module */
        //   101: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   104: ifeq            113
        //   107: aload_1         /* $this$module */
        //   108: aload           factory$iv
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   113: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   116: dup            
        //   117: aload_1         /* $this$module */
        //   118: aload           factory$iv
        //   120: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   123: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   126: pop            
        //   127: aload_0         /* this$0 */
        //   128: invokedynamic   BootstrapMethod #5, invoke:(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   133: astore          definition$iv
        //   135: aconst_null    
        //   136: astore_2        /* qualifier$iv */
        //   137: iconst_0       
        //   138: istore_3        /* createdAtStart$iv */
        //   139: iconst_0       
        //   140: istore          $i$f$single
        //   142: nop            
        //   143: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   146: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   149: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   152: astore          scopeQualifier$iv$iv
        //   154: iconst_0       
        //   155: istore          $i$f$_singleInstanceFactory
        //   157: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   160: astore          kind$iv$iv$iv
        //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   165: astore          secondaryTypes$iv$iv$iv
        //   167: iconst_0       
        //   168: istore          $i$f$_createDefinition
        //   170: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   173: dup            
        //   174: aload           scopeQualifier$iv$iv
        //   176: ldc_w           Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/platform/bukkit/BukkitAudiences;.class
        //   179: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   182: aload_2         /* qualifier$iv */
        //   183: aload           definition$iv
        //   185: aload           kind$iv$iv$iv
        //   187: aload           secondaryTypes$iv$iv$iv
        //   189: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   192: astore          def$iv$iv
        //   194: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   197: dup            
        //   198: aload           def$iv$iv
        //   200: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //   203: astore          factory$iv
        //   205: aload_1         /* $this$module */
        //   206: aload           factory$iv
        //   208: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   211: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   214: aload_1         /* $this$module */
        //   215: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   218: ifeq            227
        //   221: aload_1         /* $this$module */
        //   222: aload           factory$iv
        //   224: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   227: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   230: dup            
        //   231: aload_1         /* $this$module */
        //   232: aload           factory$iv
        //   234: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   237: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   240: pop            
        //   241: aload_0         /* this$0 */
        //   242: invokedynamic   BootstrapMethod #6, invoke:(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   247: astore          definition$iv
        //   249: aconst_null    
        //   250: astore_2        /* qualifier$iv */
        //   251: iconst_0       
        //   252: istore_3        /* createdAtStart$iv */
        //   253: iconst_0       
        //   254: istore          $i$f$single
        //   256: nop            
        //   257: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   260: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   263: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   266: astore          scopeQualifier$iv$iv
        //   268: iconst_0       
        //   269: istore          $i$f$_singleInstanceFactory
        //   271: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   274: astore          kind$iv$iv$iv
        //   276: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   279: astore          secondaryTypes$iv$iv$iv
        //   281: iconst_0       
        //   282: istore          $i$f$_createDefinition
        //   284: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   287: dup            
        //   288: aload           scopeQualifier$iv$iv
        //   290: ldc_w           Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/minimessage/MiniMessage;.class
        //   293: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   296: aload_2         /* qualifier$iv */
        //   297: aload           definition$iv
        //   299: aload           kind$iv$iv$iv
        //   301: aload           secondaryTypes$iv$iv$iv
        //   303: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   306: astore          def$iv$iv
        //   308: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   311: dup            
        //   312: aload           def$iv$iv
        //   314: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //   317: astore          factory$iv
        //   319: aload_1         /* $this$module */
        //   320: aload           factory$iv
        //   322: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   325: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   328: aload_1         /* $this$module */
        //   329: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   332: ifeq            341
        //   335: aload_1         /* $this$module */
        //   336: aload           factory$iv
        //   338: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   341: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   344: dup            
        //   345: aload_1         /* $this$module */
        //   346: aload           factory$iv
        //   348: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   351: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   354: pop            
        //   355: invokedynamic   BootstrapMethod #7, invoke:()Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   360: astore          4
        //   362: nop            
        //   363: aconst_null    
        //   364: astore_2        /* qualifier$iv */
        //   365: iconst_0       
        //   366: istore_3        /* createdAtStart$iv */
        //   367: iconst_0       
        //   368: istore          $i$f$single
        //   370: nop            
        //   371: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   374: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   377: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   380: astore          scopeQualifier$iv$iv
        //   382: iconst_0       
        //   383: istore          $i$f$_singleInstanceFactory
        //   385: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   388: astore          kind$iv$iv$iv
        //   390: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   393: astore          secondaryTypes$iv$iv$iv
        //   395: iconst_0       
        //   396: istore          $i$f$_createDefinition
        //   398: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   401: dup            
        //   402: aload           scopeQualifier$iv$iv
        //   404: ldc_w           Lxyz/jpenilla/announcerplus/util/DisplayTracker;.class
        //   407: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   410: aload_2         /* qualifier$iv */
        //   411: aload           definition$iv
        //   413: aload           kind$iv$iv$iv
        //   415: aload           secondaryTypes$iv$iv$iv
        //   417: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   420: astore          def$iv$iv
        //   422: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   425: dup            
        //   426: aload           def$iv$iv
        //   428: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //   431: astore          factory$iv
        //   433: aload_1         /* $this$module */
        //   434: aload           factory$iv
        //   436: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   439: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   442: aload_1         /* $this$module */
        //   443: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   446: ifeq            455
        //   449: aload_1         /* $this$module */
        //   450: aload           factory$iv
        //   452: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   455: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   458: dup            
        //   459: aload_1         /* $this$module */
        //   460: aload           factory$iv
        //   462: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   465: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   468: pop            
        //   469: aload_0         /* this$0 */
        //   470: invokedynamic   BootstrapMethod #8, invoke:(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   475: astore          definition$iv
        //   477: aconst_null    
        //   478: astore_2        /* qualifier$iv */
        //   479: iconst_0       
        //   480: istore_3        /* createdAtStart$iv */
        //   481: iconst_0       
        //   482: istore          $i$f$single
        //   484: nop            
        //   485: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   488: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   491: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   494: astore          scopeQualifier$iv$iv
        //   496: iconst_0       
        //   497: istore          $i$f$_singleInstanceFactory
        //   499: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   502: astore          kind$iv$iv$iv
        //   504: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   507: astore          secondaryTypes$iv$iv$iv
        //   509: iconst_0       
        //   510: istore          $i$f$_createDefinition
        //   512: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   515: dup            
        //   516: aload           scopeQualifier$iv$iv
        //   518: ldc_w           Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/Chat;.class
        //   521: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   524: aload_2         /* qualifier$iv */
        //   525: aload           definition$iv
        //   527: aload           kind$iv$iv$iv
        //   529: aload           secondaryTypes$iv$iv$iv
        //   531: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   534: astore          def$iv$iv
        //   536: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   539: dup            
        //   540: aload           def$iv$iv
        //   542: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //   545: astore          factory$iv
        //   547: aload_1         /* $this$module */
        //   548: aload           factory$iv
        //   550: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   553: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   556: aload_1         /* $this$module */
        //   557: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   560: ifeq            569
        //   563: aload_1         /* $this$module */
        //   564: aload           factory$iv
        //   566: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   569: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   572: dup            
        //   573: aload_1         /* $this$module */
        //   574: aload           factory$iv
        //   576: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   579: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   582: pop            
        //   583: invokedynamic   BootstrapMethod #9, invoke:()Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   588: astore          4
        //   590: nop            
        //   591: aconst_null    
        //   592: astore_2        /* qualifier$iv */
        //   593: iconst_0       
        //   594: istore_3        /* createdAtStart$iv */
        //   595: iconst_0       
        //   596: istore          $i$f$single
        //   598: nop            
        //   599: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   602: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   605: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   608: astore          scopeQualifier$iv$iv
        //   610: iconst_0       
        //   611: istore          $i$f$_singleInstanceFactory
        //   613: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   616: astore          kind$iv$iv$iv
        //   618: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   621: astore          secondaryTypes$iv$iv$iv
        //   623: iconst_0       
        //   624: istore          $i$f$_createDefinition
        //   626: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   629: dup            
        //   630: aload           scopeQualifier$iv$iv
        //   632: ldc             Lxyz/jpenilla/announcerplus/config/ConfigManager;.class
        //   634: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   637: aload_2         /* qualifier$iv */
        //   638: aload           definition$iv
        //   640: aload           kind$iv$iv$iv
        //   642: aload           secondaryTypes$iv$iv$iv
        //   644: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   647: astore          def$iv$iv
        //   649: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   652: dup            
        //   653: aload           def$iv$iv
        //   655: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //   658: astore          factory$iv
        //   660: aload_1         /* $this$module */
        //   661: aload           factory$iv
        //   663: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   666: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   669: aload_1         /* $this$module */
        //   670: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   673: ifeq            682
        //   676: aload_1         /* $this$module */
        //   677: aload           factory$iv
        //   679: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   682: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   685: dup            
        //   686: aload_1         /* $this$module */
        //   687: aload           factory$iv
        //   689: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   692: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   695: pop            
        //   696: aload_0         /* this$0 */
        //   697: invokedynamic   BootstrapMethod #10, invoke:(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   702: astore          definition$iv
        //   704: aconst_null    
        //   705: astore_2        /* qualifier$iv */
        //   706: iconst_0       
        //   707: istore_3        /* createdAtStart$iv */
        //   708: iconst_0       
        //   709: istore          $i$f$single
        //   711: nop            
        //   712: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   715: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   718: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   721: astore          scopeQualifier$iv$iv
        //   723: iconst_0       
        //   724: istore          $i$f$_singleInstanceFactory
        //   726: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   729: astore          kind$iv$iv$iv
        //   731: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   734: astore          secondaryTypes$iv$iv$iv
        //   736: iconst_0       
        //   737: istore          $i$f$_createDefinition
        //   739: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   742: dup            
        //   743: aload           scopeQualifier$iv$iv
        //   745: ldc_w           Lcom/google/gson/Gson;.class
        //   748: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   751: aload_2         /* qualifier$iv */
        //   752: aload           definition$iv
        //   754: aload           kind$iv$iv$iv
        //   756: aload           secondaryTypes$iv$iv$iv
        //   758: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   761: astore          def$iv$iv
        //   763: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   766: dup            
        //   767: aload           def$iv$iv
        //   769: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //   772: astore          factory$iv
        //   774: aload_1         /* $this$module */
        //   775: aload           factory$iv
        //   777: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   780: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   783: aload_1         /* $this$module */
        //   784: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   787: ifeq            796
        //   790: aload_1         /* $this$module */
        //   791: aload           factory$iv
        //   793: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   796: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   799: dup            
        //   800: aload_1         /* $this$module */
        //   801: aload           factory$iv
        //   803: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   806: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   809: pop            
        //   810: aload_0         /* this$0 */
        //   811: invokedynamic   BootstrapMethod #11, invoke:(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   816: astore          definition$iv
        //   818: aconst_null    
        //   819: astore_2        /* qualifier$iv */
        //   820: iconst_0       
        //   821: istore_3        /* createdAtStart$iv */
        //   822: iconst_0       
        //   823: istore          $i$f$single
        //   825: nop            
        //   826: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   829: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   832: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   835: astore          scopeQualifier$iv$iv
        //   837: iconst_0       
        //   838: istore          $i$f$_singleInstanceFactory
        //   840: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   843: astore          kind$iv$iv$iv
        //   845: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   848: astore          secondaryTypes$iv$iv$iv
        //   850: iconst_0       
        //   851: istore          $i$f$_createDefinition
        //   853: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   856: dup            
        //   857: aload           scopeQualifier$iv$iv
        //   859: ldc             Ljava/util/logging/Logger;.class
        //   861: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   864: aload_2         /* qualifier$iv */
        //   865: aload           definition$iv
        //   867: aload           kind$iv$iv$iv
        //   869: aload           secondaryTypes$iv$iv$iv
        //   871: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   874: astore          def$iv$iv
        //   876: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   879: dup            
        //   880: aload           def$iv$iv
        //   882: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //   885: astore          factory$iv
        //   887: aload_1         /* $this$module */
        //   888: aload           factory$iv
        //   890: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   893: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   896: aload_1         /* $this$module */
        //   897: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //   900: ifeq            909
        //   903: aload_1         /* $this$module */
        //   904: aload           factory$iv
        //   906: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //   909: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //   912: dup            
        //   913: aload_1         /* $this$module */
        //   914: aload           factory$iv
        //   916: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   919: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //   922: pop            
        //   923: getstatic       xyz/jpenilla/announcerplus/util/Constants.INSTANCE:Lxyz/jpenilla/announcerplus/util/Constants;
        //   926: invokevirtual   xyz/jpenilla/announcerplus/util/Constants.getDATA_PATH:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   929: astore_2       
        //   930: aload_0         /* this$0 */
        //   931: invokedynamic   BootstrapMethod #12, invoke:(Lxyz/jpenilla/announcerplus/AnnouncerPlus;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   936: astore          definition$iv
        //   938: iconst_0       
        //   939: istore_3        /* createdAtStart$iv */
        //   940: iconst_0       
        //   941: istore          $i$f$single
        //   943: nop            
        //   944: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.Companion:Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;
        //   947: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion.getRootScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;
        //   950: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   953: astore          scopeQualifier$iv$iv
        //   955: iconst_0       
        //   956: istore          $i$f$_singleInstanceFactory
        //   958: getstatic       xyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind.Singleton:Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;
        //   961: astore          kind$iv$iv$iv
        //   963: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   966: astore          secondaryTypes$iv$iv$iv
        //   968: iconst_0       
        //   969: istore          $i$f$_createDefinition
        //   971: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   974: dup            
        //   975: aload           scopeQualifier$iv$iv
        //   977: ldc_w           Ljava/nio/file/Path;.class
        //   980: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   983: aload_2         /* qualifier$iv */
        //   984: aload           definition$iv
        //   986: aload           kind$iv$iv$iv
        //   988: aload           secondaryTypes$iv$iv$iv
        //   990: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;Ljava/util/List;)V
        //   993: astore          def$iv$iv
        //   995: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;
        //   998: dup            
        //   999: aload           def$iv$iv
        //  1001: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;)V
        //  1004: astore          factory$iv
        //  1006: aload_1         /* $this$module */
        //  1007: aload           factory$iv
        //  1009: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //  1012: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.indexPrimaryType:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //  1015: aload_1         /* $this$module */
        //  1016: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.get_createdAtStart:()Z
        //  1019: ifeq            1028
        //  1022: aload_1         /* $this$module */
        //  1023: aload           factory$iv
        //  1025: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/module/Module.prepareForCreationAtStart:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;)V
        //  1028: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;
        //  1031: dup            
        //  1032: aload_1         /* $this$module */
        //  1033: aload           factory$iv
        //  1035: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //  1038: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;)V
        //  1041: pop            
        //  1042: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //  1045: areturn        
        //    StackMapTable: 00 09 FF 00 71 00 0D 07 00 02 07 01 24 05 01 07 02 6A 01 07 02 46 01 07 02 48 07 02 6C 01 07 02 53 07 02 58 00 00 FB 00 71 FB 00 71 FB 00 71 FB 00 71 FB 00 70 FB 00 71 FB 00 70 FF 00 76 00 0D 07 00 02 07 01 24 07 02 46 01 07 02 6A 01 07 02 46 01 07 02 48 07 02 6C 01 07 02 53 07 02 58 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Unit enable$lambda$10(final Module $module, final KoinApplication $this$startKoin) {
        Intrinsics.checkNotNullParameter($module, "$module");
        Intrinsics.checkNotNullParameter($this$startKoin, "$this$startKoin");
        $this$startKoin.modules($module);
        return Unit.INSTANCE;
    }
    
    private static final String setupMetrics$lambda$11(final AnnouncerPlus this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return String.valueOf(this$0.getConfigManager().getJoinQuitConfigs().size());
    }
    
    private static final String setupMetrics$lambda$12(final AnnouncerPlus this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return String.valueOf(this$0.getConfigManager().getMessageConfigs().size());
    }
}
