// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Permissions;

import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.permissions.PermissionAttachmentInfo;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.command.ConsoleCommandSender;
import net.Zrips.CMILib.Locale.Snd;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.CMILibConfig;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Container.CMICommandSender;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.commands.CommandsHandler;
import net.Zrips.CMILib.Messages.CMIMessages;
import java.util.UUID;
import java.util.HashMap;

public enum CMILPerm
{
    command_$1_others("Allows to perform command on another player", new String[] { "commandName" }), 
    command_$1_others_$2("Allows to perform command on another player", new String[] { "commandName", "extra" }), 
    command("Gives access to base usage of commands"), 
    permisiononerror("Allows to see missing permission on error message"), 
    command_$1("", Boolean.valueOf(false));
    
    private Boolean show;
    private String desc;
    private String[] wars;
    private static HashMap<UUID, HashMap<String, PermissionInfo>> cache;
    
    private CMILPerm(final String desc, final Boolean show) {
        this.show = true;
        this.desc = desc;
        this.show = show;
    }
    
    private CMILPerm(final String desc) {
        this.show = true;
        this.desc = desc;
    }
    
    private CMILPerm(final String desc, final String[] wars) {
        this.show = true;
        this.desc = desc;
        this.wars = wars;
    }
    
    public String getDesc() {
        return this.desc;
    }
    
    public void setDesc(final String desc) {
        this.desc = desc;
    }
    
    public String getPermissionForShow() {
        return this.getPermissionForShow(false);
    }
    
    public String getPermissionForShow(final boolean cmd) {
        if (this.getWars() == null) {
            return this.getPermission("");
        }
        final String[] w = new String[this.getWars().length];
        for (int i = 0; i < this.getWars().length; ++i) {
            w[i] = CMIMessages.getIM("checkperm", "variableColor", new Object[0]) + "[" + this.getWars()[i] + "]" + (cmd ? CMIMessages.getIM("checkperm", "cmdPermissionColor", new Object[0]) : CMIMessages.getIM("checkperm", "permissionColor", new Object[0]));
        }
        return this.getPermission(w);
    }
    
    public String getPermission() {
        return this.getPermission("");
    }
    
    public String getPermission(final String... extra) {
        String perm = this.name().replace("_", ".");
        int i = 0;
        for (final String one : extra) {
            ++i;
            if (one != null) {
                perm = perm.replace("$" + i, one.toLowerCase());
            }
        }
        perm = perm.replace("$star", "*");
        return CommandsHandler.getLabel() + "." + perm;
    }
    
    public boolean hasPermission(final CommandSender sender) {
        return this.hasPermission(sender, false, new String[0]);
    }
    
    public boolean hasPermission(final CommandSender sender, final Integer... extra) {
        final String[] ex = new String[extra.length];
        for (int i = 0; i < extra.length; ++i) {
            ex[i] = String.valueOf(extra[i]);
        }
        return this.hasPermission(sender, false, ex);
    }
    
    public boolean hasPermission(final CommandSender sender, final String... extra) {
        return this.hasPermission(sender, false, true, (Long)null, extra);
    }
    
    public boolean hasPermission(final CMICommandSender cmisender, final boolean b, final long l) {
        return this.hasPermission(cmisender.getSender(), b, true, l, new String[0]);
    }
    
    public boolean hasPermission(final CommandSender sender, final Long delay, final String... extra) {
        return this.hasPermission(sender, false, true, delay, extra);
    }
    
    public boolean hasPermission(final CommandSender sender, final boolean inform, final String... extra) {
        return this.hasPermission(sender, inform, true, (Long)null, extra);
    }
    
    public boolean hasPermission(final CommandSender sender, final boolean inform, final boolean informConsole, final String... extra) {
        return this.hasPermission(sender, inform, informConsole, (Long)null, extra);
    }
    
    public boolean hasPermission(final CommandSender sender, final boolean inform, final Long delayInMiliSeconds) {
        return this.hasPermission(sender, inform, true, delayInMiliSeconds, new String[0]);
    }
    
    public boolean hasPermission(final CMICommandSender sender, final boolean inform, final boolean informConsole, final Long delay, final String... extra) {
        return !sender.isPlayer() || this.hasPermission((CommandSender)sender.getPlayer(), inform, informConsole, delay, extra);
    }
    
