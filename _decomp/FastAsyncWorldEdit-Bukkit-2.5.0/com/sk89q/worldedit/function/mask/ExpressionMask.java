// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.internal.expression.EvaluationException;
import com.sk89q.worldedit.regions.shape.WorldEditExpressionEnvironment;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.google.common.base.Preconditions;
import java.util.function.IntSupplier;
import com.sk89q.worldedit.internal.expression.Expression;

public class ExpressionMask extends AbstractMask
{
    private final Expression expression;
    private final IntSupplier timeout;
    
    public ExpressionMask(final String expression) throws ExpressionException {
        this(Expression.compile((String)Preconditions.checkNotNull((Object)expression), "x", "y", "z"));
    }
    
    public ExpressionMask(final Expression expression) {
        this(expression, null);
    }
    
    public ExpressionMask(final Expression expression, @Nullable final IntSupplier timeout) {
        Preconditions.checkNotNull((Object)expression);
        this.expression = expression;
        this.timeout = timeout;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        try {
            if (this.expression.getEnvironment() instanceof final WorldEditExpressionEnvironment worldEditExpressionEnvironment) {
                worldEditExpressionEnvironment.setCurrentBlock(vector.toVector3());
            }
            if (this.timeout == null) {
                return this.expression.evaluate(vector.getX(), vector.getY(), vector.getZ()) > 0.0;
            }
            return this.expression.evaluate(new double[] { vector.getX(), vector.getY(), vector.getZ() }, this.timeout.getAsInt()) > 0.0;
        }
        catch (final EvaluationException e) {
            return false;
        }
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return new ExpressionMask2D(this.expression, this.timeout);
    }
    
    @Override
    public Mask copy() {
        return new ExpressionMask(this.expression.clone(), this.timeout);
    }
}
