// 
// Decompiled by Procyon v0.6.0
// 

package com.lithium3141.shellparser.states;

import com.lithium3141.shellparser.ParseException;
import java.util.List;

public class StartState extends State
{
    @Override
    public List<String> parse(final String parsing, final String accumulator, final List<String> parsed, final State referrer) throws ParseException {
        if (parsing.length() == 0) {
            if (accumulator.length() > 0) {
                parsed.add(accumulator);
            }
            return parsed;
        }
        final char c = (char)parsing.getBytes()[0];
        if (c == ' ') {
            if (accumulator.length() > 0) {
                parsed.add(accumulator);
            }
            return new StartState().parse(parsing.substring(1), "", parsed, this);
        }
        if (c == '\\') {
            return new EscapeState().parse(parsing.substring(1), accumulator, parsed, this);
        }
        if (c == '\"' || c == '\'') {
            return new QuoteState(c).parse(parsing.substring(1), accumulator, parsed, this);
        }
        return new StartState().parse(parsing.substring(1), String.valueOf(accumulator) + c, parsed, this);
    }
}
