// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.PermissionResult;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class NoPermissionException extends CommandParseException
{
    private final PermissionResult result;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public NoPermissionException(final PermissionResult permissionResult, final Object commandSender, final List<CommandComponent<?>> currentChain) {
        super(commandSender, currentChain);
        if (permissionResult.allowed()) {
            throw new IllegalArgumentException("Provided permission result was one that succeeded instead of failed");
        }
        this.result = permissionResult;
    }
    
    @Override
    public final String getMessage() {
        return String.format("Missing permission '%s'", this.missingPermission());
    }
    
    @API(status = API.Status.STABLE)
    public Permission missingPermission() {
        return this.result.permission();
    }
    
    @API(status = API.Status.STABLE)
    public PermissionResult permissionResult() {
        return this.result;
    }
    
    @Override
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
    
    @Override
    public final synchronized Throwable initCause(final Throwable cause) {
        return this;
    }
}
