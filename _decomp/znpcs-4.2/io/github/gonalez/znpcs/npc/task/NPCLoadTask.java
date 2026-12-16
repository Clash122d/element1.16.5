// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.task;

import org.bukkit.World;
import org.bukkit.Bukkit;
import io.github.gonalez.znpcs.ServersNPC;
import io.github.gonalez.znpcs.npc.NPC;
import org.bukkit.scheduler.BukkitRunnable;

public class NPCLoadTask extends BukkitRunnable
{
    private static final int DELAY = 40;
    private static final int MAX_TRIES = 10;
    private final NPC npc;
    private int tries;
    
    public NPCLoadTask(final NPC npc) {
        this.tries = 0;
        this.npc = npc;
        ServersNPC.SCHEDULER.runTaskTimer(this, 40);
    }
    
    public void run() {
        if (this.tries++ > 10) {
            this.cancel();
            return;
        }
        final World world = Bukkit.getWorld(this.npc.getNpcPojo().getLocation().getWorldName());
        if (world == null) {
            return;
        }
        this.cancel();
        this.npc.onLoad();
    }
}
