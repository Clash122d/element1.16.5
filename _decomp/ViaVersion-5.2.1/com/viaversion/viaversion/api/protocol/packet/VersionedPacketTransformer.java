// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.packet;

import java.util.function.Consumer;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.InformativeException;

public interface VersionedPacketTransformer<C extends ClientboundPacketType, S extends ServerboundPacketType>
{
    boolean send(final PacketWrapper p0) throws InformativeException;
    
    boolean send(final UserConnection p0, final C p1, final Consumer<PacketWrapper> p2) throws InformativeException;
    
    boolean send(final UserConnection p0, final S p1, final Consumer<PacketWrapper> p2) throws InformativeException;
    
    boolean scheduleSend(final PacketWrapper p0) throws InformativeException;
    
    boolean scheduleSend(final UserConnection p0, final C p1, final Consumer<PacketWrapper> p2) throws InformativeException;
    
    boolean scheduleSend(final UserConnection p0, final S p1, final Consumer<PacketWrapper> p2) throws InformativeException;
    
    PacketWrapper transform(final PacketWrapper p0) throws InformativeException;
    
    PacketWrapper transform(final UserConnection p0, final C p1, final Consumer<PacketWrapper> p2) throws InformativeException;
    
    PacketWrapper transform(final UserConnection p0, final S p1, final Consumer<PacketWrapper> p2) throws InformativeException;
}
