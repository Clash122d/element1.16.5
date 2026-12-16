// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.function.sequence;

import java.util.function.Consumer;
import java.util.ArrayList;
import lonelibs.com.jayway.jsonpath.JsonPathException;
import lonelibs.com.jayway.jsonpath.internal.PathRef;
import lonelibs.com.jayway.jsonpath.internal.function.Parameter;
import java.util.List;
import lonelibs.com.jayway.jsonpath.internal.EvaluationContext;
import lonelibs.com.jayway.jsonpath.internal.function.PathFunction;

public abstract class AbstractSequenceAggregation implements PathFunction
{
    protected abstract int targetIndex(final EvaluationContext p0, final List<Parameter> p1);
    
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        if (!ctx.configuration().jsonProvider().isArray(model)) {
            throw new JsonPathException("Aggregation function attempted to calculate value using empty array");
        }
        final Iterable<?> objects = ctx.configuration().jsonProvider().toIterable(model);
        final List<Object> objectList = new ArrayList<Object>();
        objects.forEach(objectList::add);
        final int targetIndex = this.targetIndex(ctx, parameters);
        if (targetIndex >= 0) {
            return objectList.get(targetIndex);
        }
        final int realIndex = objectList.size() + targetIndex;
        if (realIndex > 0) {
            return objectList.get(realIndex);
        }
        throw new JsonPathException("Target index:" + targetIndex + " larger than object count:" + objectList.size());
    }
    
    protected int getIndexFromParameters(final EvaluationContext ctx, final List<Parameter> parameters) {
        final List<Number> numbers = Parameter.toList(Number.class, ctx, parameters);
        return numbers.get(0).intValue();
    }
}
