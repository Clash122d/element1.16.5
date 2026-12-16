// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.b;

import java.util.Iterator;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import dev.simplix.protocolize.api.player.ProtocolizePlayer;
import java.util.List;
import eu.nononitas.plhidepro.b.c;
import java.util.LinkedList;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import eu.nononitas.plhidepro.PlHidePro;
import com.velocitypowered.api.proxy.Player;
import dev.simplix.protocolize.api.listener.PacketSendEvent;
import dev.simplix.protocolize.api.listener.PacketReceiveEvent;
import dev.simplix.protocolize.api.Direction;
import com.velocitypowered.proxy.protocol.packet.TabCompleteResponse;
import dev.simplix.protocolize.api.listener.AbstractPacketListener;

public class e extends AbstractPacketListener<TabCompleteResponse>
{
    public e() {
        super((Class)TabCompleteResponse.class, Direction.UPSTREAM, 1);
    }
    
    public void packetReceive(final PacketReceiveEvent<TabCompleteResponse> packetReceiveEvent) {
    }
    
    public void packetSend(final PacketSendEvent<TabCompleteResponse> packetSendEvent) {
        final ProtocolizePlayer player = packetSendEvent.player();
        final Player player2 = (Player)player.handle();
        if (!PlHidePro.a().isRegistered(player2)) {
            packetSendEvent.cancelled(true);
            PlHideProVelocity.c().warn(String.format("Received a tabcompletion request from %s even though he is not registered. Aborting completion", player2.getUsername()));
            return;
        }
        final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player2);
        String substring = d.a.get(player.uniqueId());
        final List offers = ((TabCompleteResponse)packetSendEvent.packet()).getOffers();
        if (substring.startsWith("/")) {
            final LinkedList list = new LinkedList();
            final Iterator iterator = offers.iterator();
            while (iterator.hasNext()) {
                list.add(((TabCompleteResponse.Offer)iterator.next()).getText());
            }
            offers.clear();
            if (player2.getProtocolVersion().getProtocol() >= 393) {
                substring = substring.substring(1);
            }
            final c c = new c(plHidePlayer, substring, list);
            if (player2.getProtocolVersion().getProtocol() < 393) {
                c.a();
            }
            c.b();
            list.stream().distinct().forEach(s -> list2.add(new TabCompleteResponse.Offer(s)));
        }
        else {
            if (player2.getProtocolVersion().getProtocol() >= 393) {
                offers.clear();
                return;
            }
            offers.removeIf(offer -> offer.getText().startsWith("/"));
        }
    }
}
