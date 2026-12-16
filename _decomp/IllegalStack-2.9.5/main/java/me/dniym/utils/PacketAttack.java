// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import org.apache.logging.log4j.LogManager;
import main.java.me.dniym.listeners.fListener;
import com.comphenix.protocol.events.PacketEvent;
import java.util.Iterator;
import java.util.HashMap;
import java.util.UUID;
import java.util.HashSet;
import org.apache.logging.log4j.Logger;

public class PacketAttack
{
    private static final Logger LOGGER;
    private static final HashSet<PacketAttack> attacks;
    private final UUID playerid;
    private final HashMap<String, Integer> pAttack;
    
    public PacketAttack(final UUID uniqueId) {
        this.pAttack = new HashMap<String, Integer>();
        this.playerid = uniqueId;
        PacketAttack.attacks.add(this);
    }
    
    public static PacketAttack findPlayer(final UUID uniqueId) {
        for (final PacketAttack pa : PacketAttack.attacks) {
            if (pa.playerid.equals(uniqueId)) {
                return pa;
            }
        }
        return new PacketAttack(uniqueId);
    }
    
    public boolean addAttempt(final Object packetEvent, final String attackType) {
        if (!this.pAttack.containsKey(attackType)) {
            this.pAttack.put(attackType, 0);
        }
        this.pAttack.put(attackType, this.pAttack.get(attackType) + 1);
        int maxAttempts = 250;
        if (attackType.equalsIgnoreCase("WINDOW_INVALID_CLICK")) {
            maxAttempts = 5;
        }
        if (attackType.equalsIgnoreCase("WINDOW_CLICK_SPAM")) {
            maxAttempts = 80;
        }
        return this.shouldCancelPacket(packetEvent, maxAttempts, attackType);
    }
    
    public boolean shouldCancelPacket(final Object packetEvent, final int maxAttempts, final String attackType) {
        if (packetEvent instanceof PacketEvent) {
            final PacketEvent event = (PacketEvent)packetEvent;
            if (!event.isCancelled()) {
                final int size = event.getPacket().getBytes().toString().length();
                if (size > 2700) {
                    fListener.getLog().append2("Player sent a packet too large for the server to handle!  Probably a packet attack!");
                    event.getPlayer().kickPlayer("Invalid Packet Detected (packet too large)");
                    return true;
                }
                if (maxAttempts > 0 && this.pAttack.get(attackType) >= maxAttempts) {
                    PacketAttack.LOGGER.info("Player sent too many bad packets of type: {} kicking them.", (Object)attackType);
                    event.getPlayer().kickPlayer("Too many bad packets detected! " + attackType);
                    return true;
                }
            }
        }
        return false;
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + PacketAttack.class.getSimpleName());
        attacks = new HashSet<PacketAttack>();
    }
}
