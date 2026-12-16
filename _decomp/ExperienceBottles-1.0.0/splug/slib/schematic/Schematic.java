// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.schematic;

import lombok.Generated;
import java.util.Arrays;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.bukkit.block.Block;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import java.util.Map;

public class Schematic
{
    private final Map<Integer, Material> structure;
    private final int[] blocks;
    private final int xSize;
    private final int ySize;
    private final int zSize;
    private final Vector offsetVector;
    
    public Schematic(final Map<Integer, Material> structure, final int[] blocks, final int xSize, final int zSize, final int xOffset, final int yOffset, final int zOffset) {
        this.structure = structure;
        this.blocks = blocks;
        this.xSize = xSize;
        this.ySize = blocks.length / (xSize * zSize);
        this.zSize = zSize;
        this.offsetVector = new Vector(xOffset * -1, yOffset * -1, zOffset * -1);
        this.handle();
    }
    
    public Schematic(final Schematic schematic) {
        this.structure = schematic.getStructure();
        this.blocks = schematic.getBlocks();
        this.xSize = schematic.getXSize();
        this.ySize = schematic.getYSize();
        this.zSize = schematic.getZSize();
        this.offsetVector = schematic.getOffsetVector();
    }
    
    private void handle() {
        for (int i = 0; i < this.blocks.length; ++i) {
            if (!this.structure.containsKey(this.blocks[i])) {
                this.blocks[i] = -1;
            }
        }
    }
    
    @NotNull
    public PastedSchematic paste(final Location loc) {
        final PastedSchematic pastedSchem = new PastedSchematic();
        final Location targetLocation = loc.clone().add(this.offsetVector);
        int y = 0;
        int id = 0;
        while (y < this.ySize) {
            for (int z = 0; z < this.zSize; ++z) {
                for (int x = 0; x < this.xSize; ++x, ++id) {
                    final int structureId = this.blocks[id];
                    if (structureId != -1) {
                        final Location toEdit = targetLocation.clone().add((double)x, (double)y, (double)z);
                        final Block block = toEdit.getBlock();
                        pastedSchem.addNew(toEdit, block.getType());
                        block.setType((Material)this.structure.get(structureId));
                    }
                }
            }
            ++y;
        }
        return pastedSchem;
    }
    
    private void log(final Object o) {
        Bukkit.getLogger().info(String.valueOf(o));
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Schematic)) {
            return false;
        }
        final Schematic other = (Schematic)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getXSize() != other.getXSize()) {
            return false;
        }
        if (this.getYSize() != other.getYSize()) {
            return false;
        }
        if (this.getZSize() != other.getZSize()) {
            return false;
        }
        final Object this$structure = this.getStructure();
        final Object other$structure = other.getStructure();
        Label_0104: {
            if (this$structure == null) {
                if (other$structure == null) {
                    break Label_0104;
                }
            }
            else if (this$structure.equals(other$structure)) {
                break Label_0104;
            }
            return false;
        }
        if (!Arrays.equals(this.getBlocks(), other.getBlocks())) {
            return false;
        }
        final Object this$offsetVector = this.getOffsetVector();
        final Object other$offsetVector = other.getOffsetVector();
        if (this$offsetVector == null) {
            if (other$offsetVector == null) {
                return true;
            }
        }
        else if (this$offsetVector.equals(other$offsetVector)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Schematic;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getXSize();
        result = result * 59 + this.getYSize();
        result = result * 59 + this.getZSize();
        final Object $structure = this.getStructure();
        result = result * 59 + (($structure == null) ? 43 : $structure.hashCode());
        result = result * 59 + Arrays.hashCode(this.getBlocks());
        final Object $offsetVector = this.getOffsetVector();
        result = result * 59 + (($offsetVector == null) ? 43 : $offsetVector.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Schematic(structure=" + String.valueOf(this.getStructure()) + ", blocks=" + Arrays.toString(this.getBlocks()) + ", xSize=" + this.getXSize() + ", ySize=" + this.getYSize() + ", zSize=" + this.getZSize() + ", offsetVector=" + String.valueOf(this.getOffsetVector());
    }
    
    @Generated
    public Map<Integer, Material> getStructure() {
        return this.structure;
    }
    
    @Generated
    public int[] getBlocks() {
        return this.blocks;
    }
    
    @Generated
    public int getXSize() {
        return this.xSize;
    }
    
    @Generated
    public int getYSize() {
        return this.ySize;
    }
    
    @Generated
    public int getZSize() {
        return this.zSize;
    }
    
    @Generated
    public Vector getOffsetVector() {
        return this.offsetVector;
    }
}
