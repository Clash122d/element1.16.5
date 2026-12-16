// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.function.sequence;

import lonelibs.com.jayway.jsonpath.internal.function.Parameter;
import java.util.List;
import lonelibs.com.jayway.jsonpath.internal.EvaluationContext;

public class Index extends AbstractSequenceAggregation
{
    @Override
    protected int targetIndex(final EvaluationContext ctx, final List<Parameter> parameters) {
        return this.getIndexFromParameters(ctx, parameters);
    }
}
