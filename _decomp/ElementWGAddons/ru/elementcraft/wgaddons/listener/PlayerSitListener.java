// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import ru.elementcraft.wgaddons.configuration.Sit;
import net.kyori.adventure.text.ComponentLike;
import kotlin.text.StringsKt;
import java.util.Locale;
import java.util.Collection;
import dev.geco.gsit.api.GSitAPI;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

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
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/wgaddons/listener/PlayerSitListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "setup", "", "onPlayerExecuteCommand", "event", "Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        PlayerSitListener.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 PlayerSitListener.kt
                        ru/elementcraft/wgaddons/listener/PlayerSitListener
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,35:1
                        1755#2,3:36
                        *S KotlinDebug
                        *F
                        + 1 PlayerSitListener.kt
                        ru/elementcraft/wgaddons/listener/PlayerSitListener
                        *L
                        28#1:36,3
                        *E
                        """ })
public final class PlayerSitListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public PlayerSitListener(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.plugin = plugin;
        this.server = server;
        this.configurationProvider = configurationProvider;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public final void onPlayerExecuteCommand(@NotNull final PlayerCommandPreprocessEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (GSitAPI.isEntitySitting((LivingEntity)event.getPlayer())) {
            final Sit config = ((Configuration)this.configurationProvider.get()).getSit();
            final Iterable $this$any$iv = config.getBlockCommands();
            final int $i$f$any = 0;
            boolean b = false;
            Label_0155: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final String it = (String)element$iv;
                        final int n = 0;
                        final String message = event.getMessage();
                        Intrinsics.checkNotNullExpressionValue((Object)message, "getMessage(...)");
                        final String s = message;
                        final Locale default1 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue((Object)default1, "getDefault(...)");
                        final String lowerCase = s.toLowerCase(default1);
                        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
                        if (StringsKt.startsWith$default(lowerCase, it, false, 2, (Object)null)) {
                            b = true;
                            break Label_0155;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                event.setCancelled(true);
                event.getPlayer().sendMessage((ComponentLike)config.getCmdBlockMess());
            }
        }
    }
}
