// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;

public class SessionEventListenerManagerImpl implements SessionEventListenerManager, Serializable
{
    private SessionEventListener[] listeners;
    
    public SessionEventListenerManagerImpl(final SessionEventListener... initialListener) {
        this.listeners = initialListener;
    }
    
    @Override
    public void addListener(final SessionEventListener... additionalListeners) {
        Objects.requireNonNull(additionalListeners);
        final SessionEventListener[] existing = this.listeners;
        if (existing == null) {
            this.listeners = Arrays.copyOf(additionalListeners, additionalListeners.length);
        }
        else {
            final SessionEventListener[] newList = new SessionEventListener[existing.length + additionalListeners.length];
            System.arraycopy(existing, 0, newList, 0, existing.length);
            System.arraycopy(additionalListeners, 0, newList, existing.length, additionalListeners.length);
            this.listeners = newList;
        }
    }
    
    @Override
    public void transactionCompletion(final boolean successful) {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.transactionCompletion(successful);
        }
    }
    
    @Override
    public void jdbcConnectionAcquisitionStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcConnectionAcquisitionStart();
        }
    }
    
    @Override
    public void jdbcConnectionAcquisitionEnd() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcConnectionAcquisitionEnd();
        }
    }
    
    @Override
    public void jdbcConnectionReleaseStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcConnectionReleaseStart();
        }
    }
    
    @Override
    public void jdbcConnectionReleaseEnd() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcConnectionReleaseEnd();
        }
    }
    
    @Override
    public void jdbcPrepareStatementStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcPrepareStatementStart();
        }
    }
    
    @Override
    public void jdbcPrepareStatementEnd() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcPrepareStatementEnd();
        }
    }
    
    @Override
    public void jdbcExecuteStatementStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcExecuteStatementStart();
        }
    }
    
    @Override
    public void jdbcExecuteStatementEnd() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcExecuteStatementEnd();
        }
    }
    
    @Override
    public void jdbcExecuteBatchStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcExecuteBatchStart();
        }
    }
    
    @Override
    public void jdbcExecuteBatchEnd() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.jdbcExecuteBatchEnd();
        }
    }
    
    @Override
    public void cachePutStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.cachePutStart();
        }
    }
    
    @Override
    public void cachePutEnd() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.cachePutEnd();
        }
    }
    
    @Override
    public void cacheGetStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.cacheGetStart();
        }
    }
    
    @Override
    public void cacheGetEnd(final boolean hit) {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.cacheGetEnd(hit);
        }
    }
    
    @Override
    public void flushStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.flushStart();
        }
    }
    
    @Override
    public void flushEnd(final int numberOfEntities, final int numberOfCollections) {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.flushEnd(numberOfEntities, numberOfCollections);
        }
    }
    
    @Override
    public void prePartialFlushStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.prePartialFlushStart();
        }
    }
    
    @Override
    public void prePartialFlushEnd() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.prePartialFlushEnd();
        }
    }
    
    @Override
    public void partialFlushStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.partialFlushStart();
        }
    }
    
    @Override
    public void partialFlushEnd(final int numberOfEntities, final int numberOfCollections) {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.partialFlushEnd(numberOfEntities, numberOfCollections);
        }
    }
    
    @Override
    public void dirtyCalculationStart() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.dirtyCalculationStart();
        }
    }
    
    @Override
    public void dirtyCalculationEnd(final boolean dirty) {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.dirtyCalculationEnd(dirty);
        }
    }
    
    @Override
    public void end() {
        if (this.listeners == null) {
            return;
        }
        for (final SessionEventListener listener : this.listeners) {
            listener.end();
        }
    }
}
