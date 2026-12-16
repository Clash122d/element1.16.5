// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.api.bossbar.BarStyle;
import me.neznamy.tab.api.bossbar.BarColor;
import java.util.UUID;

public class PacketPlayOutBoss extends UniversalPacketPlayOut
{
    public UUID id;
    public Action operation;
    public String name;
    public float pct;
    public BarColor color;
    public BarStyle overlay;
    public boolean darkenScreen;
    public boolean playMusic;
    public boolean createWorldFog;
    
    public PacketPlayOutBoss(final UUID id, final String name, final float pct, final BarColor color, final BarStyle overlay, final boolean darkenScreen, final boolean playMusic, final boolean createWorldFog) {
        this.operation = Action.ADD;
        this.id = id;
        this.name = name;
        this.pct = pct;
        this.color = color;
        this.overlay = overlay;
        this.darkenScreen = darkenScreen;
        this.playMusic = playMusic;
        this.createWorldFog = createWorldFog;
    }
    
    public PacketPlayOutBoss(final UUID id, final String name, final float pct, final BarColor color, final BarStyle overlay) {
        this.operation = Action.ADD;
        this.id = id;
        this.name = name;
        this.pct = pct;
        this.color = color;
        this.overlay = overlay;
    }
    
    public PacketPlayOutBoss(final UUID id) {
        this.operation = Action.REMOVE;
        this.id = id;
    }
    
    public PacketPlayOutBoss(final UUID id, final float pct) {
        this.operation = Action.UPDATE_PCT;
        this.id = id;
        this.pct = pct;
    }
    
    public PacketPlayOutBoss(final UUID id, final String name) {
        this.operation = Action.UPDATE_NAME;
        this.id = id;
        this.name = name;
    }
    
    public PacketPlayOutBoss(final UUID id, final BarColor color, final BarStyle overlay) {
        this.operation = Action.UPDATE_STYLE;
        this.id = id;
        this.color = color;
        this.overlay = overlay;
    }
    
    public PacketPlayOutBoss(final UUID id, final boolean darkenScreen, final boolean playMusic, final boolean createWorldFog) {
        this.operation = Action.UPDATE_PROPERTIES;
        this.id = id;
        this.darkenScreen = darkenScreen;
        this.playMusic = playMusic;
        this.createWorldFog = createWorldFog;
    }
    
    public byte getFlags() {
        byte value = 0;
        if (this.darkenScreen) {
            ++value;
        }
        if (this.playMusic) {
            value += 2;
        }
        if (this.createWorldFog) {
            value += 4;
        }
        return value;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutBoss{id=" + this.id + ",operation=" + this.operation + ",name=" + this.name + ",pct=" + this.pct + ",color=" + this.color + ",overlay=" + this.overlay + ",darkenScreen=" + this.darkenScreen + ",playMusic=" + this.playMusic + ",createWorldFog=" + this.createWorldFog + "}";
    }
    
    public enum Action
    {
        ADD, 
        REMOVE, 
        UPDATE_PCT, 
        UPDATE_NAME, 
        UPDATE_STYLE, 
        UPDATE_PROPERTIES;
    }
}
