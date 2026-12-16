// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.regions;

import java.awt.geom.Line2D;
import java.awt.geom.Area;
import com.google.common.collect.Lists;
import java.util.Collection;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Map;
import com.sk89q.worldguard.LocalPlayer;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldguard.util.Normal;
import com.google.common.base.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.concurrent.ConcurrentMap;
import com.sk89q.worldguard.domains.DefaultDomain;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.regex.Pattern;
import com.sk89q.worldguard.util.ChangeTracked;

public abstract class ProtectedRegion implements ChangeTracked, Comparable<ProtectedRegion>
{
    public static final String GLOBAL_REGION = "__global__";
    private static final Pattern VALID_ID_PATTERN;
    protected BlockVector3 min;
    protected BlockVector3 max;
    private final String id;
    private final boolean transientRegion;
    private int priority;
    private ProtectedRegion parent;
    private DefaultDomain owners;
    private DefaultDomain members;
    private ConcurrentMap<Flag<?>, Object> flags;
    private boolean dirty;
    
    ProtectedRegion(final String id, final boolean transientRegion) {
        this.priority = 0;
        this.owners = new DefaultDomain();
        this.members = new DefaultDomain();
        this.flags = new ConcurrentHashMap<Flag<?>, Object>();
        this.dirty = true;
        Preconditions.checkNotNull((Object)id);
        if (!isValidId(id)) {
            throw new IllegalArgumentException("Invalid region ID: " + id);
        }
        this.id = Normal.normalize(id);
        this.transientRegion = transientRegion;
    }
    
    protected void setMinMaxPoints(final List<BlockVector3> points) {
        int minX = points.get(0).getBlockX();
        int minY = points.get(0).getBlockY();
        int minZ = points.get(0).getBlockZ();
        int maxX = minX;
        int maxY = minY;
        int maxZ = minZ;
        for (final BlockVector3 v : points) {
            final int x = v.getBlockX();
            final int y = v.getBlockY();
            final int z = v.getBlockZ();
            if (x < minX) {
                minX = x;
            }
            if (y < minY) {
                minY = y;
            }
            if (z < minZ) {
                minZ = z;
            }
            if (x > maxX) {
                maxX = x;
            }
            if (y > maxY) {
                maxY = y;
            }
            if (z > maxZ) {
                maxZ = z;
            }
        }
        this.setDirty(true);
        this.min = BlockVector3.at(minX, minY, minZ);
        this.max = BlockVector3.at(maxX, maxY, maxZ);
    }
    
    public String getId() {
        return this.id;
    }
    
    public abstract boolean isPhysicalArea();
    
    public BlockVector3 getMinimumPoint() {
        return this.min;
    }
    
