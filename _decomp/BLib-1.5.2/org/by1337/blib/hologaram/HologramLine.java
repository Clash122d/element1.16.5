// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.hologaram;

import org.bukkit.entity.Player;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.BLib;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.world.BLocation;
import org.by1337.blib.network.clientbound.entity.TeleportEntityPacket;
import org.by1337.blib.network.clientbound.entity.PacketRemoveEntity;
import org.by1337.blib.network.clientbound.entity.PacketSetEntityData;
import org.by1337.blib.network.clientbound.entity.PacketAddEntity;
import org.by1337.blib.world.entity.PacketArmorStand;

public class HologramLine
{
    private String textLine;
    private PacketArmorStand entity;
    private PacketAddEntity spawnPacket;
    private PacketSetEntityData dataPacket;
    private PacketRemoveEntity removePacket;
    private TeleportEntityPacket teleportPacket;
    
    public HologramLine(@NotNull final BLocation location, @NotNull final String line) {
        this.textLine = line;
        (this.entity = BLib.createPacketEntity(location, PacketArmorStand.class)).setCustomName(line);
        this.entity.setCustomNameVisible(true);
        this.entity.setSmall(true);
        this.entity.setInvisible(true);
        this.entity.setNoBasePlate(true);
        this.entity.setSilent(true);
        this.entity.setNoGravity(true);
        this.entity.setMarker(true);
        this.spawnPacket = PacketAddEntity.newInstance(this.entity);
        this.dataPacket = PacketSetEntityData.newInstance(this.entity);
        this.removePacket = PacketRemoveEntity.newInstance(this.entity);
    }
    
    public void spawnFor(@NotNull final Player player) {
        this.spawnPacket.send(player);
        this.updateMetaFor(player);
    }
    
    public void updateMetaFor(@NotNull final Player player) {
        this.dataPacket.send(player);
    }
    
    public void removeFor(@NotNull final Player player) {
        this.removePacket.send(player);
    }
    
    public void teleportFor(@NotNull final Player player) {
        if (this.teleportPacket == null) {
            this.teleportPacket = TeleportEntityPacket.newInstance(this.entity);
        }
        this.teleportPacket.send(player);
    }
    
    public void setText(@NotNull final String textLine) {
        this.textLine = textLine;
        this.entity.setCustomName(textLine);
        this.dataPacket = PacketSetEntityData.newInstance(this.entity);
    }
    
    @NotNull
    public String getText() {
        return this.textLine;
    }
    
    public void setLocation(@NotNull final BLocation location) {
        this.entity.setLocation(location);
        this.teleportPacket = TeleportEntityPacket.newInstance(this.entity);
        this.spawnPacket = PacketAddEntity.newInstance(this.entity);
    }
}