    public boolean hasPermission(final CommandSender sender, final boolean inform, final boolean informConsole, final Long delay, final String... extra) {
        if (sender == null) {
            return false;
        }
        if (!(sender instanceof Player)) {
            return true;
        }
        final String perm = this.getPermission(extra);
        final Player player = (Player)sender;
        final PermissionInfo info = this.getFromCache(player, perm);
        boolean has = false;
        if (info != null && info.getDelay() + info.getLastChecked() > System.currentTimeMillis()) {
            has = info.isEnabled();
        }
        else {
            has = sender.hasPermission(perm);
            this.addToCache(player, perm, has, (delay == null) ? 200L : delay);
        }
        if (!has && inform) {
            final boolean showPerm = CMILibConfig.permisionOnError || CMILPerm.permisiononerror.hasPermission(sender);
            final RawMessage rm = new RawMessage();
            rm.add(CMIMessages.getMsg(LC.info_NoPermission, new Object[0]), showPerm ? perm : null);
            rm.show(sender);
            informConsole(sender, perm, informConsole);
        }
        return has;
    }
    
    private static void informConsole(final CommandSender sender, final String permission, final boolean informConsole) {
        if (informConsole && CMILibConfig.isPermisionInConsole) {
            final ConsoleCommandSender console = Bukkit.getServer().getConsoleSender();
            final Snd snd = new Snd().setSender(console).setTarget(sender);
            CMIMessages.sendMessage(console, CMIMessages.getMsg(LC.info_NoPlayerPermission, snd, "[permission]", permission), false);
        }
    }
    
    public boolean hasSetPermission(final CommandSender sender, final String... extra) {
        return this.hasSetPermission(sender, false, extra);
    }
    
    public boolean hasSetPermission(final CommandSender sender, final boolean inform, final String... extra) {
        return hasSetPermission(sender, this.getPermission(extra), inform);
    }
    
    public static boolean hasSetPermission(final CommandSender sender, final String perm, final boolean inform) {
        final boolean has = isSetPermission(sender, perm);
        if (!has && inform) {
            final boolean showPerm = CMILibConfig.permisionOnError || CMILPerm.permisiononerror.hasPermission(sender);
            final RawMessage rm = new RawMessage();
            rm.add(CMIMessages.getMsg(LC.info_NoPermission, new Object[0]), showPerm ? perm : null);
            rm.show(sender);
            informConsole(sender, perm, true);
        }
        return has;
    }
    
    public String[] getWars() {
        return this.wars;
    }
    
    public void setWars(final String[] wars) {
        this.wars = wars;
    }
    
    public Boolean getShow() {
        return this.show;
    }
    
    public void setShow(final Boolean show) {
        this.show = show;
    }
    
    public static boolean hasPermission(final CommandSender sender, final String permision, final Boolean output) {
        return hasPermission(sender, permision, output, true);
    }
    
    public static boolean hasPermission(final CommandSender sender, final String permision, final Boolean output, final boolean informConsole) {
        if (!(sender instanceof Player)) {
            return true;
        }
        final Player player = (Player)sender;
        if (player.hasPermission(permision)) {
            return true;
        }
        if (output) {
            final boolean showPerm = CMILibConfig.permisionOnError || CMILPerm.permisiononerror.hasPermission(sender);
            final RawMessage rm = new RawMessage();
            rm.addText(CMIMessages.getMsg(LC.info_NoPermission, new Object[0])).addHover(showPerm ? permision : null);
            rm.show(sender);
            informConsole(sender, permision, informConsole);
        }
        return false;
    }
    
    public void removeFromCache(final Player player) {
        CMILPerm.cache.remove(player.getUniqueId());
    }
    
    public PermissionInfo getFromCache(final Player player, final String perm) {
        final HashMap<String, PermissionInfo> old = CMILPerm.cache.get(player.getUniqueId());
        if (old == null) {
            return null;
        }
        final PermissionInfo info = old.get(perm);
        if (info == null) {
            return null;
        }
        return info;
    }
    
    public PermissionInfo addToCache(final Player player, final String perm, final boolean has, final Long delayInMiliseconds) {
        HashMap<String, PermissionInfo> old = CMILPerm.cache.get(player.getUniqueId());
        if (old == null) {
            old = new HashMap<String, PermissionInfo>();
        }
        final PermissionInfo info = new PermissionInfo(perm, delayInMiliseconds);
        info.setLastChecked(System.currentTimeMillis());
        info.setEnabled(has);
        old.put(perm, info);
        CMILPerm.cache.put(player.getUniqueId(), old);
        return info;
    }
    
