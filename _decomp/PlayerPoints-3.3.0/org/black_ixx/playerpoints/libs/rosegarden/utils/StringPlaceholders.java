// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.utils;

import java.util.Objects;
import java.util.HashMap;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import com.google.common.cache.LoadingCache;

public final class StringPlaceholders
{
    private static final StringPlaceholders EMPTY;
    private static final LoadingCache<String, Pattern> PATTERN_CACHE;
    private final String startDelimiter;
    private final String endDelimiter;
    private final Map<String, String> placeholders;
    
    private StringPlaceholders(final Map<String, String> placeholders, final String startDelimiter, final String endDelimiter) {
        this.placeholders = Collections.unmodifiableMap((Map<? extends String, ? extends String>)placeholders);
        this.startDelimiter = startDelimiter;
        this.endDelimiter = endDelimiter;
    }
    
    public String apply(String string) {
        for (final String key : this.placeholders.keySet()) {
            final String patternKey = Pattern.quote(this.startDelimiter + key + this.endDelimiter);
            final Pattern pattern = (Pattern)StringPlaceholders.PATTERN_CACHE.getUnchecked((Object)patternKey);
            string = pattern.matcher(string).replaceAll(Matcher.quoteReplacement(this.placeholders.get(key)));
        }
        return string;
    }
    
    public Map<String, String> getPlaceholders() {
        return this.placeholders;
    }
    
    public String getStartDelimiter() {
        return this.startDelimiter;
    }
    
    public String getEndDelimiter() {
        return this.endDelimiter;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static Builder builder(final String placeholder, final Object value) {
        return new Builder().add(placeholder, value);
    }
    
    public static StringPlaceholders empty() {
        return StringPlaceholders.EMPTY;
    }
    
    public static StringPlaceholders of(final String placeholder, final Object value) {
        return builder(placeholder, value).build();
    }
    
    public static StringPlaceholders of(final String placeholder1, final Object value1, final String placeholder2, final Object value2) {
        return builder(placeholder1, value1).add(placeholder2, value2).build();
    }
    
    public static StringPlaceholders of(final String placeholder1, final Object value1, final String placeholder2, final Object value2, final String placeholder3, final Object value3) {
        return builder(placeholder1, value1).add(placeholder2, value2).add(placeholder3, value3).build();
    }
    
    public static StringPlaceholders of(final String placeholder1, final Object value1, final String placeholder2, final Object value2, final String placeholder3, final Object value3, final String placeholder4, final Object value4) {
        return builder(placeholder1, value1).add(placeholder2, value2).add(placeholder3, value3).add(placeholder4, value4).build();
    }
    
    public static StringPlaceholders of(final String placeholder1, final Object value1, final String placeholder2, final Object value2, final String placeholder3, final Object value3, final String placeholder4, final Object value4, final String placeholder5, final Object value5) {
        return builder(placeholder1, value1).add(placeholder2, value2).add(placeholder3, value3).add(placeholder4, value4).add(placeholder5, value5).build();
    }
    
    static {
        EMPTY = new StringPlaceholders(Collections.emptyMap(), "%", "%");
        PATTERN_CACHE = CacheBuilder.newBuilder().concurrencyLevel(2).expireAfterAccess(1L, TimeUnit.MINUTES).build((CacheLoader)new CacheLoader<String, Pattern>() {
            public Pattern load(final String key) throws Exception {
                return Pattern.compile(key);
            }
        });
    }
    
    public static class Builder
    {
        private String startDelimiter;
        private String endDelimiter;
        private final Map<String, String> placeholders;
        
        private Builder() {
            this.startDelimiter = "%";
            this.endDelimiter = "%";
            this.placeholders = new HashMap<String, String>();
        }
        
        public Builder add(final String placeholder, final Object value) {
            this.placeholders.put(placeholder, Objects.toString(value, "null"));
            return this;
        }
        
        public Builder addSanitized(final String placeholder, final Object value) {
            this.placeholders.put(placeholder, Objects.toString(value, "null").replace("%", ""));
            return this;
        }
        
        public Builder delimiters(final String startDelimiter, final String endDelimiter) {
            this.startDelimiter = startDelimiter;
            this.endDelimiter = endDelimiter;
            return this;
        }
        
        public Builder addAll(final StringPlaceholders placeholders) {
            return this.addAll(placeholders.getPlaceholders());
        }
        
        public Builder addAll(final Map<String, String> placeholders) {
            this.placeholders.putAll(placeholders);
            return this;
        }
        
        public StringPlaceholders build() {
            return new StringPlaceholders(this.placeholders, this.startDelimiter, this.endDelimiter, null);
        }
    }
}
