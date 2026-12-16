// 
// Decompiled by Procyon v0.6.0
// 

package com.velocitypowered.proxy.protocol.packet;

import com.velocitypowered.proxy.connection.MinecraftSessionHandler;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import io.netty.buffer.ByteBuf;
import com.velocitypowered.proxy.protocol.MinecraftPacket;

public class ScoreboardScore implements MinecraftPacket
{
    private String itemName;
    private byte action;
    private String scoreName;
    private int value;
    
    public ScoreboardScore() {
    }
    
    public ScoreboardScore(final String itemName, final byte action, final String scoreName, final int value) {
        this.itemName = itemName;
        this.action = action;
        this.scoreName = scoreName;
        this.value = value;
    }
    
    public void decode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        this.itemName = ProtocolUtils.readString(buf);
        this.action = buf.readByte();
        if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol()) {
            this.scoreName = ProtocolUtils.readString(buf);
            if (this.action != 1) {
                this.value = ProtocolUtils.readVarInt(buf);
            }
        }
        else if (this.action != 1) {
            this.scoreName = ProtocolUtils.readString(buf);
            this.value = buf.readInt();
        }
    }
    
    public void encode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        ProtocolUtils.writeString(buf, (CharSequence)this.itemName);
        buf.writeByte((int)this.action);
        if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol()) {
            ProtocolUtils.writeString(buf, (CharSequence)this.scoreName);
            if (this.action != 1) {
                ProtocolUtils.writeVarInt(buf, this.value);
            }
        }
        else if (this.action != 1) {
            ProtocolUtils.writeString(buf, (CharSequence)this.scoreName);
            buf.writeInt(this.value);
        }
    }
    
    public boolean handle(final MinecraftSessionHandler handler) {
        return false;
    }
    
    @Override
    public String toString() {
        return "ScoreboardScore(itemName=" + this.itemName + ", action=" + this.action + ", scoreName=" + this.scoreName + ", value=" + this.value + ")";
    }
}
