// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.function.Consumer;

public interface BlockNbtComponent extends NbtComponent<BlockNbtComponent, Builder>, ScopedComponent<BlockNbtComponent>
{
    default Builder builder() {
        return new BlockNbtComponentImpl.BuilderImpl();
    }
    
    default BlockNbtComponent of(final String nbtPath, final Pos pos) {
        return ((ComponentBuilder<BlockNbtComponent, B>)((NbtComponentBuilder<C, Builder>)builder()).nbtPath(nbtPath).pos(pos)).build();
    }
    
    default BlockNbtComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    Pos pos();
    
    BlockNbtComponent pos(final Pos pos);
    
    default BlockNbtComponent localPos(final double left, final double up, final double forwards) {
        return this.pos(LocalPos.of(left, up, forwards));
    }
    
    default BlockNbtComponent worldPos(final WorldPos.Coordinate x, final WorldPos.Coordinate y, final WorldPos.Coordinate z) {
        return this.pos(WorldPos.of(x, y, z));
    }
    
    default BlockNbtComponent absoluteWorldPos(final int x, final int y, final int z) {
        return this.worldPos(WorldPos.Coordinate.absolute(x), WorldPos.Coordinate.absolute(y), WorldPos.Coordinate.absolute(z));
    }
    
    default BlockNbtComponent relativeWorldPos(final int x, final int y, final int z) {
        return this.worldPos(WorldPos.Coordinate.relative(x), WorldPos.Coordinate.relative(y), WorldPos.Coordinate.relative(z));
    }
    
    public interface Builder extends NbtComponentBuilder<BlockNbtComponent, Builder>
    {
        Builder pos(final Pos pos);
        
        default Builder localPos(final double left, final double up, final double forwards) {
            return this.pos(LocalPos.of(left, up, forwards));
        }
        
        default Builder worldPos(final WorldPos.Coordinate x, final WorldPos.Coordinate y, final WorldPos.Coordinate z) {
            return this.pos(WorldPos.of(x, y, z));
        }
        
        default Builder absoluteWorldPos(final int x, final int y, final int z) {
            return this.worldPos(WorldPos.Coordinate.absolute(x), WorldPos.Coordinate.absolute(y), WorldPos.Coordinate.absolute(z));
        }
        
        default Builder relativeWorldPos(final int x, final int y, final int z) {
            return this.worldPos(WorldPos.Coordinate.relative(x), WorldPos.Coordinate.relative(y), WorldPos.Coordinate.relative(z));
        }
    }
    
    public interface LocalPos extends Pos
    {
        default LocalPos of(final double left, final double up, final double forwards) {
            return new BlockNbtComponentImpl.LocalPosImpl(left, up, forwards);
        }
        
        double left();
        
        double up();
        
        double forwards();
    }
    
    public interface WorldPos extends Pos
    {
        default WorldPos of(final Coordinate x, final Coordinate y, final Coordinate z) {
            return new BlockNbtComponentImpl.WorldPosImpl(x, y, z);
        }
        
        Coordinate x();
        
        Coordinate y();
        
        Coordinate z();
        
        public interface Coordinate
        {
            default Coordinate absolute(final int value) {
                return of(value, Type.ABSOLUTE);
            }
            
            default Coordinate relative(final int value) {
                return of(value, Type.RELATIVE);
            }
            
            default Coordinate of(final int value, final Type type) {
                return new BlockNbtComponentImpl.WorldPosImpl.CoordinateImpl(value, type);
            }
            
            int value();
            
            Type type();
            
            public enum Type
            {
                ABSOLUTE, 
                RELATIVE;
            }
        }
    }
    
    public interface Pos
    {
    }
}
