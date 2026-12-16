// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

public enum YamlCommentFormat
{
    DEFAULT(YamlCommentFormatter::new), 
    PRETTY(PrettyYamlCommentFormatter::new), 
    BLANK_LINE(BlankLineYamlCommentFormatter::new), 
    RAW(() -> new YamlCommentFormatter().stripPrefix(false).trim(false));
    
    private YamlCommentFormatter yamlCommentFormatter;
    private final YamlCommentFormatterFactory yamlCommentFormatterFactory;
    
    private YamlCommentFormat(final YamlCommentFormatterFactory yamlCommentFormatterFactory) {
        this.yamlCommentFormatterFactory = yamlCommentFormatterFactory;
    }
    
    public YamlCommentFormatter commentFormatter() {
        if (this.yamlCommentFormatter == null) {
            this.buildCommentFormatter();
        }
        return this.yamlCommentFormatter;
    }
    
    private void buildCommentFormatter() {
        this.yamlCommentFormatter = this.yamlCommentFormatterFactory.commentFormatter();
    }
    
    public static void reset() {
        for (final YamlCommentFormat format : values()) {
            if (format.yamlCommentFormatter != null) {
                format.buildCommentFormatter();
            }
        }
    }
    
    @FunctionalInterface
    public interface YamlCommentFormatterFactory
    {
        YamlCommentFormatter commentFormatter();
    }
}
