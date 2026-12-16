// 
// Decompiled by Procyon v0.6.0
// 

package com.velocitypowered.proxy.protocol.packet;

import java.util.Arrays;
import com.velocitypowered.proxy.connection.MinecraftSessionHandler;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import io.netty.buffer.ByteBuf;
import com.velocitypowered.proxy.protocol.MinecraftPacket;

public class Team implements MinecraftPacket
{
    public String name;
    public byte mode;
    public String displayName;
    public String prefix;
    public String suffix;
    public String nameTagVisibility;
    public String collisionRule;
    public int color;
    public byte friendlyFire;
    public String[] players;
    
    public Team() {
    }
    
    public Team(final String name, final byte mode, final String displayName, final String prefix, final String suffix, final String nameTagVisibility, final String collisionRule, final int color, final byte friendlyFire, final String[] players) {
        this.name = name;
        this.mode = mode;
        this.displayName = displayName;
        this.prefix = prefix;
        this.suffix = suffix;
        this.nameTagVisibility = nameTagVisibility;
        this.collisionRule = collisionRule;
        this.color = color;
        this.friendlyFire = friendlyFire;
        this.players = players;
    }
    
    public void decode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        this.name = ProtocolUtils.readString(buf);
        this.mode = buf.readByte();
        if (this.mode == 0 || this.mode == 2) {
            this.displayName = ProtocolUtils.readString(buf);
            if (version.getProtocol() < ProtocolVersion.MINECRAFT_1_13.getProtocol()) {
                this.prefix = ProtocolUtils.readString(buf);
                this.suffix = ProtocolUtils.readString(buf);
            }
            this.friendlyFire = buf.readByte();
            if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol()) {
                this.nameTagVisibility = ProtocolUtils.readString(buf);
                if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_9.getProtocol()) {
                    this.collisionRule = ProtocolUtils.readString(buf);
                }
                this.color = ((version.getProtocol() >= ProtocolVersion.MINECRAFT_1_13.getProtocol()) ? ProtocolUtils.readVarInt(buf) : buf.readByte());
                if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_13.getProtocol()) {
                    this.prefix = ProtocolUtils.readString(buf);
                    this.suffix = ProtocolUtils.readString(buf);
                }
            }
        }
        if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            final int len = (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol()) ? ProtocolUtils.readVarInt(buf) : buf.readShort();
            this.players = new String[len];
            for (int i = 0; i < len; ++i) {
                this.players[i] = ProtocolUtils.readString(buf);
            }
        }
    }
    
    public void encode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        ProtocolUtils.writeString(buf, (CharSequence)this.name);
        buf.writeByte((int)this.mode);
        if (this.mode == 0 || this.mode == 2) {
            ProtocolUtils.writeString(buf, (CharSequence)this.displayName);
            if (version.getProtocol() < ProtocolVersion.MINECRAFT_1_13.getProtocol()) {
                ProtocolUtils.writeString(buf, (CharSequence)this.prefix);
                ProtocolUtils.writeString(buf, (CharSequence)this.suffix);
            }
            buf.writeByte((int)this.friendlyFire);
            if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol()) {
                ProtocolUtils.writeString(buf, (CharSequence)this.nameTagVisibility);
                if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_9.getProtocol()) {
                    ProtocolUtils.writeString(buf, (CharSequence)this.collisionRule);
                }
                if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_13.getProtocol()) {
                    ProtocolUtils.writeVarInt(buf, this.color);
                    ProtocolUtils.writeString(buf, (CharSequence)this.prefix);
                    ProtocolUtils.writeString(buf, (CharSequence)this.suffix);
                }
                else {
                    buf.writeByte(this.color);
                }
            }
        }
        if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            if (version.getProtocol() >= ProtocolVersion.MINECRAFT_1_8.getProtocol()) {
                ProtocolUtils.writeVarInt(buf, this.players.length);
            }
            else {
                buf.writeShort(this.players.length);
            }
            for (final String player : this.players) {
                ProtocolUtils.writeString(buf, (CharSequence)player);
            }
        }
    }
    
    public boolean handle(final MinecraftSessionHandler handler) {
        return false;
    }
    
    public int getFriendlyFire() {
        return this.friendlyFire;
    }
    
    public String[] getPlayers() {
        return this.players;
    }
    
    @Override
    public String toString() {
        return "Team(name=" + this.name + ", mode=" + this.mode + ", displayName=" + this.displayName + ", prefix=" + this.prefix + ", suffix=" + this.suffix + ", nameTagVisibility=" + this.nameTagVisibility + ", collisionRule=" + this.collisionRule + ", color=" + this.color + ", friendlyFire=" + this.friendlyFire + ", players=" + Arrays.deepToString(this.players) + ")";
    }
}
