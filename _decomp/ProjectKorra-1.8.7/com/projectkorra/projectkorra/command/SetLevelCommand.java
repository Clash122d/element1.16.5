// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;

public class SetLevelCommand extends PKCommand
{
    public SetLevelCommand() {
        super("setlevel", "/bending setLevel [Ability] [level]", "Set the players ability level", new String[] { "setlevel" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 2)) {
            return;
        }
        if (sender instanceof final Player player) {
            if (args.size() == 2) {
                final String abilityName = args.get(0);
                final CoreAbility ability = CoreAbility.getAbility(abilityName);
                if (ability == null) {
                    player.sendMessage("\u0410\u0431\u0438\u043b\u043a\u0430 " + abilityName + " \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!");
                    return;
                }
                if (!(ability instanceof Upgradeable)) {
                    player.sendMessage("\u042d\u0442\u0430 \u0430\u0431\u0438\u043b\u043a\u0430 \u043d\u0435 \u043f\u0440\u043e\u043a\u0430\u0447\u0438\u0432\u0430\u0435\u0442\u0441\u044f");
                    return;
                }
                final int level = Integer.parseInt(args.get(1));
                final int newLevel = ProjectKorra.getSkillUpgradeService().trySetLevel(player, ability, level);
                if (newLevel < 0) {
                    player.sendMessage("\u0410\u0431\u0438\u043b\u043a\u0435 %s \u043d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c \u0443\u0440\u043e\u0432\u0435\u043d\u044c %s".formatted(ability.getName(), level));
                }
                else if (newLevel == 0) {
                    player.sendMessage("\u0410\u0431\u0438\u043b\u043a\u0435 %s \u043e\u0447\u0438\u0449\u0435\u043d \u0443\u0440\u043e\u0432\u0435\u043d\u044c".formatted(ability.getName()));
                }
                else {
                    player.sendMessage("\u0410\u0431\u0438\u043b\u043a\u0435 %s \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d \u0443\u0440\u043e\u0432\u0435\u043d\u044c %s".formatted(ability.getName(), level));
                }
            }
            else {
                this.help(sender, false);
            }
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (!args.isEmpty() || !sender.hasPermission("bending.command." + this.getName())) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        for (final CoreAbility ability : CoreAbility.getAbilities()) {
            if (!(ability instanceof PassiveAbility)) {
                if (!ability.isEnabled()) {
                    continue;
                }
                l.add(ability.getName());
            }
        }
        return l;
    }
}
