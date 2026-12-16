// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.List;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.Material;
import java.util.Random;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;

public class CuboidArea
{
    private Vector p1;
    private Vector p2;
    private Vector highPoints;
    private Vector lowPoints;
    private World world;
    private static final int MIN_HEIGHT = 0;
    
    public CuboidArea(final World world, final Vector startLoc, final Vector endLoc) {
        this.highPoints = startLoc.clone();
        this.p1 = startLoc.clone();
        this.lowPoints = endLoc.clone();
        this.p2 = endLoc.clone();
        this.world = world;
        this.recheck();
    }
    
    public CuboidArea(final Location startLoc, final Location endLoc) {
        this.highPoints = startLoc.toVector().clone();
        this.p1 = startLoc.toVector().clone();
        this.lowPoints = endLoc.toVector().clone();
        this.p2 = endLoc.toVector().clone();
        this.world = startLoc.getWorld();
        this.recheck();
    }
    
    public CuboidArea clone() {
        final CuboidArea clone = new CuboidArea(this.world);
        clone.highPoints = ((this.highPoints == null) ? null : this.highPoints.clone());
        clone.lowPoints = ((this.lowPoints == null) ? null : this.lowPoints.clone());
        clone.p1 = ((this.p1 == null) ? null : this.p1.clone());
        clone.p2 = ((this.p2 == null) ? null : this.p2.clone());
        return clone;
    }
    
    private void recheck() {
        if (this.p1 == null || this.p2 == null) {
            return;
        }
        this.highPoints = new Vector(Math.max(this.p1.getBlockX(), this.p2.getBlockX()), Math.max(this.p1.getBlockY(), this.p2.getBlockY()), Math.max(this.p1.getBlockZ(), this.p2.getBlockZ()));
        this.lowPoints = new Vector(Math.min(this.p1.getBlockX(), this.p2.getBlockX()), Math.min(this.p1.getBlockY(), this.p2.getBlockY()), Math.min(this.p1.getBlockZ(), this.p2.getBlockZ()));
    }
    
    public boolean valid() {
        return this.p1 != null && this.p2 != null;
    }
    
    public CuboidArea(final World world) {
        this.world = world;
    }
    
    public boolean isAreaWithinArea(final CuboidArea area) {
        return this.containsLoc(area.highPoints) && this.containsLoc(area.lowPoints);
    }
    
    public Location getOutsideFreeLoc() {
        if (!this.valid()) {
            return null;
        }
        final List<RandomLoc> randomLocList = new ArrayList<RandomLoc>();
        for (int z = -1; z < this.getZSize() + 1; ++z) {
            randomLocList.add(new RandomLoc(this.getLowPoint().getX(), 0.0, this.getLowPoint().getZ() + z));
            randomLocList.add(new RandomLoc(this.getLowPoint().getX() + this.getXSize(), 0.0, this.getLowPoint().getZ() + z));
        }
        for (int x = -1; x < this.getXSize() + 1; ++x) {
            randomLocList.add(new RandomLoc(this.getLowPoint().getX() + x, 0.0, this.getLowPoint().getZ()));
            randomLocList.add(new RandomLoc(this.getLowPoint().getX() + x, 0.0, this.getLowPoint().getZ() + this.getZSize()));
        }
        final Location loc = this.getMiddlePoint().toLocation(this.getWorld()).clone();
        boolean found = false;
        int it = 0;
        final int maxIt = 30;
        while (!found && it < maxIt) {
            ++it;
            final Random ran = new Random(System.currentTimeMillis());
            if (randomLocList.isEmpty()) {
                break;
            }
            final int check = ran.nextInt(randomLocList.size());
            final RandomLoc place = randomLocList.get(check);
            randomLocList.remove(check);
            final double x2 = place.getX();
            final double z2 = place.getZ();
            loc.setX(x2);
            loc.setZ(z2);
            loc.setY((double)this.getHighPoint().getBlockY());
            int max = this.getHighPoint().getBlockY();
            int i;
            for (max = (i = ((this.getWorld().getEnvironment() == World.Environment.NETHER) ? 100 : max)); i > this.getLowPoint().getY(); --i) {
                loc.setY((double)i);
                final Block block = loc.getBlock();
                final Block block2 = loc.clone().add(0.0, 1.0, 0.0).getBlock();
                final Block block3 = loc.clone().add(0.0, -1.0, 0.0).getBlock();
                if (block3.getType() != Material.AIR && block.getType() == Material.AIR && block2.getType() == Material.AIR) {
                    break;
                }
            }
            if (loc.getBlock().getType() != Material.AIR) {
                continue;
            }
            if (loc.clone().add(0.0, -1.0, 0.0).getBlock().getState().getType() == Material.LAVA) {
                continue;
            }
            if (loc.clone().add(0.0, -1.0, 0.0).getBlock().getState().getType().equals((Object)CMIMaterial.LAVA.getMaterial())) {
                continue;
            }
            if (loc.clone().add(0.0, -1.0, 0.0).getBlock().getState().getType() == Material.WATER) {
                continue;
            }
            if (loc.clone().add(0.0, -1.0, 0.0).getBlock().getState().getType().equals((Object)CMIMaterial.WATER.getMaterial())) {
                continue;
            }
            found = true;
            loc.setY(loc.getY() + 2.0);
            loc.add(0.5, 0.0, 0.5);
            break;
        }
        return loc;
    }
    
