// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.task;

import io.github.gonalez.znpcs.configuration.Configuration;
import org.bukkit.plugin.Plugin;
import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.scheduler.BukkitRunnable;

public class NPCSaveTask extends BukkitRunnable
{
    public NPCSaveTask(final ServersNPC serversNPC, final int seconds) {
        this.runTaskTimer((Plugin)serversNPC, 200L, (long)seconds);
    }
    
    public void run() {
        Configuration.SAVE_CONFIGURATIONS.forEach(Configuration::save);
    }
}
