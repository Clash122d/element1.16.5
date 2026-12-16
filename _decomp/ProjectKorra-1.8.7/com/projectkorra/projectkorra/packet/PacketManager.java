// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.packet;

import data.BAuthMessengers;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import java.util.function.BiConsumer;
import packet.BAuthMessengersPacket;
import ru.cwcode.tkach.ipmc.paper.IPMC;

public class PacketManager
{
    public PacketManager() {
        IPMC.packetManager().registerOutgoingPacket((Class)BAuthMessengersPacket.class);
        IPMC.packetManager().registerIncomingPacket((Class)BAuthMessengersPacket.class, (BiConsumer)this::handleBAuthMessengersPacket);
    }
    
    private void handleBAuthMessengersPacket(final Player player, final BAuthMessengersPacket bAuthMessengersPacket) {
        ProjectKorra.getMessengersService().handleResponse(player, (BAuthMessengers)bAuthMessengersPacket.getObject());
    }
}
