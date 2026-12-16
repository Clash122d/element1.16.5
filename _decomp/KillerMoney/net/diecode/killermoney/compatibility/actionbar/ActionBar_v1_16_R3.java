// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.compatibility.actionbar;

import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutChat;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.ChatMessageType;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import net.diecode.killermoney.interfaces.IActionBar;

public class ActionBar_v1_16_R3 implements IActionBar
{
    @Override
    public void sendActionBarMessage(final Player player, final String message) {
        final CraftPlayer p = (CraftPlayer)player;
        final IChatBaseComponent cbc = (IChatBaseComponent)IChatBaseComponent.ChatSerializer.a("{\"text\": \"" + message + "\"}");
        final PacketPlayOutChat ppoc = new PacketPlayOutChat(cbc, ChatMessageType.GAME_INFO, UUID.randomUUID());
        p.getHandle().playerConnection.sendPacket((Packet)ppoc);
    }
}
