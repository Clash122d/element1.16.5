// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.network;

import io.netty.util.concurrent.GenericFutureListener;
import net.minecraft.network.protocol.Packet;
import java.io.IOException;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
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
    
    public void a(final Packet packet, final GenericFutureListener genericfuturelistener) {
    }
}