    public PermissionInfo getPermissionInfo(final Player player, final String perm, final Long delayInMiliseconds) {
        return this.getPermissionInfo(player, perm, false, delayInMiliseconds);
    }
    
    public PermissionInfo getPermissionInfo(final Player player, final CMILPerm perm) {
        return this.getPermissionInfo(player, perm, 1000L);
    }
    
    public PermissionInfo getPermissionInfo(final Player player, final CMILPerm perm, final Long delayInMiliseconds) {
        String permission = perm.getPermission(" ");
        if (permission.endsWith(" ")) {
            permission = permission.replace(" ", "");
        }
        if (permission.endsWith(".")) {
            permission = permission.substring(0, permission.length() - 1);
        }
        return this.getPermissionInfo(player, permission, false, delayInMiliseconds);
    }
    
    @Deprecated
    public PermissionInfo getPermissionInfo(final Player player, final String perm) {
        return this.getPermissionInfo(player, perm, false, 1000L);
    }
    
    public PermissionInfo getPermissionInfo(final Player player, final String perm, final boolean force) {
        return this.getPermissionInfo(player, perm, force, 1000L);
    }
    
    public PermissionInfo getPermissionInfo(final Player player, String perm, final boolean force, final Long delay) {
        perm = perm.toLowerCase();
        if (!perm.endsWith(".")) {
            perm += ".";
        }
        if (player == null) {
            return new PermissionInfo(perm, delay);
        }
        HashMap<String, PermissionInfo> c = CMILPerm.cache.get(player.getUniqueId());
        if (c == null) {
            c = new HashMap<String, PermissionInfo>();
        }
        PermissionInfo p = c.get(perm);
        if (p == null) {
            p = new PermissionInfo(perm, delay);
        }
        if (delay != null) {
            p.setDelay(delay);
        }
        final String pref = perm.contains(".") ? perm.split("\\.")[0] : perm;
        if (force || p.isTimeToRecalculate()) {
            final HashMap<String, Boolean> all = getAll(player, pref);
            Double max = null;
            Double min = null;
            for (final Map.Entry<String, Boolean> uno : all.entrySet()) {
                if (!uno.getValue()) {
                    continue;
                }
                if (!uno.getKey().startsWith(perm)) {
                    continue;
                }
                final String value = uno.getKey().replace(perm, "");
                p.addValue(value);
                try {
                    final double t = Double.parseDouble(value);
                    if (max == null || t > max) {
                        max = t;
                    }
                    if (min != null && t >= min) {
                        continue;
                    }
                    min = t;
                }
                catch (final Exception ex) {}
            }
            p.setMaxValue(max);
            p.setMinValue(min);
        }
        p.setLastChecked(System.currentTimeMillis());
        c.put(perm, p);
        CMILPerm.cache.put(player.getUniqueId(), c);
        return p;
    }
    
    private static HashMap<String, Boolean> getAll(final Player player, String pref) {
        pref = (pref.endsWith(".") ? pref : (pref + "."));
        final HashMap<String, Boolean> mine = new HashMap<String, Boolean>();
        for (final PermissionAttachmentInfo permission : player.getEffectivePermissions()) {
            if (permission.getPermission().startsWith(pref)) {
                mine.put(permission.getPermission(), permission.getValue());
            }
        }
        return mine;
    }
    
    public static PermissionAttachmentInfo getSetPermission(final CommandSender sender, final String perm) {
        if (sender instanceof Player) {
            for (final PermissionAttachmentInfo permission : ((Player)sender).getEffectivePermissions()) {
                if (permission.getPermission().equalsIgnoreCase(perm)) {
                    return permission;
                }
            }
        }
        return null;
    }
    
    public static boolean isSetPermission(final CommandSender sender, final String perm) {
        return !(sender instanceof Player) || isSetPermission((Player)sender, perm);
    }
    
    public static boolean isSetPermission(final Player player, final String perm) {
        return player.hasPermission(new Permission(perm, PermissionDefault.FALSE));
    }
    
    static {
        CMILPerm.cache = new HashMap<UUID, HashMap<String, PermissionInfo>>();
    }
}
