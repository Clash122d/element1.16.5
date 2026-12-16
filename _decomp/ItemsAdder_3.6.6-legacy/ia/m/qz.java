// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Objects;
import org.bukkit.World;
import com.comphenix.protocol.wrappers.ChunkCoordIntPair;
import com.comphenix.protocol.wrappers.BlockPosition;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.block.Block;

public class qZ
{
    private int rj;
    private int SP;
    private int rk;
    
    public qZ() {
    }
    
    public qZ(final Block block) {
        this(block.getX(), block.getY(), block.getZ());
    }
    
    public qZ(final Location location) {
        this(location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    public qZ(final Vector vector) {
        this(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }
    
    public qZ(final BlockPosition blockPosition) {
        this(blockPosition.getX(), blockPosition.getY(), blockPosition.getZ());
    }
    
    public qZ(final ChunkCoordIntPair chunkCoordIntPair) {
        this(chunkCoordIntPair.getChunkX() << 4, 0, chunkCoordIntPair.getChunkZ() << 4);
    }
    
    public qZ(final short n) {
        this.rj = (n >>> 8 & 0xF);
        this.SP = (n & 0xF);
        this.rk = (n >>> 4 & 0xF);
    }
    
    public qZ(final int rj, final int sp, final int rk) {
        this.rj = rj;
        this.SP = sp;
        this.rk = rk;
    }
    
    public int oH() {
        return this.rj;
    }
    
    public void ao(final int rj) {
        this.rj = rj;
    }
    
    public int oI() {
        return this.rk;
    }
    
    public void ap(final int rk) {
        this.rk = rk;
    }
    
    public int oJ() {
        return this.SP;
    }
    
    public void aq(final int sp) {
        this.SP = sp;
    }
    
    public qZ a(final qZ qz) {
        return this.h(qz.rj, qz.SP, qz.rk);
    }
    
    public qZ h(final int n, final int n2, final int n3) {
        this.rj += n;
        this.SP += n2;
        this.rk += n3;
        return this;
    }
    
    public qZ b(final qZ qz) {
        this.rj -= qz.oH();
        this.SP -= qz.oJ();
        this.rk -= qz.oI();
        return this;
    }
    
    public qZ ar(final int n) {
        this.rj *= n;
        this.SP *= n;
        this.rk *= n;
        return this;
    }
    
    public static qZ a(final qZ qz, final qZ qz2) {
        return new qZ(Math.min(qz.rj, qz2.rj), Math.min(qz.SP, qz2.SP), Math.min(qz.rk, qz2.rk));
    }
    
    public static qZ b(final qZ qz, final qZ qz2) {
        return new qZ(Math.max(qz.rj, qz2.rj), Math.max(qz.SP, qz2.SP), Math.max(qz.rk, qz2.rk));
    }
    
    public Vector oK() {
        return new Vector(this.rj, this.SP, this.rk);
    }
    
    public Location k(final World world) {
        return new Location(world, (double)this.rj, (double)this.SP, (double)this.rk);
    }
    
    public Block l(final World world) {
        return world.getBlockAt(this.rj, this.SP, this.rk);
    }
    
    public BlockPosition oL() {
        return new BlockPosition(this.rj, this.SP, this.rk);
    }
    
    public qZ oM() {
        return new qZ(this.rj, this.SP, this.rk);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof qZ)) {
            return false;
        }
        final qZ qz = (qZ)o;
        return this.rj == qz.rj && this.SP == qz.SP && this.rk == qz.rk;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.rj, this.SP, this.rk);
    }
    
    @Override
    public String toString() {
        return this.rj + "," + this.SP + "," + this.rk;
    }
    
    public short oN() {
        return (short)((this.rj & 0xF) << 8 | (this.rk & 0xF) << 4 | (this.SP & 0xF));
    }
    
    public static qZ cA(final String s) {
        if (s.length() < 11) {
            throw new IllegalArgumentException("Failed to deserialize BlockVecWrap " + s + ": Wrong string length.");
        }
        final String[] split = s.split(",");
        if (split.length != 3) {
            throw new IllegalArgumentException("Failed to deserialize BlockVecWrap " + s + ": Check coordinates count.");
        }
        try {
            return new qZ(Integer.parseInt(split[0].substring(2)), Integer.parseInt(split[1].substring(2)), Integer.parseInt(split[2].substring(2)));
        }
        catch (final NumberFormatException ex) {
            throw new IllegalArgumentException("Failed to deserialize BlockVecWrap " + s + ": " + ex.getMessage());
        }
    }
}
