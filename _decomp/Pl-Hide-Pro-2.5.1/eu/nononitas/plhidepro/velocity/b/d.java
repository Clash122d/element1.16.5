// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.b;

import dev.simplix.protocolize.api.listener.PacketSendEvent;
import dev.simplix.protocolize.api.listener.PacketReceiveEvent;
import dev.simplix.protocolize.api.Direction;
import java.util.UUID;
import java.util.HashMap;
import com.velocitypowered.proxy.protocol.packet.TabCompleteRequest;
import dev.simplix.protocolize.api.listener.AbstractPacketListener;

public class d extends AbstractPacketListener<TabCompleteRequest>
{
    public static final HashMap<UUID, String> a;
    
    public d() {
        super((Class)TabCompleteRequest.class, Direction.UPSTREAM, 1);
    }
    
    public void packetReceive(final PacketReceiveEvent<TabCompleteRequest> packetReceiveEvent) {
        d.a.put(packetReceiveEvent.player().uniqueId(), ((TabCompleteRequest)packetReceiveEvent.packet()).getCommand());
    }
    
    public void packetSend(final PacketSendEvent<TabCompleteRequest> packetSendEvent) {
    }
    
    static {
        a = new HashMap<UUID, String>();
    }
}
