// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.color.caching;

import lombok.Generated;

public class LruElement
{
    private final String input;
    private final String result;
    
    public LruElement(final String input, final String result) {
        this.input = input;
        this.result = result;
    }
    
    @Generated
    public String getInput() {
        return this.input;
    }
    
    @Generated
    public String getResult() {
        return this.result;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LruElement)) {
            return false;
        }
        final LruElement other = (LruElement)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$input = this.getInput();
        final Object other$input = other.getInput();
        Label_0065: {
            if (this$input == null) {
                if (other$input == null) {
                    break Label_0065;
                }
            }
            else if (this$input.equals(other$input)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$result = this.getResult();
        final Object other$result = other.getResult();
        if (this$result == null) {
            if (other$result == null) {
                return true;
            }
        }
        else if (this$result.equals(other$result)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof LruElement;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $input = this.getInput();
        result = result * 59 + (($input == null) ? 43 : $input.hashCode());
        final Object $result = this.getResult();
        result = result * 59 + (($result == null) ? 43 : $result.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "LruElement(input=" + this.getInput() + ", result=" + this.getResult() + ")";
    }
}
