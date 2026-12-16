// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.exception;

import lombok.Generated;
import splug.slib.commands.data.CommandData;
import splug.slib.commands.content.ArgumentHandleData;

public class ArgsUpdateException extends RuntimeException
{
    private final ArgumentHandleData<?> handleData;
    
    public <T extends CommandData> ArgsUpdateException(final ArgumentHandleData<T> handleData) {
        this.handleData = handleData;
    }
    
    @Generated
    public ArgumentHandleData<?> getHandleData() {
        return this.handleData;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ArgsUpdateException(handleData=" + String.valueOf(this.getHandleData());
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ArgsUpdateException)) {
            return false;
        }
        final ArgsUpdateException other = (ArgsUpdateException)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Object this$handleData = this.getHandleData();
        final Object other$handleData = other.getHandleData();
        if (this$handleData == null) {
            if (other$handleData == null) {
                return true;
            }
        }
        else if (this$handleData.equals(other$handleData)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof ArgsUpdateException;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $handleData = this.getHandleData();
        result = result * 59 + (($handleData == null) ? 43 : $handleData.hashCode());
        return result;
    }
}
