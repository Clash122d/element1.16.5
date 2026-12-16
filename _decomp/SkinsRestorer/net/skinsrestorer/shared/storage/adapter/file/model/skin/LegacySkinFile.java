// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.file.model.skin;

import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.storage.model.skin.LegacySkinData;

public class LegacySkinFile
{
    private static final int CURRENT_DATA_VERSION = 1;
    private String skinName;
    private String value;
    private String signature;
    private int dataVersion;
    
    public static LegacySkinFile fromLegacySkinData(final LegacySkinData legacySkinData) {
        final LegacySkinFile legacySkinFile = new LegacySkinFile();
        legacySkinFile.skinName = legacySkinData.getSkinName();
        legacySkinFile.value = legacySkinData.getProperty().getValue();
        legacySkinFile.signature = legacySkinData.getProperty().getSignature();
        legacySkinFile.dataVersion = 1;
        return legacySkinFile;
    }
    
    public LegacySkinData toLegacySkinData() {
        return LegacySkinData.of(this.skinName, SkinProperty.of(this.value, this.signature));
    }
    
    public String getSkinName() {
        return this.skinName;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public String getSignature() {
        return this.signature;
    }
    
    public int getDataVersion() {
        return this.dataVersion;
    }
}
