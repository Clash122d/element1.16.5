// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.entity.Player;

public class CheckRegexFilter
{
    public static boolean Check(final Player player, final MyCommand command, final String EventGetMessage, final String PlayerTypedCommand) {
        if ((Main.USE_GLOBAL_REGEX_FILTER || command.getExtraFieldsString().containsKey("regex_pattern")) && EventGetMessage.length() > 1) {
            String toCheck = EventGetMessage.replace(PlayerTypedCommand, "");
            if (toCheck.startsWith(" ")) {
                toCheck = toCheck.replaceFirst(" ", "");
            }
            String Regex_Pattern = Main.REGEX_SAFE_PATTERN;
            if (command.getExtraFieldsString().containsKey("regex_pattern")) {
                Regex_Pattern = command.getExtraFieldsString().get("regex_pattern");
            }
            if (toCheck.length() >= 1 && !toCheck.matches(Regex_Pattern)) {
                if (command.getExtraFieldsString().containsKey("regex_error_message")) {
                    final String error_message = ReplaceVariables.Replace(player, command.getExtraFieldsString().get("regex_error_message"), EventGetMessage, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    player.sendMessage(error_message);
                }
                else {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.CHARACTERS_NOT_ALLOWED);
                }
                return false;
            }
        }
        return true;
    }
}
