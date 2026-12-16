// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands;

import net.citizensnpcs.trait.text.Text;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.trait.waypoint.Waypoints;
import net.citizensnpcs.editor.EquipmentEditor;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.editor.Editor;
import net.citizensnpcs.editor.CopierEditor;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.command.Requirements;

@Requirements(selected = true, ownership = true)
public class EditorCommands
{
    @Command(aliases = { "npc" }, usage = "copier", desc = "Toggle the NPC copier", modifiers = { "copier" }, min = 1, max = 1, permission = "citizens.npc.edit.copier")
    public void copier(final CommandContext args, final Player player, final NPC npc) {
        Editor.enterOrLeave(player, new CopierEditor(player, npc));
    }
    
    @Command(aliases = { "npc" }, usage = "equip", desc = "Toggle the equipment editor", modifiers = { "equip" }, min = 1, max = 1, permission = "citizens.npc.edit.equip")
    public void equip(final CommandContext args, final Player player, final NPC npc) throws CommandException {
        if (!npc.isSpawned()) {
            throw new CommandException("NPC must be spawned");
        }
        Editor.enterOrLeave(player, new EquipmentEditor(player, npc));
    }
    
    @Command(aliases = { "npc" }, usage = "path", desc = "Toggle the waypoint editor", modifiers = { "path" }, min = 1, flags = "*", permission = "citizens.npc.edit.path")
    @Requirements(selected = true, ownership = true)
    public void path(final CommandContext args, final Player player, final NPC npc) {
        final Editor editor = npc.getOrAddTrait(Waypoints.class).getEditor((CommandSender)player, args);
        if (editor == null) {
            return;
        }
        if (player.isConversing() && args.argsLength() > 1) {
            player.acceptConversationInput(args.getJoinedStrings(1));
            return;
        }
        Editor.enterOrLeave(player, editor);
    }
    
    @Command(aliases = { "npc" }, usage = "text", desc = "Toggle the text editor", modifiers = { "text" }, min = 1, permission = "citizens.npc.edit.text")
    public void text(final CommandContext args, final Player player, final NPC npc) {
        if (player.isConversing() && Editor.hasEditor(player) && args.argsLength() > 1) {
            player.acceptConversationInput(args.getJoinedStrings(1));
            return;
        }
        Editor.enterOrLeave(player, npc.getOrAddTrait(Text.class).getEditor(player));
    }
}
