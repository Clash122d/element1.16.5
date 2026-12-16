// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.event.Event;
import de.Keyle.MyPet.util.sentry.util.Util;
import de.Keyle.MyPet.util.sentry.environment.SentryEnvironment;
import java.util.HashSet;
import java.util.Set;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public abstract class AbstractConnection implements Connection
{
    public static final String SENTRY_PROTOCOL_VERSION = "6";
    private static final Logger logger;
    private static final Logger lockdownLogger;
    private final String authHeader;
    private Set<EventSendCallback> eventSendCallbacks;
    private LockdownManager lockdownManager;
    
    protected AbstractConnection(final String publicKey, final String secretKey) {
        this(publicKey, secretKey, new LockdownManager());
    }
    
    AbstractConnection(final String publicKey, final String secretKey, final LockdownManager lockdownManager) {
        this.lockdownManager = lockdownManager;
        this.eventSendCallbacks = new HashSet<EventSendCallback>();
        this.authHeader = "Sentry sentry_version=6,sentry_client=" + SentryEnvironment.getSentryName() + ",sentry_key=" + publicKey + (Util.isNullOrEmpty(secretKey) ? "" : (",sentry_secret=" + secretKey));
    }
    
    protected String getAuthHeader() {
        return this.authHeader;
    }
    
    @Override
    public final void send(final Event event) throws ConnectionException {
        try {
            if (this.lockdownManager.isLockedDown()) {
                throw new LockedDownException();
            }
            this.doSend(event);
            this.lockdownManager.unlock();
            for (final EventSendCallback eventSendCallback : this.eventSendCallbacks) {
                try {
                    eventSendCallback.onSuccess(event);
                }
                catch (final RuntimeException exc) {
                    AbstractConnection.logger.warn("An exception occurred while running an EventSendCallback.onSuccess: " + eventSendCallback.getClass().getName(), exc);
                }
            }
        }
        catch (final ConnectionException e) {
            for (final EventSendCallback eventSendCallback2 : this.eventSendCallbacks) {
                try {
                    eventSendCallback2.onFailure(event, e);
                }
                catch (final RuntimeException exc2) {
                    AbstractConnection.logger.warn("An exception occurred while running an EventSendCallback.onFailure: " + eventSendCallback2.getClass().getName(), exc2);
                }
            }
            final boolean lockedDown = this.lockdownManager.lockdown(e);
            if (lockedDown) {
                AbstractConnection.lockdownLogger.warn("Initiated a temporary lockdown because of exception: " + e.getMessage());
            }
            throw e;
        }
    }
    
    protected abstract void doSend(final Event p0) throws ConnectionException;
    
    @Override
    public void addEventSendCallback(final EventSendCallback eventSendCallback) {
        this.eventSendCallbacks.add(eventSendCallback);
    }
    
    public boolean isLockedDown() {
        return this.lockdownManager.isLockedDown();
    }
    
    static {
        logger = LoggerFactory.getLogger(AbstractConnection.class);
        lockdownLogger = LoggerFactory.getLogger(AbstractConnection.class.getName() + ".lockdown");
    }
}
