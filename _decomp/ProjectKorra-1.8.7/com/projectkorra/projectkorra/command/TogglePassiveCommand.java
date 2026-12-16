// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;

public class TogglePassiveCommand extends PKCommand
{
    public TogglePassiveCommand() {
        super("togglepassive", "/bending togglepassive <passive>", "\u041f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0438\u0442\u044c \u0443\u043a\u0430\u0437\u0430\u043d\u043d\u0443\u044e \u043f\u0430\u0441\u0441\u0438\u0432\u043d\u0443\u044e \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c", new String[] { "togglepassive", "tp" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.correctLength(sender, args.size(), 0, 1)) {
            return;
        }
        if (args.size() != 1) {
            this.help(sender, false);
            return;
        }
        if (!(sender instanceof Player)) {
            this.help(sender, false);
            return;
        }
        final Player player = (Player)sender;
        final String abilityName = args.get(0);
        final CoreAbility coreAbility = CoreAbility.getAbility(abilityName);
        if (coreAbility == null) {
            sender.sendMessage("§c\u0423\u043a\u0430\u0437\u0430\u043d\u043d\u0430\u044f \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c '" + abilityName + "' \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!");
            return;
        }
        if (!(coreAbility instanceof PassiveAbility)) {
            sender.sendMessage("§c\u0423\u043a\u0430\u0437\u0430\u043d\u043d\u0430\u044f \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c '" + coreAbility.getName() + "' \u043d\u0435 \u044f\u0432\u043b\u044f\u0435\u0442\u0441\u044f \u043f\u0430\u0441\u0441\u0438\u0432\u043d\u043e\u0439!");
            return;
        }
        final Element element = coreAbility.getElement();
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bendingPlayer == null) {
            return;
        }
        if (!bendingPlayer.hasElement(element)) {
            sender.sendMessage("§c\u0423 \u0432\u0430\u0441 \u043d\u0435\u0442 \u0441\u0442\u0438\u0445\u0438\u0438 " + element.getName() + " \u0434\u043b\u044f \u043f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u044f \u044d\u0442\u043e\u0439 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438!");
            return;
        }
        final boolean newValue = bendingPlayer.togglePassiveAbility(coreAbility.getClass());
        sender.sendMessage(String.valueOf(element.getColor()) + "\u041f\u0430\u0441\u0441\u0438\u0432\u043d\u0430\u044f \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c " + coreAbility.getName() + (newValue ? " §a\u0432\u043a\u043b\u044e\u0447\u0435\u043d\u0430" : " §c\u043e\u0442\u043a\u043b\u044e\u0447\u0435\u043d\u0430"));
    }
}
