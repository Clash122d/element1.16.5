// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.handle;

import org.jetbrains.annotations.ApiStatus;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.shared.MapUtil;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.Schematic;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicContext;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ExecuteResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicFormat;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicGenerator;
import java.util.Map;

public class ExecuteResultHandler<SENDER>
{
    private final Map<Class<?>, Handler<SENDER, ?>> handlers;
    private final Map<Class<?>, Redirector<?, ?>> redirectors;
    private SchematicGenerator schematicGenerator;
    private SchematicFormat schematicFormat;
    
    public ExecuteResultHandler() {
        this.handlers = new HashMap<Class<?>, Handler<SENDER, ?>>();
        this.redirectors = new HashMap<Class<?>, Redirector<?, ?>>();
        this.schematicGenerator = SchematicGenerator.simple();
        this.schematicFormat = SchematicFormat.ARGUMENT_ANGLED_OPTIONAL_SQUARE;
    }
    
    public SchematicGenerator getSchematicGenerator() {
        return this.schematicGenerator;
    }
    
    public void setSchematicGenerator(final SchematicGenerator schematicGenerator) {
        this.schematicGenerator = schematicGenerator;
    }
    
    public void setSchematicFormat(final SchematicFormat schematicFormat) {
        this.schematicFormat = schematicFormat;
    }
    
    public SchematicFormat getSchematicFormat() {
        return this.schematicFormat;
    }
    
    public void handle(final SENDER sender, final LiteInvocation invocation, final ExecuteResult executeResult) {
        this.handle(sender, invocation, executeResult, executeResult.getResult());
    }
    
    private void handle(final SENDER sender, final LiteInvocation invocation, final ExecuteResult executeResult, final Object object) {
        if (object == null) {
            if (!executeResult.isFailure()) {
                return;
            }
            final Schematic schematic = this.schematicGenerator.generateSchematic(executeResult.getBased(), this.schematicFormat);
            this.handle(sender, invocation, executeResult, schematic);
        }
        else {
            if (object instanceof InvalidUsage) {
                final Schematic schematic = this.schematicGenerator.generateSchematic(executeResult.getBased(), this.schematicFormat);
                this.handle(sender, invocation, executeResult, schematic);
                return;
            }
            if (object instanceof CompletableFuture) {
                final CompletableFuture<?> future = (CompletableFuture<?>)object;
                future.whenComplete((obj, throwable) -> {
                    try {
                        if (throwable != null) {
                            this.handle(sender, invocation, executeResult, throwable);
                        }
                        else if (obj != null) {
                            this.handle(sender, invocation, executeResult, obj);
                        }
                    }
                    catch (final Throwable error) {
                        error.printStackTrace();
                    }
                });
                return;
            }
            this.handleResult(sender, invocation, executeResult, object);
        }
    }
    
    @ApiStatus.Internal
    public void handleResult(final SENDER sender, final LiteInvocation invocation, final ExecuteResult executeResult, final Object object) {
        final Class<?> type = object.getClass();
        final Option<Handler<SENDER, ?>> handlerOpt = MapUtil.findSuperTypeOf(type, this.handlers);
        if (!handlerOpt.isEmpty()) {
            this.handleHandler(handlerOpt.get(), sender, invocation, object);
            return;
        }
        final Redirector<?, ?> forwarding = this.redirectors.get(type);
        if (forwarding != null) {
            final Object to = this.handleRedirector(forwarding, object);
            this.handle(sender, invocation, executeResult, to);
            return;
        }
        if (object instanceof RuntimeException) {
            throw (RuntimeException)object;
        }
        if (object instanceof Throwable) {
            throw new LiteCommandsExecutionException("Exception thrown during command execution", (Throwable)object);
        }
        throw new LiteCommandsExecutionException("Missing result handler for type " + type);
    }
    
    private <FROM, TO> TO handleRedirector(final Redirector<FROM, TO> redirector, final Object object) {
        return redirector.redirect((FROM)object);
    }
    
    private <T> void handleHandler(final Handler<SENDER, T> handler, final SENDER sender, final LiteInvocation invocation, final Object result) {
        handler.handle(sender, invocation, (T)result);
    }
    
    public <FROM, TO> void registerRedirector(final Class<FROM> from, final Class<TO> to, final Redirector<FROM, TO> redirector) {
        this.redirectors.put(from, redirector);
    }
    
    public <T> void registerHandler(final Class<T> type, final Handler<SENDER, T> handler) {
        this.handlers.put(type, handler);
    }
}
