// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.factory;

import com.google.common.collect.ImmutableList;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.function.operation.RunContext;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.GuavaUtil;
import com.sk89q.worldedit.function.EditContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.NullRegion;
import com.sk89q.worldedit.extent.NullExtent;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.Contextual;

public class Deform implements Contextual<Operation>
{
    private Extent destination;
    private Region region;
    private String expression;
    private Mode mode;
    private Vector3 offset;
    
    public Deform(final String expression) {
        this(new NullExtent(), new NullRegion(), expression);
    }
    
    public Deform(final String expression, final Mode mode) {
        this(new NullExtent(), new NullRegion(), expression, mode);
    }
    
    public Deform(final Extent destination, final Region region, final String expression) {
        this(destination, region, expression, Mode.UNIT_CUBE);
    }
    
    public Deform(final Extent destination, final Region region, final String expression, final Mode mode) {
        this.offset = Vector3.ZERO;
        Preconditions.checkNotNull((Object)destination, (Object)"destination");
        Preconditions.checkNotNull((Object)region, (Object)"region");
        Preconditions.checkNotNull((Object)mode, (Object)"mode");
        Preconditions.checkNotNull((Object)expression, (Object)"expression");
        this.destination = destination;
        this.region = region;
        this.expression = expression;
        this.mode = mode;
    }
    
    public Extent getDestination() {
        return this.destination;
    }
    
    public void setDestination(final Extent destination) {
        Preconditions.checkNotNull((Object)destination, (Object)"destination");
        this.destination = destination;
    }
    
    public Region getRegion() {
        return this.region;
    }
    
    public void setRegion(final Region region) {
        Preconditions.checkNotNull((Object)region, (Object)"region");
        this.region = region;
    }
    
    public String getExpression() {
        return this.expression;
    }
    
    public void setExpression(final String expression) {
        Preconditions.checkNotNull((Object)expression, (Object)"expression");
        this.expression = expression;
    }
    
    public Mode getMode() {
        return this.mode;
    }
    
    public void setMode(final Mode mode) {
        Preconditions.checkNotNull((Object)mode, (Object)"mode");
        this.mode = mode;
    }
    
    public Vector3 getOffset() {
        return this.offset;
    }
    
    public void setOffset(final Vector3 offset) {
        Preconditions.checkNotNull((Object)offset, (Object)"offset");
        this.offset = offset;
    }
    
    @Override
    public String toString() {
        return "deformation of " + this.expression;
    }
    
    @Override
    public Operation createFromContext(final EditContext context) {
        final Region region = GuavaUtil.firstNonNull(context.getRegion(), this.region);
        Vector3 zero = null;
        Vector3 unit = null;
        switch (this.mode) {
            case UNIT_CUBE: {
                final Vector3 min = region.getMinimumPoint().toVector3();
                final Vector3 max = region.getMaximumPoint().toVector3();
                zero = max.add(min).multiply(0.5);
                unit = max.subtract(zero);
                if (unit.getX() == 0.0) {
                    unit = unit.withX(1.0);
                }
                if (unit.getY() == 0.0) {
                    unit = unit.withY(1.0);
                }
                if (unit.getZ() == 0.0) {
                    unit = unit.withZ(1.0);
                    break;
                }
                break;
            }
            case RAW_COORD: {
                zero = Vector3.ZERO;
                unit = Vector3.ONE;
                break;
            }
            default: {
                zero = this.offset;
                unit = Vector3.ONE;
                break;
            }
        }
        final LocalSession session = context.getSession();
        return new DeformOperation(context.getDestination(), region, zero, unit, this.expression, (session == null) ? WorldEdit.getInstance().getConfiguration().calculationTimeout : session.getTimeout());
    }
    
    private static final class DeformOperation implements Operation
    {
        private final Extent destination;
        private final Region region;
        private final Vector3 zero;
        private final Vector3 unit;
        private final String expression;
        private final int timeout;
        
        private DeformOperation(final Extent destination, final Region region, final Vector3 zero, final Vector3 unit, final String expression, final int timeout) {
            this.destination = destination;
            this.region = region;
            this.zero = zero;
            this.unit = unit;
            this.expression = expression;
            this.timeout = timeout;
        }
        
        @Override
        public Operation resume(final RunContext run) throws WorldEditException {
            try {
                ((EditSession)this.destination).deformRegion(this.region, this.zero, this.unit, this.expression, this.timeout);
                return null;
            }
            catch (final ExpressionException e) {
                throw new RuntimeException("Failed to execute expression", e);
            }
        }
        
        @Override
        public void cancel() {
        }
        
        @Override
        public Iterable<Component> getStatusMessages() {
            return (Iterable<Component>)ImmutableList.of((Object)Caption.of("worldedit.operation.deform.expression", TextComponent.of(this.expression)));
        }
    }
    
    public enum Mode
    {
        RAW_COORD, 
        OFFSET, 
        UNIT_CUBE;
    }
}
