// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.regex.Pattern;

public class SqmFormat extends SqmLiteral<String>
{
    private static final Pattern FORMAT;
    
    public SqmFormat(final String value, final SqmExpressible<String> inherentType, final NodeBuilder nodeBuilder) {
        super(value, inherentType, nodeBuilder);
        if (!SqmFormat.FORMAT.matcher(value).matches()) {
            throw new SemanticException("Illegal format pattern '" + value);
        }
    }
    
    @Override
    public SqmFormat copy(final SqmCopyContext context) {
        final SqmFormat existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmFormat expression = context.registerCopy(this, new SqmFormat(this.getLiteralValue(), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public <R> R accept(final SemanticQueryWalker<R> walker) {
        return walker.visitFormat(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.getLiteralValue());
    }
    
    static {
        FORMAT = Pattern.compile("('[^']+'|[:;/,.!@#$^&?~`|()\\[\\]{}<>\\-+*=]|\\s|G{1,2}|[yY]{1,4}|M{1,4}|w{1,2}|W|E{3,4}|e{1,2}|d{1,2}|D{1,3}|a|[Hhms]{1,2}|S{1,6}|[zZx]{1,3})*");
    }
}
