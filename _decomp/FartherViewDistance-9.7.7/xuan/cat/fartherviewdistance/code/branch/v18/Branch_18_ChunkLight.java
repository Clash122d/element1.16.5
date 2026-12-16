// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v18;

import java.util.Arrays;
import org.bukkit.craftbukkit.v1_18_R2.CraftWorld;
import org.bukkit.World;
import net.minecraft.server.level.WorldServer;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;

public final class Branch_18_ChunkLight implements BranchChunkLight
{
    public static final byte[] EMPTY;
    private final WorldServer worldServer;
    private final byte[][] blockLights;
    private final byte[][] skyLights;
    
    public Branch_18_ChunkLight(final World world) {
        this(((CraftWorld)world).getHandle());
    }
    
    public Branch_18_ChunkLight(final WorldServer worldServer) {
        this(worldServer, new byte[worldServer.ah() + 2][], new byte[worldServer.ah() + 2][]);
    }
    
    public Branch_18_ChunkLight(final WorldServer worldServer, final byte[][] blockLights, final byte[][] skyLights) {
        this.worldServer = worldServer;
        this.blockLights = blockLights;
        this.skyLights = skyLights;
        Arrays.fill(blockLights, Branch_18_ChunkLight.EMPTY);
        Arrays.fill(skyLights, Branch_18_ChunkLight.EMPTY);
    }
    
    public WorldServer getWorldServer() {
        return this.worldServer;
    }
    
    public int getArrayLength() {
        return this.blockLights.length;
    }
    
    public static int indexFromSectionY(final WorldServer worldServer, final int sectionY) {
        return sectionY - worldServer.ai() + 1;
    }
    
    public void setBlockLight(final int sectionY, final byte[] blockLight) {
        this.blockLights[indexFromSectionY(this.worldServer, sectionY)] = blockLight;
    }
    
    public void setSkyLight(final int sectionY, final byte[] skyLight) {
        this.skyLights[indexFromSectionY(this.worldServer, sectionY)] = skyLight;
    }
    
    public byte[] getBlockLight(final int sectionY) {
        return this.blockLights[indexFromSectionY(this.worldServer, sectionY)];
    }
    
    public byte[] getSkyLight(final int sectionY) {
        return this.skyLights[indexFromSectionY(this.worldServer, sectionY)];
    }
    
    public byte[][] getBlockLights() {
        return this.blockLights;
    }
    
    public byte[][] getSkyLights() {
        return this.skyLights;
    }
    
    static {
        EMPTY = new byte[0];
    }
}
