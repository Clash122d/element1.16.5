// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.regex.Pattern;
import net.kyori.adventure.util.ShadyPines;
import net.kyori.adventure.util.Buildable;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Objects;
import net.kyori.adventure.text.format.Style;
import java.util.List;

final class BlockNBTComponentImpl extends NBTComponentImpl<BlockNBTComponent, BlockNBTComponent.Builder> implements BlockNBTComponent
{
    private final Pos pos;
    
    BlockNBTComponentImpl(final List<? extends ComponentLike> children, final Style style, final String nbtPath, final boolean interpret, final Pos pos) {
        super(children, style, nbtPath, interpret);
        this.pos = pos;
    }
    
    @Override
    public BlockNBTComponent nbtPath(final String nbtPath) {
        if (Objects.equals(this.nbtPath, nbtPath)) {
            return this;
        }
        return new BlockNBTComponentImpl(this.children, this.style, nbtPath, this.interpret, this.pos);
    }
    
    @Override
    public BlockNBTComponent interpret(final boolean interpret) {
        if (this.interpret == interpret) {
            return this;
        }
        return new BlockNBTComponentImpl(this.children, this.style, this.nbtPath, interpret, this.pos);
    }
    
    @Override
    public Pos pos() {
        return this.pos;
    }
    
    @Override
    public BlockNBTComponent pos(final Pos pos) {
        return new BlockNBTComponentImpl(this.children, this.style, this.nbtPath, this.interpret, pos);
    }
    
    @Override
    public BlockNBTComponent children(final List<? extends ComponentLike> children) {
        return new BlockNBTComponentImpl(children, this.style, this.nbtPath, this.interpret, this.pos);
    }
    
    @Override
    public BlockNBTComponent style(final Style style) {
        return new BlockNBTComponentImpl(this.children, style, this.nbtPath, this.interpret, this.pos);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockNBTComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final BlockNBTComponent that = (BlockNBTComponent)other;
        return Objects.equals(this.pos, that.pos());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.pos.hashCode();
        return result;
    }
    
