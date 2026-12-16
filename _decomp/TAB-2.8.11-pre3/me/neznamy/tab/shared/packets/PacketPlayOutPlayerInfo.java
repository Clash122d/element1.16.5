// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import java.util.UUID;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;
import com.google.common.collect.Lists;
import java.util.List;

public class PacketPlayOutPlayerInfo extends UniversalPacketPlayOut
{
    public EnumPlayerInfoAction action;
    public List<PlayerInfoData> entries;
    
    public PacketPlayOutPlayerInfo(final EnumPlayerInfoAction action, final PlayerInfoData... entries) {
        this.action = action;
        this.entries = Lists.newArrayList((Object[])entries);
    }
    
    public PacketPlayOutPlayerInfo(final EnumPlayerInfoAction action, final List<PlayerInfoData> entries) {
        this.action = action;
        this.entries = entries;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutPlayerInfo{action=" + this.action + ",entries=" + this.entries + "}";
    }
    
    public static class PlayerInfoData
    {
        public int latency;
        public EnumGamemode gameMode;
        public IChatBaseComponent displayName;
        public String name;
        public UUID uniqueId;
        public Object skin;
        
        public PlayerInfoData(final String name, final UUID uniqueId, final Object skin, final int latency, final EnumGamemode gameMode, final IChatBaseComponent displayName) {
            this.gameMode = EnumGamemode.SURVIVAL;
            this.name = name;
            this.uniqueId = uniqueId;
            this.skin = skin;
            this.latency = latency;
            this.gameMode = gameMode;
            this.displayName = displayName;
        }
        
        public PlayerInfoData(final UUID uniqueId, final EnumGamemode gameMode) {
            this.gameMode = EnumGamemode.SURVIVAL;
            this.uniqueId = uniqueId;
            this.gameMode = gameMode;
        }
        
        public PlayerInfoData(final UUID uniqueId, final int latency) {
            this.gameMode = EnumGamemode.SURVIVAL;
            this.uniqueId = uniqueId;
            this.latency = latency;
        }
        
        public PlayerInfoData(final UUID uniqueId, final IChatBaseComponent displayName) {
            this.gameMode = EnumGamemode.SURVIVAL;
            this.uniqueId = uniqueId;
            this.displayName = displayName;
        }
        
        public PlayerInfoData(final UUID uniqueId) {
            this.gameMode = EnumGamemode.SURVIVAL;
            this.uniqueId = uniqueId;
        }
        
        public PlayerInfoData clone() {
            return new PlayerInfoData(this.name, this.uniqueId, this.skin, this.latency, this.gameMode, this.displayName);
        }
        
        @Override
        public String toString() {
            return "PlayerInfoData{latency=" + this.latency + ",gameMode=" + this.gameMode + ",displayName=" + this.displayName + ",name=" + this.name + ",uniqueId=" + this.uniqueId + ",skin=" + this.skin + "}";
        }
    }
    
    public enum EnumPlayerInfoAction
    {
        ADD_PLAYER, 
        UPDATE_GAME_MODE, 
        UPDATE_LATENCY, 
        UPDATE_DISPLAY_NAME, 
        REMOVE_PLAYER;
    }
    
    public enum EnumGamemode
    {
        NOT_SET, 
        SURVIVAL, 
        CREATIVE, 
        ADVENTURE, 
        SPECTATOR;
    }
}
