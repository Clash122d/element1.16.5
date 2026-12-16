// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.path;

import java.util.Iterator;
import lonelibs.com.jayway.jsonpath.PathNotFoundException;
import lonelibs.com.jayway.jsonpath.Option;
import java.util.Collections;
import lonelibs.com.jayway.jsonpath.internal.PathRef;

public class WildcardPathToken extends PathToken
{
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        if (ctx.jsonProvider().isMap(model)) {
            for (final String property : ctx.jsonProvider().getPropertyKeys(model)) {
                this.handleObjectProperty(currentPath, model, ctx, Collections.singletonList(property));
            }
        }
        else if (ctx.jsonProvider().isArray(model)) {
            for (int idx = 0; idx < ctx.jsonProvider().length(model); ++idx) {
                try {
                    this.handleArrayIndex(idx, currentPath, model, ctx);
                }
                catch (final PathNotFoundException p) {
                    if (ctx.options().contains(Option.REQUIRE_PROPERTIES)) {
                        throw p;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean isTokenDefinite() {
        return false;
    }
    
    public String getPathFragment() {
        return "[*]";
    }
}
