// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collections;
import net.kyori.adventure.util.Buildable;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Objects;
import java.util.Arrays;
import net.kyori.adventure.text.format.Style;
import java.util.List;

final class TranslatableComponentImpl extends AbstractComponent implements TranslatableComponent
{
    private final String key;
    private final List<Component> args;
    
    TranslatableComponentImpl(final List<Component> children, final Style style, final String key, final ComponentLike[] args) {
        this(children, style, key, Arrays.asList(args));
    }
    
    TranslatableComponentImpl(final List<? extends ComponentLike> children, final Style style, final String key, final List<? extends ComponentLike> args) {
        super(children, style);
        this.key = Objects.requireNonNull(key, "key");
        this.args = AbstractComponent.asComponents(args, true);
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
    public TranslatableComponent args(final ComponentLike... args) {
        return new TranslatableComponentImpl(this.children, this.style, this.key, args);
    }
    
    @Override
    public TranslatableComponent args(final List<? extends ComponentLike> args) {
        return new TranslatableComponentImpl(this.children, this.style, this.key, args);
    }
    
    @Override
    public TranslatableComponent children(final List<? extends ComponentLike> children) {
        return new TranslatableComponentImpl(children, this.style, this.key, this.args);
    }
    
    @Override
    public TranslatableComponent style(final Style style) {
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
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of((T[])new ExaminableProperty[] { ExaminableProperty.of("key", this.key), ExaminableProperty.of("args", this.args) }), super.examinablePropertiesWithoutChildren());
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<TranslatableComponent, TranslatableComponent.Builder> implements TranslatableComponent.Builder
    {
        private String key;
        private List<? extends Component> args;
        
        BuilderImpl() {
            this.args = Collections.emptyList();
        }
        
        BuilderImpl(final TranslatableComponent component) {
            super(component);
            this.args = Collections.emptyList();
            this.key = component.key();
            this.args = component.args();
        }
        
        @Override
        public TranslatableComponent.Builder key(final String key) {
            this.key = key;
            return this;
        }
        
        @Override
        public TranslatableComponent.Builder args(final ComponentBuilder<?, ?> arg) {
            return this.args((List<? extends ComponentLike>)Collections.singletonList(arg.build()));
        }
        
        @Override
        public TranslatableComponent.Builder args(final ComponentBuilder<?, ?>... args) {
            if (args.length == 0) {
                return this.args(Collections.emptyList());
            }
            return this.args((List<? extends ComponentLike>)Stream.of(args).map((Function<? super ComponentBuilder<?, ?>, ?>)ComponentBuilder::build).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        
        @Override
        public TranslatableComponent.Builder args(final Component arg) {
            return this.args(Collections.singletonList(arg));
        }
        
        @Override
        public TranslatableComponent.Builder args(final ComponentLike... args) {
            if (args.length == 0) {
                return this.args(Collections.emptyList());
            }
            return this.args(Arrays.asList(args));
        }
        
        @Override
        public TranslatableComponent.Builder args(final List<? extends ComponentLike> args) {
            this.args = AbstractComponent.asComponents(args, true);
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
