// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.internal.expression.EvaluationException;
import com.sk89q.worldedit.math.BlockVector2;
import javax.annotation.Nullable;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.google.common.base.Preconditions;
import java.util.function.IntSupplier;
import com.sk89q.worldedit.internal.expression.Expression;

public class ExpressionMask2D extends AbstractMask2D
{
    private final Expression expression;
    private final IntSupplier timeout;
    
    public ExpressionMask2D(final String expression) throws ExpressionException {
        this(Expression.compile((String)Preconditions.checkNotNull((Object)expression), "x", "z"));
    }
    
    public ExpressionMask2D(final Expression expression) {
        this(expression, null);
    }
    
    public ExpressionMask2D(final Expression expression, @Nullable final IntSupplier timeout) {
        Preconditions.checkNotNull((Object)expression);
        this.expression = expression;
        this.timeout = timeout;
    }
    
    @Override
    public boolean test(final BlockVector2 vector) {
        try {
            if (this.timeout == null) {
                return this.expression.evaluate(vector.getX(), 0.0, vector.getZ()) > 0.0;
            }
            return this.expression.evaluate(this.timeout.getAsInt(), vector.getX(), 0.0, vector.getZ()) > 0.0;
        }
        catch (final EvaluationException e) {
            return false;
        }
    }
    
    @Override
    public Mask2D copy2D() {
        return new ExpressionMask2D(this.expression.clone(), this.timeout);
    }
}
