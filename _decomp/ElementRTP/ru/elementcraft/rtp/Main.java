// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp;

import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.rtp.commands.RtpCommand;
import ru.elementcraft.commons.paper.command.CommandRegistrar;
import ru.elementcraft.rtp.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.CommonsPaperAssistedInjectModule;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.PaperPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0014
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006	""" }, d2 = { "Lru/elementcraft/rtp/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "API", "Companion", "element-rtp" })
public final class Main extends PaperPlugin
{
    @NotNull
    public static final Companion Companion;
    public static API api;
    
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this), (Module)new CommonsPaperAssistedInjectModule() }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1() }) });
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00004
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                       \u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010
                                                       \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/rtp/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/rtp/configuration/Configuration;", "commandRegistrar", "Lru/elementcraft/commons/paper/command/CommandRegistrar;", "rtpCommand", "Lru/elementcraft/rtp/commands/RtpCommand;", "api", "Lru/elementcraft/rtp/Main$API;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/paper/command/CommandRegistrar;Lru/elementcraft/rtp/commands/RtpCommand;Lru/elementcraft/rtp/Main$API;)V", "enable", "", "disable", "element-rtp" })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final CommandRegistrar commandRegistrar;
        @NotNull
        private final RtpCommand rtpCommand;
        @NotNull
        private final API api;
        
        @Inject
        public PluginEntryPoint(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final CommandRegistrar commandRegistrar, @NotNull final RtpCommand rtpCommand, @NotNull final API api) {
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)commandRegistrar, "commandRegistrar");
            Intrinsics.checkNotNullParameter((Object)rtpCommand, "rtpCommand");
            Intrinsics.checkNotNullParameter((Object)api, "api");
            this.configurationProvider = configurationProvider;
            this.commandRegistrar = commandRegistrar;
            this.rtpCommand = rtpCommand;
            this.api = api;
        }
        
        public void enable() {
            Main.Companion.setApi(this.api);
            this.configurationProvider.get();
            this.commandRegistrar.builder().commandInstance(new Object[] { this.rtpCommand }).register();
        }
        
        public void disable() {
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001e
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/rtp/Main$API;", "", "rtpCommand", "Lru/elementcraft/rtp/commands/RtpCommand;", "<init>", "(Lru/elementcraft/rtp/commands/RtpCommand;)V", "hasPendingTeleport", "", "playerUUID", "Ljava/util/UUID;", "element-rtp" })
    public static final class API
    {
        @NotNull
        private final RtpCommand rtpCommand;
        
        @Inject
        public API(@NotNull final RtpCommand rtpCommand) {
            Intrinsics.checkNotNullParameter((Object)rtpCommand, "rtpCommand");
            this.rtpCommand = rtpCommand;
        }
        
        public final boolean hasPendingTeleport(@NotNull final UUID playerUUID) {
            Intrinsics.checkNotNullParameter((Object)playerUUID, "playerUUID");
            return this.rtpCommand.hasPendingTeleport(playerUUID);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0014
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010	¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/rtp/Main$Companion;", "", "<init>", "()V", "api", "Lru/elementcraft/rtp/Main$API;", "getApi", "()Lru/elementcraft/rtp/Main$API;", "setApi", "(Lru/elementcraft/rtp/Main$API;)V", "element-rtp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final API getApi() {
            final API api = Main.api;
            if (api != null) {
                return api;
            }
            Intrinsics.throwUninitializedPropertyAccessException("api");
            return null;
        }
        
        public final void setApi(@NotNull final API <set-?>) {
            Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
            Main.api = <set-?>;
        }
    }
}
