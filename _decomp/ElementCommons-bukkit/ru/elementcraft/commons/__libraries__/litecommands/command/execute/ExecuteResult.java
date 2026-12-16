// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.execute;

import ru.elementcraft.commons.__libraries__.litecommands.command.FindResult;

@Deprecated
public class ExecuteResult
{
    private final FindResult based;
    private final boolean success;
    private final boolean invalid;
    private final Object result;
    
    private ExecuteResult(final FindResult based, final boolean success, final boolean invalid, final Object result) {
        this.based = based;
        this.success = success;
        this.invalid = invalid;
        this.result = result;
    }
    
    public boolean isSuccess() {
        return this.success;
    }
    
    public boolean isInvalid() {
        return this.invalid;
    }
    
    public boolean isFailure() {
        return !this.success && !this.invalid;
    }
    
    public Object getResult() {
        return this.result;
    }
    
    public FindResult getBased() {
        return this.based;
    }
    
    public static ExecuteResult success(final FindResult based, final Object object) {
        return new ExecuteResult(based, true, false, object);
    }
    
    public static ExecuteResult invalid(final FindResult based, final Object object) {
        return new ExecuteResult(based, false, true, object);
    }
    
    public static ExecuteResult failure(final FindResult based) {
        return new ExecuteResult(based, false, false, null);
    }
}
