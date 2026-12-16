// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Optional;
import java.util.Iterator;
import lonelibs.net.kyori.adventure.text.Component;
import com.comphenix.protocol.events.PacketContainer;
import dev.lone.LoneLibs.chat.Comp;
import com.comphenix.protocol.wrappers.EnumWrappers$ChatType;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class hA extends PacketAdapter
{
    final /* synthetic */ hx CR;
    
    hA(final hx cr, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.CR = cr;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (packetEvent.getPacket().getChatTypes().read(0) == EnumWrappers$ChatType.GAME_INFO) {
            return;
        }
        if (iY.Gj) {
            this.c(packetEvent);
        }
        else if (iY.Gi) {
            this.f(packetEvent);
        }
        else if (iY.Gh) {
            this.e(packetEvent);
        }
        else {
            this.d(packetEvent);
        }
    }
    
    private void c(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        final Object read = packet.getModifier().read(4);
        Component component;
        if (read == null) {
            final String f = jf.jQ().f(packet.getModifier().read(3));
            if (!hL.bF(f) && !hH.bF(f)) {
                return;
            }
            component = Comp.text(f);
        }
        else {
            component = Comp.nmsToComponent(read);
        }
        packet.getModifier().write(4, Comp.componentToNms(hH.a(hL.g(component), hF.De, hF.Df)));
    }
    
    private void d(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        final int f = iP.f(packet);
        final PacketContainer packetContainer = (PacketContainer)this.CR.eQ.getIfPresent((Object)f);
        if (packetContainer != null) {
            iP.b(packetContainer, packet);
            return;
        }
        for (final hD hd : this.CR.CL) {
            if (packet.getModifier().read(0) != null) {
                hd.CS.call(packetEvent);
            }
            else {
                hd.CT.call(packetEvent);
            }
        }
        this.CR.eQ.put((Object)f, (Object)packet);
    }
    
    @Deprecated
    private void e(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        final Optional optionRead = packet.getModifier().optionRead(0);
        if (optionRead.isPresent()) {
            final Optional e = jf.jQ().e(optionRead.get());
            if (e.isPresent()) {
                packet.getModifier().write(0, jf.jQ().a(optionRead.get(), hH.a(hL.g(Comp.nmsToComponent(e.get())), hF.De, hF.Df)));
            }
        }
    }
    
    @Deprecated
    private void f(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        final Object read = packet.getModifier().read(4);
        Component component;
        if (read == null) {
            component = Comp.text(jf.jQ().f(packet.getModifier().read(3)));
        }
        else {
            component = Comp.nmsToComponent(read);
        }
        packet.getModifier().write(4, Comp.componentToNms(hH.a(hL.g(component), hF.De, hF.Df)));
    }
}
