// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util.report;

import org.bukkit.Server;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.util.report.DataReport;

public class ServerReport extends DataReport
{
    public ServerReport() {
        super("Server Information");
        final Server server = Bukkit.getServer();
        this.append("Bukkit Version", server.getBukkitVersion());
        this.append("Implementation", server.getName() + " " + server.getVersion());
        this.append("Player Count", "%d/%d", new Object[] { Bukkit.getOnlinePlayers().size(), server.getMaxPlayers() });
        this.append("Server Class Source", (Object)server.getClass().getProtectionDomain().getCodeSource().getLocation());
        final DataReport spawning = new DataReport("Spawning");
        spawning.append("Ambient Spawn Limit", server.getAmbientSpawnLimit());
        spawning.append("Animal Spawn Limit", server.getAnimalSpawnLimit());
        spawning.append("Monster Spawn Limit", server.getMonsterSpawnLimit());
        spawning.append("Ticks per Animal Spawn", server.getTicksPerAnimalSpawns());
        spawning.append("Ticks per Monster Spawn", server.getTicksPerMonsterSpawns());
        this.append(spawning.getTitle(), (Object)spawning);
        final DataReport config = new DataReport("Configuration");
        config.append("Nether Enabled?", server.getAllowNether());
        config.append("The End Enabled?", server.getAllowEnd());
        config.append("Generate Structures?", server.getGenerateStructures());
        config.append("Flight Allowed?", server.getAllowFlight());
        config.append("Connection Throttle", server.getConnectionThrottle());
        config.append("Idle Timeout", server.getIdleTimeout());
        config.append("Shutdown Message", server.getShutdownMessage());
        config.append("Default Game Mode", (Object)server.getDefaultGameMode());
        config.append("Main World Type", server.getWorldType());
        config.append("View Distance", server.getViewDistance());
        this.append(config.getTitle(), (Object)config);
        final DataReport protection = new DataReport("Protection");
        protection.append("Spawn Radius", server.getSpawnRadius());
        this.append(protection.getTitle(), (Object)protection);
    }
}
