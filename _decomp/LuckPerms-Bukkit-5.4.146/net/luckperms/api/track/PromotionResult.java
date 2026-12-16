// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.track;

import java.util.Optional;
import net.luckperms.api.util.Result;

public interface PromotionResult extends Result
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
        ADDED_TO_FIRST_GROUP(true), 
        MALFORMED_TRACK(false), 
        END_OF_TRACK(false), 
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
