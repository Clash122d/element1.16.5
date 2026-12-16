// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Map;
import java.util.Objects;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.format.Style;

final class TextComponentImpl extends AbstractComponent implements TextComponent
{
    static final TextComponent EMPTY;
    static final TextComponent NEWLINE;
    static final TextComponent SPACE;
    private final String content;
    
    private static TextComponent createDirect(final String content) {
        return new TextComponentImpl(TextComponentImpl.EMPTY_COMPONENT_LIST, Style.empty(), content);
    }
    
    TextComponentImpl(final List<Component> children, final Style style, final String content) {
        super(children, style);
        this.content = content;
    }
    
    @Override
    public String content() {
        return this.content;
    }
    
    @Override
    public TextComponent content(final String content) {
        if (Objects.equals(this.content, content)) {
            return this;
        }
        return new TextComponentImpl(this.children, this.style, Objects.requireNonNull(content, "content"));
    }
    
    @Override
    public boolean isEmpty() {
        return this == TextComponentImpl.EMPTY;
    }
    
    @Override
    public TextComponent children(final List<Component> children) {
        return new TextComponentImpl(children, this.style, this.content);
    }
    
    @Override
    public TextComponent style(final Style style) {
        if (Objects.equals(this.style, style)) {
            return this;
        }
        return new TextComponentImpl(this.children, style, this.content);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextComponentImpl)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final TextComponentImpl that = (TextComponentImpl)other;
        return Objects.equals(this.content, that.content);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.content.hashCode();
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        builder.put("content", this.content);
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static {
        EMPTY = createDirect("");
        NEWLINE = createDirect("\n");
        SPACE = createDirect(" ");
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<TextComponent, Builder> implements Builder
    {
        private String content;
        
        BuilderImpl() {
            this.content = "";
        }
        
        BuilderImpl(final TextComponent component) {
            super(component);
            this.content = "";
            this.content = component.content();
        }
        
        @Override
        public Builder content(final String content) {
            this.content = Objects.requireNonNull(content, "content");
            return this;
        }
        
        @Override
        public TextComponent build() {
            if (this.isEmpty()) {
                return TextComponentImpl.EMPTY;
            }
            return new TextComponentImpl(this.children, this.buildStyle(), this.content);
        }
        
        private boolean isEmpty() {
            return this.content.isEmpty() && this.children.isEmpty() && !this.hasStyle();
        }
    }
}
