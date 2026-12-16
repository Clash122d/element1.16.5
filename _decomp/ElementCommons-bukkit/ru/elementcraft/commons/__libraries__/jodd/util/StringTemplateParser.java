// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import ru.elementcraft.commons.__libraries__.jodd.bean.BeanUtil;
import java.util.Map;
import java.util.function.Function;

public class StringTemplateParser implements Function<String, String>
{
    public static final String DEFAULT_MACRO_PREFIX = "$";
    public static final String DEFAULT_MACRO_START = "${";
    public static final String DEFAULT_MACRO_END = "}";
    private final Function<String, String> macroResolver;
    private boolean replaceMissingKey;
    private String missingKeyReplacement;
    private boolean resolveEscapes;
    private String macroPrefix;
    private String macroStart;
    private String macroEnd;
    private char escapeChar;
    private boolean parseValues;
    
    public static StringTemplateParser of(final Function<String, String> macroResolver) {
        return new StringTemplateParser(macroResolver);
    }
    
    public static StringTemplateParser ofMap(final Map map) {
        return new StringTemplateParser(macroName -> {
            final Object value = map.get(macroName);
            if (value == null) {
                return null;
            }
            else {
                return value.toString();
            }
        });
    }
    
    public static StringTemplateParser ofBean(final Object context) {
        return new StringTemplateParser(macroName -> {
            final Object value = BeanUtil.declaredSilent.getProperty(context, macroName);
            if (value == null) {
                return null;
            }
            else {
                return value.toString();
            }
        });
    }
    
    public StringTemplateParser(final Function<String, String> macroResolver) {
        this.replaceMissingKey = true;
        this.resolveEscapes = true;
        this.macroPrefix = "$";
        this.macroStart = "${";
        this.macroEnd = "}";
        this.escapeChar = '\\';
        this.macroResolver = macroResolver;
    }
    
    public StringTemplateParser setReplaceMissingKey(final boolean replaceMissingKey) {
        this.replaceMissingKey = replaceMissingKey;
        return this;
    }
    
    public StringTemplateParser setMissingKeyReplacement(final String missingKeyReplacement) {
        this.missingKeyReplacement = missingKeyReplacement;
        return this;
    }
    
    public StringTemplateParser setResolveEscapes(final boolean resolveEscapes) {
        this.resolveEscapes = resolveEscapes;
        return this;
    }
    
    public StringTemplateParser setMacroStart(final String macroStart) {
        this.macroStart = macroStart;
        return this;
    }
    
    public StringTemplateParser setMacroPrefix(final String macroPrefix) {
        this.macroPrefix = macroPrefix;
        return this;
    }
    
    public StringTemplateParser setMacroEnd(final String macroEnd) {
        this.macroEnd = macroEnd;
        return this;
    }
    
    public StringTemplateParser setStrictFormat() {
        this.macroPrefix = null;
        return this;
    }
    
    public StringTemplateParser setEscapeChar(final char escapeChar) {
        this.escapeChar = escapeChar;
        return this;
    }
    
    public StringTemplateParser setParseValues(final boolean parseValues) {
        this.parseValues = parseValues;
        return this;
    }
    
    @Override
    public String apply(String template) {
        final StringBuilder result = new StringBuilder(template.length());
        int i = 0;
        int len = template.length();
        boolean strict;
        if (this.macroPrefix == null) {
            this.macroPrefix = this.macroStart;
            strict = true;
        }
        else {
            strict = false;
        }
        final int prefixLen = this.macroPrefix.length();
        final int startLen = this.macroStart.length();
        final int endLen = this.macroEnd.length();
        while (i < len) {
            int ndx = template.indexOf(this.macroPrefix, i);
            if (ndx == -1) {
                result.append((i == 0) ? template : template.substring(i));
                break;
            }
            int j = ndx - 1;
            boolean escape = false;
            int count = 0;
            while (j >= 0 && template.charAt(j) == this.escapeChar) {
                escape = !escape;
                if (escape) {
                    ++count;
                }
                --j;
            }
            if (this.resolveEscapes) {
                result.append(template.substring(i, ndx - count));
            }
            else {
                result.append(template.substring(i, ndx));
            }
            if (escape) {
                result.append(this.macroPrefix);
                i = ndx + prefixLen;
            }
            else {
                boolean detectedStrictFormat = strict;
                if (!detectedStrictFormat && StringUtil.isSubstringAt(template, this.macroStart, ndx)) {
                    detectedStrictFormat = true;
                }
                int ndx3;
                int ndx2;
                if (!detectedStrictFormat) {
                    for (ndx = (ndx2 = (ndx3 = ndx + prefixLen)); ndx2 < len && CharUtil.isPropertyNameChar(template.charAt(ndx2)); ++ndx2) {}
                    if (ndx2 == len) {
                        --ndx2;
                    }
                    while (ndx2 > ndx && !CharUtil.isAlphaOrDigit(template.charAt(ndx2))) {
                        --ndx2;
                    }
                    if (++ndx2 == ndx3 + 1) {
                        result.append(this.macroPrefix);
                        i = ndx3;
                        continue;
                    }
                }
                else {
                    ndx += startLen;
                    ndx2 = template.indexOf(this.macroEnd, ndx);
                    if (ndx2 == -1) {
                        throw new IllegalArgumentException("Invalid template, unclosed macro at: " + (ndx - startLen));
                    }
                    int n;
                    for (ndx3 = ndx; ndx3 < ndx2; ndx3 = n + startLen) {
                        n = StringUtil.indexOf(template, this.macroStart, ndx3, ndx2);
                        if (n == -1) {
                            break;
                        }
                    }
                }
                final String name = template.substring(ndx3, ndx2);
                Object value = null;
                Label_0590: {
                    if (this.missingKeyReplacement == null) {
                        if (this.replaceMissingKey) {
                            value = this.macroResolver.apply(name);
                            if (value == null) {
                                value = "";
                            }
                            break Label_0590;
                        }
                    }
                    try {
                        value = this.macroResolver.apply(name);
                    }
                    catch (final Exception ignore) {
                        value = null;
                    }
                    if (value == null) {
                        if (this.replaceMissingKey) {
                            value = this.missingKeyReplacement;
                        }
                        else if (detectedStrictFormat) {
                            value = template.substring(ndx3 - startLen, ndx2 + endLen);
                        }
                        else {
                            value = template.substring(ndx3 - 1, ndx2);
                        }
                    }
                }
                if (ndx == ndx3) {
                    String stringValue = value.toString();
                    if (this.parseValues && stringValue.contains(this.macroStart)) {
                        stringValue = this.apply(stringValue);
                    }
                    result.append(stringValue);
                    i = ndx2;
                    if (!detectedStrictFormat) {
                        continue;
                    }
                    i += endLen;
                }
                else {
                    template = template.substring(0, ndx3 - startLen) + value.toString() + template.substring(ndx2 + endLen);
                    len = template.length();
                    i = ndx - startLen;
                }
            }
        }
        return result.toString();
    }
}
