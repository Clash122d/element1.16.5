// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.file.model.skin;

import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.storage.model.skin.PlayerSkinData;
import java.util.UUID;

public class PlayerSkinFile
{
    private static final int CURRENT_DATA_VERSION = 1;
    private UUID uniqueId;
    private String lastKnownName;
    private String value;
    private String signature;
    private long timestamp;
    private int dataVersion;
    
    public static PlayerSkinFile fromPlayerSkinData(final PlayerSkinData playerSkinData) {
        final PlayerSkinFile playerSkinFile = new PlayerSkinFile();
        playerSkinFile.uniqueId = playerSkinData.getUniqueId();
        playerSkinFile.lastKnownName = playerSkinData.getLastKnownName();
        playerSkinFile.value = playerSkinData.getProperty().getValue();
        playerSkinFile.signature = playerSkinData.getProperty().getSignature();
        playerSkinFile.timestamp = playerSkinData.getTimestamp();
        playerSkinFile.dataVersion = 1;
        return playerSkinFile;
    }
    
    public PlayerSkinData toPlayerSkinData() {
        return PlayerSkinData.of(this.uniqueId, this.lastKnownName, SkinProperty.of(this.value, this.signature), this.timestamp);
    }
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    public String getLastKnownName() {
        return this.lastKnownName;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public String getSignature() {
        return this.signature;
    }
    
    public long getTimestamp() {
        return this.timestamp;
    }
    
    public int getDataVersion() {
        return this.dataVersion;
    }
}
