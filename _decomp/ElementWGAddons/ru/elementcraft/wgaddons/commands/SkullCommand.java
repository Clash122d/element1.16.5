// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.commands;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.util.MojangUtil;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.bukkit.Material;
import net.kyori.adventure.text.Component;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "skull")
@Permission({ "ElementWGAddons.command.skull" })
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
                                                   """ }, d2 = { "Lru/elementcraft/wgaddons/commands/SkullCommand;", "", "<init>", "()V", "onCommand", "", "player", "Lorg/bukkit/entity/Player;", "nickname", "", "element-wg-addons" })
public final class SkullCommand
{
    @Inject
    public SkullCommand() {
    }
    
    @Async
    @Execute
    public final void onCommand(@NotNull final Player player, @Arg @NotNull final String nickname) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)nickname, "nickname");
        final TextComponent text = Component.text("\u0413\u043e\u043b\u043e\u0432\u0430 " + nickname);
        Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
        final ItemStack item = new ItemConfiguration(Material.PLAYER_HEAD, 0, new ComponentWrapper((Component)text), (List)null, (Set)null, (Map)null, MojangUtil.Companion.fetchTextureValue(nickname), (Short)null, (Map)null, 442, (DefaultConstructorMarker)null).toItem();
        ExtensionsKt.runSync(SkullCommand::onCommand$lambda$0);
    }
    
    private static final HashMap onCommand$lambda$0(final Player $player, final ItemStack $item) {
        return $player.getInventory().addItem(new ItemStack[] { $item });
    }
}
