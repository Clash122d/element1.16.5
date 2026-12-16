// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.function.json;

import java.util.Iterator;
import lonelibs.com.jayway.jsonpath.spi.json.JsonProvider;
import lonelibs.com.jayway.jsonpath.internal.function.Parameter;
import java.util.List;
import lonelibs.com.jayway.jsonpath.internal.EvaluationContext;
import lonelibs.com.jayway.jsonpath.internal.PathRef;
import lonelibs.com.jayway.jsonpath.internal.function.PathFunction;

public class Append implements PathFunction
{
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        final JsonProvider jsonProvider = ctx.configuration().jsonProvider();
        if (parameters != null && parameters.size() > 0) {
            for (final Parameter param : parameters) {
                if (jsonProvider.isArray(model)) {
                    final int len = jsonProvider.length(model);
                    jsonProvider.setArrayIndex(model, len, param.getValue());
                }
            }
        }
        return model;
    }
}
