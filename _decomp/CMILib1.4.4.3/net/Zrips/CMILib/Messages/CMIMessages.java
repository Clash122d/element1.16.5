// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Messages;

import java.util.Arrays;
import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.Set;
import net.Zrips.CMILib.Permissions.CMILPerm;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.CMILibConfig;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.Locale.LC;
import java.util.List;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Container.CMICommandSender;
import org.bukkit.entity.Player;

public class CMIMessages
{
    public static void info(final Class<?> c, final Player player, final String path, final Object... variables) {
        info(c.getSimpleName(), player, path, variables);
    }
    
    public static void info(final Object c, final Player player, final String path, final Object... variables) {
        info(c.getClass().getSimpleName(), player, path, variables);
    }
    
    public static void info(final Object thi, final CMICommandSender sender, final String path, final Object... variables) {
        info(thi.getClass().getSimpleName(), sender, path, variables);
    }
    
    public static void info(final String c, final CMICommandSender sender, final String path, final Object... variables) {
        if (sender != null) {
            final String msg = CMILib.getInstance().getLM().getMessage("command." + c + ".info." + path, variables);
            if (!msg.isEmpty()) {
                sendMessage(sender, msg, false);
            }
        }
    }
    
    public static void info(final String c, final Player player, final String path, final Object... variables) {
        if (player != null) {
            final String msg = CMILib.getInstance().getLM().getMessage("command." + c + ".info." + path, variables);
            if (!msg.isEmpty()) {
                sendMessage(player, msg, false);
            }
        }
    }
    
    public static String getIM(final Class<?> c, final String path, final Object... variables) {
        return getIM(c.getSimpleName(), path, variables);
    }
    
    public static String getIM(final Object c, final String path, final Object... variables) {
        return getIM(c.getClass().getSimpleName(), path, variables);
    }
    
    public static String getIM(final String cmd, final String path, final Object... variables) {
        return CMILib.getInstance().getLM().getMessage("command." + cmd + ".info." + path, variables);
    }
    
    public static List<String> getIML(final String cmd, final String path, final Object... variables) {
        return CMILib.getInstance().getLM().getMessageList("command." + cmd + ".info." + path, variables);
    }
    
    public static List<String> getIML(final Object c, final String path, final Object... variables) {
        return getIML(c.getClass().getSimpleName(), path, variables);
    }
    
    public static void sendMessage(Object sender, final LC lc, final Object... variables) {
        if (sender == null) {
            return;
        }
        String msg = getMsg(lc, variables);
        if (msg == null || msg.isEmpty()) {
            return;
        }
        msg = CMILib.getInstance().getLM().filterNewLine(msg);
        final CMIMultiMessage multi = new CMIMultiMessage(msg);
        multi.setUpdateSnd(true);
        if (sender instanceof CMICommandSender) {
            sender = ((CMICommandSender)sender).getSender();
        }
        if (sender instanceof Player) {
            multi.show((CommandSender)sender);
            return;
        }
        if (msg == null) {
            return;
        }
        ((CommandSender)sender).sendMessage(msg);
    }
    
    public static void sendMessage(final Object sender, final String msg) {
        sendMessage(sender, msg, true);
    }
    
    public static void sendMessage(final Object sender, final String msg, final boolean updateSnd) {
        sendMessage(sender, msg, updateSnd, true);
    }
    
    public static void sendMessage(final Object sender, final String msg, final boolean updateSnd, final boolean translateColors) {
        sendMessage(sender, msg, updateSnd, translateColors, true);
    }
    
    public static void sendMessage(Object sender, String msg, final boolean updateSnd, final boolean translateColors, final boolean translatePlaceholders) {
        if (sender == null) {
            return;
        }
        if (msg == null || msg.isEmpty()) {
            return;
        }
        msg = CMILib.getInstance().getLM().filterNewLine(msg);
        CMIMultiMessage multi = new CMIMultiMessage(msg);
        multi.setTranslateColors(translateColors);
        multi.setUpdateSnd(updateSnd);
        multi.setTranslatePlaceholders(translatePlaceholders);
        if (sender instanceof CMICommandSender) {
            sender = ((CMICommandSender)sender).getSender();
        }
        if (sender instanceof Player) {
            multi.show((CommandSender)sender);
        }
        else {
            if (CMILibConfig.monochromeConsole) {
                msg = CMIChatColor.stripColor(msg);
            }
            multi = new CMIMultiMessage(msg);
            multi.setTranslateColors(translateColors);
            multi.setUpdateSnd(updateSnd);
            multi.setTranslatePlaceholders(translatePlaceholders);
            multi.show((CommandSender)sender);
        }
    }
    
