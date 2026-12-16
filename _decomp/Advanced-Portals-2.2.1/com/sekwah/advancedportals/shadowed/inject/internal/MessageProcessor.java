// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.Guice;
import java.util.logging.Level;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import java.util.logging.Logger;

final class MessageProcessor extends AbstractProcessor
{
    private static final Logger logger;
    
    MessageProcessor(final Errors errors) {
        super(errors);
    }
    
    @Override
    public Boolean visit(final Message message) {
        if (message.getCause() != null) {
            final String rootMessage = getRootMessage(message.getCause());
            final Logger logger = MessageProcessor.logger;
            final Level info = Level.INFO;
            final String original = "An exception was caught and reported. Message: ";
            final String value = String.valueOf(rootMessage);
            logger.log(info, (value.length() != 0) ? original.concat(value) : new String(original), message.getCause());
        }
        this.errors.addMessage(message);
        return true;
    }
    
    public static String getRootMessage(final Throwable t) {
        final Throwable cause = t.getCause();
        return (cause == null) ? t.toString() : getRootMessage(cause);
    }
    
    static {
        logger = Logger.getLogger(Guice.class.getName());
    }
}
