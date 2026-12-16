// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.V1_20_6.chat;

import com.google.gson.JsonParseException;
import net.minecraft.network.chat.Component;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.util.CraftChatMessage;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.TellRaw;

public class TellRawV1_20_6 implements TellRaw
{
    @Override
    public void tell(final String raw, final Player player) throws JsonParseException {
        final Component component = CraftChatMessage.fromJSON(raw);
        ((CraftPlayer)player).getHandle().sendSystemMessage(component);
    }
}
