// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson.bindings;

import java.io.IOException;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.sentry.event.interfaces.UserInterface;

public class UserInterfaceBinding implements InterfaceBinding<UserInterface>
{
    private static final String ID = "id";
    
    @Override
    public JsonElement writeInterface(final UserInterface userInterface) {
        final JsonObject generator = new JsonObject();
        generator.addProperty("id", userInterface.getId());
        return generator;
    }
}
