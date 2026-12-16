// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import net.minelink.ctplus.compat.api.NpcPlayerHelper;
import org.bukkit.entity.Player;
import net.minelink.ctplus.compat.api.NpcIdentity;

public final class Npc
{
    private final NpcIdentity identity;
    private final Player entity;
    
    Npc(final NpcPlayerHelper helper, final Player entity) {
        this.identity = helper.getIdentity(entity);
        this.entity = entity;
    }
    
    public NpcIdentity getIdentity() {
        return this.identity;
    }
    
    public Player getEntity() {
        return this.entity;
    }
}
