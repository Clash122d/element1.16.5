// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta;

import java.lang.reflect.Type;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.regex.Pattern;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;

public interface Constraint<V>
{
    void validate(final V value) throws SerializationException;
    
    default <T extends Annotation> Factory<T, Object> required() {
        return (data, type) -> value -> {
            if (value == null) {
                throw new SerializationException("A value is required for this field");
            }
        };
    }
    
    default Factory<Matches, String> pattern() {
        return (data, type) -> {
            final Pattern test = Pattern.compile(data.value(), data.flags());
            final MessageFormat format = new MessageFormat(data.failureMessage(), Locale.getDefault());
            return (Constraint<String>)(value -> {
                if (value != null) {
                    final Matcher match = test.matcher(value);
                    if (!match.matches()) {
                        new SerializationException(format.format(new Object[] { value, data.value() }));
                        throw;
                    }
                }
            });
        };
    }
    
    default Factory<Matches, String> localizedPattern(final ResourceBundle bundle) {
        return (data, type) -> {
            final Pattern test = Pattern.compile(data.value(), data.flags());
            final MessageFormat format = new MessageFormat(Localization.key(bundle, data.failureMessage()), bundle.getLocale());
            return (Constraint<String>)(value -> {
                if (value != null) {
                    final Matcher match = test.matcher(value);
                    if (!match.matches()) {
                        new SerializationException(format.format(new Object[] { value, data.value() }));
                        throw;
                    }
                }
            });
        };
    }
    
    public interface Factory<A extends Annotation, V>
    {
        Constraint<V> make(final A data, final Type type);
    }
}
