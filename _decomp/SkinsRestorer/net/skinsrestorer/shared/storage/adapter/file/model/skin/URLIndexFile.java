// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.file.model.skin;

import net.skinsrestorer.shared.storage.model.skin.URLIndexData;
import net.skinsrestorer.api.property.SkinVariant;

public class URLIndexFile
{
    private static final int CURRENT_DATA_VERSION = 1;
    private String url;
    private SkinVariant skinVariant;
    private int dataVersion;
    
    public static URLIndexFile fromURLIndexData(final URLIndexData urlIndexData) {
        final URLIndexFile urlSkinFile = new URLIndexFile();
        urlSkinFile.url = urlIndexData.getUrl();
        urlSkinFile.skinVariant = urlIndexData.getSkinVariant();
        urlSkinFile.dataVersion = 1;
        return urlSkinFile;
    }
    
    public URLIndexData toURLIndexData() {
        return URLIndexData.of(this.url, this.skinVariant);
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public SkinVariant getSkinVariant() {
        return this.skinVariant;
    }
    
    public int getDataVersion() {
        return this.dataVersion;
    }
}
