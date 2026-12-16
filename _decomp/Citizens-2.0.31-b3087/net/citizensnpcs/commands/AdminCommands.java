// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands;

import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.util.StringHelper;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.command.CommandContext;
import java.util.WeakHashMap;
import org.bukkit.command.CommandSender;
import java.util.Map;
import net.citizensnpcs.Citizens;
import net.citizensnpcs.api.command.Requirements;

@Requirements
public class AdminCommands
{
    private final Citizens plugin;
    private final Map<CommandSender, Long> reloadTimeouts;
    
    public AdminCommands(final Citizens plugin) {
        this.reloadTimeouts = new WeakHashMap<CommandSender, Long>();
        this.plugin = plugin;
    }
    
    @Command(aliases = { "citizens" }, desc = "Show basic plugin information", max = 0, permission = "citizens.admin")
    public void citizens(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        Messaging.send(sender, StringHelper.wrapHeader("<green>Citizens v" + this.plugin.getDescription().getVersion()));
        Messaging.send(sender, "     <yellow>-- <green>Author: fullwall");
        Messaging.send(sender, "     <yellow>-- <green><click:open_url:" + this.plugin.getDescription().getWebsite() + "><hover:show_text:Citizens website including wiki><u>Website</hover></click> <click:open_url:https://discord.gg/Q6pZGSR><hover:show_text:Citizens Support Discord><u>Support</hover></click>");
    }
    
    @Command(aliases = { "citizens" }, usage = "reload", desc = "Load Citizens fresh from disk, without saving first", modifiers = { "reload", "load" }, min = 1, max = 1, permission = "citizens.admin")
    public void reload(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        if (Settings.Setting.WARN_ON_RELOAD.asBoolean()) {
            final Long timeout = this.reloadTimeouts.get(sender);
            if (timeout == null || System.currentTimeMillis() > timeout) {
                Messaging.sendErrorTr(sender, "citizens.notifications.reload-warning", new Object[0]);
                this.reloadTimeouts.put(sender, System.currentTimeMillis() + 5000L);
                return;
            }
        }
        Messaging.sendTr(sender, "citizens.notifications.reloading", new Object[0]);
        try {
            this.plugin.reload();
            Messaging.sendTr(sender, "citizens.notifications.reloaded", new Object[0]);
        }
        catch (final NPCLoadException ex) {
            ex.printStackTrace();
            throw new CommandException("citizens.notifications.error-reloading");
        }
    }
    
    @Command(aliases = { "citizens" }, usage = "save (-a)", desc = "Save NPCs", help = "citizens.commands.citizens.save.help", modifiers = { "save" }, min = 1, max = 1, flags = "a", permission = "citizens.admin")
    public void save(final CommandContext args, final CommandSender sender, final NPC npc) {
        Messaging.sendTr(sender, "citizens.notifications.saving", new Object[0]);
        this.plugin.storeNPCs(args.hasFlag('a'));
        Messaging.sendTr(sender, "citizens.notifications.saved", new Object[0]);
    }
}
