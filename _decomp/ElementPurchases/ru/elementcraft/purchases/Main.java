// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.purchases;

import java.util.Set;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.purchases.service.EpCommandService;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
                                                   \u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006	""" }, d2 = { "Lru/elementcraft/purchases/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "API", "Companion", "element-purchases" })
public final class Main extends PaperPlugin
{
    @NotNull
    public static final Companion Companion;
    public static API api;
    
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this), (Module)new Main$createBootstrap.Main$createBootstrap$1(this) });
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000 
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020	H\u0016J\b\u0010
                                                       \u001a\u00020	H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/purchases/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "epCommandService", "Lru/elementcraft/purchases/service/EpCommandService;", "api", "Lru/elementcraft/purchases/Main$API;", "<init>", "(Lru/elementcraft/purchases/service/EpCommandService;Lru/elementcraft/purchases/Main$API;)V", "enable", "", "disable", "element-purchases" })
    public static final class PluginEntryPoint implements EntryPoint
    {
        @NotNull
        private final EpCommandService epCommandService;
        @NotNull
        private final API api;
        
        @Inject
        public PluginEntryPoint(@NotNull final EpCommandService epCommandService, @NotNull final API api) {
            Intrinsics.checkNotNullParameter((Object)epCommandService, "epCommandService");
            Intrinsics.checkNotNullParameter((Object)api, "api");
            this.epCommandService = epCommandService;
            this.api = api;
        }
        
        public void enable() {
            Main.Companion.setApi(this.api);
            this.epCommandService.setup();
        }
        
        public void disable() {
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000 
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010"
                                                       \u0002\u0010\u000e
                                                       \u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006
                                                       """ }, d2 = { "Lru/elementcraft/purchases/Main$API;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/purchases/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "getAllItems", "", "", "element-purchases" })
    public static final class API
    {
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        
        @Inject
        public API(@NotNull final ConfigurationProvider<Configuration> configurationProvider) {
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            this.configurationProvider = configurationProvider;
        }
        
        @NotNull
        public final Set<String> getAllItems() {
            return ((Configuration)this.configurationProvider.get()).getItems();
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
                                                       """ }, d2 = { "Lru/elementcraft/purchases/Main$Companion;", "", "<init>", "()V", "api", "Lru/elementcraft/purchases/Main$API;", "getApi", "()Lru/elementcraft/purchases/Main$API;", "setApi", "(Lru/elementcraft/purchases/Main$API;)V", "element-purchases" })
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
