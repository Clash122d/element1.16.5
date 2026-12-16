// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;
import java.util.Collections;
import java.util.Collection;

public class PacketPlayOutScoreboardTeam extends UniversalPacketPlayOut
{
    public String name;
    public String playerPrefix;
    public String playerSuffix;
    public String nametagVisibility;
    public String collisionRule;
    public EnumChatFormat color;
    public Collection<String> players;
    public int method;
    public int options;
    
    private PacketPlayOutScoreboardTeam(final int method, final String name) {
        this.players = (Collection<String>)Collections.emptyList();
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Team name cannot be null/empty");
        }
        this.method = method;
        this.name = name;
    }
    
    public PacketPlayOutScoreboardTeam(final String team, final String prefix, final String suffix, final String visibility, final String collision, final Collection<String> players, final int options) {
        this(0, team);
        this.playerPrefix = prefix;
        this.playerSuffix = suffix;
        this.nametagVisibility = visibility;
        this.collisionRule = collision;
        this.players = players;
        this.options = options;
    }
    
    public PacketPlayOutScoreboardTeam(final String team) {
        this(1, team);
    }
    
    public PacketPlayOutScoreboardTeam(final String team, final String prefix, final String suffix, final String visibility, final String collision, final int options) {
        this(2, team);
        this.playerPrefix = prefix;
        this.playerSuffix = suffix;
        this.nametagVisibility = visibility;
        this.collisionRule = collision;
        this.options = options;
    }
    
    public PacketPlayOutScoreboardTeam(final String team, final Collection<String> players, final boolean add) {
        this(add ? 3 : 4, team);
        this.players = players;
    }
    
    public PacketPlayOutScoreboardTeam setTeamOptions(final int options) {
        this.options = options;
        return this;
    }
    
    public PacketPlayOutScoreboardTeam setColor(final EnumChatFormat color) {
        this.color = color;
        return this;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutScoreboardTeam{name=" + this.name + ",playerPrefix=" + this.playerPrefix + ",playerSuffix=" + this.playerSuffix + ",nametagVisibility=" + this.nametagVisibility + ",collisionRule=" + this.collisionRule + ",color=" + this.color + ",players=" + this.players + ",method=" + this.method + ",options=" + this.options + "}";
    }
}