    @Override
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of(ExaminableProperty.of("pos", this.pos)), super.examinablePropertiesWithoutChildren());
    }
    
    @Override
    public BlockNBTComponent.Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends NBTComponentImpl.BuilderImpl<BlockNBTComponent, BlockNBTComponent.Builder> implements BlockNBTComponent.Builder
    {
        private Pos pos;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final BlockNBTComponent component) {
            super(component);
            this.pos = component.pos();
        }
        
        @Override
        public BlockNBTComponent.Builder pos(final Pos pos) {
            this.pos = pos;
            return this;
        }
        
        @Override
        public BlockNBTComponent build() {
            if (this.nbtPath == null) {
                throw new IllegalStateException("nbt path must be set");
            }
            if (this.pos == null) {
                throw new IllegalStateException("pos must be set");
            }
            return new BlockNBTComponentImpl(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.pos);
        }
    }
    
    static final class LocalPosImpl implements LocalPos
    {
        private final double left;
        private final double up;
        private final double forwards;
        
        LocalPosImpl(final double left, final double up, final double forwards) {
            this.left = left;
            this.up = up;
            this.forwards = forwards;
        }
        
        @Override
        public double left() {
            return this.left;
        }
        
        @Override
        public double up() {
            return this.up;
        }
        
        @Override
        public double forwards() {
            return this.forwards;
        }
        
        @Override
        public Stream<? extends ExaminableProperty> examinableProperties() {
            return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("left", this.left), ExaminableProperty.of("up", this.up), ExaminableProperty.of("forwards", this.forwards) });
        }
        
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalPos)) {
                return false;
            }
            final LocalPos that = (LocalPos)other;
            return ShadyPines.equals(that.left(), this.left()) && ShadyPines.equals(that.up(), this.up()) && ShadyPines.equals(that.forwards(), this.forwards());
        }
        
        @Override
        public int hashCode() {
            int result = Double.hashCode(this.left);
            result = 31 * result + Double.hashCode(this.up);
            result = 31 * result + Double.hashCode(this.forwards);
            return result;
        }
        
        @Override
        public String toString() {
            return String.format("^%f ^%f ^%f", this.left, this.up, this.forwards);
        }
        
        @Override
        public String asString() {
            return Tokens.serializeLocal(this.left) + ' ' + Tokens.serializeLocal(this.up) + ' ' + Tokens.serializeLocal(this.forwards);
        }
    }
    
    static final class WorldPosImpl implements WorldPos
    {
        private final Coordinate x;
        private final Coordinate y;
        private final Coordinate z;
        
        WorldPosImpl(final Coordinate x, final Coordinate y, final Coordinate z) {
            this.x = Objects.requireNonNull(x, "x");
            this.y = Objects.requireNonNull(y, "y");
            this.z = Objects.requireNonNull(z, "z");
        }
        
        @Override
        public Coordinate x() {
            return this.x;
        }
        
        @Override
        public Coordinate y() {
            return this.y;
        }
        
        @Override
        public Coordinate z() {
            return this.z;
        }
        
        @Override
        public Stream<? extends ExaminableProperty> examinableProperties() {
            return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("x", this.x), ExaminableProperty.of("y", this.y), ExaminableProperty.of("z", this.z) });
        }
        
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WorldPos)) {
                return false;
            }
            final WorldPos that = (WorldPos)other;
            return this.x.equals(that.x()) && this.y.equals(that.y()) && this.z.equals(that.z());
        }
        
        @Override
        public int hashCode() {
            int result = this.x.hashCode();
            result = 31 * result + this.y.hashCode();
            result = 31 * result + this.z.hashCode();
            return result;
        }
        
        @Override
        public String toString() {
            return this.x.toString() + ' ' + this.y.toString() + ' ' + this.z.toString();
        }
        
        @Override
        public String asString() {
            return Tokens.serializeCoordinate(this.x()) + ' ' + Tokens.serializeCoordinate(this.y()) + ' ' + Tokens.serializeCoordinate(this.z());
        }
        
        static final class CoordinateImpl implements Coordinate
        {
            private final int value;
            private final Type type;
            
            CoordinateImpl(final int value, final Type type) {
                this.value = value;
                this.type = Objects.requireNonNull(type, "type");
            }
            
            @Override
            public int value() {
                return this.value;
            }
            
            @Override
            public Type type() {
                return this.type;
            }
            
            @Override
            public Stream<? extends ExaminableProperty> examinableProperties() {
                return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("value", this.value), ExaminableProperty.of("type", this.type) });
            }
            
            @Override
            public boolean equals(final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Coordinate)) {
                    return false;
                }
                final Coordinate that = (Coordinate)other;
                return this.value() == that.value() && this.type() == that.type();
            }
            
            @Override
            public int hashCode() {
                int result = this.value;
                result = 31 * result + this.type.hashCode();
                return result;
            }
            
            @Override
            public String toString() {
                return ((this.type == Type.RELATIVE) ? "~" : "") + this.value;
            }
        }
    }
    
    static final class Tokens
    {
        static final Pattern LOCAL_PATTERN;
        static final Pattern WORLD_PATTERN;
        static final String LOCAL_SYMBOL = "^";
        static final String RELATIVE_SYMBOL = "~";
        static final String ABSOLUTE_SYMBOL = "";
        
        private Tokens() {
        }
        
        static WorldPos.Coordinate deserializeCoordinate(final String prefix, final String value) {
            final int i = Integer.parseInt(value);
            if (prefix.equals("")) {
                return WorldPos.Coordinate.absolute(i);
            }
            if (prefix.equals("~")) {
                return WorldPos.Coordinate.relative(i);
            }
            throw new AssertionError();
        }
        
        static String serializeLocal(final double value) {
            return "^" + value;
        }
        
        static String serializeCoordinate(final WorldPos.Coordinate coordinate) {
            return ((coordinate.type() == WorldPos.Coordinate.Type.RELATIVE) ? "~" : "") + coordinate.value();
        }
        
        static {
            LOCAL_PATTERN = Pattern.compile("^\\^(\\d+(\\.\\d+)?) \\^(\\d+(\\.\\d+)?) \\^(\\d+(\\.\\d+)?)$");
            WORLD_PATTERN = Pattern.compile("^(~?)(\\d+) (~?)(\\d+) (~?)(\\d+)$");
        }
    }
}
