// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.Objects;
import java.util.regex.Pattern;
import java.util.function.BiFunction;

public class StringTemplateMatcher
{
    private static final Match[] NO_MATCH;
    public static final String DEFAULT_MACRO_PREFIX = "{";
    public static final String DEFAULT_MACRO_SPLIT = ":";
    public static final String DEFAULT_MACRO_END = "}";
    private String prefix;
    private String split;
    private String suffix;
    private final String pattern;
    private final BiFunction<Integer, String, Boolean> REGEX;
    private final BiFunction<Integer, String, Boolean> WILDCARD;
    private BiFunction<Integer, String, Boolean> matchValue;
    private StringTemplateMatcherCompiled compiled;
    
    public static StringTemplateMatcher of(final String pattern) {
        return new StringTemplateMatcher(pattern);
    }
    
    public StringTemplateMatcher(final String pattern) {
        this.prefix = "{";
        this.split = ":";
        this.suffix = "}";
        this.REGEX = new BiFunction<Integer, String, Boolean>() {
            private Pattern[] regexpPattern;
            
            @Override
            public Boolean apply(final Integer macroIndex, final String value) {
                if (this.regexpPattern == null) {
                    this.regexpPattern = new Pattern[StringTemplateMatcher.this.compiled.macrosCount];
                }
                if (this.regexpPattern[macroIndex] == null) {
                    this.regexpPattern[macroIndex] = Pattern.compile(StringTemplateMatcher.this.compiled.patterns[macroIndex]);
                }
                return this.regexpPattern[macroIndex].matcher(value).matches();
            }
        };
        this.WILDCARD = new BiFunction<Integer, String, Boolean>() {
            @Override
            public Boolean apply(final Integer macroIndex, final String value) {
                return Wildcard.matchPath(value, StringTemplateMatcher.this.compiled.patterns[macroIndex]);
            }
        };
        this.matchValue = this.REGEX;
        this.pattern = pattern;
    }
    
    public StringTemplateMatcher setMacroPrefix(final String prefix) {
        this.prefix = Objects.requireNonNull(prefix);
        this.compiled = null;
        return this;
    }
    
    public StringTemplateMatcher setMacroSuffix(final String suffix) {
        this.suffix = Objects.requireNonNull(suffix);
        this.compiled = null;
        return this;
    }
    
    public StringTemplateMatcher setMacroSplit(final String split) {
        this.split = Objects.requireNonNull(split);
        this.compiled = null;
        return this;
    }
    
    public StringTemplateMatcher useWildcardMatch() {
        this.matchValue = this.WILDCARD;
        return this;
    }
    
    public StringTemplateMatcher useRegexMatch() {
        this.matchValue = this.REGEX;
        return this;
    }
    
    public StringTemplateMatcherCompiled compile() {
        if (this.compiled != null) {
            return this.compiled;
        }
        final int macrosCount = StringUtil.count(this.pattern, this.prefix);
        if (macrosCount == 0) {
            return new StringTemplateMatcherCompiled();
        }
        this.compiled = new StringTemplateMatcherCompiled(macrosCount);
        int offset = 0;
        int i = 0;
        while (true) {
            final int[] ndx = StringUtil.indexOfRegion(this.pattern, this.prefix, this.suffix, offset);
            if (ndx == null) {
                break;
            }
            this.compiled.fixed[i] = this.pattern.substring(offset, ndx[0]);
            String name = this.pattern.substring(ndx[1], ndx[2]);
            String pattern = null;
            final int colonNdx = name.indexOf(this.split);
            if (colonNdx != -1) {
                pattern = name.substring(colonNdx + 1).trim();
                name = name.substring(0, colonNdx).trim();
            }
            this.compiled.patterns[i] = pattern;
            this.compiled.names[i] = name;
            offset = ndx[3];
            ++i;
        }
        if (offset < this.pattern.length()) {
            this.compiled.fixed[i] = this.pattern.substring(offset);
        }
        else {
            this.compiled.fixed[i] = "";
        }
        return this.compiled;
    }
    
    public boolean hasMacros() {
        return this.compile().macrosCount != 0;
    }
    
    public boolean matches(final String input) {
        return this.compile().matches(input);
    }
    
    public Match[] match(final String input) {
        return this.compile().match(input);
    }
    
    static {
        NO_MATCH = new Match[0];
    }
    
    public static class Match
    {
        private final String name;
        private final String pattern;
        private final String value;
        
        public Match(final String name, final String pattern, final String value) {
            this.name = name;
            this.pattern = pattern;
            this.value = value;
        }
        
        public String name() {
            return this.name;
        }
        
        public String pattern() {
            return this.pattern;
        }
        
        public String value() {
            return this.value;
        }
    }
    
    public class StringTemplateMatcherCompiled
    {
        private final int macrosCount;
        private final String[] names;
        private final String[] patterns;
        private final String[] fixed;
        
        private StringTemplateMatcherCompiled(final int macrosCount) {
            this.macrosCount = macrosCount;
            this.names = new String[macrosCount];
            this.patterns = new String[macrosCount];
            this.fixed = new String[macrosCount + 1];
        }
        
        private StringTemplateMatcherCompiled() {
            this.macrosCount = 0;
            final String[] empty_ARRAY = StringPool.EMPTY_ARRAY;
            this.fixed = empty_ARRAY;
            this.patterns = empty_ARRAY;
            this.names = empty_ARRAY;
        }
        
        public String[] names() {
            return this.names;
        }
        
        public String[] patterns() {
            return this.patterns;
        }
        
        public int macrosCount() {
            return this.macrosCount;
        }
        
        public boolean matches(final String input) {
            final String[] values = this.process(input, true);
            return values != null;
        }
        
        public Match[] match(final String input) {
            final String[] values = this.process(input, false);
            if (values == null) {
                return StringTemplateMatcher.NO_MATCH;
            }
            final Match[] matches = new Match[this.macrosCount];
            for (int i = 0, valuesLength = values.length; i < valuesLength; ++i) {
                matches[i] = new Match(this.names[i], this.patterns[i], values[i]);
            }
            return matches;
        }
        
        private String[] process(final String input, final boolean match) {
            if (match && !input.startsWith(this.fixed[0])) {
                return null;
            }
            final String[] values = new String[this.macrosCount];
            int offset = this.fixed[0].length();
            int i = 0;
        Label_0217:
            while (i < this.macrosCount) {
                int nexti = i;
                while (true) {
                    while (++nexti <= this.macrosCount) {
                        final String nextFixed = this.fixed[nexti];
                        if (nextFixed.length() != 0) {
                            int ndx;
                            if (nextFixed != null) {
                                ndx = input.indexOf(nextFixed, offset);
                            }
                            else {
                                ndx = input.length();
                            }
                            if (ndx == -1) {
                                return null;
                            }
                            final String macroValue = input.substring(offset, ndx);
                            values[i] = macroValue;
                            if (match && this.patterns[i] != null && !StringTemplateMatcher.this.matchValue.apply(i, macroValue)) {
                                return null;
                            }
                            if (nextFixed == null) {
                                offset = ndx;
                                break Label_0217;
                            }
                            final int nextFixedLength = nextFixed.length();
                            offset = ndx + nextFixedLength;
                            i = nexti;
                            continue Label_0217;
                        }
                    }
                    final String nextFixed = null;
                    continue;
                }
            }
            if (offset != input.length()) {
                return null;
            }
            return values;
        }
    }
}
