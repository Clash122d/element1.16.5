// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests;

import lombok.Generated;
import java.util.Set;

public class QuestProgress
{
    private int questId;
    private int progress;
    private long infinityQuestCooldown;
    private boolean reachedInfinityQuests;
    private Set<String> differentData;
    
    @Generated
    public int getQuestId() {
        return this.questId;
    }
    
    @Generated
    public int getProgress() {
        return this.progress;
    }
    
    @Generated
    public long getInfinityQuestCooldown() {
        return this.infinityQuestCooldown;
    }
    
    @Generated
    public boolean isReachedInfinityQuests() {
        return this.reachedInfinityQuests;
    }
    
    @Generated
    public Set<String> getDifferentData() {
        return this.differentData;
    }
    
    @Generated
    public void setQuestId(final int questId) {
        this.questId = questId;
    }
    
    @Generated
    public void setProgress(final int progress) {
        this.progress = progress;
    }
    
    @Generated
    public void setInfinityQuestCooldown(final long infinityQuestCooldown) {
        this.infinityQuestCooldown = infinityQuestCooldown;
    }
    
    @Generated
    public void setReachedInfinityQuests(final boolean reachedInfinityQuests) {
        this.reachedInfinityQuests = reachedInfinityQuests;
    }
    
    @Generated
    public void setDifferentData(final Set<String> differentData) {
        this.differentData = differentData;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QuestProgress)) {
            return false;
        }
        final QuestProgress other = (QuestProgress)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getQuestId() != other.getQuestId()) {
            return false;
        }
        if (this.getProgress() != other.getProgress()) {
            return false;
        }
        if (this.getInfinityQuestCooldown() != other.getInfinityQuestCooldown()) {
            return false;
        }
        if (this.isReachedInfinityQuests() != other.isReachedInfinityQuests()) {
            return false;
        }
        final Object this$differentData = this.getDifferentData();
        final Object other$differentData = other.getDifferentData();
        if (this$differentData == null) {
            if (other$differentData == null) {
                return true;
            }
        }
        else if (this$differentData.equals(other$differentData)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof QuestProgress;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getQuestId();
        result = result * 59 + this.getProgress();
        final long $infinityQuestCooldown = this.getInfinityQuestCooldown();
        result = result * 59 + (int)($infinityQuestCooldown >>> 32 ^ $infinityQuestCooldown);
        result = result * 59 + (this.isReachedInfinityQuests() ? 79 : 97);
        final Object $differentData = this.getDifferentData();
        result = result * 59 + (($differentData == null) ? 43 : $differentData.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "QuestProgress(questId=" + this.getQuestId() + ", progress=" + this.getProgress() + ", infinityQuestCooldown=" + this.getInfinityQuestCooldown() + ", reachedInfinityQuests=" + this.isReachedInfinityQuests() + ", differentData=" + String.valueOf(this.getDifferentData());
    }
    
    @Generated
    public QuestProgress() {
    }
    
    @Generated
    public QuestProgress(final int questId, final int progress, final long infinityQuestCooldown, final boolean reachedInfinityQuests, final Set<String> differentData) {
        this.questId = questId;
        this.progress = progress;
        this.infinityQuestCooldown = infinityQuestCooldown;
        this.reachedInfinityQuests = reachedInfinityQuests;
        this.differentData = differentData;
    }
}
