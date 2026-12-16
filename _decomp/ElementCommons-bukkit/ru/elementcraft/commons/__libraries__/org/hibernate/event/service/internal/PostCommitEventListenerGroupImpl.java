// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCommitUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCommitInsertEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostCommitDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

class PostCommitEventListenerGroupImpl<T> extends EventListenerGroupImpl<T>
{
    private static final CoreMessageLogger log;
    private final Class extendedListenerContract;
    
    public PostCommitEventListenerGroupImpl(final EventType<T> eventType, final CallbackRegistry callbackRegistry, final boolean isJpaBootstrap) {
        super(eventType, callbackRegistry, isJpaBootstrap);
        if (eventType == EventType.POST_COMMIT_DELETE) {
            this.extendedListenerContract = PostCommitDeleteEventListener.class;
        }
        else if (eventType == EventType.POST_COMMIT_INSERT) {
            this.extendedListenerContract = PostCommitInsertEventListener.class;
        }
        else {
            if (eventType != EventType.POST_COMMIT_UPDATE) {
                throw new IllegalStateException("Unexpected usage of PostCommitEventListenerGroupImpl");
            }
            this.extendedListenerContract = PostCommitUpdateEventListener.class;
        }
    }
    
    @Override
    public void appendListener(final T listener) {
        this.checkAgainstExtendedContract(listener);
        super.appendListener(listener);
    }
    
    private void checkAgainstExtendedContract(final T listener) {
        if (!this.extendedListenerContract.isInstance(listener)) {
            PostCommitEventListenerGroupImpl.log.warnf("Encountered event listener [%s] for post-commit event [%s] which did not implement the corresponding extended listener contract [%s]", listener.getClass().getName(), this.getEventType().eventName(), this.extendedListenerContract.getName());
        }
    }
    
    @Override
    public void prependListener(final T listener) {
        this.checkAgainstExtendedContract(listener);
        super.prependListener(listener);
    }
    
    static {
        log = CoreLogging.messageLogger(PostCommitEventListenerGroupImpl.class);
    }
}
