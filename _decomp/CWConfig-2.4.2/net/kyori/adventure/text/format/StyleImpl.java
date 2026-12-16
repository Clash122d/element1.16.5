// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.format;

import net.kyori.adventure.util.Buildable;
import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Set;
import net.kyori.adventure.text.event.HoverEventSource;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.key.Key;

final class StyleImpl implements Style
{
    static final StyleImpl EMPTY;
    private static final TextDecoration[] DECORATIONS;
    private final Key font;
    private final TextColor color;
    private final TextDecoration.State obfuscated;
    private final TextDecoration.State bold;
    private final TextDecoration.State strikethrough;
    private final TextDecoration.State underlined;
    private final TextDecoration.State italic;
    private final ClickEvent clickEvent;
    private final HoverEvent<?> hoverEvent;
    private final String insertion;
    
    static void decorate(final Builder builder, final TextDecoration[] decorations) {
        for (int i = 0, length = decorations.length; i < length; ++i) {
            final TextDecoration decoration = decorations[i];
            builder.decoration(decoration, true);
        }
    }
    
    StyleImpl(final Key font, final TextColor color, final TextDecoration.State obfuscated, final TextDecoration.State bold, final TextDecoration.State strikethrough, final TextDecoration.State underlined, final TextDecoration.State italic, final ClickEvent clickEvent, final HoverEvent<?> hoverEvent, final String insertion) {
        this.font = font;
        this.color = color;
        this.obfuscated = obfuscated;
        this.bold = bold;
        this.strikethrough = strikethrough;
        this.underlined = underlined;
        this.italic = italic;
        this.clickEvent = clickEvent;
        this.hoverEvent = hoverEvent;
        this.insertion = insertion;
    }
    
    @Override
    public Key font() {
        return this.font;
    }
    
