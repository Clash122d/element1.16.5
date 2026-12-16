// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.internal.expression.EvaluationException;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.regions.shape.WorldEditExpressionEnvironment;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class ExpressionPattern extends AbstractPattern
{
    private final Expression expression;
    
    public ExpressionPattern(final String input) throws ExpressionException {
        Preconditions.checkNotNull((Object)input);
        this.expression = Expression.compile(input, "x", "y", "z");
    }
    
    public ExpressionPattern(final Expression expression) {
        Preconditions.checkNotNull((Object)expression);
        this.expression = expression;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 vector) {
        try {
            if (this.expression.getEnvironment() instanceof final WorldEditExpressionEnvironment worldEditExpressionEnvironment) {
                worldEditExpressionEnvironment.setCurrentBlock(vector.toVector3());
            }
            final double combined = this.expression.evaluate(vector.getX(), vector.getY(), vector.getZ());
            return BlockState.getFromOrdinal((int)combined).toBaseBlock();
        }
        catch (final EvaluationException e) {
            e.printStackTrace();
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
    }
}
