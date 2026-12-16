// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.network;

import net.minecraft.network.PacketSendListener;
import net.minecraft.network.protocol.Packet;
import java.io.IOException;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import net.minecraft.network.protocol.EnumProtocolDirection;
import net.minecraft.network.NetworkManager;

public class EmptyNetworkManager extends NetworkManager
{
    public EmptyNetworkManager(final EnumProtocolDirection flag) throws IOException {
        super(flag);
        NMSImpl.initNetworkManager(this);
    }
    
    public boolean h() {
        return true;
    }
    
    public void a(final Packet packet, final PacketSendListener genericfuturelistener) {
    }
}
