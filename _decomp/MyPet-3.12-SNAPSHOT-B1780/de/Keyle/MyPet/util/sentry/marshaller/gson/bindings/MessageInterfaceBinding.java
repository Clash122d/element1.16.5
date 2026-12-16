// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson.bindings;

import java.io.IOException;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.util.Iterator;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.util.sentry.util.Util;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.gson.JsonElement;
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
    public JsonElement writeInterface(final MessageInterface messageInterface) {
        final JsonObject generator = new JsonObject();
        generator.addProperty("message", Util.trimString(messageInterface.getMessage(), this.maxMessageLength));
        final JsonArray params = new JsonArray();
        for (final String parameter : messageInterface.getParameters()) {
            params.add(parameter);
        }
        generator.add("params", params);
        if (messageInterface.getFormatted() != null) {
            generator.addProperty("formatted", Util.trimString(messageInterface.getFormatted(), this.maxMessageLength));
        }
        return generator;
    }
}
