// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson.bindings;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.gson.JsonObject;
import java.io.IOException;
import java.util.Iterator;
import java.util.Deque;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryException;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.sentry.event.interfaces.StackTraceInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.ExceptionInterface;

public class ExceptionInterfaceBinding implements InterfaceBinding<ExceptionInterface>
{
    private static final String TYPE_PARAMETER = "type";
    private static final String VALUE_PARAMETER = "value";
    private static final String MODULE_PARAMETER = "module";
    private static final String STACKTRACE_PARAMETER = "stacktrace";
    private final InterfaceBinding<StackTraceInterface> stackTraceInterfaceBinding;
    
    public ExceptionInterfaceBinding(final InterfaceBinding<StackTraceInterface> stackTraceInterfaceBinding) {
        this.stackTraceInterfaceBinding = stackTraceInterfaceBinding;
    }
    
    @Override
    public JsonElement writeInterface(final ExceptionInterface exceptionInterface) throws IOException {
        final JsonArray generator = new JsonArray();
        final Deque<SentryException> exceptions = exceptionInterface.getExceptions();
        final Iterator iterator = exceptions.descendingIterator();
        while (iterator.hasNext()) {
            generator.add(this.writeException(iterator.next()));
        }
        return generator;
    }
    
    private JsonObject writeException(final SentryException sentryException) throws IOException {
        final JsonObject generator = new JsonObject();
        generator.addProperty("type", sentryException.getExceptionClassName());
        generator.addProperty("value", sentryException.getExceptionMessage());
        generator.addProperty("module", sentryException.getExceptionPackageName());
        generator.add("stacktrace", this.stackTraceInterfaceBinding.writeInterface(sentryException.getStackTraceInterface()));
        return generator;
    }
}
