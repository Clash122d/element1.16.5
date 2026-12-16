// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.schematic;

import lombok.Generated;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.Map;

public class PastedSchematic
{
    private final Map<Location, Material> oldBlocks;
    
    public PastedSchematic() {
        this.oldBlocks = new HashMap<Location, Material>();
    }
    
    public void addNew(final Location loc, final Material material) {
        this.oldBlocks.put(loc, material);
    }
    
    public void undoPaste() {
        for (final Map.Entry<Location, Material> entry : this.oldBlocks.entrySet()) {
            entry.getKey().getBlock().setType((Material)entry.getValue());
        }
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PastedSchematic)) {
            return false;
        }
        final PastedSchematic other = (PastedSchematic)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$oldBlocks = this.oldBlocks;
        final Object other$oldBlocks = other.oldBlocks;
        if (this$oldBlocks == null) {
            if (other$oldBlocks == null) {
                return true;
            }
        }
        else if (this$oldBlocks.equals(other$oldBlocks)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PastedSchematic;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $oldBlocks = this.oldBlocks;
        result = result * 59 + (($oldBlocks == null) ? 43 : $oldBlocks.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PastedSchematic(oldBlocks=" + String.valueOf(this.oldBlocks);
    }
}
