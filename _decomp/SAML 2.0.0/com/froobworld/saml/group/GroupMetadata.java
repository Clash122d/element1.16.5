// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group;

public class GroupMetadata
{
    private final boolean vol;
    private final boolean restrictsEligibility;
    private final boolean restrictsMemberStatus;
    private final boolean restrictsGroupStatus;
    
    private GroupMetadata(final boolean vol, final boolean restrictsEligibility, final boolean restrictsMemberStatus, final boolean restrictsGroupStatus) {
        this.vol = vol;
        this.restrictsEligibility = restrictsEligibility;
        this.restrictsMemberStatus = restrictsMemberStatus;
        this.restrictsGroupStatus = restrictsGroupStatus;
    }
    
    public boolean isVolatile() {
        return this.vol;
    }
    
    public boolean restrictsEligibility() {
        return this.restrictsEligibility;
    }
    
    public boolean restrictsMemberStatus() {
        return this.restrictsMemberStatus;
    }
    
    public boolean restrictsGroupStatus() {
        return this.restrictsGroupStatus;
    }
    
    public static class Builder
    {
        private boolean vol;
        private boolean restrictsEligibility;
        private boolean restrictsMemberStatus;
        private boolean restrictsGroupStatus;
        
        public Builder() {
            this.vol = true;
            this.restrictsEligibility = true;
            this.restrictsMemberStatus = true;
            this.restrictsGroupStatus = true;
        }
        
        public Builder setVolatile(final boolean vol) {
            this.vol = vol;
            return this;
        }
        
        public Builder setRestrictsEligibility(final boolean restrictsEligibility) {
            this.restrictsEligibility = restrictsEligibility;
            return this;
        }
        
        public Builder setRestrictsMemberStatus(final boolean restrictsMemberStatus) {
            this.restrictsMemberStatus = restrictsMemberStatus;
            return this;
        }
        
        public Builder setRestrictsGroupStatus(final boolean restrictsGroupStatus) {
            this.restrictsGroupStatus = restrictsGroupStatus;
            return this;
        }
        
        public GroupMetadata build() {
            return new GroupMetadata(this.vol, this.restrictsEligibility, this.restrictsMemberStatus, this.restrictsGroupStatus, null);
        }
    }
}
