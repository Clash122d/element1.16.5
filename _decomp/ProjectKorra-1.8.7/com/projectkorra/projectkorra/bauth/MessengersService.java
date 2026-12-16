// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.bauth;

import ru.cwcode.tkach.ipmc.Packet;
import ru.cwcode.tkach.ipmc.paper.IPMC;
import packet.BAuthMessengersPacket;
import org.bukkit.entity.Player;
import java.util.function.Function;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.concurrent.ConcurrentHashMap;
import data.BAuthMessengers;
import java.util.Map;
import com.projectkorra.projectkorra.ProjectKorra;

public class MessengersService
{
    private final ProjectKorra projectKorra;
    private final Map<String, BAuthMessengers> messengers;
    
    public MessengersService(final ProjectKorra projectKorra) {
        this.messengers = new ConcurrentHashMap<String, BAuthMessengers>();
        this.projectKorra = projectKorra;
        Bukkit.getPluginManager().registerEvents((Listener)new MessengersListener(this), (Plugin)projectKorra);
        new MessengerPlaceholder().register();
    }
    
    public BAuthMessengers getBAuthMessengers(final String player) {
        return this.messengers.computeIfAbsent(player, BAuthMessengers::new);
    }
    
    public BAuthMessengers getBAuthMessengers(final Player player) {
        return this.getBAuthMessengers(player.getName());
    }
    
    public void sendResponse(final Player player) {
        final BAuthMessengers bAuthMessengers = this.getBAuthMessengers(player.getName());
        final BAuthMessengersPacket packet = new BAuthMessengersPacket(bAuthMessengers);
        IPMC.packetManager().send((Packet)packet, (Object)player);
    }
    
    public void handleResponse(final Player player, final BAuthMessengers bAuthMessengers) {
        this.messengers.put(player.getName(), bAuthMessengers);
    }
    
    public void handleJoin(final Player player) {
        this.sendResponse(player);
    }
    
    public void handleQuit(final Player player) {
        this.messengers.remove(player.getName());
    }
}
