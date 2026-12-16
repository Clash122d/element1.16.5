// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import com.fasterxml.jackson.core.JsonGenerator;
import de.Keyle.MyPet.util.sentry.event.interfaces.UserInterface;

public class UserInterfaceBinding implements InterfaceBinding<UserInterface>
{
    private static final String ID = "id";
    private static final String USERNAME = "username";
    private static final String EMAIL = "email";
    private static final String IP_ADDRESS = "ip_address";
    private static final String DATA = "data";
    
    @Override
    public void writeInterface(final JsonGenerator generator, final UserInterface userInterface) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("id", userInterface.getId());
        generator.writeStringField("username", userInterface.getUsername());
        generator.writeStringField("email", userInterface.getEmail());
        generator.writeStringField("ip_address", userInterface.getIpAddress());
        if (userInterface.getData() != null && !userInterface.getData().isEmpty()) {
            generator.writeObjectFieldStart("data");
            for (final Map.Entry<String, Object> entry : userInterface.getData().entrySet()) {
                final String name = entry.getKey();
                final Object value = entry.getValue();
                if (value == null) {
                    generator.writeNullField(name);
                }
                else {
                    generator.writeObjectField(name, value);
                }
            }
            generator.writeEndObject();
        }
        generator.writeEndObject();
    }
}
