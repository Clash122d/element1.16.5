// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.util.Objects;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MessageInterface implements SentryInterface
{
    public static final String MESSAGE_INTERFACE = "sentry.interfaces.Message";
    private final String message;
    private final List<String> parameters;
    private final String formatted;
    
    public MessageInterface(final String message) {
        this(message, Collections.emptyList());
    }
    
    public MessageInterface(final String message, final String... params) {
        this(message, Arrays.asList(params));
    }
    
    public MessageInterface(final String message, final List<String> parameters) {
        this(message, parameters, null);
    }
    
    public MessageInterface(final String message, final List<String> parameters, final String formatted) {
        this.message = message;
        this.parameters = Collections.unmodifiableList((List<? extends String>)new ArrayList<String>(parameters));
        this.formatted = formatted;
    }
    
    @Override
    public String getInterfaceName() {
        return "sentry.interfaces.Message";
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public List<String> getParameters() {
        return this.parameters;
    }
    
    public String getFormatted() {
        return this.formatted;
    }
    
    @Override
    public String toString() {
        return "MessageInterface{message='" + this.message + '\'' + ", parameters=" + this.parameters + ", formatted=" + this.formatted + '}';
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageInterface that = (MessageInterface)o;
        return Objects.equals(this.message, that.message) && Objects.equals(this.parameters, that.parameters) && Objects.equals(this.formatted, that.formatted);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.message, this.parameters, this.formatted);
    }
}
