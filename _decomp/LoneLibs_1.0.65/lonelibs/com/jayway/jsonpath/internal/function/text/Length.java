// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.function.text;

import lonelibs.com.jayway.jsonpath.internal.path.RootPathToken;
import lonelibs.com.jayway.jsonpath.internal.Path;
import lonelibs.com.jayway.jsonpath.internal.path.PathToken;
import lonelibs.com.jayway.jsonpath.internal.path.WildcardPathToken;
import lonelibs.com.jayway.jsonpath.internal.path.CompiledPath;
import lonelibs.com.jayway.jsonpath.internal.function.Parameter;
import java.util.List;
import lonelibs.com.jayway.jsonpath.internal.EvaluationContext;
import lonelibs.com.jayway.jsonpath.internal.PathRef;
import lonelibs.com.jayway.jsonpath.internal.function.PathFunction;

public class Length implements PathFunction
{
    public static final String TOKEN_NAME = "length";
    
    @Override
    public Object invoke(final String currentPath, final PathRef parent, final Object model, final EvaluationContext ctx, final List<Parameter> parameters) {
        if (null != parameters && parameters.size() > 0) {
            final Parameter lengthOfParameter = parameters.get(0);
            if (!lengthOfParameter.getPath().isFunctionPath()) {
                final Path path = lengthOfParameter.getPath();
                if (path instanceof CompiledPath) {
                    final RootPathToken root = ((CompiledPath)path).getRoot();
                    PathToken tail;
                    for (tail = root.getNext(); null != tail && null != tail.getNext(); tail = tail.getNext()) {}
                    if (null != tail) {
                        tail.setNext(new WildcardPathToken());
                    }
                }
            }
            final Object innerModel = parameters.get(0).getPath().evaluate(model, model, ctx.configuration()).getValue();
            if (ctx.configuration().jsonProvider().isArray(innerModel)) {
                return ctx.configuration().jsonProvider().length(innerModel);
            }
        }
        if (ctx.configuration().jsonProvider().isArray(model)) {
            return ctx.configuration().jsonProvider().length(model);
        }
        if (ctx.configuration().jsonProvider().isMap(model)) {
            return ctx.configuration().jsonProvider().length(model);
        }
        return null;
    }
}
