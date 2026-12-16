// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.regex.Matcher;
import net.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;

public interface BlockNBTComponent extends NBTComponent<BlockNBTComponent, Builder>, ScopedComponent<BlockNBTComponent>
{
    Pos pos();
    
    @Contract(pure = true)
    BlockNBTComponent pos(final Pos pos);
    
    @Contract(pure = true)
    default BlockNBTComponent localPos(final double left, final double up, final double forwards) {
        return this.pos(LocalPos.of(left, up, forwards));
    }
    
    @Contract(pure = true)
    default BlockNBTComponent worldPos(final WorldPos.Coordinate x, final WorldPos.Coordinate y, final WorldPos.Coordinate z) {
        return this.pos(WorldPos.of(x, y, z));
    }
    
    @Contract(pure = true)
    default BlockNBTComponent absoluteWorldPos(final int x, final int y, final int z) {
        return this.worldPos(WorldPos.Coordinate.absolute(x), WorldPos.Coordinate.absolute(y), WorldPos.Coordinate.absolute(z));
    }
    
    @Contract(pure = true)
    default BlockNBTComponent relativeWorldPos(final int x, final int y, final int z) {
        return this.worldPos(WorldPos.Coordinate.relative(x), WorldPos.Coordinate.relative(y), WorldPos.Coordinate.relative(z));
    }
    
    public interface Builder extends NBTComponentBuilder<BlockNBTComponent, Builder>
    {
        @Contract("_ -> this")
        Builder pos(final Pos pos);
        
        @Contract("_, _, _ -> this")
        default Builder localPos(final double left, final double up, final double forwards) {
            return this.pos(LocalPos.of(left, up, forwards));
        }
        
        @Contract("_, _, _ -> this")
        default Builder worldPos(final WorldPos.Coordinate x, final WorldPos.Coordinate y, final WorldPos.Coordinate z) {
            return this.pos(WorldPos.of(x, y, z));
        }
        
        @Contract("_, _, _ -> this")
        default Builder absoluteWorldPos(final int x, final int y, final int z) {
            return this.worldPos(WorldPos.Coordinate.absolute(x), WorldPos.Coordinate.absolute(y), WorldPos.Coordinate.absolute(z));
        }
        
        @Contract("_, _, _ -> this")
        default Builder relativeWorldPos(final int x, final int y, final int z) {
            return this.worldPos(WorldPos.Coordinate.relative(x), WorldPos.Coordinate.relative(y), WorldPos.Coordinate.relative(z));
        }
    }
    
    public interface Pos extends Examinable
    {
        default Pos fromString(final String input) throws IllegalArgumentException {
            final Matcher localMatch = BlockNBTComponentImpl.Tokens.LOCAL_PATTERN.matcher(input);
            if (localMatch.matches()) {
                return LocalPos.of(Double.parseDouble(localMatch.group(1)), Double.parseDouble(localMatch.group(3)), Double.parseDouble(localMatch.group(5)));
            }
            final Matcher worldMatch = BlockNBTComponentImpl.Tokens.WORLD_PATTERN.matcher(input);
            if (worldMatch.matches()) {
                return WorldPos.of(BlockNBTComponentImpl.Tokens.deserializeCoordinate(worldMatch.group(1), worldMatch.group(2)), BlockNBTComponentImpl.Tokens.deserializeCoordinate(worldMatch.group(3), worldMatch.group(4)), BlockNBTComponentImpl.Tokens.deserializeCoordinate(worldMatch.group(5), worldMatch.group(6)));
            }
            throw new IllegalArgumentException("Cannot convert position specification '" + input + "' into a position");
        }
        
        String asString();
    }
    
    public interface LocalPos extends Pos
    {
        default LocalPos of(final double left, final double up, final double forwards) {
            return new BlockNBTComponentImpl.LocalPosImpl(left, up, forwards);
        }
        
        double left();
        
        double up();
        
        double forwards();
    }
    
    public interface WorldPos extends Pos
    {
        default WorldPos of(final Coordinate x, final Coordinate y, final Coordinate z) {
            return new BlockNBTComponentImpl.WorldPosImpl(x, y, z);
        }
        
        Coordinate x();
        
        Coordinate y();
        
        Coordinate z();
        
        public interface Coordinate extends Examinable
        {
            default Coordinate absolute(final int value) {
                return of(value, Type.ABSOLUTE);
            }
            
            default Coordinate relative(final int value) {
                return of(value, Type.RELATIVE);
            }
            
            default Coordinate of(final int value, final Type type) {
                return new BlockNBTComponentImpl.WorldPosImpl.CoordinateImpl(value, type);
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
}
