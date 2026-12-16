// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.exception;

import lombok.Generated;

public class HandleArgumentDataException extends RuntimeException
{
    final boolean sendUsage;
    
    public HandleArgumentDataException() {
        this.sendUsage = false;
    }
    
    public HandleArgumentDataException(final boolean sendUsage) {
        this.sendUsage = sendUsage;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HandleArgumentDataException)) {
            return false;
        }
        final HandleArgumentDataException other = (HandleArgumentDataException)o;
        return other.canEqual(this) && super.equals(o) && this.isSendUsage() == other.isSendUsage();
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof HandleArgumentDataException;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = result * 59 + (this.isSendUsage() ? 79 : 97);
        return result;
    }
    
    @Generated
    public boolean isSendUsage() {
        return this.sendUsage;
    }
    
    @Generated
    @Override
    public String toString() {
        return "HandleArgumentDataException(sendUsage=" + this.isSendUsage();
    }
}
