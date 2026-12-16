// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.commands;

import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.abilitieshud.utils.KorraUtils;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.command.PKCommand;

public class GetItemCommand extends PKCommand
{
    public GetItemCommand() {
        super("getitem", "/bending getabilityitem [Ability]", "\u041f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438", new String[] { "getitem", "geti" });
    }
    
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 1)) {
            return;
        }
        if (sender instanceof final Player player) {
            if (args.size() == 1) {
                final String abilityName = args.get(0);
                final CoreAbility ability = CoreAbility.getAbility(abilityName);
                if (ability == null) {
                    player.sendMessage("\u0410\u0431\u0438\u043b\u043a\u0430 " + abilityName + " \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!");
                    return;
                }
                if (ability instanceof PassiveAbility) {
                    player.sendMessage("\u041f\u0430\u0441\u0441\u0438\u0432\u043d\u044b\u0435 \u0430\u0431\u0438\u043b\u043a\u0438 \u043d\u0435\u043b\u044c\u0437\u044f \u0432\u044b\u0434\u0430\u0442\u044c!");
                    return;
                }
                if (!KorraUtils.checkAbilityPermission(player, ability)) {
                    return;
                }
                KorraUtils.giveAbilityToPlayer(player, ability);
            }
            else {
                this.help(sender, false);
            }
        }
    }
    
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
