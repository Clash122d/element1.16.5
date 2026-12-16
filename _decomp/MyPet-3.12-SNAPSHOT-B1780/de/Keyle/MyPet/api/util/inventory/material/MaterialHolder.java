// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.inventory.material;

import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Material;

public class MaterialHolder
{
    private String introduced;
    String id;
    LegacyNamedData legacyName;
    LegacyIdData legacyId;
    
    public MaterialHolder(final String introduced, final String id) {
        this.legacyName = null;
        this.legacyId = null;
        this.introduced = introduced;
        this.id = id;
    }
    
    public MaterialHolder(final String introduced, final String id, final String legacyName, final int legacyId, final short legacyData) {
        this(introduced, id);
        this.legacyId = new LegacyIdData(legacyId, legacyData);
        this.legacyName = new LegacyNamedData(legacyName, legacyData);
    }
    
    public MaterialHolder(final String introduced, final String id, final int legacyId, final short legacyData) {
        this(introduced, id);
        this.legacyId = new LegacyIdData(legacyId, legacyData);
    }
    
    public String availableSince() {
        return this.introduced;
    }
    
    public String getId() {
        return this.id;
    }
    
    public LegacyNamedData getLegacyName() {
        return this.legacyName;
    }
    
    public LegacyIdData getLegacyId() {
        return this.legacyId;
    }
    
    public boolean hasLegacyName() {
        return this.legacyName != null;
    }
    
    public boolean hasLegacyId() {
        return this.legacyId != null;
    }
    
    public boolean isLegacy() {
        return this.hasLegacyId() || this.hasLegacyName();
    }
    
    public Material getMaterial() {
        return MyPetApi.getPlatformHelper().getMaterial(this);
    }
}
