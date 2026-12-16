// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_18_2.chat;

import com.google.gson.JsonParseException;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.TellRaw;

public class TellRawV1_18_2 implements TellRaw
{
    @Override
    public void tell(final String raw, final Player player) throws JsonParseException {
        final IChatBaseComponent component = (IChatBaseComponent)IChatBaseComponent.ChatSerializer.a(raw);
        ((CraftPlayer)player).getHandle().a(component, player.getUniqueId());
    }
}
