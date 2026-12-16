// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.Objects;
import com.janboerman.invsee.spigot.api.target.Target;

public class TargetDoesNotExist extends UnknownTarget
{
    TargetDoesNotExist(final Target target) {
        super(target);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getTarget());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TargetDoesNotExist)) {
            return false;
        }
        final TargetDoesNotExist that = (TargetDoesNotExist)obj;
        return Objects.equals(this.getTarget(), that.getTarget());
    }
    
    @Override
    public String toString() {
        return "Target " + this.getTarget() + " does not exist";
    }
}
