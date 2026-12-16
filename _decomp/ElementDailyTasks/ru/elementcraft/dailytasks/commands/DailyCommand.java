// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.commands;

import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.service.MenuService;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;

@Singleton
@Route(name = "daily")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006
                                                   """ }, d2 = { "Lru/elementcraft/dailytasks/commands/DailyCommand;", "", "menuService", "Lru/elementcraft/dailytasks/service/MenuService;", "<init>", "(Lru/elementcraft/dailytasks/service/MenuService;)V", "execute", "", "player", "Lorg/bukkit/entity/Player;", "element-daily-tasks" })
public final class DailyCommand
{
    @NotNull
    private final MenuService menuService;
    
    @Inject
    public DailyCommand(@NotNull final MenuService menuService) {
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        this.menuService = menuService;
    }
    
    @Execute
    public final void execute(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.menuService.open(player);
    }
}
