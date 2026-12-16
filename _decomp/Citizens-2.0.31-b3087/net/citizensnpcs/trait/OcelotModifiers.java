// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.util.NMS;
import net.citizensnpcs.trait.versioned.CatTrait;
import org.bukkit.entity.Ocelot;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("ocelotmodifiers")
public class OcelotModifiers extends Trait
{
    @Persist("sitting")
    private boolean sitting;
    @Persist("type")
    private Ocelot.Type type;
    private static boolean SUPPORTS_CAT_TYPE;
    
    public OcelotModifiers() {
        super("ocelotmodifiers");
        this.type = Ocelot.Type.WILD_OCELOT;
    }
    
    private void migrateToCat() {
        this.npc.getOrAddTrait(CatTrait.class).setSitting(this.sitting);
        this.npc.getOrAddTrait(CatTrait.class).setType(this.type);
    }
    
    @Override
    public void onSpawn() {
        this.updateModifiers();
    }
    
    public void setSitting(final boolean sit) {
        this.sitting = sit;
        this.updateModifiers();
    }
    
    public void setType(final Ocelot.Type type) {
        this.type = type;
        this.updateModifiers();
    }
    
    public boolean supportsOcelotType() {
        return OcelotModifiers.SUPPORTS_CAT_TYPE;
    }
    
    private void updateModifiers() {
        if (!(this.npc.getEntity() instanceof Ocelot)) {
            return;
        }
        final Ocelot ocelot = (Ocelot)this.npc.getEntity();
        NMS.setSitting(ocelot, this.sitting);
        if (!OcelotModifiers.SUPPORTS_CAT_TYPE) {
            this.migrateToCat();
            return;
        }
        try {
            ocelot.setCatType(this.type);
        }
        catch (final UnsupportedOperationException ex) {
            this.migrateToCat();
            OcelotModifiers.SUPPORTS_CAT_TYPE = false;
        }
    }
    
    static {
        OcelotModifiers.SUPPORTS_CAT_TYPE = true;
    }
}
