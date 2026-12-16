// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.kyori.adventure.util.Buildable;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Objects;
import net.kyori.adventure.text.format.Style;
import java.util.List;

final class ScoreComponentImpl extends AbstractComponent implements ScoreComponent
{
    private final String name;
    private final String objective;
    @Deprecated
    private final String value;
    
    ScoreComponentImpl(final List<? extends ComponentLike> children, final Style style, final String name, final String objective, final String value) {
        super(children, style);
        this.name = name;
        this.objective = objective;
        this.value = value;
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public ScoreComponent name(final String name) {
        if (Objects.equals(this.name, name)) {
            return this;
        }
        return new ScoreComponentImpl(this.children, this.style, Objects.requireNonNull(name, "name"), this.objective, this.value);
    }
    
    @Override
    public String objective() {
        return this.objective;
    }
    
    @Override
    public ScoreComponent objective(final String objective) {
        if (Objects.equals(this.objective, objective)) {
            return this;
        }
        return new ScoreComponentImpl(this.children, this.style, this.name, Objects.requireNonNull(objective, "objective"), this.value);
    }
    
    @Deprecated
    @Override
    public String value() {
        return this.value;
    }
    
    @Deprecated
    @Override
    public ScoreComponent value(final String value) {
        if (Objects.equals(this.value, value)) {
            return this;
        }
        return new ScoreComponentImpl(this.children, this.style, this.name, this.objective, value);
    }
    
    @Override
    public ScoreComponent children(final List<? extends ComponentLike> children) {
        return new ScoreComponentImpl(children, this.style, this.name, this.objective, this.value);
    }
    
    @Override
    public ScoreComponent style(final Style style) {
        return new ScoreComponentImpl(this.children, style, this.name, this.objective, this.value);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScoreComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final ScoreComponent that = (ScoreComponent)other;
        return Objects.equals(this.name, that.name()) && Objects.equals(this.objective, that.objective()) && Objects.equals(this.value, that.value());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.name.hashCode();
        result = 31 * result + this.objective.hashCode();
        result = 31 * result + Objects.hashCode(this.value);
        return result;
    }
    
    @Override
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of((T[])new ExaminableProperty[] { ExaminableProperty.of("name", this.name), ExaminableProperty.of("objective", this.objective), ExaminableProperty.of("value", this.value) }), super.examinablePropertiesWithoutChildren());
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends AbstractComponentBuilder<ScoreComponent, ScoreComponent.Builder> implements ScoreComponent.Builder
    {
        private String name;
        private String objective;
        private String value;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final ScoreComponent component) {
            super(component);
            this.name = component.name();
            this.objective = component.objective();
            this.value = component.value();
        }
        
        @Override
        public ScoreComponent.Builder name(final String name) {
            this.name = name;
            return this;
        }
        
        @Override
        public ScoreComponent.Builder objective(final String objective) {
            this.objective = objective;
            return this;
        }
        
        @Deprecated
        @Override
        public ScoreComponent.Builder value(final String value) {
            this.value = value;
            return this;
        }
        
        @Override
        public ScoreComponent build() {
            if (this.name == null) {
                throw new IllegalStateException("name must be set");
            }
            if (this.objective == null) {
                throw new IllegalStateException("objective must be set");
            }
            return new ScoreComponentImpl(this.children, this.buildStyle(), this.name, this.objective, this.value);
        }
    }
}
