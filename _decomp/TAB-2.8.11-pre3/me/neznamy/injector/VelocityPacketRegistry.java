// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.injector;

import java.util.function.Supplier;
import com.velocitypowered.proxy.protocol.packet.Team;
import com.velocitypowered.proxy.protocol.packet.ScoreboardScore;
import com.velocitypowered.proxy.protocol.packet.ScoreboardObjective;
import com.velocitypowered.proxy.protocol.packet.ScoreboardDisplay;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.StateRegistry;
import java.lang.reflect.Method;

public class VelocityPacketRegistry
{
    private Method map;
    
    public boolean registerPackets() {
        try {
            Method register = null;
            for (final Method m : StateRegistry.PacketRegistry.class.getDeclaredMethods()) {
                if (m.getName().equals("register")) {
                    register = m;
                }
            }
            register.setAccessible(true);
            (this.map = StateRegistry.class.getDeclaredMethod("map", Integer.TYPE, ProtocolVersion.class, Boolean.TYPE)).setAccessible(true);
            final Supplier<ScoreboardDisplay> display = ScoreboardDisplay::new;
            register.invoke(StateRegistry.PLAY.clientbound, ScoreboardDisplay.class, display, new StateRegistry.PacketMapping[] { this.map(61, ProtocolVersion.MINECRAFT_1_7_2, false), this.map(56, ProtocolVersion.MINECRAFT_1_9, false), this.map(58, ProtocolVersion.MINECRAFT_1_12, false), this.map(59, ProtocolVersion.MINECRAFT_1_12_1, false), this.map(62, ProtocolVersion.MINECRAFT_1_13, false), this.map(66, ProtocolVersion.MINECRAFT_1_14, false), this.map(67, ProtocolVersion.MINECRAFT_1_15, false) });
            final Supplier<ScoreboardObjective> objective = ScoreboardObjective::new;
            register.invoke(StateRegistry.PLAY.clientbound, ScoreboardObjective.class, objective, new StateRegistry.PacketMapping[] { this.map(59, ProtocolVersion.MINECRAFT_1_7_2, false), this.map(63, ProtocolVersion.MINECRAFT_1_9, false), this.map(65, ProtocolVersion.MINECRAFT_1_12, false), this.map(66, ProtocolVersion.MINECRAFT_1_12_1, false), this.map(69, ProtocolVersion.MINECRAFT_1_13, false), this.map(73, ProtocolVersion.MINECRAFT_1_14, false), this.map(74, ProtocolVersion.MINECRAFT_1_15, false) });
            final Supplier<ScoreboardScore> score = ScoreboardScore::new;
            register.invoke(StateRegistry.PLAY.clientbound, ScoreboardScore.class, score, new StateRegistry.PacketMapping[] { this.map(60, ProtocolVersion.MINECRAFT_1_7_2, false), this.map(66, ProtocolVersion.MINECRAFT_1_9, false), this.map(68, ProtocolVersion.MINECRAFT_1_12, false), this.map(69, ProtocolVersion.MINECRAFT_1_12_1, false), this.map(72, ProtocolVersion.MINECRAFT_1_13, false), this.map(76, ProtocolVersion.MINECRAFT_1_14, false), this.map(77, ProtocolVersion.MINECRAFT_1_15, false) });
            final Supplier<Team> team = Team::new;
            register.invoke(StateRegistry.PLAY.clientbound, Team.class, team, new StateRegistry.PacketMapping[] { this.map(62, ProtocolVersion.MINECRAFT_1_7_2, false), this.map(65, ProtocolVersion.MINECRAFT_1_9, false), this.map(67, ProtocolVersion.MINECRAFT_1_12, false), this.map(68, ProtocolVersion.MINECRAFT_1_12_1, false), this.map(71, ProtocolVersion.MINECRAFT_1_13, false), this.map(75, ProtocolVersion.MINECRAFT_1_14, false), this.map(76, ProtocolVersion.MINECRAFT_1_15, false) });
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    private StateRegistry.PacketMapping map(final int id, final ProtocolVersion version, final boolean encodeOnly) throws Exception {
        return (StateRegistry.PacketMapping)this.map.invoke(null, id, version, encodeOnly);
    }
}
