// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command;

import java.util.Optional;
import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;

public class LiteInvocation
{
    private final LiteSender sender;
    private final String command;
    private final String label;
    private final String[] args;
    
    public LiteInvocation(final LiteSender sender, final String command, final String label, final String... args) {
        this.sender = sender;
        this.command = command;
        this.label = label;
        this.args = args;
    }
    
    public LiteSender sender() {
        return this.sender;
    }
    
    public String name() {
        return this.command;
    }
    
    public String label() {
        return this.label;
    }
    
    public String[] arguments() {
        return this.args;
    }
    
    public Optional<String> argument(final int route) {
        return (route < this.args.length && route >= 0) ? Optional.of(this.args[route]) : Optional.empty();
    }
    
    public Optional<String> lastArgument() {
        return this.argument(this.arguments().length - 1);
    }
    
    public <SENDER> Invocation<SENDER> withHandle(final SENDER handle) {
        if (!this.sender.getHandle().equals(handle)) {
            throw new IllegalArgumentException();
        }
        return new Invocation<SENDER>(handle, this.sender, this.command, this.label, this.args);
    }
}
