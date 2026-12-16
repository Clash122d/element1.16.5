// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.commands;

import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.command.CommandSender;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.litecommands.argument.joiner.Joiner;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "cc", aliases = { ".", "clanchat" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020	H\u0007¨\u0006
                                                   """ }, d2 = { "Lru/elementcraft/clans/commands/ClanChatCommand;", "", "<init>", "()V", "execute", "", "player", "Lorg/bukkit/entity/Player;", "text", "", "element-clans" })
public final class ClanChatCommand
{
    @Inject
    public ClanChatCommand() {
    }
    
    @Execute
    public final void execute(@NotNull final Player player, @Joiner @NotNull final String text) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)text, "text");
        ExtensionsKt.dispatchCommand((CommandSender)player, "c chat " + text);
    }
}
