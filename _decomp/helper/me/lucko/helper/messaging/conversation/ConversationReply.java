// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.conversation;

import javax.annotation.Nonnull;
import java.util.concurrent.Future;
import java.util.concurrent.CompletableFuture;
import java.util.Objects;
import me.lucko.helper.promise.Promise;

public final class ConversationReply<R extends ConversationMessage>
{
    private static final ConversationReply<?> NO_REPLY;
    private final Promise<R> reply;
    
    public static <R extends ConversationMessage> ConversationReply<R> noReply() {
        return (ConversationReply<R>)ConversationReply.NO_REPLY;
    }
    
    public static <R extends ConversationMessage> ConversationReply<R> of(final R reply) {
        Objects.requireNonNull(reply, "reply");
        return new ConversationReply<R>(Promise.completed(reply));
    }
    
    public static <R extends ConversationMessage> ConversationReply<R> ofCompletableFuture(final CompletableFuture<R> futureReply) {
        Objects.requireNonNull(futureReply, "futureReply");
        return new ConversationReply<R>(Promise.wrapFuture(futureReply));
    }
    
    public static <R extends ConversationMessage> ConversationReply<R> ofPromise(final Promise<R> promiseReply) {
        Objects.requireNonNull(promiseReply, "promiseReply");
        return new ConversationReply<R>(promiseReply);
    }
    
    private ConversationReply(final Promise<R> reply) {
        this.reply = reply;
    }
    
    public boolean hasReply() {
        return this.reply != null;
    }
    
    @Nonnull
    public Promise<R> getReply() {
        if (this.reply == null) {
            throw new IllegalStateException("No reply present");
        }
        return this.reply;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationReply)) {
            return false;
        }
        final ConversationReply<?> other = (ConversationReply<?>)obj;
        return Objects.equals(this.reply, other.reply);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.reply);
    }
    
    @Override
    public String toString() {
        return (this.reply != null) ? String.format("ConversationReply[%s]", this.reply) : "ConversationReply.noReply";
    }
    
    static {
        NO_REPLY = new ConversationReply<Object>(null);
    }
}
