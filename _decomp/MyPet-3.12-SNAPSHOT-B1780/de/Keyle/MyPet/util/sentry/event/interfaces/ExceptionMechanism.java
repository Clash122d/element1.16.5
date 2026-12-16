// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.io.Serializable;

public final class ExceptionMechanism implements Serializable
{
    private final String type;
    private final boolean handled;
    
    public ExceptionMechanism(final String type, final boolean handled) {
        this.type = type;
        this.handled = handled;
    }
    
    public String getType() {
        return this.type;
    }
    
    public boolean isHandled() {
        return this.handled;
    }
    
    @Override
    public String toString() {
        return "ExceptionMechanism{type='" + this.type + '\'' + ", handled=" + this.handled + '}';
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ExceptionMechanism that = (ExceptionMechanism)o;
        if (this.type != null) {
            if (this.type.equals(that.type)) {
                return this.handled == that.handled;
            }
        }
        else if (that.type == null) {
            return this.handled == that.handled;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.type != null) ? this.type.hashCode() : 0;
        result = 31 * result + (this.handled ? 1231 : 1237);
        return result;
    }
}
