// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.Commentable;

public abstract class YamlImplementationCommentable implements YamlImplementation, Commentable
{
    protected YamlCommentMapper yamlCommentMapper;
    protected YamlConfigurationOptions options;
    
    @Override
    public void setComment(final String path, final String comment, final CommentType type) {
        if (this.yamlCommentMapper != null) {
            this.yamlCommentMapper.setComment(path, comment, type);
        }
    }
    
    @Override
    public String getComment(final String path, final CommentType type) {
        if (this.yamlCommentMapper == null) {
            return null;
        }
        return this.yamlCommentMapper.getComment(path, type);
    }
    
    public YamlCommentMapper getCommentMapper() {
        return this.yamlCommentMapper;
    }
    
    @Override
    public void configure(final YamlConfigurationOptions options) {
        this.options = options;
    }
}
