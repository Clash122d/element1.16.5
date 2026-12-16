// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.file.model.skin;

import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.storage.model.skin.URLSkinData;
import net.skinsrestorer.api.property.SkinVariant;

public class URLSkinFile
{
    private static final int CURRENT_DATA_VERSION = 1;
    private String url;
    private String mineSkinId;
    private String value;
    private String signature;
    private SkinVariant skinVariant;
    private int dataVersion;
    
    public static URLSkinFile fromURLSkinData(final URLSkinData urlSkinData) {
        final URLSkinFile urlSkinFile = new URLSkinFile();
        urlSkinFile.url = urlSkinData.getUrl();
        urlSkinFile.mineSkinId = urlSkinData.getMineSkinId();
        urlSkinFile.value = urlSkinData.getProperty().getValue();
        urlSkinFile.signature = urlSkinData.getProperty().getSignature();
        urlSkinFile.skinVariant = urlSkinData.getSkinVariant();
        urlSkinFile.dataVersion = 1;
        return urlSkinFile;
    }
    
    public URLSkinData toURLSkinData() {
        return URLSkinData.of(this.url, this.mineSkinId, SkinProperty.of(this.value, this.signature), this.skinVariant);
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public String getMineSkinId() {
        return this.mineSkinId;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public String getSignature() {
        return this.signature;
    }
    
    public SkinVariant getSkinVariant() {
        return this.skinVariant;
    }
    
    public int getDataVersion() {
        return this.dataVersion;
    }
}
