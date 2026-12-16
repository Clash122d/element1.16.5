// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.model.skin;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.api.property.SkinProperty;

public class LegacySkinData
{
    private final String skinName;
    private final SkinProperty property;
    
    public String getSkinName() {
        return this.skinName;
    }
    
    public SkinProperty getProperty() {
        return this.property;
    }
    
    private LegacySkinData(final String skinName, final SkinProperty property) {
        this.skinName = skinName;
        this.property = property;
    }
    
    @NotNull
    public static LegacySkinData of(final String skinName, final SkinProperty property) {
        return new LegacySkinData(skinName, property);
    }
}
