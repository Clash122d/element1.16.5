// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import java.util.function.Consumer;

interface Viewers<T extends Viewer>
{
    void forEach(final Consumer<? super T> p0);
    
    default void sendPackets(final PacketGroup packetGroup) {
        this.forEach(viewer -> viewer.sendPackets(packetGroup));
    }
}
