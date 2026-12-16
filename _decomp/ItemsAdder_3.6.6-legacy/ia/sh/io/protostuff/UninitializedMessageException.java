// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public final class UninitializedMessageException extends RuntimeException
{
    private static final long serialVersionUID = -7466929953374883507L;
    public final Object targetMessage;
    public final Schema<?> targetSchema;
    
    public UninitializedMessageException(final Message<?> message) {
        this(message, message.cachedSchema());
    }
    
    public UninitializedMessageException(final Object targetMessage, final Schema<?> targetSchema) {
        this.targetMessage = targetMessage;
        this.targetSchema = targetSchema;
    }
    
    public UninitializedMessageException(final String s, final Message<?> message) {
        this(s, message, message.cachedSchema());
    }
    
    public UninitializedMessageException(final String message, final Object targetMessage, final Schema<?> targetSchema) {
        super(message);
        this.targetMessage = targetMessage;
        this.targetSchema = targetSchema;
    }
    
    public <T> T getTargetMessage() {
        return (T)this.targetMessage;
    }
    
    public <T> Schema<T> getTargetSchema() {
        return (Schema<T>)this.targetSchema;
    }
}
