// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.EditContext;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.regions.factory.RegionFactory;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.Contextual;

public class OperationFactoryBrush implements Brush
{
    private final Contextual<? extends Operation> operationFactory;
    private final RegionFactory regionFactory;
    private final LocalSession session;
    
    public OperationFactoryBrush(final Contextual<? extends Operation> operationFactory, final RegionFactory regionFactory) {
        this(operationFactory, regionFactory, null);
    }
    
    public OperationFactoryBrush(final Contextual<? extends Operation> operationFactory, final RegionFactory regionFactory, final LocalSession session) {
        this.operationFactory = operationFactory;
        this.regionFactory = regionFactory;
        this.session = session;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final EditContext context = new EditContext();
        context.setDestination(editSession);
        context.setRegion(this.regionFactory.createCenteredAt(position, size));
        context.setFill(pattern);
        context.setSession(this.session);
        final Operation operation = (Operation)this.operationFactory.createFromContext(context);
        Operations.completeLegacy(operation);
    }
}
