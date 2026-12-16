// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common;

import org.bukkit.entity.Player;

class PacketGroupImpl
{
    static class PacketGroup2 implements PacketGroup
    {
        private final PacketGroup packet1;
        private final PacketGroup packet2;
        
        PacketGroup2(final PacketGroup packet1, final PacketGroup packet2) {
            this.packet1 = packet1;
            this.packet2 = packet2;
        }
        
        @Override
        public void sendTo(final Player player) {
            this.packet1.sendTo(player);
            this.packet2.sendTo(player);
        }
    }
    
    static class PacketGroup4 implements PacketGroup
    {
        private final PacketGroup packet1;
        private final PacketGroup packet2;
        private final PacketGroup packet3;
        private final PacketGroup packet4;
        
        PacketGroup4(final PacketGroup packet1, final PacketGroup packet2, final PacketGroup packet3, final PacketGroup packet4) {
            this.packet1 = packet1;
            this.packet2 = packet2;
            this.packet3 = packet3;
            this.packet4 = packet4;
        }
        
        @Override
        public void sendTo(final Player player) {
            this.packet1.sendTo(player);
            this.packet2.sendTo(player);
            this.packet3.sendTo(player);
            this.packet4.sendTo(player);
        }
    }
    
    static class PacketGroup5 implements PacketGroup
    {
        private final PacketGroup packet1;
        private final PacketGroup packet2;
        private final PacketGroup packet3;
        private final PacketGroup packet4;
        private final PacketGroup packet5;
        
        PacketGroup5(final PacketGroup packet1, final PacketGroup packet2, final PacketGroup packet3, final PacketGroup packet4, final PacketGroup packet5) {
            this.packet1 = packet1;
            this.packet2 = packet2;
            this.packet3 = packet3;
            this.packet4 = packet4;
            this.packet5 = packet5;
        }
        
        @Override
        public void sendTo(final Player player) {
            this.packet1.sendTo(player);
            this.packet2.sendTo(player);
            this.packet3.sendTo(player);
            this.packet4.sendTo(player);
            this.packet5.sendTo(player);
        }
    }
}
