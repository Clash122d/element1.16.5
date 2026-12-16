// 
// Decompiled by Procyon v0.6.0
// 

package com.velocitypowered.proxy.protocol.packet;

import com.velocitypowered.proxy.connection.MinecraftSessionHandler;
import java.util.Locale;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import io.netty.buffer.ByteBuf;
import com.velocitypowered.proxy.protocol.MinecraftPacket;

public class ScoreboardObjective implements MinecraftPacket
{
    public String name;
    public String value;
    public HealthDisplay type;
    public byte action;
    
    public ScoreboardObjective() {
    }
    
    public ScoreboardObjective(final String name, final String value, final HealthDisplay type, final byte action) {
        this.name = name;
        this.value = value;
        this.type = type;
        this.action = action;
    }
    
    public void decode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        this.name = ProtocolUtils.readString(buf);
        if (version.getProtocol() <= ProtocolVersion.MINECRAFT_1_7_6.getProtocol()) {
            this.value = ProtocolUtils.readString(buf);
        }
        this.action = buf.readByte();
        if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol() && (this.action == 0 || this.action == 2)) {
            this.value = ProtocolUtils.readString(buf);
            if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_13.getProtocol()) {
                this.type = HealthDisplay.values()[ProtocolUtils.readVarInt(buf)];
            }
            else {
                this.type = HealthDisplay.valueOf(ProtocolUtils.readString(buf).toUpperCase(Locale.ROOT));
            }
        }
    }
    
    public void encode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        ProtocolUtils.writeString(buf, (CharSequence)this.name);
        if (version.getProtocol() <= ProtocolVersion.MINECRAFT_1_7_6.getProtocol()) {
            ProtocolUtils.writeString(buf, (CharSequence)this.value);
        }
        buf.writeByte((int)this.action);
        if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol() && (this.action == 0 || this.action == 2)) {
            ProtocolUtils.writeString(buf, (CharSequence)this.value);
            if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_13.getProtocol()) {
                ProtocolUtils.writeVarInt(buf, this.type.ordinal());
            }
            else {
                ProtocolUtils.writeString(buf, (CharSequence)this.type.toString());
            }
        }
    }
    
    public boolean handle(final MinecraftSessionHandler handler) {
        return false;
    }
    
    @Override
    public String toString() {
        return "ScoreboardObjective(name=" + this.name + ", value=" + this.value + ", type=" + this.type + ", action=" + this.action + ")";
    }
    
    public enum HealthDisplay
    {
        INTEGER, 
        HEARTS;
        
        @Override
        public String toString() {
            return super.toString().toLowerCase(Locale.ROOT);
        }
    }
}
