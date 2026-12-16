// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.modules;

import org.bukkit.plugin.RegisteredServiceProvider;
import net.milkbowl.vault.economy.Economy;
import org.slf4j.Logger;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfigurationProvider;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.Server;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provides;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000L
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\u0010\u0010\b\u001a\u00020	2\u0006\u0010\u0002\u001a\u00020\u0003H\u0007J\b\u0010
                                                   \u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0007J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0003H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/commons/paper/modules/PaperModule;", "Lru/elementcraft/commons/__libraries__/com/google/inject/AbstractModule;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lorg/bukkit/plugin/Plugin;)V", "configure", "", "bukkitAudiences", "Lnet/kyori/adventure/platform/bukkit/BukkitAudiences;", "miniMessage", "Lnet/kyori/adventure/text/minimessage/MiniMessage;", "worldGuardPlugin", "Lcom/sk89q/worldguard/bukkit/WorldGuardPlugin;", "server", "Lorg/bukkit/Server;", "worldEdit", "Lcom/sk89q/worldedit/WorldEdit;", "paperCommonsConfigurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration;", "logger", "Lorg/slf4j/Logger;", "economy", "Lnet/milkbowl/vault/economy/Economy;", "paper" })
public final class PaperModule extends AbstractModule
{
    @NotNull
    private final Plugin plugin;
    
    public PaperModule(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.plugin = plugin;
    }
    
    @Override
    protected void configure() {
        this.bind(Plugin.class).toInstance(this.plugin);
    }
    
    @Singleton
    @Provides
    @NotNull
    public final BukkitAudiences bukkitAudiences(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        final BukkitAudiences create = BukkitAudiences.create(plugin);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
    
    @Singleton
    @Provides
    @NotNull
    public final MiniMessage miniMessage() {
        final MiniMessage miniMessage = MiniMessage.miniMessage();
        Intrinsics.checkNotNullExpressionValue(miniMessage, "miniMessage(...)");
        return miniMessage;
    }
    
    @Provides
    @NotNull
    public final WorldGuardPlugin worldGuardPlugin(@NotNull final Server server) {
        Intrinsics.checkNotNullParameter(server, "server");
        final WorldGuardPlugin inst = WorldGuardPlugin.inst();
        Intrinsics.checkNotNullExpressionValue(inst, "inst(...)");
        return inst;
    }
    
    @Provides
    @NotNull
    public final WorldEdit worldEdit() {
        final WorldEdit instance = WorldEdit.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
        return instance;
    }
    
    @Provides
    @NotNull
    public final Server server(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        final Server server = plugin.getServer();
        Intrinsics.checkNotNullExpressionValue(server, "getServer(...)");
        return server;
    }
    
    @Singleton
    @Provides
    @NotNull
    public final ConfigurationProvider<PaperCommonsConfiguration> paperCommonsConfigurationProvider() {
        return PaperCommonsConfigurationProvider.Companion.getInstance();
    }
    
    @Singleton
    @Provides
    @NotNull
    public final Logger logger(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        final Logger slf4JLogger = plugin.getSLF4JLogger();
        Intrinsics.checkNotNullExpressionValue(slf4JLogger, "getSLF4JLogger(...)");
        return slf4JLogger;
    }
    
    @Provides
    @NotNull
    public final Economy economy(@NotNull final Server server) {
        Intrinsics.checkNotNullParameter(server, "server");
        final RegisteredServiceProvider registration = server.getServicesManager().getRegistration((Class)Economy.class);
        if (registration != null) {
            final Economy economy = (Economy)registration.getProvider();
            if (economy != null) {
                return economy;
            }
        }
        throw new IllegalStateException("Economy provider is not registered.");
    }
}
