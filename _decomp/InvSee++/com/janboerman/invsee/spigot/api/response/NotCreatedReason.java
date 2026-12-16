// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import com.janboerman.invsee.spigot.api.target.Target;

public interface NotCreatedReason
{
    default UnknownTarget unknownTarget(final Target target) {
        return new UnknownTarget(target);
    }
    
    default TargetDoesNotExist targetDoesNotExists(final Target target) {
        return new TargetDoesNotExist(target);
    }
    
    default TargetHasExemptPermission targetHasExemptPermission(final Target target) {
        return new TargetHasExemptPermission(target);
    }
    
    @Deprecated
    default ImplementationFault implementationFault(final Target target) {
        return new ImplementationFault(target);
    }
    
    default OfflineSupportDisabled offlineSupportDisabled() {
        return OfflineSupportDisabled.INSTANCE;
    }
    
    default UnknownReason generic() {
        return UnknownReason.INSTANCE;
    }
}
