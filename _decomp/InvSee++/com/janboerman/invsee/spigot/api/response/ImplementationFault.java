// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.Objects;
import com.janboerman.invsee.spigot.api.target.Target;

@Deprecated
public class ImplementationFault extends AbstractNotCreatedReason
{
    ImplementationFault(final Target target) {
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
        if (!(obj instanceof ImplementationFault)) {
            return false;
        }
        final ImplementationFault that = (ImplementationFault)obj;
        return Objects.equals(this.getTarget(), that.getTarget());
    }
    
    @Override
    public String toString() {
        return "Implementation fault";
    }
}
