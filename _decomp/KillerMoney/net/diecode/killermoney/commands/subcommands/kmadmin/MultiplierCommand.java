// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.commands.subcommands.kmadmin;

import net.diecode.killermoney.Utils;
import net.diecode.killermoney.functions.MultiplierHandler;
import org.bukkit.event.Event;
import net.diecode.killermoney.events.KMGlobalMultiplierChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import net.diecode.killermoney.enums.SenderType;
import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.enums.KMPermission;
import net.diecode.killermoney.enums.KMCommandType;
import java.util.ArrayList;
import net.diecode.killermoney.objects.KMSubCommand;

public class MultiplierCommand extends KMSubCommand
{
    public MultiplierCommand(final String command) {
        super(new ArrayList<KMCommandType>() {
            {
                this.add(KMCommandType.KM_ADMIN);
            }
        }, command);
        this.permission = KMPermission.ADMIN;
        this.minArgs = 1;
        this.usage = LanguageManager.cGet(LanguageString.COMMANDS_KMADMIN_COMMAND_MULTIPLIER_USAGE, new Object[0]);
        this.senderType = SenderType.ANYONE;
    }
    
    @Override
    public void run(final CommandSender cs, final String[] args) {
        final String subCommand = args[0];
        if (subCommand.equalsIgnoreCase("set")) {
            if (args.length == 3) {
                try {
                    final double multiplier = Double.valueOf(args[1]);
                    final int minute = Integer.valueOf(args[2]);
                    if (multiplier < 1.0) {
                        LanguageManager.send(cs, LanguageString.MULTIPLIER_THE_MULTIPLIER_MUST_BE_GREATER_THAN_ZERO, new Object[0]);
                        return;
                    }
                    if (minute <= 0) {
                        LanguageManager.send(cs, LanguageString.MULTIPLIER_THE_MINUTE_MUST_BE_GREATER_THAN_ZERO, new Object[0]);
                        return;
                    }
                    Bukkit.getPluginManager().callEvent((Event)new KMGlobalMultiplierChangeEvent(multiplier, minute, cs));
                }
                catch (final NumberFormatException e) {
                    LanguageManager.send(cs, LanguageString.MULTIPLIER_INVALID_VALUE, new Object[0]);
                }
            }
            else {
                LanguageManager.send(cs, LanguageString.COMMANDS_KMADMIN_COMMAND_MULTIPLIER_SET_USAGE, new Object[0]);
            }
            return;
        }
        if (subCommand.equalsIgnoreCase("get")) {
            if (MultiplierHandler.getTimer() != null) {
                LanguageManager.send(cs, LanguageString.MULTIPLIER_GET_CURRENT_MULTIPLIER, MultiplierHandler.getGlobalMultiplier(), Utils.getRemainingTimeHumanFormat(MultiplierHandler.getMinuteLeft()));
            }
            else {
                LanguageManager.send(cs, LanguageString.MULTIPLIER_THERE_IS_NOT_CUSTOM_MULTIPLIER_SET, new Object[0]);
            }
            return;
        }
        if (subCommand.equalsIgnoreCase("cancel")) {
            if (MultiplierHandler.getTimer() != null) {
                Bukkit.getPluginManager().callEvent((Event)new KMGlobalMultiplierChangeEvent(1.0, 0, cs));
            }
            else {
                cs.sendMessage(LanguageManager.cGet(LanguageString.MULTIPLIER_THERE_IS_NOT_CUSTOM_MULTIPLIER_SET, new Object[0]));
            }
        }
    }
}
