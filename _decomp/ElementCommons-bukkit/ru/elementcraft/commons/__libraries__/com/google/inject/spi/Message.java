// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import java.io.ObjectStreamException;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Errors;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Iterables;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.SourceProvider;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.GenericErrorDetail;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.GuiceInternal;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.ErrorId;
import java.io.Serializable;

public final class Message implements Serializable, Element
{
    private final ErrorId errorId;
    private final ErrorDetail<?> errorDetail;
    private static final long serialVersionUID = 0L;
    
    public Message(final GuiceInternal internalOnly, final ErrorId errorId, final ErrorDetail<?> errorDetail) {
        Preconditions.checkNotNull(internalOnly);
        this.errorId = errorId;
        this.errorDetail = errorDetail;
    }
    
    private Message(final ErrorId errorId, final ErrorDetail<?> errorDetail) {
        this.errorId = errorId;
        this.errorDetail = errorDetail;
    }
    
    public Message(final ErrorId errorId, final List<Object> sources, final String message, final Throwable cause) {
        this.errorId = errorId;
        this.errorDetail = new GenericErrorDetail(errorId, message, sources, cause);
    }
    
    public Message(final List<Object> sources, final String message, final Throwable cause) {
        this(ErrorId.OTHER, sources, message, cause);
    }
    
    public Message(final String message, final Throwable cause) {
        this(ImmutableList.of(), message, cause);
    }
    
    public Message(final Object source, final String message) {
        this(ImmutableList.of(source), message, null);
    }
    
    public Message(final String message) {
        this(ImmutableList.of(), message, null);
    }
    
    public ErrorDetail<?> getErrorDetail() {
        return this.errorDetail;
    }
    
    @Override
    public String getSource() {
        final List<Object> sources = this.errorDetail.getSources();
        return sources.isEmpty() ? SourceProvider.UNKNOWN_SOURCE.toString() : Errors.convert(Iterables.getLast(sources)).toString();
    }
    
    public List<Object> getSources() {
        return this.errorDetail.getSources();
    }
    
    public String getMessage() {
        return this.errorDetail.getMessage();
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
    
    public Throwable getCause() {
        return this.errorDetail.getCause();
    }
    
    @Override
    public String toString() {
        return this.errorDetail.getMessage();
    }
    
    @Override
    public int hashCode() {
        return this.errorDetail.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof Message)) {
            return false;
        }
        final Message e = (Message)o;
        return this.errorDetail.equals(e.errorDetail);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).addError(this);
    }
    
    public Message withSource(final List<Object> newSources) {
        return new Message(this.errorId, (ErrorDetail<?>)this.errorDetail.withSources(newSources));
    }
    
    private Object writeReplace() throws ObjectStreamException {
        final Object[] sourcesAsStrings = this.getSources().toArray();
        for (int i = 0; i < sourcesAsStrings.length; ++i) {
            sourcesAsStrings[i] = Errors.convert(sourcesAsStrings[i]).toString();
        }
        return new Message(this.errorId, new GenericErrorDetail(this.errorId, this.getMessage(), ImmutableList.copyOf(sourcesAsStrings), this.getCause()));
    }
}
