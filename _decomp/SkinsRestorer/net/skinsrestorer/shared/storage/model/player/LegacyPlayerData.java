// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.model.player;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;

public class LegacyPlayerData
{
    private final String playerName;
    private String skinName;
    
    public String getPlayerName() {
        return this.playerName;
    }
    
    public String getSkinName() {
        return this.skinName;
    }
    
    public void setSkinName(final String skinName) {
        this.skinName = skinName;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LegacyPlayerData)) {
            return false;
        }
        final LegacyPlayerData other = (LegacyPlayerData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0065: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0065;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$skinName = this.getSkinName();
        final Object other$skinName = other.getSkinName();
        if (this$skinName == null) {
            if (other$skinName == null) {
                return true;
            }
        }
        else if (this$skinName.equals(other$skinName)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof LegacyPlayerData;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $skinName = this.getSkinName();
        result = result * 59 + (($skinName == null) ? 43 : $skinName.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "LegacyPlayerData(playerName=" + (Object)this.getPlayerName() + ", skinName=" + (Object)this.getSkinName() + ")";
    }
    
    private LegacyPlayerData(final String playerName, final String skinName) {
        this.playerName = playerName;
        this.skinName = skinName;
    }
    
    @NotNull
    public static LegacyPlayerData of(final String playerName, final String skinName) {
        return new LegacyPlayerData(playerName, skinName);
    }
}
