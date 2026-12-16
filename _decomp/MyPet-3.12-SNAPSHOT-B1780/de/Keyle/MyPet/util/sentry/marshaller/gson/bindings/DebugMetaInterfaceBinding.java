// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson.bindings;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.util.Iterator;
import de.Keyle.MyPet.util.gson.JsonArray;
import java.io.IOException;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.sentry.event.interfaces.DebugMetaInterface;

public class DebugMetaInterfaceBinding implements InterfaceBinding<DebugMetaInterface>
{
    private static final String IMAGES = "images";
    private static final String UUID = "uuid";
    private static final String TYPE = "type";
    
    @Override
    public JsonElement writeInterface(final DebugMetaInterface debugMetaInterface) throws IOException {
        final JsonObject generator = new JsonObject();
        this.writeDebugImages(generator, debugMetaInterface);
        return generator;
    }
    
    private void writeDebugImages(final JsonObject generator, final DebugMetaInterface debugMetaInterface) throws IOException {
        final JsonArray images = new JsonArray();
        for (final DebugMetaInterface.DebugImage debugImage : debugMetaInterface.getDebugImages()) {
            final JsonObject image = new JsonObject();
            image.addProperty("uuid", debugImage.getUuid());
            image.addProperty("type", debugImage.getType());
            images.add(image);
        }
        generator.add("images", images);
    }
}
