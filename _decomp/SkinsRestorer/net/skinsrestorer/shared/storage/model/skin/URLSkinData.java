// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.model.skin;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.api.property.SkinProperty;

public class URLSkinData
{
    private final String url;
    private final String mineSkinId;
    private final SkinProperty property;
    private final SkinVariant skinVariant;
    
    public String getUrl() {
        return this.url;
    }
    
    public String getMineSkinId() {
        return this.mineSkinId;
    }
    
    public SkinProperty getProperty() {
        return this.property;
    }
    
    public SkinVariant getSkinVariant() {
        return this.skinVariant;
    }
    
    private URLSkinData(final String url, final String mineSkinId, final SkinProperty property, final SkinVariant skinVariant) {
        this.url = url;
        this.mineSkinId = mineSkinId;
        this.property = property;
        this.skinVariant = skinVariant;
    }
    
    @NotNull
    public static URLSkinData of(final String url, final String mineSkinId, final SkinProperty property, final SkinVariant skinVariant) {
        return new URLSkinData(url, mineSkinId, property, skinVariant);
    }
}
