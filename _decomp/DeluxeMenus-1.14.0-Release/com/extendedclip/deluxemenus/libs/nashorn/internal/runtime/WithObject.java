// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.SwitchPoint;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.AbstractJSObject;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptObjectMirror;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.NashornGuards;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import java.lang.invoke.MethodType;
import jdk.dynalink.Operation;
import jdk.dynalink.StandardOperation;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.NashornCallSiteDescriptor;
import jdk.dynalink.NamedOperation;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkRequest;
import jdk.dynalink.CallSiteDescriptor;
import java.lang.invoke.MethodHandle;

public final class WithObject extends Scope
{
    private static final MethodHandle WITHEXPRESSIONGUARD;
    private static final MethodHandle WITHEXPRESSIONFILTER;
    private static final MethodHandle WITHSCOPEFILTER;
    private static final MethodHandle BIND_TO_EXPRESSION_OBJ;
    private static final MethodHandle BIND_TO_EXPRESSION_FN;
    private final ScriptObject expression;
    
    WithObject(final ScriptObject scope, final ScriptObject expression) {
        super(scope, null);
        this.expression = expression;
        this.setIsInternal();
    }
    
    @Override
    public boolean delete(final Object key, final boolean strict) {
        final ScriptObject self = this.expression;
        final String propName = JSType.toString(key);
        final FindProperty find = self.findProperty(propName, true);
        return find != null && self.delete(propName, strict);
    }
    
    @Override
    public GuardedInvocation lookup(final CallSiteDescriptor desc, final LinkRequest request) {
        if (request.isCallSiteUnstable()) {
            return super.lookup(desc, request);
        }
        GuardedInvocation link = null;
        final Operation op = desc.getOperation();
        assert op instanceof NamedOperation;
        final String name = ((NamedOperation)op).getName().toString();
        FindProperty find = this.expression.findProperty(name, true);
        if (find != null) {
            link = this.expression.lookup(desc, request);
            if (link != null) {
                return fixExpressionCallSite(desc, link);
            }
        }
        final ScriptObject scope = this.getProto();
        find = scope.findProperty(name, true);
        if (find != null) {
            return this.fixScopeCallSite(scope.lookup(desc, request), name, find.getOwner());
        }
        final Operation firstOp = NashornCallSiteDescriptor.getBaseOperation(desc);
        String fallBack;
        if (firstOp == StandardOperation.GET) {
            if (NashornCallSiteDescriptor.isMethodFirstOperation(desc)) {
                fallBack = "__noSuchMethod__";
            }
            else {
                fallBack = "__noSuchProperty__";
            }
        }
        else {
            fallBack = null;
        }
        if (fallBack != null) {
            find = this.expression.findProperty(fallBack, true);
            if (find != null) {
                if ("__noSuchMethod__".equals(fallBack)) {
                    link = this.expression.noSuchMethod(desc, request).addSwitchPoint(this.getProtoSwitchPoint(name));
                }
                else if ("__noSuchProperty__".equals(fallBack)) {
                    link = this.expression.noSuchProperty(desc, request).addSwitchPoint(this.getProtoSwitchPoint(name));
                }
            }
        }
        if (link != null) {
            return fixExpressionCallSite(desc, link);
        }
        link = scope.lookup(desc, request);
        if (link != null) {
            return this.fixScopeCallSite(link, name, null);
        }
        return null;
    }
    
    @Override
    protected FindProperty findProperty(final Object key, final boolean deep, final boolean isScope, final ScriptObject start) {
        final FindProperty exprProperty = this.expression.findProperty(key, true, false, this.expression);
        if (exprProperty != null) {
            return exprProperty;
        }
        return super.findProperty(key, deep, isScope, start);
    }
    
    @Override
    protected Object invokeNoSuchProperty(final Object key, final boolean isScope, final int programPoint) {
        final FindProperty find = this.expression.findProperty("__noSuchProperty__", true);
        if (find != null) {
            final Object func = find.getObjectValue();
            if (func instanceof ScriptFunction) {
                final ScriptFunction sfunc = (ScriptFunction)func;
                final Object self = (isScope && sfunc.isStrict()) ? ScriptRuntime.UNDEFINED : this.expression;
                return ScriptRuntime.apply(sfunc, self, key);
            }
        }
        return this.getProto().invokeNoSuchProperty(key, isScope, programPoint);
    }
    
    @Override
    public void setSplitState(final int state) {
        ((Scope)this.getNonWithParent()).setSplitState(state);
    }
    
    @Override
    public int getSplitState() {
        return ((Scope)this.getNonWithParent()).getSplitState();
    }
    
    @Override
    public void addBoundProperties(final ScriptObject source, final Property[] properties) {
        this.getNonWithParent().addBoundProperties(source, properties);
    }
    
    private ScriptObject getNonWithParent() {
        ScriptObject proto;
        for (proto = this.getProto(); proto != null && proto instanceof WithObject; proto = proto.getProto()) {}
        return proto;
    }
    
    private static GuardedInvocation fixReceiverType(final GuardedInvocation link, final MethodHandle filter) {
        final MethodType invType = link.getInvocation().type();
        final MethodType newInvType = invType.changeParameterType(0, filter.type().returnType());
        return link.asType(newInvType);
    }
    
