// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.kyori.adventure.util.Buildable;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Objects;
import net.kyori.adventure.util.Nag;
import java.util.List;
import net.kyori.adventure.text.format.Style;
import java.util.Collections;

final class TextComponentImpl extends AbstractComponent implements TextComponent
{
    private static final boolean WARN_WHEN_LEGACY_FORMATTING_DETECTED;
    private static final char SECTION_CHAR = '§';
    static final TextComponent EMPTY;
    static final TextComponent NEWLINE;
    static final TextComponent SPACE;
    private final String content;
    
    private static TextComponent createDirect(final String content) {
        return new TextComponentImpl(Collections.emptyList(), Style.empty(), content);
    }
    
    TextComponentImpl(final List<? extends ComponentLike> children, final Style style, final String content) {
        super(children, style);
        this.content = content;
        if (TextComponentImpl.WARN_WHEN_LEGACY_FORMATTING_DETECTED && content.indexOf(167) != -1) {
            Nag.print(new LegacyFormattingDetected(this));
        }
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
    public TextComponent children(final List<? extends ComponentLike> children) {
        return new TextComponentImpl(children, this.style, this.content);
    }
    
    @Override
    public TextComponent style(final Style style) {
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
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of(ExaminableProperty.of("content", this.content)), super.examinablePropertiesWithoutChildren());
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static {
        WARN_WHEN_LEGACY_FORMATTING_DETECTED = Boolean.getBoolean(String.join(".", "net", "kyori", "adventure", "text", "warnWhenLegacyFormattingDetected"));
        EMPTY = createDirect("");
        NEWLINE = createDirect("\n");
        SPACE = createDirect(" ");
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<TextComponent, TextComponent.Builder> implements TextComponent.Builder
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
        public TextComponent.Builder content(final String content) {
            this.content = Objects.requireNonNull(content, "content");
            return this;
        }
        
        @Override
        public String content() {
            return this.content;
        }
        
        @Override
        public TextComponent build() {
            if (this.isEmpty()) {
                return Component.empty();
            }
            return new TextComponentImpl(this.children, this.buildStyle(), this.content);
        }
        
        private boolean isEmpty() {
            return this.content.isEmpty() && this.children.isEmpty() && !this.hasStyle();
        }
    }
}
