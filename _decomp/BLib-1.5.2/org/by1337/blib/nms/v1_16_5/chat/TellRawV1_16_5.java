// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.chat;

import com.google.gson.JsonParseException;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.TellRaw;

public class TellRawV1_16_5 implements TellRaw
{
    @Override
    public void tell(final String raw, final Player player) throws JsonParseException {
        final IChatBaseComponent iChatBaseComponent = (IChatBaseComponent)IChatBaseComponent.ChatSerializer.a(raw);
        ((CraftPlayer)player).getHandle().sendMessage(iChatBaseComponent, player.getUniqueId());
    }
}
