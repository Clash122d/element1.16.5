// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.menu;

import lombok.Generated;
import ru.elementcraft.elementquests.CachedPlayerQuests;
import ru.elementcraft.elementquests.config.QuestConfiguration;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class QuestsInventorySession extends InventorySessionImpl
{
    private final String questName;
    private final QuestConfiguration questConfiguration;
    private final CachedPlayerQuests cachedPlayerQuests;
    
    @Generated
    public String getQuestName() {
        return this.questName;
    }
    
    @Generated
    public QuestConfiguration getQuestConfiguration() {
        return this.questConfiguration;
    }
    
    @Generated
    public CachedPlayerQuests getCachedPlayerQuests() {
        return this.cachedPlayerQuests;
    }
    
    @Generated
    public String toString() {
        return "QuestsInventorySession(questName=" + this.getQuestName() + ", questConfiguration=" + String.valueOf(this.getQuestConfiguration()) + ", cachedPlayerQuests=" + String.valueOf(this.getCachedPlayerQuests());
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QuestsInventorySession)) {
            return false;
        }
        final QuestsInventorySession other = (QuestsInventorySession)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$questName = this.getQuestName();
        final Object other$questName = other.getQuestName();
        Label_0065: {
            if (this$questName == null) {
                if (other$questName == null) {
                    break Label_0065;
                }
            }
            else if (this$questName.equals(other$questName)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$questConfiguration = this.getQuestConfiguration();
        final Object other$questConfiguration = other.getQuestConfiguration();
        Label_0102: {
            if (this$questConfiguration == null) {
                if (other$questConfiguration == null) {
                    break Label_0102;
                }
            }
            else if (this$questConfiguration.equals(other$questConfiguration)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$cachedPlayerQuests = this.getCachedPlayerQuests();
        final Object other$cachedPlayerQuests = other.getCachedPlayerQuests();
        if (this$cachedPlayerQuests == null) {
            if (other$cachedPlayerQuests == null) {
                return true;
            }
        }
        else if (this$cachedPlayerQuests.equals(other$cachedPlayerQuests)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof QuestsInventorySession;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $questName = this.getQuestName();
        result = result * 59 + (($questName == null) ? 43 : $questName.hashCode());
        final Object $questConfiguration = this.getQuestConfiguration();
        result = result * 59 + (($questConfiguration == null) ? 43 : $questConfiguration.hashCode());
        final Object $cachedPlayerQuests = this.getCachedPlayerQuests();
        result = result * 59 + (($cachedPlayerQuests == null) ? 43 : $cachedPlayerQuests.hashCode());
        return result;
    }
    
    @Generated
    public QuestsInventorySession(final String questName, final QuestConfiguration questConfiguration, final CachedPlayerQuests cachedPlayerQuests) {
        this.questName = questName;
        this.questConfiguration = questConfiguration;
        this.cachedPlayerQuests = cachedPlayerQuests;
    }
}
