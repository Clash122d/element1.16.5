// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.Map;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

final class BlockNbtComponentImpl extends NbtComponentImpl<BlockNbtComponent, Builder> implements BlockNbtComponent
{
    private final Pos pos;
    
    BlockNbtComponentImpl(final List<Component> children, final Style style, final String nbtPath, final boolean interpret, final Pos pos) {
        super(children, style, nbtPath, interpret);
        this.pos = pos;
    }
    
    @Override
    public BlockNbtComponent nbtPath(final String nbtPath) {
        if (Objects.equals(this.nbtPath, nbtPath)) {
            return this;
        }
        return new BlockNbtComponentImpl(this.children, this.style, nbtPath, this.interpret, this.pos);
    }
    
    @Override
    public BlockNbtComponent interpret(final boolean interpret) {
        if (this.interpret == interpret) {
            return this;
        }
        return new BlockNbtComponentImpl(this.children, this.style, this.nbtPath, interpret, this.pos);
    }
    
    @Override
    public Pos pos() {
        return this.pos;
    }
    
    @Override
    public BlockNbtComponent pos(final Pos pos) {
        return new BlockNbtComponentImpl(this.children, this.style, this.nbtPath, this.interpret, pos);
    }
    
    @Override
    public BlockNbtComponent children(final List<Component> children) {
        return new BlockNbtComponentImpl(children, this.style, this.nbtPath, this.interpret, this.pos);
    }
    
    @Override
    public BlockNbtComponent style(final Style style) {
        if (Objects.equals(this.style, style)) {
            return this;
        }
        return new BlockNbtComponentImpl(this.children, style, this.nbtPath, this.interpret, this.pos);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockNbtComponent)) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        final BlockNbtComponent that = (BlockNbtComponent)other;
        return Objects.equals(this.pos, that.pos());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.pos.hashCode();
        return result;
    }
    
    @Override
    protected void populateToString(final Map<String, Object> builder) {
        super.populateToString(builder);
        builder.put("pos", this.pos);
    }
    
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static final class BuilderImpl extends NbtComponentImpl.BuilderImpl<BlockNbtComponent, Builder> implements Builder
    {
        private Pos pos;
        
        BuilderImpl() {
        }
        
        BuilderImpl(final BlockNbtComponent component) {
            super(component);
            this.pos = component.pos();
        }
        
        @Override
        public Builder pos(final Pos pos) {
            this.pos = pos;
            return this;
        }
        
        @Override
        public BlockNbtComponent build() {
            if (this.nbtPath == null) {
                throw new IllegalStateException("nbt path must be set");
            }
            if (this.pos == null) {
                throw new IllegalStateException("pos must be set");
            }
            return new BlockNbtComponentImpl(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.pos);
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
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalPos)) {
                return false;
            }
            final LocalPos that = (LocalPos)other;
            return equals(that.left(), this.left()) && equals(that.up(), this.up()) && equals(that.forwards(), this.forwards());
        }
        
        private static boolean equals(final double a, final double b) {
            return Double.doubleToLongBits(a) == Double.doubleToLongBits(b);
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
}
