// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.CMILib;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.UUID;
import java.util.HashMap;

public class ChatEditorManager
{
    static HashMap<UUID, ChatMessageEdit> map;
    public static final String questionMarkReplacer = "<>-<>";
    
    public static void add(final ChatMessageEdit rmc) {
        ChatEditorManager.map.put(rmc.getUuid(), rmc);
    }
    
    public static void delete(final ChatMessageEdit rmc) {
        ChatEditorManager.map.remove(rmc.getUuid());
    }
    
    public static boolean perform(final CommandSender sender, final String message) {
        final UUID uuid = (sender instanceof Player) ? ((Player)sender).getUniqueId() : CMILib.getInstance().getServerUUID();
        final ChatMessageEdit rmc = ChatEditorManager.map.get(uuid);
        if (rmc == null) {
            return false;
        }
        if (rmc.isCheckForCancel() && CMIChatColor.stripColor(message).equalsIgnoreCase(rmc.getCancelVariable())) {
            remove(uuid);
            rmc.onCancel();
            return true;
        }
        rmc.run(message);
        if (!rmc.isKeep()) {
            remove(uuid);
        }
        return true;
    }
    
    public static void remove(final UUID uuid) {
        final ChatMessageEdit rmc = ChatEditorManager.map.remove(uuid);
        if (rmc != null) {
            rmc.onDisable();
        }
    }
    
    static {
        ChatEditorManager.map = new HashMap<UUID, ChatMessageEdit>();
    }
}
