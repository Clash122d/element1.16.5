// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol;

import com.comphenix.protocol.events.ListeningWhitelist;
import com.comphenix.protocol.utility.MinecraftVersion;
import java.util.Set;
import org.bukkit.World;
import java.util.List;
import com.comphenix.protocol.injector.PacketConstructor;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketListener;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Player;

public interface ProtocolManager extends PacketStream
{
    int getProtocolVersion(final Player p0);
    
    void sendServerPacket(final Player p0, final PacketContainer p1, final boolean p2);
    
    void receiveClientPacket(final Player p0, final PacketContainer p1, final boolean p2);
    
    void broadcastServerPacket(final PacketContainer p0);
    
    void broadcastServerPacket(final PacketContainer p0, final Entity p1, final boolean p2);
    
    void broadcastServerPacket(final PacketContainer p0, final Location p1, final int p2);
    
    void broadcastServerPacket(final PacketContainer p0, final Collection<? extends Player> p1);
    
    ImmutableSet<PacketListener> getPacketListeners();
    
    void addPacketListener(final PacketListener p0);
    
    void removePacketListener(final PacketListener p0);
    
    void removePacketListeners(final Plugin p0);
    
    PacketContainer createPacket(final PacketType p0);
    
    PacketContainer createPacket(final PacketType p0, final boolean p1);
    
    PacketConstructor createPacketConstructor(final PacketType p0, final Object... p1);
    
    void updateEntity(final Entity p0, final List<Player> p1);
    
    Entity getEntityFromID(final World p0, final int p1);
    
    List<Player> getEntityTrackers(final Entity p0);
    
    Set<PacketType> getSendingFilterTypes();
    
    Set<PacketType> getReceivingFilterTypes();
    
    MinecraftVersion getMinecraftVersion();
    
    boolean isClosed();
    
    AsynchronousManager getAsynchronousManager();
    
    void verifyWhitelist(final PacketListener p0, final ListeningWhitelist p1);
}
