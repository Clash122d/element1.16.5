// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.regex.Pattern;

public class ScalarMonth extends Scalar
{
    private static final Pattern MONTH_PATTERN;
    
    static {
        MONTH_PATTERN = Pattern.compile("^\\d\\d?$");
    }
    
    public ScalarMonth(final Integer type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-month-" + ((Tag<Object>)this).getType();
    }
    
    public static ScalarMonth scan(final Token token, final Token postToken, final Options options) {
        if (ScalarMonth.MONTH_PATTERN.matcher(token.getWord()).matches()) {
            final int scalarValue = Integer.parseInt(token.getWord());
            if (scalarValue <= 12 && (postToken == null || !Scalar.TIMES.contains(postToken.getWord()))) {
                return new ScalarMonth(scalarValue);
            }
        }
        return null;
    }
}