    public boolean containsLoc(final Location loc) {
        return loc != null && loc.getWorld() != null && loc.getWorld().equals(this.world) && this.containsLoc(loc.toVector(), 0);
    }
    
    public boolean containsLoc(final Vector vector) {
        return this.containsLoc(vector, 0);
    }
    
    public boolean containsLoc(final Location loc, final int extraRange) {
        return loc != null && loc.getWorld().equals(this.world) && this.containsLoc(loc.toVector(), extraRange);
    }
    
    public boolean containsLoc(final Vector vector, final int extraRange) {
        return vector != null && this.lowPoints.getBlockX() - extraRange <= vector.getBlockX() && this.highPoints.getBlockX() + extraRange >= vector.getBlockX() && this.lowPoints.getBlockZ() - extraRange <= vector.getBlockZ() && this.highPoints.getBlockZ() + extraRange >= vector.getBlockZ() && this.lowPoints.getBlockY() - extraRange <= vector.getBlockY() && this.highPoints.getBlockY() + extraRange >= vector.getBlockY();
    }
    
    public boolean checkCollision(final CuboidArea area) {
        return area.getWorld() != null && this.getWorld() != null && area.getWorld().equals(this.getWorld()) && this.valid() && (area.containsLoc(this.lowPoints) || area.containsLoc(this.highPoints) || this.containsLoc(area.highPoints) || this.containsLoc(area.lowPoints) || advCuboidCheckCollision(this.highPoints, this.lowPoints, area.highPoints, area.lowPoints));
    }
    
    private static boolean advCuboidCheckCollision(final Vector A1High, final Vector A1Low, final Vector A2High, final Vector A2Low) {
        final int A1HX = A1High.getBlockX();
        final int A1LX = A1Low.getBlockX();
        final int A1HY = A1High.getBlockY();
        final int A1LY = A1Low.getBlockY();
        final int A1HZ = A1High.getBlockZ();
        final int A1LZ = A1Low.getBlockZ();
        final int A2HX = A2High.getBlockX();
        final int A2LX = A2Low.getBlockX();
        final int A2HY = A2High.getBlockY();
        final int A2LY = A2Low.getBlockY();
        final int A2HZ = A2High.getBlockZ();
        final int A2LZ = A2Low.getBlockZ();
        return ((A1HX >= A2LX && A1HX <= A2HX) || (A1LX >= A2LX && A1LX <= A2HX) || (A2HX >= A1LX && A2HX <= A1HX) || (A2LX >= A1LX && A2LX <= A1HX)) && ((A1HY >= A2LY && A1HY <= A2HY) || (A1LY >= A2LY && A1LY <= A2HY) || (A2HY >= A1LY && A2HY <= A1HY) || (A2LY >= A1LY && A2LY <= A1HY)) && ((A1HZ >= A2LZ && A1HZ <= A2HZ) || (A1LZ >= A2LZ && A1LZ <= A2HZ) || (A2HZ >= A1LZ && A2HZ <= A1HZ) || (A2LZ >= A1LZ && A2LZ <= A1HZ));
    }
    
