// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.task;

import java.util.Iterator;
import io.github.gonalez.znpcs.npc.NPCSkin;
import io.github.gonalez.znpcs.utility.PlaceholderUtils;
import io.github.gonalez.znpcs.npc.NPC;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.scheduler.BukkitRunnable;

public class NpcRefreshSkinTask extends BukkitRunnable
{
    private final Set<Integer> outgoingRefresh;
    private int count;
    
    public NpcRefreshSkinTask() {
        this.outgoingRefresh = new HashSet<Integer>();
        this.count = 0;
    }
    
    public void run() {
        for (final NPC npc : NPC.all()) {
            final int refreshSkinDuration = npc.getNpcPojo().getRefreshSkinDuration();
            if (refreshSkinDuration != 0 && this.count % refreshSkinDuration == 0) {
                final int id = npc.getNpcPojo().getId();
                if (this.outgoingRefresh.contains(id)) {
                    continue;
                }
                this.outgoingRefresh.add(id);
                NPCSkin.forName(PlaceholderUtils.formatPlaceholders(npc.getNpcPojo().getSkinName()), (paramArrayOfString, paramThrowable) -> {
                    if (paramThrowable == null) {
                        npc.changeSkin(NPCSkin.forValues(paramArrayOfString));
                    }
                    this.outgoingRefresh.remove(id);
                    return;
                });
            }
        }
        ++this.count;
    }
}
