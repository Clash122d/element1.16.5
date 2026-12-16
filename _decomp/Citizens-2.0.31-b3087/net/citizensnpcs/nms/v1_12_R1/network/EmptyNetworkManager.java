// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.network;

import net.minecraft.server.v1_12_R1.Packet;
import java.io.IOException;
import net.citizensnpcs.nms.v1_12_R1.util.NMSImpl;
import net.minecraft.server.v1_12_R1.EnumProtocolDirection;
import net.minecraft.server.v1_12_R1.NetworkManager;

public class EmptyNetworkManager extends NetworkManager
{
    public EmptyNetworkManager(final EnumProtocolDirection flag) throws IOException {
        super(flag);
        NMSImpl.initNetworkManager(this);
    }
    
    public boolean isConnected() {
        return true;
    }
    
    public void sendPacket(final Packet packet) {
    }
}