    private static GuardedInvocation fixExpressionCallSite(final CallSiteDescriptor desc, final GuardedInvocation link) {
        if (NashornCallSiteDescriptor.getBaseOperation(desc) != StandardOperation.GET || !NashornCallSiteDescriptor.isMethodFirstOperation(desc)) {
            return fixReceiverType(link, WithObject.WITHEXPRESSIONFILTER).filterArguments(0, WithObject.WITHEXPRESSIONFILTER);
        }
        final MethodHandle linkInvocation = link.getInvocation();
        final MethodType linkType = linkInvocation.type();
        final boolean linkReturnsFunction = ScriptFunction.class.isAssignableFrom(linkType.returnType());
        return link.replaceMethods(Lookup.MH.foldArguments(linkReturnsFunction ? WithObject.BIND_TO_EXPRESSION_FN : WithObject.BIND_TO_EXPRESSION_OBJ, filterReceiver(linkInvocation.asType(linkType.changeReturnType((Class<?>)(linkReturnsFunction ? ScriptFunction.class : Object.class)).changeParameterType(0, (Class<?>)Object.class)), WithObject.WITHEXPRESSIONFILTER)), filterGuardReceiver(link, WithObject.WITHEXPRESSIONFILTER));
    }
    
    private GuardedInvocation fixScopeCallSite(final GuardedInvocation link, final String name, final ScriptObject owner) {
        final GuardedInvocation newLink = fixReceiverType(link, WithObject.WITHSCOPEFILTER);
        final MethodHandle expressionGuard = this.expressionGuard(name, owner);
        final MethodHandle filteredGuard = filterGuardReceiver(newLink, WithObject.WITHSCOPEFILTER);
        return link.replaceMethods(filterReceiver(newLink.getInvocation(), WithObject.WITHSCOPEFILTER), NashornGuards.combineGuards(expressionGuard, filteredGuard));
    }
    
    private static MethodHandle filterGuardReceiver(final GuardedInvocation link, final MethodHandle receiverFilter) {
        final MethodHandle test = link.getGuard();
        if (test == null) {
            return null;
        }
        final Class<?> receiverType = test.type().parameterType(0);
        final MethodHandle filter = Lookup.MH.asType(receiverFilter, receiverFilter.type().changeParameterType(0, receiverType).changeReturnType(receiverType));
        return filterReceiver(test, filter);
    }
    
    private static MethodHandle filterReceiver(final MethodHandle mh, final MethodHandle receiverFilter) {
        return Lookup.MH.filterArguments(mh, 0, receiverFilter.asType(receiverFilter.type().changeReturnType(mh.type().parameterType(0))));
    }
    
    public static Object withFilterExpression(final Object receiver) {
        return ((WithObject)receiver).expression;
    }
    
    private static Object bindToExpression(final Object fn, final Object receiver) {
        if (fn instanceof ScriptFunction) {
            return bindToExpression((ScriptFunction)fn, receiver);
        }
        if (fn instanceof ScriptObjectMirror) {
            final ScriptObjectMirror mirror = (ScriptObjectMirror)fn;
            if (mirror.isFunction()) {
                return new AbstractJSObject() {
                    @Override
                    public Object call(final Object thiz, final Object... args) {
                        return mirror.call(WithObject.withFilterExpression(receiver), args);
                    }
                };
            }
        }
        return fn;
    }
    
    private static Object bindToExpression(final ScriptFunction fn, final Object receiver) {
        return fn.createBound(withFilterExpression(receiver), ScriptRuntime.EMPTY_ARRAY);
    }
    
    private MethodHandle expressionGuard(final String name, final ScriptObject owner) {
        final PropertyMap map = this.expression.getMap();
        final SwitchPoint[] sp = this.expression.getProtoSwitchPoints(name, owner);
        return Lookup.MH.insertArguments(WithObject.WITHEXPRESSIONGUARD, 1, map, sp);
    }
    
    private static boolean withExpressionGuard(final Object receiver, final PropertyMap map, final SwitchPoint[] sp) {
        return ((WithObject)receiver).expression.getMap() == map && !hasBeenInvalidated(sp);
    }
    
    private static boolean hasBeenInvalidated(final SwitchPoint[] switchPoints) {
        if (switchPoints != null) {
            for (final SwitchPoint switchPoint : switchPoints) {
                if (switchPoint.hasBeenInvalidated()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static Object withFilterScope(final Object receiver) {
        return ((WithObject)receiver).getProto();
    }
    
    public ScriptObject getExpression() {
        return this.expression;
    }
    
    private static MethodHandle findOwnMH(final String name, final Class<?> rtype, final Class<?>... types) {
        return Lookup.MH.findStatic(MethodHandles.lookup(), WithObject.class, name, Lookup.MH.type(rtype, types));
    }
    
    static {
        WITHEXPRESSIONGUARD = findOwnMH("withExpressionGuard", Boolean.TYPE, Object.class, PropertyMap.class, SwitchPoint[].class);
        WITHEXPRESSIONFILTER = findOwnMH("withFilterExpression", Object.class, Object.class);
        WITHSCOPEFILTER = findOwnMH("withFilterScope", Object.class, Object.class);
        BIND_TO_EXPRESSION_OBJ = findOwnMH("bindToExpression", Object.class, Object.class, Object.class);
        BIND_TO_EXPRESSION_FN = findOwnMH("bindToExpression", Object.class, ScriptFunction.class, Object.class);
    }
}
