// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.model.skin;

import java.util.Locale;
import net.skinsrestorer.api.property.SkinProperty;

public class CustomSkinData
{
    private final String skinName;
    private final SkinProperty property;
    
    public static CustomSkinData of(final String skinName, final SkinProperty property) {
        return new CustomSkinData(sanitizeCustomSkinName(skinName), property);
    }
    
    public static String sanitizeCustomSkinName(final String skinName) {
        return skinName.toLowerCase(Locale.ROOT);
    }
    
    public String getSkinName() {
        return this.skinName;
    }
    
    public SkinProperty getProperty() {
        return this.property;
    }
    
    private CustomSkinData(final String skinName, final SkinProperty property) {
        this.skinName = skinName;
        this.property = property;
    }
}
