// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.commands;

import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.abilitieshud.BindingGui;
import org.bukkit.entity.Player;
import ru.elementcraft.abilitieshud.AbilitiesHud;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "bmenu")
public class BMenuCommand
{
    @Execute
    public void open(final CommandSender sender, @Arg final String section) {
        if (!AbilitiesHud.getSettings().getBindings().containsKey(section)) {
            return;
        }
        if (sender instanceof final Player player) {
            new BindingGui(player, section).open();
        }
    }
}
