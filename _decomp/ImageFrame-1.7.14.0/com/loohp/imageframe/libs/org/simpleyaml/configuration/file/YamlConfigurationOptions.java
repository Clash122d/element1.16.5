// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.file;

import java.util.Iterator;
import java.util.HashMap;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import java.util.Map;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.Configuration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.MemoryConfigurationOptions;
import java.util.Objects;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormat;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;
import java.nio.charset.Charset;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.CommentFormatter;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlHeaderFormatter;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.MemoryConfiguration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormatter;

public class YamlConfigurationOptions extends FileConfigurationOptions
{
    private int indentList;
    private YamlCommentFormatter commentFormatter;
    private final QuoteStyleDefaults quoteStyleDefaults;
    private boolean useComments;
    
    protected YamlConfigurationOptions(final YamlConfiguration configuration) {
        super(configuration);
        this.indentList = 2;
        this.quoteStyleDefaults = new QuoteStyleDefaults();
        this.useComments = false;
        this.headerFormatter(new YamlHeaderFormatter());
    }
    
    @Override
    public YamlConfiguration configuration() {
        return (YamlConfiguration)super.configuration();
    }
    
    @Override
    public YamlConfigurationOptions copyDefaults(final boolean value) {
        super.copyDefaults(value);
        return this;
    }
    
    @Override
    public YamlConfigurationOptions pathSeparator(final char value) {
        super.pathSeparator(value);
        return this;
    }
    
    @Override
    public YamlConfigurationOptions charset(final Charset charset) {
        super.charset(charset);
        return this;
    }
    
    @Override
    public YamlConfigurationOptions header(final String header) {
        super.header(header);
        return this;
    }
    
    @Override
    public YamlConfigurationOptions copyHeader(final boolean value) {
        super.copyHeader(value);
        return this;
    }
    
    @Override
    public YamlConfigurationOptions headerFormatter(final CommentFormatter headerFormatter) {
        Validate.isTrue(headerFormatter instanceof YamlHeaderFormatter, "The header formatter must inherit YamlHeaderFormatter");
        super.headerFormatter(headerFormatter);
        return this;
    }
    
    @Override
    public YamlHeaderFormatter headerFormatter() {
        return (YamlHeaderFormatter)super.headerFormatter();
    }
    
    @Override
    public YamlConfigurationOptions indent(final int value) {
        Validate.isTrue(value >= 2, "Indent must be at least 2 characters");
        Validate.isTrue(value <= 9, "Indent cannot be greater than 9 characters");
        super.indent(value);
        return this;
    }
    
    public int indentList() {
        return this.indentList;
    }
    
    public YamlConfigurationOptions indentList(final int value) {
        Validate.isTrue(value >= 0, "List indent must be at least 0 characters");
        Validate.isTrue(value <= this.indent(), "List indent cannot be greater than the indent");
        this.indentList = value;
        return this;
    }
    
    public YamlCommentFormatter commentFormatter() {
        if (this.commentFormatter == null) {
            this.commentFormatter = YamlCommentFormat.DEFAULT.commentFormatter();
        }
        return this.commentFormatter;
    }
    
    public YamlConfigurationOptions commentFormatter(final YamlCommentFormatter commentFormatter) {
        this.commentFormatter = commentFormatter;
        return this;
    }
    
    public YamlConfigurationOptions useComments(final boolean useComments) {
        this.useComments = useComments;
        return this;
    }
    
    public boolean useComments() {
        return this.useComments;
    }
    
    public QuoteStyleDefaults quoteStyleDefaults() {
        return this.quoteStyleDefaults;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof YamlConfigurationOptions)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final YamlConfigurationOptions that = (YamlConfigurationOptions)o;
        return this.indentList == that.indentList && Objects.equals(this.commentFormatter, that.commentFormatter);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.indentList, this.commentFormatter);
    }
    
    public static final class QuoteStyleDefaults
    {
        private final Map<Class<?>, QuoteStyle> typeQuoteStyles;
        private QuoteStyle defaultQuoteStyle;
        
        private QuoteStyleDefaults() {
            this.typeQuoteStyles = new HashMap<Class<?>, QuoteStyle>();
            this.defaultQuoteStyle = defaultQuoteStyle();
        }
        
        public QuoteStyle getDefaultQuoteStyle() {
            return this.defaultQuoteStyle;
        }
        
        public QuoteStyleDefaults setDefaultQuoteStyle(QuoteStyle defaultQuoteStyle) {
            if (defaultQuoteStyle == null) {
                defaultQuoteStyle = defaultQuoteStyle();
            }
            this.defaultQuoteStyle = defaultQuoteStyle;
            return this;
        }
        
        public QuoteStyleDefaults setQuoteStyle(final Class<?> valueClass, final QuoteStyle quoteStyle) {
            if (quoteStyle == null) {
                this.typeQuoteStyles.remove(valueClass);
            }
            else {
                this.typeQuoteStyles.put(valueClass, quoteStyle);
            }
            return this;
        }
        
        public QuoteStyle getQuoteStyle(final Class<?> valueClass) {
            final QuoteStyle quoteStyle = this.getExplicitQuoteStyleInstanceOf(valueClass);
            return (quoteStyle != null) ? quoteStyle : this.getDefaultQuoteStyle();
        }
        
        public Map<Class<?>, QuoteStyle> getQuoteStyles() {
            return this.typeQuoteStyles;
        }
        
        QuoteStyle getExplicitQuoteStyleInstanceOf(final Class<?> valueClass) {
            final QuoteStyle quoteStyle = this.typeQuoteStyles.get(valueClass);
            if (quoteStyle == null && valueClass != null) {
                for (final Class<?> superClass : this.typeQuoteStyles.keySet()) {
                    if (superClass.isAssignableFrom(valueClass)) {
                        return this.typeQuoteStyles.get(superClass);
                    }
                }
            }
            return quoteStyle;
        }
        
        private static QuoteStyle defaultQuoteStyle() {
            return QuoteStyle.PLAIN;
        }
    }
}
