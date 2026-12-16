// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers;

import io.github.repooper.packetevents.utils.reflection.ClassUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class NMSPacket
{
    private final Object rawNMSPacket;
    private static AbstractCheck[] Vulcan_w;
    
    public NMSPacket(final Object rawNMSPacket) {
        this.rawNMSPacket = rawNMSPacket;
    }
    
    public Object Vulcan_y(final Object[] array) {
        return this.rawNMSPacket;
    }
    
    public String Vulcan_H(final Object[] array) {
        return ClassUtil.Vulcan_W(new Object[] { this.rawNMSPacket.getClass() });
    }
    
    public static void Vulcan_x(final AbstractCheck[] vulcan_w) {
        NMSPacket.Vulcan_w = vulcan_w;
    }
    
    public static AbstractCheck[] Vulcan_C() {
        return NMSPacket.Vulcan_w;
    }
    
    static {
        if (Vulcan_C() != null) {
            Vulcan_x(new AbstractCheck[4]);
        }
    }
}
