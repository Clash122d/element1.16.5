// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.network;

import io.netty.util.concurrent.GenericFutureListener;
import net.minecraft.server.v1_16_R3.Packet;
import java.io.IOException;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.EnumProtocolDirection;
import net.minecraft.server.v1_16_R3.NetworkManager;

public class EmptyNetworkManager extends NetworkManager
{
    public EmptyNetworkManager(final EnumProtocolDirection flag) throws IOException {
        super(flag);
        NMSImpl.initNetworkManager(this);
    }
    
    public boolean isConnected() {
        return true;
    }
    
    public void sendPacket(final Packet packet, final GenericFutureListener genericfuturelistener) {
    }
}
