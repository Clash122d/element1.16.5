// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Player;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.GameMode;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("gamemodetrait")
public class GameModeTrait extends Trait
{
    @Persist
    private GameMode mode;
    
    public GameModeTrait() {
        super("gamemodetrait");
    }
    
    public GameMode getGameMode() {
        return this.mode;
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Player && this.mode != null) {
            ((Player)this.npc.getEntity()).setGameMode(this.mode);
        }
    }
    
    public void setGameMode(final GameMode mode) {
        this.mode = mode;
    }
}
