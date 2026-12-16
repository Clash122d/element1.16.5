// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.Objects;
import com.janboerman.invsee.spigot.api.target.Target;

public class UnknownTarget extends AbstractNotCreatedReason
{
    UnknownTarget(final Target target) {
        super(target);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getTarget());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UnknownTarget)) {
            return false;
        }
        final UnknownTarget that = (UnknownTarget)o;
        return Objects.equals(this.getTarget(), that.getTarget());
    }
    
    @Override
    public String toString() {
        return "Target " + this.getTarget() + " has not played on the server before";
    }
}
