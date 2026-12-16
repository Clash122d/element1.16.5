// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson.bindings;

import java.io.IOException;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;

public interface InterfaceBinding<T extends SentryInterface>
{
    JsonElement writeInterface(final T p0) throws IOException;
}