    public long getSize() {
        if (!this.valid()) {
            return 0L;
        }
        final int xsize = this.highPoints.getBlockX() - this.lowPoints.getBlockX() + 1;
        final int zsize = this.highPoints.getBlockZ() - this.lowPoints.getBlockZ() + 1;
        final int ysize = this.highPoints.getBlockY() - this.lowPoints.getBlockY() + 1;
        return xsize * ysize * zsize;
    }
    
    public int getXSize() {
        if (!this.valid()) {
            return 0;
        }
        return this.highPoints.getBlockX() - this.lowPoints.getBlockX() + 1;
    }
    
    public int getYSize() {
        if (!this.valid()) {
            return 0;
        }
        return this.highPoints.getBlockY() - this.lowPoints.getBlockY() + 1;
    }
    
    public int getZSize() {
        if (!this.valid()) {
            return 0;
        }
        return this.highPoints.getBlockZ() - this.lowPoints.getBlockZ() + 1;
    }
    
    @Deprecated
    public Location getHighLoc() {
        if (!this.valid()) {
            return null;
        }
        return new Location(this.getWorld(), (double)this.highPoints.getBlockX(), (double)this.highPoints.getBlockY(), (double)this.highPoints.getBlockZ());
    }
    
    public Vector getHighPoint() {
        return this.highPoints;
    }
    
    @Deprecated
    public Location getLowLoc() {
        if (!this.valid()) {
            return null;
        }
        return new Location(this.getWorld(), (double)this.lowPoints.getBlockX(), (double)this.lowPoints.getBlockY(), (double)this.lowPoints.getBlockZ());
    }
    
