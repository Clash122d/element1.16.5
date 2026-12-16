// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import ru.cwcode.cwutils.server.PaperServerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;

public class MessagesUtils
{
    public static void send(final CommandSender sender, final Component message) {
        if (PaperServerUtils.isVersionBefore1_16_5()) {
            sender.sendMessage(LegacyComponentSerializer.legacySection().serialize(message));
            return;
        }
        sender.sendMessage(message);
    }
    
    public static void send(final CommandSender sender, final String message) {
        send(sender, LegacyComponentSerializer.legacySection().deserialize(message));
    }
}
