// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Map;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

final class SelectorComponentImpl extends AbstractComponent implements SelectorComponent
{
    private final String pattern;
    
    SelectorComponentImpl(final List<Component> children, final Style style, final String pattern) {
        super(children, style);
        this.pattern = pattern;
    }
    
    @Override
    public String pattern() {
        return this.pattern;
    }
    
    @Override
    public SelectorComponent pattern(final String pattern) {
        if (Objects.equals(this.pattern, pattern)) {
            return this;
        }
        return new SelectorComponentImpl(this.children, this.style, Objects.requireNonNull(pattern, "pattern"));
    }
    
    @Override
    public SelectorComponent children(final List<Component> children) {
        return new SelectorComponentImpl(children, this.style, this.pattern);
    }
    
    @Override
    public SelectorComponent style(final Style style) {
        if (Objects.equals(this.style, style)) {
            return this;
        }
        return new SelectorComponentImpl(this.children, style, this.pattern);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectorComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final SelectorComponent that = (SelectorComponent)other;
        return Objects.equals(this.pattern, that.pattern());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.pattern.hashCode();
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        builder.put("pattern", this.pattern);
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<SelectorComponent, Builder> implements Builder
    {
        private String pattern;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final SelectorComponent component) {
            super(component);
            this.pattern = component.pattern();
        }
        
        @Override
        public Builder pattern(final String pattern) {
            this.pattern = pattern;
            return this;
        }
        
        @Override
        public SelectorComponent build() {
            if (this.pattern == null) {
                throw new IllegalStateException("pattern must be set");
            }
            return new SelectorComponentImpl(this.children, this.buildStyle(), this.pattern);
        }
    }
}
