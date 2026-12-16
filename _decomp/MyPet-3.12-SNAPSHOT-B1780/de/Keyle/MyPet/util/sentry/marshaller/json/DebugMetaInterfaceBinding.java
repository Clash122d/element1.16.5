// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.util.Iterator;
import java.io.IOException;
import com.fasterxml.jackson.core.JsonGenerator;
import de.Keyle.MyPet.util.sentry.event.interfaces.DebugMetaInterface;

public class DebugMetaInterfaceBinding implements InterfaceBinding<DebugMetaInterface>
{
    private static final String IMAGES = "images";
    private static final String UUID = "uuid";
    private static final String TYPE = "type";
    
    @Override
    public void writeInterface(final JsonGenerator generator, final DebugMetaInterface debugMetaInterface) throws IOException {
        generator.writeStartObject();
        this.writeDebugImages(generator, debugMetaInterface);
        generator.writeEndObject();
    }
    
    private void writeDebugImages(final JsonGenerator generator, final DebugMetaInterface debugMetaInterface) throws IOException {
        generator.writeArrayFieldStart("images");
        for (final DebugMetaInterface.DebugImage debugImage : debugMetaInterface.getDebugImages()) {
            generator.writeStartObject();
            generator.writeStringField("uuid", debugImage.getUuid());
            generator.writeStringField("type", debugImage.getType());
            generator.writeEndObject();
        }
        generator.writeEndArray();
    }
}
