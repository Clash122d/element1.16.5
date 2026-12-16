// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;

public class ForceStartCommand extends PKCommand
{
    public ForceStartCommand() {
        super("forcestart", "/bending forcestart <ability>", "force start an ability", new String[] { "forcestart", "fs" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 1, 1) || !this.isPlayer(sender)) {
            return;
        }
        final Player player = (Player)sender;
        final CoreAbility ability = CoreAbility.getAbility(args.get(0));
        if (ability == null) {
            sender.sendMessage("Ability " + (String)args.get(0) + " is not found!");
            return;
        }
        final Class<? extends CoreAbility> clazz = ability.getClass();
        try {
            final Constructor<?> constructor = clazz.getConstructor(Player.class);
            constructor.newInstance(player);
            sender.sendMessage("Ability " + (String)args.get(0) + " successfully started!");
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
            sender.sendMessage("Failed to start ability " + (String)args.get(0) + " : " + e.getMessage());
        }
    }
}
