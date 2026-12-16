// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.paper;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitOnlyPlayerContextual;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.stafftime.paper.menu.MenuPage;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.stafftime.paper.menu.MenuManager;
import ru.elementcraft.stafftime.universal.session.GameSessionManager;
import org.bukkit.Server;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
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
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/stafftime/paper/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "PluginEntryPoint", "paper" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { (Module)new PaperModule((Plugin)this), (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new Main$createBootstrap.Main$createBootstrap$1(this) });
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00006
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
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
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                       \u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010	\u001a\u00020
                                                       X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/stafftime/paper/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "server", "Lorg/bukkit/Server;", "otCommand", "Lru/elementcraft/stafftime/paper/OtCommand;", "plugin", "Lorg/bukkit/plugin/Plugin;", "gameSessionManager", "Lru/elementcraft/stafftime/universal/session/GameSessionManager;", "menuManager", "Lru/elementcraft/stafftime/paper/menu/MenuManager;", "<init>", "(Lorg/bukkit/Server;Lru/elementcraft/stafftime/paper/OtCommand;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/stafftime/universal/session/GameSessionManager;Lru/elementcraft/stafftime/paper/menu/MenuManager;)V", "enable", "", "disable", "paper" })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final Server server;
        @NotNull
        private final OtCommand otCommand;
        @NotNull
        private final Plugin plugin;
        @NotNull
        private final GameSessionManager gameSessionManager;
        @NotNull
        private final MenuManager menuManager;
        
        @Inject
        public PluginEntryPoint(@NotNull final Server server, @NotNull final OtCommand otCommand, @NotNull final Plugin plugin, @NotNull final GameSessionManager gameSessionManager, @NotNull final MenuManager menuManager) {
            Intrinsics.checkNotNullParameter((Object)server, "server");
            Intrinsics.checkNotNullParameter((Object)otCommand, "otCommand");
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)gameSessionManager, "gameSessionManager");
            Intrinsics.checkNotNullParameter((Object)menuManager, "menuManager");
            this.server = server;
            this.otCommand = otCommand;
            this.plugin = plugin;
            this.gameSessionManager = gameSessionManager;
            this.menuManager = menuManager;
        }
        
        public void enable() {
            for (final MenuPage menuPage : MenuPage.getEntries()) {
                menuPage.setPlugin(this.plugin);
            }
            this.gameSessionManager.setup();
            this.menuManager.reload();
            LiteBukkitFactory.builder(this.server, "ElementStaffTime").commandInstance(new Object[] { this.otCommand }).contextualBind((Class)Player.class, (Contextual)new BukkitOnlyPlayerContextual((Object)"&c\u0422\u043e\u043b\u044c\u043a\u043e \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u043e\u0432")).register();
        }
        
        public void disable() {
        }
    }
}
