// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event;

import javax.annotation.Nonnull;
import com.comphenix.protocol.PacketType;
import java.util.Set;

public interface ProtocolSubscription extends Subscription
{
    @Nonnull
    Set<PacketType> getPackets();
}
