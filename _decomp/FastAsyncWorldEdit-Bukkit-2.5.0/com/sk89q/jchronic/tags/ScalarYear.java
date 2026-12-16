// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.regex.Pattern;

public class ScalarYear extends Scalar
{
    public static final Pattern YEAR_PATTERN;
    
    static {
        YEAR_PATTERN = Pattern.compile("^([1-9]\\d)?\\d\\d?$");
    }
    
    public ScalarYear(final Integer type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-year-" + ((Tag<Object>)this).getType();
    }
    
    public static ScalarYear scan(final Token token, final Token postToken, final Options options) {
        if (ScalarYear.YEAR_PATTERN.matcher(token.getWord()).matches()) {
            int scalarValue = Integer.parseInt(token.getWord());
            if (postToken == null || !Scalar.TIMES.contains(postToken.getWord())) {
                if (scalarValue <= 37) {
                    scalarValue += 2000;
                }
                else if (scalarValue <= 137 && scalarValue >= 69) {
                    scalarValue += 1900;
                }
                return new ScalarYear(scalarValue);
            }
        }
        return null;
    }
}
