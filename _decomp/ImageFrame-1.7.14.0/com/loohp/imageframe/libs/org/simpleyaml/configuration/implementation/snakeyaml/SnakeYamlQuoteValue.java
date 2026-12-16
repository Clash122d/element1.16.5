// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import java.util.Collections;
import java.util.HashMap;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.DumperOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import java.util.Map;

public class SnakeYamlQuoteValue
{
    private static final Map<QuoteStyle, DumperOptions.ScalarStyle> QUOTE_SCALAR_STYLES;
    
    public static DumperOptions.ScalarStyle getQuoteScalarStyle(final QuoteStyle quoteStyle) {
        return SnakeYamlQuoteValue.QUOTE_SCALAR_STYLES.get(quoteStyle);
    }
    
    private static Map<QuoteStyle, DumperOptions.ScalarStyle> mapQuoteScalarStyles() {
        final Map<QuoteStyle, DumperOptions.ScalarStyle> map = new HashMap<QuoteStyle, DumperOptions.ScalarStyle>();
        map.put(null, DumperOptions.ScalarStyle.PLAIN);
        map.put(QuoteStyle.PLAIN, DumperOptions.ScalarStyle.PLAIN);
        map.put(QuoteStyle.SINGLE, DumperOptions.ScalarStyle.SINGLE_QUOTED);
        map.put(QuoteStyle.DOUBLE, DumperOptions.ScalarStyle.DOUBLE_QUOTED);
        map.put(QuoteStyle.LITERAL, DumperOptions.ScalarStyle.LITERAL);
        map.put(QuoteStyle.FOLDED, DumperOptions.ScalarStyle.FOLDED);
        return Collections.unmodifiableMap((Map<? extends QuoteStyle, ? extends DumperOptions.ScalarStyle>)map);
    }
    
    static {
        QUOTE_SCALAR_STYLES = mapQuoteScalarStyles();
    }
}
