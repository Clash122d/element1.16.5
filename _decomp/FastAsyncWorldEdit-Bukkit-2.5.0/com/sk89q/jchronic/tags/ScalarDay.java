// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.regex.Pattern;

public class ScalarDay extends Scalar
{
    private static final Pattern DAY_PATTERN;
    
    static {
        DAY_PATTERN = Pattern.compile("^\\d\\d?$");
    }
    
    public ScalarDay(final Integer type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-day-" + ((Tag<Object>)this).getType();
    }
    
    public static ScalarDay scan(final Token token, final Token postToken, final Options options) {
        if (ScalarDay.DAY_PATTERN.matcher(token.getWord()).matches()) {
            final int scalarValue = Integer.parseInt(token.getWord());
            if (scalarValue <= 31 && (postToken == null || !Scalar.TIMES.contains(postToken.getWord()))) {
                return new ScalarDay(scalarValue);
            }
        }
        return null;
    }
}
