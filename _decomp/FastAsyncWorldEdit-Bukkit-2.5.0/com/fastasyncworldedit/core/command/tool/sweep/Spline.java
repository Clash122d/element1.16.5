// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.sweep;

import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.google.common.base.Preconditions;
import java.util.List;
import com.sk89q.worldedit.math.interpolation.Interpolation;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.Vector2;

public abstract class Spline
{
    private Vector2 direction;
    private final int nodeCount;
    protected EditSession editSession;
    private final Interpolation interpolation;
    private List<Section> sections;
    private final double splineLength;
    
    protected Spline(final EditSession editSession, final Interpolation interpolation) {
        this(editSession, interpolation, -1);
    }
    
    protected Spline(final EditSession editSession, final Interpolation interpolation, final int nodeCount) {
        this.direction = Vector2.at(1.0, 0.0);
        this.editSession = editSession;
        this.interpolation = interpolation;
        this.nodeCount = nodeCount;
        this.splineLength = interpolation.arcLength(0.0, 1.0);
        if (nodeCount > 2) {
            this.initSections();
        }
    }
    
    public void setDirection(final Vector2 direction) {
        this.direction = direction.normalize();
    }
    
    public Vector2 getDirection() {
        return this.direction;
    }
    
    public int pastePosition(final double position) throws MaxChangedBlocksException {
        Preconditions.checkArgument(position >= 0.0);
        Preconditions.checkArgument(position <= 1.0);
        if (this.nodeCount > 2) {
            return this.pastePositionDirect(this.translatePosition(position));
        }
        return this.pastePositionDirect(position);
    }
    
    private double cross2D(final Vector2 v1, final Vector2 v2) {
        return v1.getX() * v2.getZ() - v2.getX() * v1.getZ();
    }
    
    public int pastePositionDirect(final double position) throws MaxChangedBlocksException {
        Preconditions.checkArgument(position >= 0.0);
        Preconditions.checkArgument(position <= 1.0);
        final Vector3 target = this.interpolation.getPosition(position);
        final BlockVector3 blockTarget = target.toBlockPoint();
        final Vector3 offset = target.subtract(target.floor());
        final Vector3 deriv = this.interpolation.get1stDerivative(position);
        final Vector2 deriv2D = Vector2.at(deriv.getX(), deriv.getZ()).normalize();
        double angle = Math.toDegrees(-Math.atan2(this.cross2D(this.direction, deriv2D), this.direction.dot(deriv2D)));
        angle = (angle % 360.0 + 360.0) % 360.0;
        return this.pasteBlocks(blockTarget, offset, angle);
    }
    
    protected abstract int pasteBlocks(final BlockVector3 target, final Vector3 offset, final double angle) throws MaxChangedBlocksException;
    
    private void initSections() {
        final int sectionCount = this.nodeCount - 1;
        this.sections = new ArrayList<Section>(sectionCount);
        final double sectionLength = 1.0 / sectionCount;
        double position = 0.0;
        for (int i = 0; i < sectionCount; ++i) {
            double length;
            if (i == sectionCount - 1) {
                length = this.interpolation.arcLength(i * sectionLength, 1.0) / this.splineLength;
            }
            else {
                length = this.interpolation.arcLength(i * sectionLength, (i + 1) * sectionLength) / this.splineLength;
            }
            this.sections.add(new Section(i * sectionLength, sectionLength, position, length));
            position += length;
        }
    }
    
    private double translatePosition(final double flexPosition) {
        Section previousSection = this.sections.get(0);
        for (int i = 1; i < this.sections.size(); ++i) {
            final Section section = this.sections.get(i);
            if (flexPosition < section.flexStart) {
                break;
            }
            previousSection = section;
        }
        final double flexOffset = flexPosition - previousSection.flexStart;
        final double uniOffset = flexOffset / previousSection.flexLength * previousSection.uniLength;
        final double finalPosition = previousSection.uniStart + uniOffset;
        if (finalPosition > 1.0) {
            return 1.0;
        }
        return finalPosition;
    }
    
    record Section(double uniStart, double uniLength, double flexStart, double flexLength) {}
}
