// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import java.util.List;
import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArrayUtils;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Validate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import java.util.regex.Pattern;

final class RegexTokenizer implements CharSequenceTokenizer<CharSequence>
{
    private static final Pattern PATTERN;
    static final RegexTokenizer INSTANCE;
    
    @Override
    public CharSequence[] apply(final CharSequence text) {
        Validate.isTrue(StringUtils.isNotBlank(text), "Invalid text", new Object[0]);
        final Matcher matcher = RegexTokenizer.PATTERN.matcher(text);
        final List<String> tokens = new ArrayList<String>();
        while (matcher.find()) {
            tokens.add(matcher.group(0));
        }
        return tokens.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }
    
    static {
        PATTERN = Pattern.compile("(\\w)+");
        INSTANCE = new RegexTokenizer();
    }
}
