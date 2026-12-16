// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import java.util.UUID;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("clickredirecttrait")
public class ClickRedirectTrait extends Trait
{
    private NPC redirectNPC;
    
    public ClickRedirectTrait() {
        super("clickredirecttrait");
    }
    
    public ClickRedirectTrait(final NPC npc) {
        this();
        this.redirectNPC = npc;
    }
    
    public NPC getRedirectNPC() {
        return this.redirectNPC;
    }
    
    @Override
    public void load(final DataKey key) {
        this.redirectNPC = CitizensAPI.getNPCRegistry().getByUniqueIdGlobal(UUID.fromString(key.getString("uuid")));
    }
    
    @Override
    public void save(final DataKey key) {
        key.removeKey("uuid");
        if (this.redirectNPC == null) {
            return;
        }
        key.setString("uuid", this.redirectNPC.getUniqueId().toString());
    }
}