    @Override
    public Style font(final Key font) {
        if (Objects.equals(this.font, font)) {
            return this;
        }
        return new StyleImpl(font, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
    }
    
    @Override
    public TextColor color() {
        return this.color;
    }
    
    @Override
    public Style color(final TextColor color) {
        if (Objects.equals(this.color, color)) {
            return this;
        }
        return new StyleImpl(this.font, color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
    }
    
    @Override
    public Style colorIfAbsent(final TextColor color) {
        if (this.color == null) {
            return this.color(color);
        }
        return this;
    }
    
    @Override
    public TextDecoration.State decoration(final TextDecoration decoration) {
        if (decoration == TextDecoration.BOLD) {
            return this.bold;
        }
        if (decoration == TextDecoration.ITALIC) {
            return this.italic;
        }
        if (decoration == TextDecoration.UNDERLINED) {
            return this.underlined;
        }
        if (decoration == TextDecoration.STRIKETHROUGH) {
            return this.strikethrough;
        }
        if (decoration == TextDecoration.OBFUSCATED) {
            return this.obfuscated;
        }
        throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
    }
    
    @Override
    public Style decoration(final TextDecoration decoration, final TextDecoration.State state) {
        Objects.requireNonNull(state, "state");
        if (decoration == TextDecoration.BOLD) {
            return new StyleImpl(this.font, this.color, this.obfuscated, state, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.ITALIC) {
            return new StyleImpl(this.font, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, state, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.UNDERLINED) {
            return new StyleImpl(this.font, this.color, this.obfuscated, this.bold, this.strikethrough, state, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.STRIKETHROUGH) {
            return new StyleImpl(this.font, this.color, this.obfuscated, this.bold, state, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (decoration == TextDecoration.OBFUSCATED) {
            return new StyleImpl(this.font, this.color, state, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
    }
    
    @Override
    public Map<TextDecoration, TextDecoration.State> decorations() {
        final Map<TextDecoration, TextDecoration.State> decorations = new EnumMap<TextDecoration, TextDecoration.State>(TextDecoration.class);
        for (int i = 0, length = StyleImpl.DECORATIONS.length; i < length; ++i) {
            final TextDecoration decoration = StyleImpl.DECORATIONS[i];
            final TextDecoration.State value = this.decoration(decoration);
            decorations.put(decoration, value);
        }
        return decorations;
    }
    
    @Override
    public Style decorations(final Map<TextDecoration, TextDecoration.State> decorations) {
        final TextDecoration.State obfuscated = decorations.getOrDefault(TextDecoration.OBFUSCATED, this.obfuscated);
        final TextDecoration.State bold = decorations.getOrDefault(TextDecoration.BOLD, this.bold);
        final TextDecoration.State strikethrough = decorations.getOrDefault(TextDecoration.STRIKETHROUGH, this.strikethrough);
        final TextDecoration.State underlined = decorations.getOrDefault(TextDecoration.UNDERLINED, this.underlined);
        final TextDecoration.State italic = decorations.getOrDefault(TextDecoration.ITALIC, this.italic);
        return new StyleImpl(this.font, this.color, obfuscated, bold, strikethrough, underlined, italic, this.clickEvent, this.hoverEvent, this.insertion);
    }
    
    @Override
    public ClickEvent clickEvent() {
        return this.clickEvent;
    }
    
    @Override
    public Style clickEvent(final ClickEvent event) {
        return new StyleImpl(this.font, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, event, this.hoverEvent, this.insertion);
    }
    
    @Override
    public HoverEvent<?> hoverEvent() {
        return this.hoverEvent;
    }
    
    @Override
    public Style hoverEvent(final HoverEventSource<?> source) {
        return new StyleImpl(this.font, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, HoverEventSource.unbox(source), this.insertion);
    }
    
    @Override
    public String insertion() {
        return this.insertion;
    }
    
    @Override
    public Style insertion(final String insertion) {
        if (Objects.equals(this.insertion, insertion)) {
            return this;
        }
        return new StyleImpl(this.font, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, insertion);
    }
    
    @Override
    public Style merge(final Style that, final Merge.Strategy strategy, final Set<Merge> merges) {
        if (that.isEmpty() || strategy == Merge.Strategy.NEVER || merges.isEmpty()) {
            return this;
        }
        if (this.isEmpty() && Merge.hasAll(merges)) {
            return that;
        }
        final Builder builder = this.toBuilder();
        builder.merge(that, strategy, merges);
        return builder.build();
    }
    
    @Override
    public boolean isEmpty() {
        return this == StyleImpl.EMPTY;
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("color", this.color), ExaminableProperty.of("obfuscated", this.obfuscated), ExaminableProperty.of("bold", this.bold), ExaminableProperty.of("strikethrough", this.strikethrough), ExaminableProperty.of("underlined", this.underlined), ExaminableProperty.of("italic", this.italic), ExaminableProperty.of("clickEvent", this.clickEvent), ExaminableProperty.of("hoverEvent", this.hoverEvent), ExaminableProperty.of("insertion", this.insertion), ExaminableProperty.of("font", this.font) });
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleImpl)) {
            return false;
        }
        final StyleImpl that = (StyleImpl)other;
        return Objects.equals(this.color, that.color) && this.obfuscated == that.obfuscated && this.bold == that.bold && this.strikethrough == that.strikethrough && this.underlined == that.underlined && this.italic == that.italic && Objects.equals(this.clickEvent, that.clickEvent) && Objects.equals(this.hoverEvent, that.hoverEvent) && Objects.equals(this.insertion, that.insertion) && Objects.equals(this.font, that.font);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hashCode(this.color);
        result = 31 * result + this.obfuscated.hashCode();
        result = 31 * result + this.bold.hashCode();
        result = 31 * result + this.strikethrough.hashCode();
        result = 31 * result + this.underlined.hashCode();
        result = 31 * result + this.italic.hashCode();
        result = 31 * result + Objects.hashCode(this.clickEvent);
        result = 31 * result + Objects.hashCode(this.hoverEvent);
        result = 31 * result + Objects.hashCode(this.insertion);
        result = 31 * result + Objects.hashCode(this.font);
        return result;
    }
    
    static {
        EMPTY = new StyleImpl(null, null, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, TextDecoration.State.NOT_SET, null, null, null);
        DECORATIONS = TextDecoration.values();
    }
    
    static final class BuilderImpl implements Builder
    {
        Key font;
        TextColor color;
        TextDecoration.State obfuscated;
        TextDecoration.State bold;
        TextDecoration.State strikethrough;
        TextDecoration.State underlined;
        TextDecoration.State italic;
        ClickEvent clickEvent;
        HoverEvent<?> hoverEvent;
        String insertion;
        
        BuilderImpl() {
            this.obfuscated = TextDecoration.State.NOT_SET;
            this.bold = TextDecoration.State.NOT_SET;
            this.strikethrough = TextDecoration.State.NOT_SET;
            this.underlined = TextDecoration.State.NOT_SET;
            this.italic = TextDecoration.State.NOT_SET;
        }
        
        BuilderImpl(final StyleImpl style) {
            this.obfuscated = TextDecoration.State.NOT_SET;
            this.bold = TextDecoration.State.NOT_SET;
            this.strikethrough = TextDecoration.State.NOT_SET;
            this.underlined = TextDecoration.State.NOT_SET;
            this.italic = TextDecoration.State.NOT_SET;
            this.color = style.color;
            this.obfuscated = style.obfuscated;
            this.bold = style.bold;
            this.strikethrough = style.strikethrough;
            this.underlined = style.underlined;
            this.italic = style.italic;
            this.clickEvent = style.clickEvent;
            this.hoverEvent = style.hoverEvent;
            this.insertion = style.insertion;
            this.font = style.font;
        }
        
        @Override
        public Builder font(final Key font) {
            this.font = font;
            return this;
        }
        
        @Override
        public Builder color(final TextColor color) {
            this.color = color;
            return this;
        }
        
        @Override
        public Builder colorIfAbsent(final TextColor color) {
            if (this.color == null) {
                this.color = color;
            }
            return this;
        }
        
        @Override
        public Builder decorate(final TextDecoration decoration) {
            return this.decoration(decoration, TextDecoration.State.TRUE);
        }
        
        @Override
        public Builder decorate(final TextDecoration... decorations) {
            for (int i = 0, length = decorations.length; i < length; ++i) {
                this.decorate(decorations[i]);
            }
            return this;
        }
        
        @Override
        public Builder decoration(final TextDecoration decoration, final TextDecoration.State state) {
            Objects.requireNonNull(state, "state");
            if (decoration == TextDecoration.BOLD) {
                this.bold = state;
                return this;
            }
            if (decoration == TextDecoration.ITALIC) {
                this.italic = state;
                return this;
            }
            if (decoration == TextDecoration.UNDERLINED) {
                this.underlined = state;
                return this;
            }
            if (decoration == TextDecoration.STRIKETHROUGH) {
                this.strikethrough = state;
                return this;
            }
            if (decoration == TextDecoration.OBFUSCATED) {
                this.obfuscated = state;
                return this;
            }
            throw new IllegalArgumentException(String.format("unknown decoration '%s'", decoration));
        }
        
        @Override
        public Builder clickEvent(final ClickEvent event) {
            this.clickEvent = event;
            return this;
        }
        
        @Override
        public Builder hoverEvent(final HoverEventSource<?> source) {
            this.hoverEvent = HoverEventSource.unbox(source);
            return this;
        }
        
        @Override
        public Builder insertion(final String insertion) {
            this.insertion = insertion;
            return this;
        }
        
        @Override
        public Builder merge(final Style that, final Merge.Strategy strategy, final Set<Merge> merges) {
            if (that.isEmpty() || strategy == Merge.Strategy.NEVER || merges.isEmpty()) {
                return this;
            }
            final MergeLogic logic = mergeLogic(strategy);
            if (merges.contains(Merge.COLOR)) {
                final TextColor color = that.color();
                if (color != null && logic.mergeColor(this, color)) {
                    this.color(color);
                }
            }
            if (merges.contains(Merge.DECORATIONS)) {
                for (int i = 0, length = StyleImpl.DECORATIONS.length; i < length; ++i) {
                    final TextDecoration decoration = StyleImpl.DECORATIONS[i];
                    final TextDecoration.State state = that.decoration(decoration);
                    if (state != TextDecoration.State.NOT_SET && logic.mergeDecoration(this, decoration)) {
                        this.decoration(decoration, state);
                    }
                }
            }
            if (merges.contains(Merge.EVENTS)) {
                final ClickEvent clickEvent = that.clickEvent();
                if (clickEvent != null && logic.mergeClickEvent(this, clickEvent)) {
                    this.clickEvent(clickEvent);
                }
                final HoverEvent<?> hoverEvent = that.hoverEvent();
                if (hoverEvent != null && logic.mergeHoverEvent(this, hoverEvent)) {
                    this.hoverEvent(hoverEvent);
                }
            }
            if (merges.contains(Merge.INSERTION)) {
                final String insertion = that.insertion();
                if (insertion != null && logic.mergeInsertion(this, insertion)) {
                    this.insertion(insertion);
                }
            }
            if (merges.contains(Merge.FONT)) {
                final Key font = that.font();
                if (font != null && logic.mergeFont(this, font)) {
                    this.font(font);
                }
            }
            return this;
        }
        
        private static MergeLogic mergeLogic(final Merge.Strategy strategy) {
            if (strategy == Merge.Strategy.ALWAYS) {
                return MergeLogic.Constant.TRUE;
            }
            if (strategy == Merge.Strategy.NEVER) {
                return MergeLogic.Constant.FALSE;
            }
            if (strategy == Merge.Strategy.IF_ABSENT_ON_TARGET) {
                return MergeLogic.IfAbsentOnTarget.INSTANCE;
            }
            throw new IllegalArgumentException(strategy.name());
        }
        
        @Override
        public StyleImpl build() {
            if (this.isEmpty()) {
                return StyleImpl.EMPTY;
            }
            return new StyleImpl(this.font, this.color, this.obfuscated, this.bold, this.strikethrough, this.underlined, this.italic, this.clickEvent, this.hoverEvent, this.insertion);
        }
        
        private boolean isEmpty() {
            return this.color == null && this.obfuscated == TextDecoration.State.NOT_SET && this.bold == TextDecoration.State.NOT_SET && this.strikethrough == TextDecoration.State.NOT_SET && this.underlined == TextDecoration.State.NOT_SET && this.italic == TextDecoration.State.NOT_SET && this.clickEvent == null && this.hoverEvent == null && this.insertion == null && this.font == null;
        }
    }
    
    abstract static class MergeLogic
    {
        abstract boolean mergeColor(final BuilderImpl target, final TextColor color);
        
        abstract boolean mergeDecoration(final BuilderImpl target, final TextDecoration decoration);
        
        abstract boolean mergeClickEvent(final BuilderImpl target, final ClickEvent event);
        
        abstract boolean mergeHoverEvent(final BuilderImpl target, final HoverEvent<?> event);
        
        abstract boolean mergeInsertion(final BuilderImpl target, final String insertion);
        
        abstract boolean mergeFont(final BuilderImpl target, final Key font);
        
        static final class Constant extends MergeLogic
        {
            static final Constant FALSE;
            static final Constant TRUE;
            private final boolean value;
            
            private Constant(final boolean value) {
                this.value = value;
            }
            
            @Override
            boolean mergeColor(final BuilderImpl target, final TextColor color) {
                return this.value;
            }
            
            @Override
            boolean mergeDecoration(final BuilderImpl target, final TextDecoration decoration) {
                return this.value;
            }
            
            @Override
            boolean mergeClickEvent(final BuilderImpl target, final ClickEvent event) {
                return this.value;
            }
            
            @Override
            boolean mergeHoverEvent(final BuilderImpl target, final HoverEvent<?> event) {
                return this.value;
            }
            
            @Override
            boolean mergeInsertion(final BuilderImpl target, final String insertion) {
                return this.value;
            }
            
            @Override
            boolean mergeFont(final BuilderImpl target, final Key font) {
                return this.value;
            }
            
            static {
                FALSE = new Constant(false);
                TRUE = new Constant(true);
            }
        }
        
        static final class IfAbsentOnTarget extends MergeLogic
        {
            static final IfAbsentOnTarget INSTANCE;
            
            private IfAbsentOnTarget() {
            }
            
            @Override
            boolean mergeColor(final BuilderImpl target, final TextColor color) {
                return target.color == null;
            }
            
            @Override
            boolean mergeDecoration(final BuilderImpl target, final TextDecoration decoration) {
                if (decoration == TextDecoration.OBFUSCATED) {
                    return target.obfuscated == TextDecoration.State.NOT_SET;
                }
                if (decoration == TextDecoration.BOLD) {
                    return target.bold == TextDecoration.State.NOT_SET;
                }
                if (decoration == TextDecoration.STRIKETHROUGH) {
                    return target.strikethrough == TextDecoration.State.NOT_SET;
                }
                if (decoration == TextDecoration.UNDERLINED) {
                    return target.underlined == TextDecoration.State.NOT_SET;
                }
                if (decoration == TextDecoration.ITALIC) {
                    return target.italic == TextDecoration.State.NOT_SET;
                }
                throw new IllegalArgumentException();
            }
            
            @Override
            boolean mergeClickEvent(final BuilderImpl target, final ClickEvent event) {
                return target.clickEvent == null;
            }
            
            @Override
            boolean mergeHoverEvent(final BuilderImpl target, final HoverEvent<?> event) {
                return target.hoverEvent == null;
            }
            
            @Override
            boolean mergeInsertion(final BuilderImpl target, final String insertion) {
                return target.insertion == null;
            }
            
            @Override
            boolean mergeFont(final BuilderImpl target, final Key font) {
                return target.font == null;
            }
            
            static {
                INSTANCE = new IfAbsentOnTarget();
            }
        }
    }
}