    public BlockVector3 getMaximumPoint() {
        return this.max;
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    public void setPriority(final int priority) {
        this.setDirty(true);
        this.priority = priority;
    }
    
    @Nullable
    public ProtectedRegion getParent() {
        return this.parent;
    }
    
    public void setParent(@Nullable final ProtectedRegion parent) throws CircularInheritanceException {
        this.setDirty(true);
        if (parent == null) {
            this.parent = null;
            return;
        }
        if (parent == this) {
            throw new CircularInheritanceException();
        }
        for (ProtectedRegion p = parent.getParent(); p != null; p = p.getParent()) {
            if (p == this) {
                throw new CircularInheritanceException();
            }
        }
        this.parent = parent;
    }
    
    public void clearParent() {
        this.setDirty(true);
        this.parent = null;
    }
    
    public DefaultDomain getOwners() {
        return this.owners;
    }
    
    public void setOwners(final DefaultDomain owners) {
        Preconditions.checkNotNull((Object)owners);
        this.setDirty(true);
        this.owners = new DefaultDomain(owners);
    }
    
    public DefaultDomain getMembers() {
        return this.members;
    }
    
    public void setMembers(final DefaultDomain members) {
        Preconditions.checkNotNull((Object)members);
        this.setDirty(true);
        this.members = new DefaultDomain(members);
    }
    
    public boolean hasMembersOrOwners() {
        return this.owners.size() > 0 || this.members.size() > 0;
    }
    
    public boolean isOwner(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        if (this.owners.contains(player)) {
            return true;
        }
        for (ProtectedRegion curParent = this.getParent(); curParent != null; curParent = curParent.getParent()) {
            if (curParent.getOwners().contains(player)) {
                return true;
            }
        }
        return false;
    }
    
    @Deprecated
    public boolean isOwner(final String playerName) {
        Preconditions.checkNotNull((Object)playerName);
        if (this.owners.contains(playerName)) {
            return true;
        }
        for (ProtectedRegion curParent = this.getParent(); curParent != null; curParent = curParent.getParent()) {
            if (curParent.getOwners().contains(playerName)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isMember(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        return this.isOwner(player) || this.isMemberOnly(player);
    }
    
    @Deprecated
    public boolean isMember(final String playerName) {
        Preconditions.checkNotNull((Object)playerName);
        if (this.isOwner(playerName)) {
            return true;
        }
        if (this.members.contains(playerName)) {
            return true;
        }
        for (ProtectedRegion curParent = this.getParent(); curParent != null; curParent = curParent.getParent()) {
            if (curParent.getMembers().contains(playerName)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isMemberOnly(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        if (this.members.contains(player)) {
            return true;
        }
        for (ProtectedRegion curParent = this.getParent(); curParent != null; curParent = curParent.getParent()) {
            if (curParent.getMembers().contains(player)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public <T extends Flag<V>, V> V getFlag(final T flag) {
        Preconditions.checkNotNull((Object)flag);
        final Object obj = this.flags.get(flag);
        if (obj != null) {
            final V val = (V)obj;
            return val;
        }
        return null;
    }
    
    public <T extends Flag<V>, V> void setFlag(final T flag, @Nullable final V val) {
        Preconditions.checkNotNull((Object)flag);
        this.setDirty(true);
        if (val == null) {
            this.flags.remove(flag);
        }
        else {
            this.flags.put(flag, val);
        }
    }
    
    public Map<Flag<?>, Object> getFlags() {
        return this.flags;
    }
    
    public void setFlags(final Map<Flag<?>, Object> flags) {
        Preconditions.checkNotNull((Object)flags);
        this.setDirty(true);
        this.flags = new ConcurrentHashMap<Flag<?>, Object>(flags);
    }
    
    public void copyFrom(final ProtectedRegion other) {
        Preconditions.checkNotNull((Object)other);
        this.setMembers(other.getMembers());
        this.setOwners(other.getOwners());
        this.setFlags(other.getFlags());
        this.setPriority(other.getPriority());
        try {
            this.setParent(other.getParent());
        }
        catch (final CircularInheritanceException ex) {}
    }
    
    public abstract List<BlockVector2> getPoints();
    
    public abstract int volume();
    
    public abstract boolean contains(final BlockVector3 p0);
    
    public boolean contains(final BlockVector2 position) {
        Preconditions.checkNotNull((Object)position);
        return this.contains(BlockVector3.at(position.getBlockX(), this.min.getBlockY(), position.getBlockZ()));
    }
    
    public boolean contains(final int x, final int y, final int z) {
        return this.contains(BlockVector3.at(x, y, z));
    }
    
    public boolean containsAny(final List<BlockVector2> positions) {
        Preconditions.checkNotNull((Object)positions);
        for (final BlockVector2 pt : positions) {
            if (this.contains(pt)) {
                return true;
            }
        }
        return false;
    }
    
    public abstract RegionType getType();
    
    public List<ProtectedRegion> getIntersectingRegions(final Collection<ProtectedRegion> regions) {
        Preconditions.checkNotNull((Object)regions, (Object)"regions");
        final List<ProtectedRegion> intersecting = Lists.newArrayList();
        final Area thisArea = this.toArea();
        for (final ProtectedRegion region : regions) {
            if (!region.isPhysicalArea()) {
                continue;
            }
            if (!this.intersects(region, thisArea)) {
                continue;
            }
            intersecting.add(region);
        }
        return intersecting;
    }
    
    protected boolean intersects(final ProtectedRegion region, final Area thisArea) {
        if (this.intersectsBoundingBox(region)) {
            final Area testArea = region.toArea();
            testArea.intersect(thisArea);
            return !testArea.isEmpty();
        }
        return false;
    }
    
    protected boolean intersectsBoundingBox(final ProtectedRegion region) {
        final BlockVector3 rMaxPoint = region.getMaximumPoint();
        final BlockVector3 min = this.getMinimumPoint();
        if (rMaxPoint.getBlockX() < min.getBlockX()) {
            return false;
        }
        if (rMaxPoint.getBlockY() < min.getBlockY()) {
            return false;
        }
        if (rMaxPoint.getBlockZ() < min.getBlockZ()) {
            return false;
        }
        final BlockVector3 rMinPoint = region.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return rMinPoint.getBlockX() <= max.getBlockX() && rMinPoint.getBlockY() <= max.getBlockY() && rMinPoint.getBlockZ() <= max.getBlockZ();
    }
    
    protected boolean intersectsEdges(final ProtectedRegion region) {
        final List<BlockVector2> pts1 = this.getPoints();
        final List<BlockVector2> pts2 = region.getPoints();
        BlockVector2 lastPt1 = pts1.get(pts1.size() - 1);
        BlockVector2 lastPt2 = pts2.get(pts2.size() - 1);
        for (final BlockVector2 aPts1 : pts1) {
            for (final BlockVector2 aPts2 : pts2) {
                final Line2D line1 = new Line2D.Double(lastPt1.getBlockX(), lastPt1.getBlockZ(), aPts1.getBlockX(), aPts1.getBlockZ());
                if (line1.intersectsLine(lastPt2.getBlockX(), lastPt2.getBlockZ(), aPts2.getBlockX(), aPts2.getBlockZ())) {
                    return true;
                }
                lastPt2 = aPts2;
            }
            lastPt1 = aPts1;
        }
        return false;
    }
    
    abstract Area toArea();
    
    public boolean isTransient() {
        return this.transientRegion;
    }
    
    @Override
    public boolean isDirty() {
        return !this.isTransient() && (this.dirty || this.owners.isDirty() || this.members.isDirty());
    }
    
    @Override
    public void setDirty(final boolean dirty) {
        this.dirty = dirty;
        this.owners.setDirty(dirty);
        this.members.setDirty(dirty);
    }
    
    @Override
    public int compareTo(final ProtectedRegion other) {
        if (this.getPriority() > other.getPriority()) {
            return -1;
        }
        if (this.getPriority() < other.getPriority()) {
            return 1;
        }
        return this.getId().compareTo(other.getId());
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public String toString() {
        return "ProtectedRegion{id='" + this.id + "', type='" + this.getType() + '\'' + '}';
    }
    
    public static boolean isValidId(final String id) {
        Preconditions.checkNotNull((Object)id);
        return ProtectedRegion.VALID_ID_PATTERN.matcher(id).matches();
    }
    
    static {
        VALID_ID_PATTERN = Pattern.compile("^[A-Za-z0-9_,'\\-\\+/]{1,}$");
    }
    
    public static class CircularInheritanceException extends Exception
    {
    }
}
