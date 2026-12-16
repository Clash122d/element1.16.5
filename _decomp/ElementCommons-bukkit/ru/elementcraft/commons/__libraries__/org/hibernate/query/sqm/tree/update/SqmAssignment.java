// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;

public class SqmAssignment<T>
{
    private final SqmPath<T> targetPath;
    private final SqmExpression<? extends T> value;
    
    public SqmAssignment(final SqmPath<T> targetPath, final SqmExpression<? extends T> value) {
        this.targetPath = targetPath;
        (this.value = value).applyInferableType(targetPath.getNodeType());
    }
    
    public SqmAssignment<T> copy(final SqmCopyContext context) {
        return new SqmAssignment<T>(this.targetPath.copy(context), this.value.copy(context));
    }
    
    public SqmPath<T> getTargetPath() {
        return this.targetPath;
    }
    
    public SqmExpression<? extends T> getValue() {
        return this.value;
    }
}
