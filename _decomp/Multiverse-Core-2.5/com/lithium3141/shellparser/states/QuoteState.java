// 
// Decompiled by Procyon v0.6.0
// 

package com.lithium3141.shellparser.states;

import com.lithium3141.shellparser.ParseException;
import java.util.List;

public class QuoteState extends State
{
    char quote;
    
    public QuoteState(final char quote) {
        this.quote = quote;
    }
    
    @Override
    public List<String> parse(final String parsing, final String accumulator, final List<String> parsed, final State referrer) throws ParseException {
        if (parsing.length() == 0) {
            throw new ParseException("Mismatched quote character: " + this.quote);
        }
        final char c = (char)parsing.getBytes()[0];
        if (c == '\\') {
            return new EscapeState().parse(parsing.substring(1), accumulator, parsed, this);
        }
        if (c == this.quote) {
            return new StartState().parse(parsing.substring(1), accumulator, parsed, this);
        }
        return new QuoteState(this.quote).parse(parsing.substring(1), String.valueOf(accumulator) + c, parsed, this);
    }
}
