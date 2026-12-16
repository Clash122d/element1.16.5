// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.path;

import org.slf4j.LoggerFactory;
import lonelibs.com.jayway.jsonpath.internal.EvaluationAbortException;
import lonelibs.com.jayway.jsonpath.internal.PathRef;
import lonelibs.com.jayway.jsonpath.internal.EvaluationContext;
import lonelibs.com.jayway.jsonpath.Configuration;
import java.util.Arrays;
import lonelibs.com.jayway.jsonpath.internal.function.ParamType;
import lonelibs.com.jayway.jsonpath.internal.function.Parameter;
import org.slf4j.Logger;
import lonelibs.com.jayway.jsonpath.internal.Path;

public class CompiledPath implements Path
{
    private static final Logger logger;
    private final RootPathToken root;
    private final boolean isRootPath;
    
    public CompiledPath(final RootPathToken root, final boolean isRootPath) {
        this.root = this.invertScannerFunctionRelationship(root);
        this.isRootPath = isRootPath;
    }
    
    @Override
    public boolean isRootPath() {
        return this.isRootPath;
    }
    
    private RootPathToken invertScannerFunctionRelationship(final RootPathToken path) {
        if (path.isFunctionPath() && path.next() instanceof ScanPathToken) {
            PathToken token = path;
            PathToken prior = null;
            while (null != (token = token.next()) && !(token instanceof FunctionPathToken)) {
                prior = token;
            }
            if (token instanceof FunctionPathToken) {
                prior.setNext(null);
                path.setTail(prior);
                final Parameter parameter = new Parameter();
                parameter.setPath(new CompiledPath(path, true));
                parameter.setType(ParamType.PATH);
                ((FunctionPathToken)token).setParameters(Arrays.asList(parameter));
                final RootPathToken functionRoot = new RootPathToken('$');
                functionRoot.setTail(token);
                functionRoot.setNext(token);
                return functionRoot;
            }
        }
        return path;
    }
    
    @Override
    public EvaluationContext evaluate(final Object document, final Object rootDocument, final Configuration configuration, final boolean forUpdate) {
        if (CompiledPath.logger.isDebugEnabled()) {
            CompiledPath.logger.debug("Evaluating path: {}", this.toString());
        }
        final EvaluationContextImpl ctx = new EvaluationContextImpl(this, rootDocument, configuration, forUpdate);
        try {
            final PathRef op = ctx.forUpdate() ? PathRef.createRoot(rootDocument) : PathRef.NO_OP;
            this.root.evaluate("", op, document, ctx);
        }
        catch (final EvaluationAbortException ex) {}
        return ctx;
    }
    
    @Override
    public EvaluationContext evaluate(final Object document, final Object rootDocument, final Configuration configuration) {
        return this.evaluate(document, rootDocument, configuration, false);
    }
    
    @Override
    public boolean isDefinite() {
        return this.root.isPathDefinite();
    }
    
    @Override
    public boolean isFunctionPath() {
        return this.root.isFunctionPath();
    }
    
    @Override
    public String toString() {
        return this.root.toString();
    }
    
    public RootPathToken getRoot() {
        return this.root;
    }
    
    static {
        logger = LoggerFactory.getLogger(CompiledPath.class);
    }
}
