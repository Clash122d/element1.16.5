// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.file.model.player;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.api.property.SkinIdentifier;
import net.skinsrestorer.api.property.SkinType;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.shared.storage.model.player.PlayerData;
import java.util.UUID;

public class PlayerFile
{
    static final int CURRENT_DATA_VERSION = 1;
    UUID uniqueId;
    IdentifierFile skinIdentifier;
    int dataVersion;
    
    public static PlayerFile fromPlayerData(final PlayerData playerData) {
        final PlayerFile playerFile = new PlayerFile();
        playerFile.uniqueId = playerData.getUniqueId();
        playerFile.skinIdentifier = IdentifierFile.of(playerData.getSkinIdentifier());
        playerFile.dataVersion = 1;
        return playerFile;
    }
    
    public PlayerData toPlayerData() {
        return PlayerData.of(this.uniqueId, (this.skinIdentifier == null) ? null : this.skinIdentifier.toIdentifier());
    }
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    public IdentifierFile getSkinIdentifier() {
        return this.skinIdentifier;
    }
    
    public int getDataVersion() {
        return this.dataVersion;
    }
    
    public static class IdentifierFile
    {
        String identifier;
        SkinVariant skinVariant;
        SkinType type;
        
        public static IdentifierFile of(final SkinIdentifier identifier) {
            if (identifier == null) {
                return null;
            }
            return new IdentifierFile(identifier.getIdentifier(), identifier.getSkinVariant(), identifier.getSkinType());
        }
        
        public SkinIdentifier toIdentifier() {
            return SkinIdentifier.of(this.identifier, this.skinVariant, this.type);
        }
        
        public String getIdentifier() {
            return this.identifier;
        }
        
        public SkinVariant getSkinVariant() {
            return this.skinVariant;
        }
        
        public SkinType getType() {
            return this.type;
        }
        
        public IdentifierFile() {
        }
        
        IdentifierFile(final String identifier, final SkinVariant skinVariant, final SkinType type) {
            this.identifier = identifier;
            this.skinVariant = skinVariant;
            this.type = type;
        }
        
        @NotNull
        public static IdentifierFile of(final String identifier, final SkinVariant skinVariant, final SkinType type) {
            return new IdentifierFile(identifier, skinVariant, type);
        }
    }
}
