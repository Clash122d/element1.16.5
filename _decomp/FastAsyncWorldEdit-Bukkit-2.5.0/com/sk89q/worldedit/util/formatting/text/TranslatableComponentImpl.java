// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Arrays;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

final class TranslatableComponentImpl extends AbstractComponent implements TranslatableComponent
{
    private final String key;
    private final List<Component> args;
    
    TranslatableComponentImpl(final List<Component> children, final Style style, final String key, final Component[] args) {
        this(children, style, key, Arrays.asList(args));
    }
    
    TranslatableComponentImpl(final List<Component> children, final Style style, final String key, final List<? extends Component> args) {
        super(children, style);
        this.key = key;
        this.args = AbstractComponent.unmodifiableCopy(args);
    }
    
    @Override
    public String key() {
        return this.key;
    }
    
    @Override
    public TranslatableComponent key(final String key) {
        if (Objects.equals(this.key, key)) {
            return this;
        }
        return new TranslatableComponentImpl(this.children, this.style, Objects.requireNonNull(key, "key"), this.args);
    }
    
    @Override
    public List<Component> args() {
        return this.args;
    }
    
    @Override
    public TranslatableComponent args(final Component... args) {
        return new TranslatableComponentImpl(this.children, this.style, this.key, args);
    }
    
    @Override
    public TranslatableComponent args(final List<? extends Component> args) {
        return new TranslatableComponentImpl(this.children, this.style, this.key, args);
    }
    
    @Override
    public TranslatableComponent children(final List<Component> children) {
        return new TranslatableComponentImpl(children, this.style, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent style(final Style style) {
        if (Objects.equals(this.style, style)) {
            return this;
        }
        return new TranslatableComponentImpl(this.children, style, this.key, this.args);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslatableComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final TranslatableComponent that = (TranslatableComponent)other;
        return Objects.equals(this.key, that.key()) && Objects.equals(this.args, that.args());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.key.hashCode();
        result = 31 * result + this.args.hashCode();
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        builder.put("key", this.key);
        builder.put("args", this.args);
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<TranslatableComponent, Builder> implements Builder
    {
        private String key;
        private List<? extends Component> args;
        
        BuilderImpl() {
            this.args = AbstractComponent.EMPTY_COMPONENT_LIST;
        }
        
        BuilderImpl(final TranslatableComponent component) {
            super(component);
            this.args = AbstractComponent.EMPTY_COMPONENT_LIST;
            this.key = component.key();
            this.args = component.args();
        }
        
        @Override
        public Builder key(final String key) {
            this.key = key;
            return this;
        }
        
        @Override
        public Builder args(final ComponentBuilder<?, ?> arg) {
            return this.args((List<? extends Component>)Collections.singletonList(arg.build()));
        }
        
        @Override
        public Builder args(final ComponentBuilder<?, ?>... args) {
            if (args.length == 0) {
                return this.args(AbstractComponent.EMPTY_COMPONENT_LIST);
            }
            return this.args((List<? extends Component>)Stream.of(args).map((Function<? super ComponentBuilder<?, ?>, ?>)ComponentBuilder::build).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        
        @Override
        public Builder args(final Component arg) {
            return this.args(Collections.singletonList(arg));
        }
        
        @Override
        public Builder args(final Component... args) {
            if (args.length == 0) {
                return this.args(AbstractComponent.EMPTY_COMPONENT_LIST);
            }
            return this.args(Arrays.asList(args));
        }
        
        @Override
        public Builder args(final List<? extends Component> args) {
            this.args = args;
            return this;
        }
        
        @Override
        public TranslatableComponentImpl build() {
            if (this.key == null) {
                throw new IllegalStateException("key must be set");
            }
            return new TranslatableComponentImpl(this.children, this.buildStyle(), this.key, this.args);
        }
    }
}
