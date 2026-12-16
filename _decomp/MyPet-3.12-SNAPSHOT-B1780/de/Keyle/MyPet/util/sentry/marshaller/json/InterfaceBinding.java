// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import java.io.IOException;
import com.fasterxml.jackson.core.JsonGenerator;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;

public interface InterfaceBinding<T extends SentryInterface>
{
    void writeInterface(final JsonGenerator p0, final T p1) throws IOException;
}
