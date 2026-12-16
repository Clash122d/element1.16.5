// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import com.sk89q.jchronic.utils.StringUtils;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public class Scalar extends Tag<Integer>
{
    private static final Pattern SCALAR_PATTERN;
    public static Set<String> TIMES;
    
    static {
        SCALAR_PATTERN = Pattern.compile("^\\d*$");
        (Scalar.TIMES = new HashSet<String>()).add("am");
        Scalar.TIMES.add("pm");
        Scalar.TIMES.add("morning");
        Scalar.TIMES.add("afternoon");
        Scalar.TIMES.add("evening");
        Scalar.TIMES.add("night");
    }
    
    public Scalar(final Integer type) {
        super(type);
    }
    
    public static List<Token> scan(final List<Token> tokens, final Options options) {
        for (int i = 0; i < tokens.size(); ++i) {
            final Token token = tokens.get(i);
            Token postToken = null;
            if (i < tokens.size() - 1) {
                postToken = tokens.get(i + 1);
            }
            Scalar t = scan(token, postToken, options);
            if (t != null) {
                token.tag(t);
            }
            t = ScalarDay.scan(token, postToken, options);
            if (t != null) {
                token.tag(t);
            }
            t = ScalarMonth.scan(token, postToken, options);
            if (t != null) {
                token.tag(t);
            }
            t = ScalarYear.scan(token, postToken, options);
            if (t != null) {
                token.tag(t);
            }
        }
        return tokens;
    }
    
    public static Scalar scan(final Token token, final Token postToken, final Options options) {
        if (Scalar.SCALAR_PATTERN.matcher(token.getWord()).matches()) {
            if (token.getWord() != null && token.getWord().length() > 0 && (postToken == null || !Scalar.TIMES.contains(postToken.getWord()))) {
                return new Scalar(Integer.valueOf(token.getWord()));
            }
        }
        else {
            final Integer intStrValue = StringUtils.integerValue(token.getWord());
            if (intStrValue != null) {
                return new Scalar(intStrValue);
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "scalar";
    }
}
