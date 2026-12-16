// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.io.IOException;
import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.util.Util;
import com.fasterxml.jackson.core.JsonGenerator;
import de.Keyle.MyPet.util.sentry.event.interfaces.MessageInterface;

public class MessageInterfaceBinding implements InterfaceBinding<MessageInterface>
{
    public static final int DEFAULT_MAX_MESSAGE_LENGTH = 1000;
    private static final String MESSAGE_PARAMETER = "message";
    private static final String PARAMS_PARAMETER = "params";
    private static final String FORMATTED_PARAMETER = "formatted";
    private final int maxMessageLength;
    
    public MessageInterfaceBinding() {
        this.maxMessageLength = 1000;
    }
    
    public MessageInterfaceBinding(final int maxMessageLength) {
        this.maxMessageLength = maxMessageLength;
    }
    
    @Override
    public void writeInterface(final JsonGenerator generator, final MessageInterface messageInterface) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("message", Util.trimString(messageInterface.getMessage(), this.maxMessageLength));
        generator.writeArrayFieldStart("params");
        for (final String parameter : messageInterface.getParameters()) {
            generator.writeString(parameter);
        }
        generator.writeEndArray();
        if (messageInterface.getFormatted() != null) {
            generator.writeStringField("formatted", Util.trimString(messageInterface.getFormatted(), this.maxMessageLength));
        }
        generator.writeEndObject();
    }
}