    public static int broadcastMessage(final String msg) {
        return broadcastMessage(null, msg, false, null, null);
    }
    
    public static int broadcastMessage(final CommandSender sender, final String msg) {
        return broadcastMessage(sender, msg, true, null, null);
    }
    
    public static int broadcastMessage(final CommandSender sender, final CMILPerm perm, final String msg) {
        return broadcastMessage(sender, msg, true, perm, null);
    }
    
    public static int broadcastMessage(final CommandSender sender, final String msg, final boolean showForsender) {
        return broadcastMessage(sender, msg, showForsender, null, null);
    }
    
    public static int broadcastMessage(final CommandSender sender, final String msg, final boolean showForsender, final Set<Player> ignorePlayers) {
        return broadcastMessage(sender, msg, showForsender, null, ignorePlayers);
    }
    
    public static int broadcastMessage(final CommandSender sender, String msg, final boolean showForsender, final CMILPerm perm, final Set<Player> ignorePlayers) {
        if (msg == null || msg.isEmpty()) {
            return 0;
        }
        msg = CMIChatColor.translate(msg);
        int i = 0;
        msg = CMILib.getInstance().getLM().filterNewLine(msg);
        for (final Player one : Bukkit.getOnlinePlayers()) {
            if (sender != null && sender.getName().equals(one.getName()) && !showForsender) {
                continue;
            }
            if (ignorePlayers != null && ignorePlayers.contains(one)) {
                continue;
            }
            if ((perm == null || !perm.hasPermission((CommandSender)one)) && perm != null) {
                continue;
            }
            ++i;
            final CMIMultiMessage multi = new CMIMultiMessage(msg);
            multi.show((CommandSender)one);
        }
        return ++i;
    }
    
    public static void consoleMessage(final String message) {
        if (message == null || message.isEmpty()) {
            return;
        }
        Bukkit.getConsoleSender().sendMessage(CMIChatColor.translate(message));
    }
    
    public static void sendMessage(final CommandSender sender, final String message) {
        sendMessage(sender, message, true, true, true);
    }
    
    public static String getMsg(LC lc, Object... variables) {
        LC f = null;
        if (variables.length > 0 && variables[0] instanceof LC) {
            f = lc;
            lc = (LC)variables[0];
            variables = Arrays.copyOfRange(variables, 1, variables.length);
        }
        boolean list = false;
        if (lc == null) {
            return "";
        }
        if (f == null) {
            list = CMILib.getInstance().getLM().isList(lc.getPt());
            if (!list) {
                return CMILib.getInstance().getLM().getMessage(lc.getPt(), variables);
            }
            final List<String> ls = CMILib.getInstance().getLM().getMessageList(lc.getPt(), variables);
            final StringBuilder msg = new StringBuilder();
            for (int i = 0; i < ls.size(); ++i) {
                msg.append(ls.get(i));
                if (i < ls.size()) {
                    msg.append("\n");
                }
            }
            return msg.toString();
        }
        else {
            list = CMILib.getInstance().getLM().isList(f.getPt());
            if (!list) {
                return CMILib.getInstance().getLM().getMessage(f.getPt(), new Object[0]) + CMILib.getInstance().getLM().getMessage(lc.getPt(), variables);
            }
            final List<String> ls = CMILib.getInstance().getLM().getMessageList(f.getPt(), variables);
            final StringBuilder msg = new StringBuilder();
            for (int i = 0; i < ls.size(); ++i) {
                msg.append(ls.get(i));
                if (i < ls.size()) {
                    msg.append("\n");
                }
            }
            return CMILib.getInstance().getPlaceholderAPIManager().updatePlaceHolders(msg.toString());
        }
    }
}
