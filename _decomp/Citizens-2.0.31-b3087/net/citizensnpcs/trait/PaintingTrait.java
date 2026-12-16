// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Painting;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.Art;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("paintingtrait")
public class PaintingTrait extends Trait
{
    @Persist("art")
    private Art art;
    
    public PaintingTrait() {
        super("paintingtrait");
    }
    
    @Override
    public void run() {
        if (!(this.npc.getEntity() instanceof Painting)) {
            return;
        }
        final Painting painting = (Painting)this.npc.getEntity();
        if (this.art != null) {
            painting.setArt(this.art);
        }
    }
    
    public void setArt(final Art art) {
        this.art = art;
    }
}
