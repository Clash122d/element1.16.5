// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paperbin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.slf4j.Logger;
import org.bukkit.Server;
import ru.elementcraft.commons.paperbin.commands.ElementCommonsBukkitCommand;
import ru.elementcraft.commons.paper.command.CommandRegistrar;
import ru.elementcraft.commons.paper.command.argument.LocalOfflinePlayerArgument;
import ru.elementcraft.commons.paper.command.argument.WorldArgument;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfigurationProvider;
import org.bukkit.plugin.ServicePriority;
import ru.elementcraft.commons.paper.spectate.SpectateService;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.plugin.java.JavaPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0014
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/commons/paperbin/CommonsPaperBinPlugin;", "Lorg/bukkit/plugin/java/JavaPlugin;", "<init>", "()V", "onEnable", "", "Companion", "paper-bin" })
public final class CommonsPaperBinPlugin extends JavaPlugin
{
    @NotNull
    public static final Companion Companion;
    public static CommonsPaperBinPlugin instance;
    
    public void onEnable() {
        CommonsPaperBinPlugin.Companion.setInstance(this);
        final Plugin plugin = (Plugin)this;
        final Server server = this.getServer();
        Intrinsics.checkNotNullExpressionValue(server, "getServer(...)");
        final Logger slf4JLogger = this.getSLF4JLogger();
        Intrinsics.checkNotNullExpressionValue(slf4JLogger, "getSLF4JLogger(...)");
        final SpectateService spectateService = new SpectateService(plugin, server, slf4JLogger);
        spectateService.setup();
        this.getServer().getServicesManager().register((Class)SpectateService.class, (Object)spectateService, (Plugin)this, ServicePriority.Normal);
        final Server server2 = this.getServer();
        Intrinsics.checkNotNullExpressionValue(server2, "getServer(...)");
        final Plugin plugin2 = (Plugin)this;
        final ConfigurationProvider<PaperCommonsConfiguration> instance = PaperCommonsConfigurationProvider.Companion.getInstance();
        final Server server3 = this.getServer();
        Intrinsics.checkNotNullExpressionValue(server3, "getServer(...)");
        final WorldArgument worldArgument = new WorldArgument(server3, PaperCommonsConfigurationProvider.Companion.getInstance());
        final Server server4 = this.getServer();
        Intrinsics.checkNotNullExpressionValue(server4, "getServer(...)");
        new CommandRegistrar(server2, plugin2, instance, worldArgument, new LocalOfflinePlayerArgument(server4)).builder().commandInstance(new ElementCommonsBukkitCommand()).register();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0014
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010	¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/commons/paperbin/CommonsPaperBinPlugin$Companion;", "", "<init>", "()V", "instance", "Lru/elementcraft/commons/paperbin/CommonsPaperBinPlugin;", "getInstance", "()Lru/elementcraft/commons/paperbin/CommonsPaperBinPlugin;", "setInstance", "(Lru/elementcraft/commons/paperbin/CommonsPaperBinPlugin;)V", "paper-bin" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final CommonsPaperBinPlugin getInstance() {
            final CommonsPaperBinPlugin instance = CommonsPaperBinPlugin.instance;
            if (instance != null) {
                return instance;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }
        
        public final void setInstance(@NotNull final CommonsPaperBinPlugin <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            CommonsPaperBinPlugin.instance = <set-?>;
        }
    }
}