    public Vector getLowPoint() {
        return this.lowPoints;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public List<ChunkRef> getChunks() {
        return this.getChunks(0);
    }
    
    public List<ChunkRef> getChunks(final int range) {
        final List<ChunkRef> chunks = new ArrayList<ChunkRef>();
        final Vector high = this.highPoints;
        final Vector low = this.lowPoints;
        final int lowX = ChunkRef.getChunkCoord(low.getBlockX() - range);
        final int lowZ = ChunkRef.getChunkCoord(low.getBlockZ() - range);
        final int highX = ChunkRef.getChunkCoord(high.getBlockX() + range);
        final int highZ = ChunkRef.getChunkCoord(high.getBlockZ() + range);
        for (int x = lowX; x <= highX; ++x) {
            for (int z = lowZ; z <= highZ; ++z) {
                chunks.add(new ChunkRef(x, z));
            }
        }
        return chunks;
    }
    
    public void setArea(final CuboidArea area) {
        this.highPoints = area.getHighPoint().clone();
        this.lowPoints = area.getLowPoint().clone();
        this.p1 = area.p1.clone();
        this.p2 = area.p2.clone();
        this.world = area.getWorld();
        this.recheck();
    }
    
    public void setHighLocation(final Location highLocation) {
        if (highLocation == null) {
            return;
        }
        this.world = highLocation.getWorld();
        this.setHighPoint(highLocation.toVector());
    }
    
    public void setHighPoint(final Vector highLocation) {
        this.p1 = highLocation;
        this.recheck();
    }
    
    public void setLowLocation(final Location lowLocation) {
        if (lowLocation == null) {
            return;
        }
        this.world = lowLocation.getWorld();
        this.setLowPoint(lowLocation.toVector());
    }
    
    public void setLowPoint(final Vector lowPoint) {
        this.p2 = lowPoint;
        this.recheck();
    }
    
    public void setWorld(final World world) {
        this.world = world;
    }
    
    public void setLocation(final Location location) {
        if (location == null) {
            return;
        }
        this.world = location.getWorld();
        this.setPoint(location.toVector());
    }
    
    public void setPoint(final Vector vector) {
        if (vector == null) {
            return;
        }
        if (this.p1 == null) {
            this.p1 = vector;
        }
        else {
            this.p2 = vector;
        }
        this.recheck();
    }
    
    @Deprecated
    public Location getMiddleLocation() {
        if (!this.valid()) {
            return null;
        }
        return new Location(this.world, (this.getLowPoint().getX() + this.getHighPoint().getX()) / 2.0, (this.getLowPoint().getY() + this.getHighPoint().getY()) / 2.0, (this.getLowPoint().getZ() + this.getHighPoint().getZ()) / 2.0);
    }
    
    public Vector getMiddlePoint() {
        if (!this.valid()) {
            return null;
        }
        return new Vector((this.getLowPoint().getX() + this.getHighPoint().getX()) / 2.0, (this.getLowPoint().getY() + this.getHighPoint().getY()) / 2.0, (this.getLowPoint().getZ() + this.getHighPoint().getZ()) / 2.0);
    }
    
    @Override
    public String toString() {
        if (!this.valid()) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append(this.lowPoints.getX()).append(":").append(this.lowPoints.getY()).append(":").append(this.lowPoints.getZ()).append(":").append(this.highPoints.getX()).append(":").append(this.highPoints.getY()).append(":").append(this.highPoints.getZ());
        return sb.toString();
    }
    
    public boolean shift(final Player player, final double amount) {
        return this.shift(getDirection(player), amount);
    }
    
    public boolean shift(final Direction d, final double amount) {
        if (!this.valid()) {
            return false;
        }
        if (d == null) {
            return false;
        }
        switch (d) {
            case DOWN: {
                double oldy = this.getLowPoint().getBlockY() - amount;
                if (oldy < 0.0) {
                    oldy = 0.0;
                }
                this.getLowPoint().setY(oldy);
                this.getHighPoint().setY(this.getHighPoint().getBlockY() - amount);
                break;
            }
            case MINUSX: {
                this.getLowPoint().setX(this.getLowPoint().getBlockX() - amount);
                this.getHighPoint().setX(this.getHighPoint().getBlockX() - amount);
                break;
            }
            case MINUSZ: {
                this.getLowPoint().setZ(this.getLowPoint().getBlockZ() - amount);
                this.getHighPoint().setZ(this.getHighPoint().getBlockZ() - amount);
                break;
            }
            case PLUSX: {
                this.getHighPoint().setX(this.getHighPoint().getBlockX() + amount);
                this.getLowPoint().setX(this.getLowPoint().getBlockX() + amount);
                break;
            }
            case PLUSZ: {
                this.getHighPoint().setZ(this.getHighPoint().getBlockZ() + amount);
                this.getLowPoint().setZ(this.getLowPoint().getBlockZ() + amount);
                break;
            }
            case UP: {
                double oldy = this.getHighPoint().getBlockY() + amount;
                if (oldy > this.getMaxWorldHeight()) {
                    oldy = this.getMaxWorldHeight();
                }
                this.getHighPoint().setY(oldy);
                this.getLowPoint().setY(this.getLowPoint().getBlockY() + amount);
                break;
            }
        }
        return true;
    }
    
    public boolean expand(final Player player, final double amount) {
        return this.expand(getDirection(player), amount);
    }
    
    public boolean expand(final Direction d, final double amount) {
        if (!this.valid()) {
            return false;
        }
        if (d == null) {
            return false;
        }
        switch (d) {
            case DOWN: {
                double oldy = this.getLowPoint().getBlockY() - amount;
                if (oldy < 0.0) {
                    oldy = 0.0;
                }
                this.getLowPoint().setY(oldy);
                break;
            }
            case MINUSX: {
                this.getLowPoint().setX(this.getLowPoint().getBlockX() - amount);
                break;
            }
            case MINUSZ: {
                this.getLowPoint().setZ(this.getLowPoint().getBlockZ() - amount);
                break;
            }
            case PLUSX: {
                this.getHighPoint().setX(this.getHighPoint().getBlockX() + amount);
                break;
            }
            case PLUSZ: {
                this.getHighPoint().setZ(this.getHighPoint().getBlockZ() + amount);
                break;
            }
            case UP: {
                double oldy = this.getHighPoint().getBlockY() + amount;
                if (oldy > this.getMaxWorldHeight()) {
                    oldy = this.getMaxWorldHeight();
                }
                this.getHighPoint().setY(oldy);
                break;
            }
        }
        return true;
    }
    
    public boolean contract(final Player player, final double amount) {
        return this.valid() && this.contract(getDirection(player), amount);
    }
    
    public boolean contract(final Direction d, final double amount) {
        if (!this.valid()) {
            return false;
        }
        if (d == null) {
            return false;
        }
        switch (d) {
            case DOWN: {
                double oldy = this.getHighPoint().getBlockY() - amount;
                if (oldy > this.getMaxWorldHeight()) {
                    oldy = this.getMaxWorldHeight();
                }
                oldy = this.getHighPoint().getBlockY() - amount;
                oldy = ((this.getLowPoint().getY() > oldy) ? this.getLowPoint().getY() : oldy);
                this.getHighPoint().setY(oldy);
                break;
            }
            case MINUSX: {
                double res = this.getHighPoint().getBlockX() - amount;
                res = ((this.getLowPoint().getX() > res) ? this.getLowPoint().getX() : res);
                this.getHighPoint().setX(res);
                break;
            }
            case MINUSZ: {
                double res = this.getHighPoint().getBlockZ() - amount;
                res = ((this.getLowPoint().getZ() > res) ? this.getLowPoint().getZ() : res);
                this.getHighPoint().setZ(res);
                break;
            }
            case PLUSX: {
                double res = this.getLowPoint().getBlockX() + amount;
                res = ((this.getHighPoint().getX() < res) ? this.getHighPoint().getX() : res);
                this.getLowPoint().setX(res);
                break;
            }
            case PLUSZ: {
                double res = this.getLowPoint().getBlockZ() + amount;
                res = ((this.getHighPoint().getZ() < res) ? this.getHighPoint().getZ() : res);
                this.getLowPoint().setZ(res);
                break;
            }
            case UP: {
                double oldy = this.getLowPoint().getBlockY() + amount;
                if (oldy < 0.0) {
                    oldy = 0.0;
                }
                oldy = this.getLowPoint().getBlockY() + amount;
                oldy = ((this.getHighPoint().getY() < oldy) ? this.getHighPoint().getY() : oldy);
                this.getLowPoint().setY(oldy);
                break;
            }
        }
        return true;
    }
    
    private int getMaxWorldHeight() {
        if (this.getWorld() == null) {
            return 256;
        }
        switch (this.getWorld().getEnvironment()) {
            case NETHER: {
                return 128;
            }
            case NORMAL:
            case THE_END: {
                return 256;
            }
            default: {
                return 256;
            }
        }
    }
    
    private static Direction getDirection(final Player player) {
        int yaw = (int)player.getLocation().getYaw();
        if (yaw < 0) {
            yaw += 360;
        }
        yaw += 45;
        yaw %= 360;
        final int facing = yaw / 90;
        final float pitch = player.getLocation().getPitch();
        if (pitch < -50.0f) {
            return Direction.UP;
        }
        if (pitch > 50.0f) {
            return Direction.DOWN;
        }
        if (facing == 1) {
            return Direction.MINUSX;
        }
        if (facing == 3) {
            return Direction.PLUSX;
        }
        if (facing == 2) {
            return Direction.MINUSZ;
        }
        if (facing == 0) {
            return Direction.PLUSZ;
        }
        return null;
    }
    
    public static final class ChunkRef
    {
        private final int z;
        private final int x;
        
        public static int getChunkCoord(final int val) {
            return val >> 4;
        }
        
        public ChunkRef(final Location loc) {
            this.x = getChunkCoord(loc.getBlockX());
            this.z = getChunkCoord(loc.getBlockZ());
        }
        
        public ChunkRef(final int x, final int z) {
            this.x = x;
            this.z = z;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final ChunkRef other = (ChunkRef)obj;
            return this.x == other.x && this.z == other.z;
        }
        
        @Override
        public int hashCode() {
            return this.x ^ this.z;
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder();
            sb.append("{ x: ").append(this.x).append(", z: ").append(this.z).append(" }");
            return sb.toString();
        }
    }
    
    public enum Direction
    {
        UP, 
        DOWN, 
        PLUSX, 
        PLUSZ, 
        MINUSX, 
        MINUSZ;
    }
}
