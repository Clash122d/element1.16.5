// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.content;

import java.util.Arrays;
import lombok.Generated;
import org.bukkit.command.CommandSender;
import splug.slib.commands.data.CommandData;

public final class ArgumentHandleData<T extends CommandData>
{
    private CommandSender sender;
    private String[] args;
    private T data;
    private final int ordinal;
    private final boolean last;
    
    public ArgumentHandleData(final CommandSender sender, final String[] args, final T data, final int ordinal, final boolean isLast) {
        this.sender = sender;
        this.args = args;
        this.data = data;
        this.ordinal = ordinal;
        this.last = isLast;
    }
    
    public String getTargetArg() {
        return this.args[this.ordinal - 1];
    }
    
    @Generated
    public CommandSender getSender() {
        return this.sender;
    }
    
    @Generated
    public String[] getArgs() {
        return this.args;
    }
    
    @Generated
    public T getData() {
        return this.data;
    }
    
    @Generated
    public int getOrdinal() {
        return this.ordinal;
    }
    
    @Generated
    public boolean isLast() {
        return this.last;
    }
    
    @Generated
    public void setSender(final CommandSender sender) {
        this.sender = sender;
    }
    
    @Generated
    public void setArgs(final String[] args) {
        this.args = args;
    }
    
    @Generated
    public void setData(final T data) {
        this.data = data;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ArgumentHandleData)) {
            return false;
        }
        final ArgumentHandleData<?> other = (ArgumentHandleData<?>)o;
        if (this.getOrdinal() != other.getOrdinal()) {
            return false;
        }
        if (this.isLast() != other.isLast()) {
            return false;
        }
        final Object this$sender = this.getSender();
        final Object other$sender = other.getSender();
        Label_0081: {
            if (this$sender == null) {
                if (other$sender == null) {
                    break Label_0081;
                }
            }
            else if (this$sender.equals(other$sender)) {
                break Label_0081;
            }
            return false;
        }
        if (!Arrays.deepEquals(this.getArgs(), other.getArgs())) {
            return false;
        }
        final Object this$data = this.getData();
        final Object other$data = other.getData();
        if (this$data == null) {
            if (other$data == null) {
                return true;
            }
        }
        else if (this$data.equals(other$data)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getOrdinal();
        result = result * 59 + (this.isLast() ? 79 : 97);
        final Object $sender = this.getSender();
        result = result * 59 + (($sender == null) ? 43 : $sender.hashCode());
        result = result * 59 + Arrays.deepHashCode(this.getArgs());
        final Object $data = this.getData();
        result = result * 59 + (($data == null) ? 43 : $data.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ArgumentHandleData(sender=" + String.valueOf(this.getSender()) + ", args=" + Arrays.deepToString(this.getArgs()) + ", data=" + String.valueOf(this.getData()) + ", ordinal=" + this.getOrdinal() + ", last=" + this.isLast();
    }
}
