// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.ExceptionMechanism;
import java.io.IOException;
import java.util.Iterator;
import java.util.Deque;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryException;
import com.fasterxml.jackson.core.JsonGenerator;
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
    public void writeInterface(final JsonGenerator generator, final ExceptionInterface exceptionInterface) throws IOException {
        final Deque<SentryException> exceptions = exceptionInterface.getExceptions();
        generator.writeStartArray();
        final Iterator<SentryException> iterator = exceptions.descendingIterator();
        while (iterator.hasNext()) {
            this.writeException(generator, iterator.next());
        }
        generator.writeEndArray();
    }
    
    private void writeException(final JsonGenerator generator, final SentryException sentryException) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("type", sentryException.getExceptionClassName());
        generator.writeStringField("value", sentryException.getExceptionMessage());
        generator.writeStringField("module", sentryException.getExceptionPackageName());
        final ExceptionMechanism exceptionMechanism = sentryException.getExceptionMechanism();
        if (exceptionMechanism != null) {
            generator.writeFieldName("mechanism");
            generator.writeStartObject();
            generator.writeStringField("type", exceptionMechanism.getType());
            generator.writeBooleanField("handled", exceptionMechanism.isHandled());
            generator.writeEndObject();
        }
        generator.writeFieldName("stacktrace");
        this.stackTraceInterfaceBinding.writeInterface(generator, sentryException.getStackTraceInterface());
        generator.writeEndObject();
    }
}
