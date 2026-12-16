// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Objects;
import net.kyori.adventure.text.format.Style;
import java.util.List;

abstract class NBTComponentImpl<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> extends AbstractComponent implements NBTComponent<C, B>
{
    static final boolean INTERPRET_DEFAULT = false;
    final String nbtPath;
    final boolean interpret;
    
    NBTComponentImpl(final List<? extends ComponentLike> children, final Style style, final String nbtPath, final boolean interpret) {
        super(children, style);
        this.nbtPath = nbtPath;
        this.interpret = interpret;
    }
    
    @Override
    public String nbtPath() {
        return this.nbtPath;
    }
    
    @Override
    public boolean interpret() {
        return this.interpret;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NBTComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final NBTComponent<?, ?> that = (NBTComponent<?, ?>)other;
        return Objects.equals(this.nbtPath, that.nbtPath()) && this.interpret == that.interpret();
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.nbtPath.hashCode();
        result = 31 * result + Boolean.hashCode(this.interpret);
        return result;
    }
    
    @Override
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of((T[])new ExaminableProperty[] { ExaminableProperty.of("nbtPath", this.nbtPath), ExaminableProperty.of("interpret", this.interpret) }), super.examinablePropertiesWithoutChildren());
    }
    
    abstract static class BuilderImpl<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> extends AbstractComponentBuilder<C, B> implements NBTComponentBuilder<C, B>
    {
        protected String nbtPath;
        protected boolean interpret;
        
        BuilderImpl() {
            this.interpret = false;
        }
        
        BuilderImpl(final C component) {
            super(component);
            this.interpret = false;
            this.nbtPath = component.nbtPath();
            this.interpret = component.interpret();
        }
        
        @Override
        public B nbtPath(final String nbtPath) {
            this.nbtPath = nbtPath;
            return (B)this;
        }
        
        @Override
        public B interpret(final boolean interpret) {
            this.interpret = interpret;
            return (B)this;
        }
    }
}
