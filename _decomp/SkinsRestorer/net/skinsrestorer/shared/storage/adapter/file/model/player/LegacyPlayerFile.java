// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.file.model.player;

import net.skinsrestorer.shared.storage.model.player.LegacyPlayerData;

public class LegacyPlayerFile
{
    private static final int CURRENT_DATA_VERSION = 1;
    private String playerName;
    private String skinName;
    private int dataVersion;
    
    public static LegacyPlayerFile fromLegacyPlayerData(final LegacyPlayerData playerData) {
        final LegacyPlayerFile playerFile = new LegacyPlayerFile();
        playerFile.playerName = playerData.getPlayerName();
        playerFile.skinName = playerData.getSkinName();
        playerFile.dataVersion = 1;
        return playerFile;
    }
    
    public LegacyPlayerData toLegacyPlayerData() {
        return LegacyPlayerData.of(this.playerName, this.skinName);
    }
    
    public String getPlayerName() {
        return this.playerName;
    }
    
    public String getSkinName() {
        return this.skinName;
    }
    
    public int getDataVersion() {
        return this.dataVersion;
    }
}
