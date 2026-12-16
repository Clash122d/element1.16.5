// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.editor;

import java.util.HashMap;
import java.util.Iterator;
import org.bukkit.event.HandlerList;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.Map;
import org.bukkit.event.Listener;

public abstract class Editor implements Listener
{
    private static final Map<UUID, Editor> EDITING;
    
    public abstract void begin();
    
    public abstract void end();
    
    private static void enter(final Player player, final Editor editor) {
        editor.begin();
        player.getServer().getPluginManager().registerEvents((Listener)editor, CitizensAPI.getPlugin());
        Editor.EDITING.put(player.getUniqueId(), editor);
    }
    
    public static void enterOrLeave(final Player player, final Editor editor) {
        if (editor == null) {
            return;
        }
        final Editor edit = Editor.EDITING.get(player.getUniqueId());
        if (edit == null) {
            enter(player, editor);
        }
        else if (edit.getClass() == editor.getClass()) {
            leave(player);
        }
        else {
            Messaging.sendErrorTr((CommandSender)player, "citizens.editors.already-in-editor", new Object[0]);
        }
    }
    
    public static boolean hasEditor(final Player player) {
        return Editor.EDITING.containsKey(player.getUniqueId());
    }
    
    public static void leave(final Player player) {
        if (!hasEditor(player)) {
            return;
        }
        final Editor editor = Editor.EDITING.remove(player.getUniqueId());
        HandlerList.unregisterAll((Listener)editor);
        editor.end();
    }
    
    public static void leaveAll() {
        for (final Map.Entry<UUID, Editor> entry : Editor.EDITING.entrySet()) {
            entry.getValue().end();
            HandlerList.unregisterAll((Listener)entry.getValue());
        }
        Editor.EDITING.clear();
    }
    
    static {
        EDITING = new HashMap<UUID, Editor>();
    }
}
