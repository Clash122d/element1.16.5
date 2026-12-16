// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.paper;

import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.stafftime.paper.menu.MenuPage;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.stafftime.paper.menu.MenuManager;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.stafftime.universal.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "ot")
@Permission({ "stafftime.ot" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020
                                                   2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/stafftime/paper/OtCommand;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/stafftime/universal/Configuration;", "menuManager", "Lru/elementcraft/stafftime/paper/menu/MenuManager;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/stafftime/paper/menu/MenuManager;)V", "onCommand", "", "player", "Lorg/bukkit/entity/Player;", "reload", "commandSender", "Lorg/bukkit/command/CommandSender;", "openGui", "paper" })
public final class OtCommand
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final MenuManager menuManager;
    
    @Inject
    public OtCommand(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final MenuManager menuManager) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menuManager, "menuManager");
        this.configurationProvider = configurationProvider;
        this.menuManager = menuManager;
    }
    
    @Execute
    public final void onCommand(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.openGui(player);
    }
    
    @Execute(route = "reload")
    public final void reload(@NotNull final CommandSender commandSender) {
        Intrinsics.checkNotNullParameter((Object)commandSender, "commandSender");
        this.configurationProvider.reload();
        this.menuManager.reload();
        commandSender.sendMessage("\u0412\u0430\u0448\u0435 \u0432\u0435\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e, \u0432\u0430\u0448\u0435 \u0436\u0435\u043b\u0430\u043d\u0438\u0435 \u0438\u0441\u043f\u043e\u043b\u043d\u0435\u043d\u043e! \u041d\u0430\u0434\u0435\u0435\u043c\u0441\u044f, \u0432\u0430\u043c \u043f\u043e\u043d\u0440\u0430\u0432\u0438\u0442\u0441\u044f \u0440\u0435\u0437\u0443\u043b\u044c\u0442\u0430\u0442.");
    }
    
    private final void openGui(final Player player) {
        Menu.open((PluginPage)MenuPage.MAIM, player);
    }
}
