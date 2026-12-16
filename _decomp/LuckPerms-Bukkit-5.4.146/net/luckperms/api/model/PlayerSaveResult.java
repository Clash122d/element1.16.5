// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.model;

import java.util.UUID;
import java.util.Objects;
import java.util.Set;

public interface PlayerSaveResult
{
    Set<Outcome> getOutcomes();
    
    default boolean includes(final Outcome outcome) {
        Objects.requireNonNull(outcome, "outcome");
        return this.getOutcomes().contains(outcome);
    }
    
    String getPreviousUsername();
    
    Set<UUID> getOtherUniqueIds();
    
    public enum Outcome
    {
        CLEAN_INSERT, 
        NO_CHANGE, 
        USERNAME_UPDATED, 
        OTHER_UNIQUE_IDS_PRESENT_FOR_USERNAME;
    }
}
