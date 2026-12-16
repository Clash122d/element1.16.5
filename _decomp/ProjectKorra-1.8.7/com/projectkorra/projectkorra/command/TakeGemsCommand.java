// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.List;
import org.bukkit.command.CommandSender;

public class TakeGemsCommand extends PKCommand
{
    public TakeGemsCommand() {
        super("takegems", "/bending takegems [player] [gems]", "Take the players ability gems", new String[] { "takegems" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 2)) {
            return;
        }
        if (args.size() == 2) {
            final String playerName = args.get(0);
            final int gems = Integer.parseInt(args.get(1));
            ProjectKorra.getGemUpgradeService().takeGems(playerName, gems).thenAccept(isTaken -> {
                if (isTaken) {
                    sender.sendMessage("\u0413\u0435\u043c\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043f\u0438\u0441\u0430\u043d\u044b");
                }
                else {
                    sender.sendMessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043f\u0438\u0441\u0430\u0442\u044c \u0433\u0435\u043c\u044b");
                }
            });
        }
        else {
            this.help(sender, false);
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (!args.isEmpty() || !sender.hasPermission("bending.command." + this.getName())) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        for (final Player player : Bukkit.getOnlinePlayers()) {
            l.add(player.getName());
        }
        return l;
    }
}
