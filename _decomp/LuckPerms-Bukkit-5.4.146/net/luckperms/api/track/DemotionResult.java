// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.track;

import java.util.Optional;
import net.luckperms.api.util.Result;

public interface DemotionResult extends Result
{
    Status getStatus();
    
    default boolean wasSuccessful() {
        return this.getStatus().wasSuccessful();
    }
    
    Optional<String> getGroupFrom();
    
    Optional<String> getGroupTo();
    
    public enum Status implements Result
    {
        SUCCESS(true), 
        REMOVED_FROM_FIRST_GROUP(true), 
        MALFORMED_TRACK(false), 
        NOT_ON_TRACK(false), 
        AMBIGUOUS_CALL(false), 
        UNDEFINED_FAILURE(false);
        
        private final boolean success;
        
        private Status(final boolean success) {
            this.success = success;
        }
        
        @Override
        public boolean wasSuccessful() {
            return this.success;
        }
    }
}
