// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context;

import java.util.Objects;
import java.time.Duration;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;

@API(status = API.Status.MAINTAINED)
public final class ParsingContext<C>
{
    private final CommandComponent<C> component;
    private String consumed;
    private long startTime;
    private long endTime;
    private int consumedFrom;
    private int consumedTo;
    private boolean success;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public ParsingContext(final CommandComponent<C> component) {
        this.consumed = null;
        this.startTime = -1L;
        this.endTime = -1L;
        this.consumedFrom = -1;
        this.consumedTo = -1;
        this.component = component;
    }
    
    public CommandComponent<C> component() {
        return this.component;
    }
    
    public Duration parseDuration() {
        if (this.startTime < 0L) {
            throw new IllegalStateException("No start time has been registered");
        }
        if (this.endTime < 0L) {
            throw new IllegalStateException("No end time has been registered");
        }
        return Duration.ofNanos(this.endTime - this.startTime);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public void markStart() {
        this.startTime = System.nanoTime();
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public void markEnd() {
        this.endTime = System.nanoTime();
    }
    
    long startTime() {
        return this.startTime;
    }
    
    long endTime() {
        return this.endTime;
    }
    
    public boolean success() {
        return this.success;
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public void success(final boolean success) {
        this.success = success;
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public void consumedInput(final CommandInput original, final CommandInput postParse) {
        if (this.consumed != null) {
            throw new IllegalStateException();
        }
        this.consumed = original.difference(postParse);
        this.consumedFrom = original.cursor();
        this.consumedTo = original.cursor() + this.consumed.length();
    }
    
    @API(status = API.Status.STABLE)
    public String consumedInput() {
        return Objects.requireNonNull(this.consumed);
    }
    
    public String exactAlias() {
        if (!this.success || this.component.type() != CommandComponent.ComponentType.LITERAL) {
            return null;
        }
        return this.consumed;
    }
    
    @API(status = API.Status.STABLE)
    public int consumedFrom() {
        return this.consumedFrom;
    }
    
    @API(status = API.Status.STABLE)
    public int consumedTo() {
        return this.consumedTo;
    }
}
