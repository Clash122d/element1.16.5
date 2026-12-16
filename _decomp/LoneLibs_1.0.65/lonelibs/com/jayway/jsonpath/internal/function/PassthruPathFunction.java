// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.function;

import java.util.List;
import lonelibs.com.jayway.jsonpath.internal.EvaluationContext;
import lonelibs.com.jayway.jsonpath.internal.PathRef;

public class PassthruPathFunction implements PathFunction
{
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        return model;
    }
}
