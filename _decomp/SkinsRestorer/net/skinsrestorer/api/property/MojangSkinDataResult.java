// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.property;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.UUID;

public class MojangSkinDataResult
{
    private final UUID uniqueId;
    private final SkinProperty skinProperty;
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    public SkinProperty getSkinProperty() {
        return this.skinProperty;
    }
    
    private MojangSkinDataResult(final UUID uniqueId, final SkinProperty skinProperty) {
        this.uniqueId = uniqueId;
        this.skinProperty = skinProperty;
    }
    
    @NotNull
    public static MojangSkinDataResult of(final UUID uniqueId, final SkinProperty skinProperty) {
        return new MojangSkinDataResult(uniqueId, skinProperty);
    }
}
