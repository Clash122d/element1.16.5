// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.managers;

import org.bukkit.command.CommandSender;
import net.diecode.killermoney.configs.LangConfig;
import net.diecode.killermoney.enums.LanguageString;

public class LanguageManager
{
    public static String cGet(final LanguageString l1, final Object... args) {
        String s = LangConfig.getStrings().get(l1);
        if (s != null) {
            for (int i = 0; i < args.length; ++i) {
                final String holder = "{" + i;
                s = s.replace(holder, String.valueOf(args[i]));
            }
            return s;
        }
        return l1.name();
    }
    
    public static void send(final CommandSender sender, final LanguageString l1, final Object... args) {
        sender.sendMessage(cGet(l1, args));
    }
}
