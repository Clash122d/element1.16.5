// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common;

import java.util.Objects;
import org.bukkit.entity.Player;

class IndividualTextPacketGroupImpl
{
    static class IndividualTextPacketGroup1 implements IndividualTextPacketGroup
    {
        private final IndividualTextPacketGroupFactory packetFactory;
        private PacketGroup packet;
        private String lastPacketText;
        
        IndividualTextPacketGroup1(final IndividualTextPacketGroupFactory packetFactory) {
            this.packetFactory = packetFactory;
        }
        
        @Override
        public void sendTo(final Player player, final String text) {
            if (this.packet == null || !Objects.equals(this.lastPacketText, text)) {
                this.packet = this.packetFactory.createPacket(text);
                this.lastPacketText = text;
            }
            this.packet.sendTo(player);
        }
    }
    
    static class IndividualTextPacketGroup2 extends IndividualTextPacketGroup1 implements IndividualTextPacketGroup
    {
        private final PacketGroup packet1;
        
        IndividualTextPacketGroup2(final PacketGroup packet1, final IndividualTextPacketGroupFactory packet2Factory) {
            super(packet2Factory);
            this.packet1 = packet1;
        }
        
        @Override
        public void sendTo(final Player player, final String text) {
            this.packet1.sendTo(player);
            super.sendTo(player, text);
        }
    }
}
