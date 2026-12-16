// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.file;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormat;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormatter;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationWrapper;

public class YamlFileWrapper extends ConfigurationWrapper<YamlFile>
{
    public YamlFileWrapper(final YamlFile configuration, final String path) {
        super(configuration, path);
    }
    
    protected YamlFileWrapper(final YamlFile configuration, final String path, final YamlFileWrapper parent) {
        super(configuration, path, parent);
    }
    
    public YamlFileWrapper comment(final String comment) {
        ((YamlFile)this.configuration).setComment(this.path, comment, CommentType.BLOCK);
        return this;
    }
    
    public YamlFileWrapper comment(final String comment, final YamlCommentFormatter yamlCommentFormatter) {
        ((YamlFile)this.configuration).setComment(this.path, comment, CommentType.BLOCK, yamlCommentFormatter);
        return this;
    }
    
    public YamlFileWrapper comment(final String comment, final YamlCommentFormat yamlCommentFormat) {
        ((YamlFile)this.configuration).setComment(this.path, comment, CommentType.BLOCK, yamlCommentFormat);
        return this;
    }
    
    public YamlFileWrapper commentSide(final String comment) {
        ((YamlFile)this.configuration).setComment(this.path, comment, CommentType.SIDE);
        return this;
    }
    
    public YamlFileWrapper commentSide(final String comment, final YamlCommentFormatter yamlCommentFormatter) {
        ((YamlFile)this.configuration).setComment(this.path, comment, CommentType.SIDE, yamlCommentFormatter);
        return this;
    }
    
    public YamlFileWrapper commentSide(final String comment, final YamlCommentFormat yamlCommentFormat) {
        ((YamlFile)this.configuration).setComment(this.path, comment, CommentType.SIDE, yamlCommentFormat);
        return this;
    }
    
    public YamlFileWrapper blankLine() {
        this.apply((YamlFile)this.configuration::setBlankLine);
        return this;
    }
    
    @Override
    public YamlFileWrapper path(final String path) {
        return new YamlFileWrapper((YamlFile)this.configuration, path, this);
    }
    
    @Override
    public YamlFileWrapper set(final Object value) {
        super.set(value);
        return this;
    }
    
    @Override
    public YamlFileWrapper setChild(final String child, final Object value) {
        super.setChild(child, value);
        return this;
    }
    
    public YamlFileWrapper set(final Object value, final QuoteStyle quoteStyle) {
        ((YamlFile)this.configuration).set(this.path, value, quoteStyle);
        return this;
    }
    
    public YamlFileWrapper setChild(final String child, final Object value, final QuoteStyle quoteStyle) {
        ((YamlFile)this.configuration).set(this.childPath(child), value, quoteStyle);
        return this;
    }
    
    @Override
    public YamlFileWrapper addDefault(final Object value) {
        super.addDefault(value);
        return this;
    }
    
    @Override
    public YamlFileWrapper addDefault(final String child, final Object value) {
        super.addDefault(child, value);
        return this;
    }
    
    @Override
    public YamlFileWrapper createSection() {
        super.createSection();
        return this;
    }
    
    @Override
    public YamlFileWrapper createSection(final String child) {
        super.createSection(child);
        return this;
    }
    
    @Override
    public YamlFileWrapper parent() {
        if (this.parent == null && this.path != null) {
            final int lastSectionIndex = this.path.lastIndexOf(((YamlFile)this.configuration).options().pathSeparator());
            if (lastSectionIndex >= 0) {
                return new YamlFileWrapper((YamlFile)this.configuration, this.path.substring(0, lastSectionIndex));
            }
        }
        return (YamlFileWrapper)this.parent;
    }
}
