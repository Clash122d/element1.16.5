// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.function.json;

import lonelibs.com.jayway.jsonpath.internal.function.Parameter;
import java.util.List;
import lonelibs.com.jayway.jsonpath.internal.EvaluationContext;
import lonelibs.com.jayway.jsonpath.internal.PathRef;
import lonelibs.com.jayway.jsonpath.internal.function.PathFunction;

public class KeySetFunction implements PathFunction
{
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        if (ctx.configuration().jsonProvider().isMap(model)) {
            return ctx.configuration().jsonProvider().getPropertyKeys(model);
        }
        return null;
    }
}
