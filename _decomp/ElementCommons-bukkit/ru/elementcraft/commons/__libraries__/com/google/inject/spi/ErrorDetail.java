// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Messages;
import java.util.Formatter;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.io.Serializable;

public abstract class ErrorDetail<SelfT extends ErrorDetail<SelfT>> implements Serializable
{
    private final String message;
    private final ImmutableList<Object> sources;
    private final Throwable cause;
    
    protected ErrorDetail(final String message, final List<Object> sources, final Throwable cause) {
        this.message = message;
        this.sources = ImmutableList.copyOf((Collection<?>)sources);
        this.cause = cause;
    }
    
    public boolean isMergeable(final ErrorDetail<?> otherError) {
        return false;
    }
    
    public final void format(final int index, final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        final String id = this.getErrorIdentifier().map(s -> "[" + Messages.redBold(s) + "]: ").orElse("");
        formatter.format("%s) %s%s\n", index, id, this.getMessage());
        this.formatDetail(mergeableErrors, formatter);
        final Optional<String> learnMoreLink = this.getLearnMoreLink();
        if (learnMoreLink.isPresent()) {
            formatter.format("\n%s\n", Messages.bold("Learn more:"));
            formatter.format("  %s\n", Messages.underline(learnMoreLink.get()));
        }
    }
    
    protected abstract void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter);
    
    protected Optional<String> getLearnMoreLink() {
        return Optional.empty();
    }
    
    protected Optional<String> getErrorIdentifier() {
        return Optional.empty();
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public List<Object> getSources() {
        return this.sources;
    }
    
    public Throwable getCause() {
        return this.cause;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.message, this.cause, this.sources);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof ErrorDetail)) {
            return false;
        }
        final ErrorDetail<?> e = (ErrorDetail<?>)o;
        return this.message.equals(e.message) && Objects.equal(this.cause, e.cause) && this.sources.equals(e.sources);
    }
    
    public abstract SelfT withSources(final List<Object> newSources);
}
