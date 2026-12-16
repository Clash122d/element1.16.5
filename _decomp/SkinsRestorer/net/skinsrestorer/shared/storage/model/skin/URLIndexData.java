// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.model.skin;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.api.property.SkinVariant;

public class URLIndexData
{
    private final String url;
    private final SkinVariant skinVariant;
    
    public String getUrl() {
        return this.url;
    }
    
    public SkinVariant getSkinVariant() {
        return this.skinVariant;
    }
    
    private URLIndexData(final String url, final SkinVariant skinVariant) {
        this.url = url;
        this.skinVariant = skinVariant;
    }
    
    @NotNull
    public static URLIndexData of(final String url, final SkinVariant skinVariant) {
        return new URLIndexData(url, skinVariant);
    }
}
