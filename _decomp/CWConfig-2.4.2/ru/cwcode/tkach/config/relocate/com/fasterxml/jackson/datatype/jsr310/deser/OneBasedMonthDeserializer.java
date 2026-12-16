// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.exc.InvalidFormatException;
import java.time.Month;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.regex.Pattern;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer;

public class OneBasedMonthDeserializer extends DelegatingDeserializer
{
    private static final long serialVersionUID = 1L;
    private static final Pattern HAS_ONE_OR_TWO_DIGITS;
    
    public OneBasedMonthDeserializer(final JsonDeserializer<?> defaultDeserializer) {
        super(defaultDeserializer);
    }
    
    @Override
    public Object deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        final JsonToken token = parser.currentToken();
        final Month zeroBaseMonth = (Month)this.getDelegatee().deserialize(parser, context);
        if (!this._isNumericValue(parser.getText(), token)) {
            return zeroBaseMonth;
        }
        if (zeroBaseMonth == Month.JANUARY) {
            throw new InvalidFormatException(parser, "Month.JANUARY value not allowed for 1-based Month.", zeroBaseMonth, Month.class);
        }
        return zeroBaseMonth.minus(1L);
    }
    
    private boolean _isNumericValue(final String text, final JsonToken token) {
        return token == JsonToken.VALUE_NUMBER_INT || this._isNumberAsString(text, token);
    }
    
    private boolean _isNumberAsString(final String text, final JsonToken token) {
        return token == JsonToken.VALUE_STRING && OneBasedMonthDeserializer.HAS_ONE_OR_TWO_DIGITS.matcher(text).matches();
    }
    
    @Override
    protected JsonDeserializer<?> newDelegatingInstance(final JsonDeserializer<?> newDelegatee) {
        return new OneBasedMonthDeserializer(newDelegatee);
    }
    
    static {
        HAS_ONE_OR_TWO_DIGITS = Pattern.compile("^\\d{1,2}$");
    }
}
