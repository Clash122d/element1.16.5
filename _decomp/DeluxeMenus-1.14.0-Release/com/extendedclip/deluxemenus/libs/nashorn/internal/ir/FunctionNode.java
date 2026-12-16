// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.CompilerConstants;
import java.util.Collections;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Token;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.Namespace;
import java.util.Map;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.CompileUnit;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Ignore;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Source;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Immutable;

@Immutable
public final class FunctionNode extends LexicalContextExpression implements Flags<FunctionNode>, CompileUnitHolder
{
    private static final long serialVersionUID = 1L;
    public static final Type FUNCTION_TYPE;
    private final transient Source source;
    private final Object endParserState;
    @Ignore
    private final IdentNode ident;
    private final Block body;
    private final String name;
    private final CompileUnit compileUnit;
    private final Kind kind;
    private final List<IdentNode> parameters;
    private final Map<IdentNode, Expression> parameterExpressions;
    private final long firstToken;
    private final long lastToken;
    private final transient Namespace namespace;
    @Ignore
    private final int thisProperties;
    private final int flags;
    private final int lineNumber;
    private final Class<?> rootClass;
    private final Module module;
    private final int debugFlags;
    public static final int IS_ANONYMOUS = 1;
    public static final int IS_DECLARED = 2;
    public static final int IS_STRICT = 4;
    public static final int USES_ARGUMENTS = 8;
    public static final int IS_SPLIT = 16;
    public static final int HAS_EVAL = 32;
    public static final int HAS_NESTED_EVAL = 64;
    public static final int HAS_SCOPE_BLOCK = 128;
    public static final int DEFINES_ARGUMENTS = 256;
    public static final int USES_ANCESTOR_SCOPE = 512;
    public static final int HAS_FUNCTION_DECLARATIONS = 1024;
    public static final int IS_DEOPTIMIZABLE = 2048;
    public static final int HAS_APPLY_TO_CALL_SPECIALIZATION = 4096;
    public static final int IS_PROGRAM = 8192;
    public static final int USES_SELF_SYMBOL = 16384;
    public static final int USES_THIS = 32768;
    public static final int IN_DYNAMIC_CONTEXT = 65536;
    public static final int NEEDS_CALLEE = 131072;
    public static final int IS_CACHED = 262144;
    public static final int ES6_HAS_DIRECT_SUPER = 524288;
    public static final int ES6_USES_SUPER = 1048576;
    public static final int ES6_IS_METHOD = 2097152;
    public static final int ES6_IS_CLASS_CONSTRUCTOR = 4194304;
    public static final int ES6_IS_SUBCLASS_CONSTRUCTOR = 8388608;
    public static final int ES6_IS_STRONG = 16777216;
    public static final int ES6_USES_NEW_TARGET = 33554432;
    public static final int HAS_EXPRESSION_BODY = 67108864;
    private static final int HAS_DEEP_EVAL = 96;
    public static final int HAS_ALL_VARS_IN_SCOPE = 96;
    private static final int MAYBE_NEEDS_ARGUMENTS = 40;
    public static final int NEEDS_PARENT_SCOPE = 8800;
    public static final int DEBUG_PRINT_PARSE = 1;
    public static final int DEBUG_PRINT_LOWER_PARSE = 2;
    public static final int DEBUG_PRINT_AST = 4;
    public static final int DEBUG_PRINT_LOWER_AST = 8;
    public static final int DEBUG_PRINT_SYMBOLS = 16;
    public static final int DEBUG_PROFILE = 32;
    public static final int DEBUG_TRACE_ENTEREXIT = 64;
    public static final int DEBUG_TRACE_MISSES = 128;
    public static final int DEBUG_TRACE_VALUES = 256;
    public static final int DEBUG_CALLSITE_FLAGS = 511;
    public Type returnType;
    
    public FunctionNode(final Source source, final int lineNumber, final long token, final int finish, final long firstToken, final long lastToken, final Namespace namespace, final IdentNode ident, final String name, final List<IdentNode> parameters, final Map<IdentNode, Expression> paramExprs, final Kind kind, final int flags, final Block body, final Object endParserState, final Module module, final int debugFlags) {
        super(token, finish);
        this.returnType = Type.UNKNOWN;
        this.source = source;
        this.lineNumber = lineNumber;
        this.ident = ident;
        this.name = name;
        this.kind = kind;
        this.parameters = parameters;
        this.parameterExpressions = paramExprs;
        this.firstToken = firstToken;
        this.lastToken = lastToken;
        this.namespace = namespace;
        this.flags = flags;
        this.compileUnit = null;
        this.body = body;
        this.thisProperties = 0;
        this.rootClass = null;
        this.endParserState = endParserState;
        this.module = module;
        this.debugFlags = debugFlags;
    }
    
    private FunctionNode(final FunctionNode functionNode, final long lastToken, final Object endParserState, final int flags, final String name, final Type returnType, final CompileUnit compileUnit, final Block body, final List<IdentNode> parameters, final int thisProperties, final Class<?> rootClass, final Source source, final Namespace namespace) {
        super(functionNode);
        this.returnType = Type.UNKNOWN;
        this.endParserState = endParserState;
        this.lineNumber = functionNode.lineNumber;
        this.flags = flags;
        this.name = name;
        this.returnType = returnType;
        this.compileUnit = compileUnit;
        this.lastToken = lastToken;
        this.body = body;
        this.parameters = parameters;
        this.parameterExpressions = functionNode.parameterExpressions;
        this.thisProperties = thisProperties;
        this.rootClass = rootClass;
        this.source = source;
        this.namespace = namespace;
        this.ident = functionNode.ident;
        this.kind = functionNode.kind;
        this.firstToken = functionNode.firstToken;
        this.module = functionNode.module;
        this.debugFlags = functionNode.debugFlags;
    }
    
    @Override
    public Node accept(final LexicalContext lc, final NodeVisitor<? extends LexicalContext> visitor) {
        if (visitor.enterFunctionNode(this)) {
            return visitor.leaveFunctionNode(this.setBody(lc, (Block)this.body.accept(visitor)));
        }
        return this;
    }
    
    public List<IdentNode> visitParameters(final NodeVisitor<? extends LexicalContext> visitor) {
        return Node.accept(visitor, this.parameters);
    }
    
    public int getCallSiteFlags() {
        int callsiteFlags = 0;
        if (this.getFlag(4)) {
            callsiteFlags |= 0x20;
        }
        if ((this.debugFlags & 0x1FF) == 0x0) {
            return callsiteFlags;
        }
        if (this.getDebugFlag(32)) {
            callsiteFlags |= 0x400;
        }
        if (this.getDebugFlag(128)) {
            callsiteFlags |= 0x1800;
        }
        if (this.getDebugFlag(256)) {
            callsiteFlags |= 0x6800;
        }
        if (this.getDebugFlag(64)) {
            callsiteFlags |= 0x2800;
        }
        return callsiteFlags;
    }
    
    public Source getSource() {
        return this.source;
    }
    
    public FunctionNode initializeDeserialized(final Source source, final Namespace namespace) {
        if (source == null || namespace == null) {
            throw new IllegalArgumentException();
        }
        if (this.source == source && this.namespace == namespace) {
            return this;
        }
        if (this.source != null || this.namespace != null) {
            throw new IllegalStateException();
        }
        return new FunctionNode(this, this.lastToken, this.endParserState, this.flags, this.name, this.returnType, this.compileUnit, this.body, this.parameters, this.thisProperties, this.rootClass, source, namespace);
    }
    
    public int getId() {
        return this.isProgram() ? -1 : Token.descPosition(this.firstToken);
    }
    
    public String getSourceName() {
        return getSourceName(this.source);
    }
    
    public static String getSourceName(final Source source) {
        final String explicitURL = source.getExplicitURL();
        return (explicitURL != null) ? explicitURL : source.getName();
    }
    
    public static int getDirectiveFlag(final String directive) {
        switch (directive) {
            case "nashorn callsite trace enterexit": {
                return 64;
            }
            case "nashorn callsite trace misses": {
                return 128;
            }
            case "nashorn callsite trace objects": {
                return 256;
            }
            case "nashorn callsite profile": {
                return 32;
            }
            case "nashorn print parse": {
                return 1;
            }
            case "nashorn print lower parse": {
                return 2;
            }
            case "nashorn print ast": {
                return 4;
            }
            case "nashorn print lower ast": {
                return 8;
            }
            case "nashorn print symbols": {
                return 16;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int getLineNumber() {
        return this.lineNumber;
    }
    
    public String uniqueName(final String base) {
        return this.namespace.uniqueName(base);
    }
    
    @Override
    public void toString(final StringBuilder sb, final boolean printTypes) {
        sb.append('[').append(this.returnType).append(']').append(' ');
        sb.append("function");
        if (this.ident != null) {
            sb.append(' ');
            this.ident.toString(sb, printTypes);
        }
        sb.append('(');
        final Iterator<IdentNode> iter = this.parameters.iterator();
        while (iter.hasNext()) {
            final IdentNode parameter = iter.next();
            if (parameter.getSymbol() != null) {
                sb.append('[').append(parameter.getType()).append(']').append(' ');
            }
            parameter.toString(sb, printTypes);
            if (iter.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
    }
    
    @Override
    public int getFlags() {
        return this.flags;
    }
    
    @Override
    public boolean getFlag(final int flag) {
        return (this.flags & flag) != 0x0;
    }
    
    @Override
    public FunctionNode setFlags(final LexicalContext lc, final int flags) {
        if (this.flags == flags) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, flags, this.name, this.returnType, this.compileUnit, this.body, this.parameters, this.thisProperties, this.rootClass, this.source, this.namespace));
    }
    
    @Override
    public FunctionNode clearFlag(final LexicalContext lc, final int flag) {
        return this.setFlags(lc, this.flags & ~flag);
    }
    
    @Override
    public FunctionNode setFlag(final LexicalContext lc, final int flag) {
        return this.setFlags(lc, this.flags | flag);
    }
    
    public int getDebugFlags() {
        return this.debugFlags;
    }
    
    public boolean getDebugFlag(final int debugFlag) {
        return (this.debugFlags & debugFlag) != 0x0;
    }
    
    public boolean isProgram() {
        return this.getFlag(8192);
    }
    
    public boolean canBeDeoptimized() {
        return this.getFlag(2048);
    }
    
    public boolean hasEval() {
        return this.getFlag(32);
    }
    
    public boolean hasNestedEval() {
        return this.getFlag(64);
    }
    
    public long getFirstToken() {
        return this.firstToken;
    }
    
    public boolean hasDeclaredFunctions() {
        return this.getFlag(1024);
    }
    
    public boolean needsCallee() {
        return this.needsParentScope() || this.usesSelfSymbol() || this.isSplit() || ((this.needsArguments() || this.hasApplyToCallSpecialization()) && !this.isStrict());
    }
    
    public boolean usesThis() {
        return this.getFlag(32768);
    }
    
    public boolean hasApplyToCallSpecialization() {
        return this.getFlag(4096);
    }
    
    public IdentNode getIdent() {
        return this.ident;
    }
    
    public Block getBody() {
        return this.body;
    }
    
    public FunctionNode setBody(final LexicalContext lc, final Block body) {
        if (this.body == body) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, this.flags | (body.needsScope() ? 128 : 0), this.name, this.returnType, this.compileUnit, body, this.parameters, this.thisProperties, this.rootClass, this.source, this.namespace));
    }
    
    public boolean isVarArg() {
        return this.needsArguments() || this.parameters.size() > 125;
    }
    
    public boolean inDynamicContext() {
        return this.getFlag(65536);
    }
    
    public boolean needsDynamicScope() {
        return this.hasEval() && !this.isStrict();
    }
    
    public FunctionNode setInDynamicContext(final LexicalContext lc) {
        return this.setFlag(lc, 65536);
    }
    
    public boolean needsArguments() {
        return this.getFlag(40) && !this.getFlag(256) && !this.isProgram();
    }
    
    public boolean needsParentScope() {
        return this.getFlag(8800);
    }
    
    public FunctionNode setThisProperties(final LexicalContext lc, final int thisProperties) {
        if (this.thisProperties == thisProperties) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, this.flags, this.name, this.returnType, this.compileUnit, this.body, this.parameters, thisProperties, this.rootClass, this.source, this.namespace));
    }
    
    public int getThisProperties() {
        return this.thisProperties;
    }
    
    public boolean hasScopeBlock() {
        return this.getFlag(128);
    }
    
    public Kind getKind() {
        return this.kind;
    }
    
    public long getLastToken() {
        return this.lastToken;
    }
    
    public Object getEndParserState() {
        return this.endParserState;
    }
    
    public String getName() {
        return this.name;
    }
    
    public FunctionNode setName(final LexicalContext lc, final String name) {
        if (this.name.equals(name)) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, this.flags, name, this.returnType, this.compileUnit, this.body, this.parameters, this.thisProperties, this.rootClass, this.source, this.namespace));
    }
    
    public boolean allVarsInScope() {
        return this.getFlag(96);
    }
    
    public boolean isSplit() {
        return this.getFlag(16);
    }
    
    public List<IdentNode> getParameters() {
        return Collections.unmodifiableList((List<? extends IdentNode>)this.parameters);
    }
    
    public Map<IdentNode, Expression> getParameterExpressions() {
        return this.parameterExpressions;
    }
    
    public int getNumOfParams() {
        return this.parameters.size();
    }
    
    public IdentNode getParameter(final int index) {
        return this.parameters.get(index);
    }
    
    public FunctionNode setParameters(final LexicalContext lc, final List<IdentNode> parameters) {
        if (this.parameters == parameters) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, this.flags, this.name, this.returnType, this.compileUnit, this.body, parameters, this.thisProperties, this.rootClass, this.source, this.namespace));
    }
    
    public boolean isDeclared() {
        return this.getFlag(2);
    }
    
    public boolean isAnonymous() {
        return this.getFlag(1);
    }
    
    public boolean usesSelfSymbol() {
        return this.getFlag(16384);
    }
    
    public boolean isNamedFunctionExpression() {
        return !this.getFlag(8195);
    }
    
    @Override
    public Type getType() {
        return FunctionNode.FUNCTION_TYPE;
    }
    
    @Override
    public Type getWidestOperationType() {
        return FunctionNode.FUNCTION_TYPE;
    }
    
    public Type getReturnType() {
        return this.returnType;
    }
    
    public FunctionNode setReturnType(final LexicalContext lc, final Type returnType) {
        final Type type = returnType.isObject() ? Type.OBJECT : returnType;
        if (this.returnType == type) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, this.flags, this.name, type, this.compileUnit, this.body, this.parameters, this.thisProperties, this.rootClass, this.source, this.namespace));
    }
    
    public boolean isStrict() {
        return this.getFlag(4);
    }
    
    public boolean isCached() {
        return this.getFlag(262144);
    }
    
    public FunctionNode setCached(final LexicalContext lc) {
        return this.setFlag(lc, 262144);
    }
    
    public boolean isStrong() {
        return this.getFlag(16777216);
    }
    
    public boolean isMethod() {
        return this.getFlag(2097152);
    }
    
    public boolean usesSuper() {
        return this.getFlag(1048576);
    }
    
    public boolean hasDirectSuper() {
        return this.getFlag(524288);
    }
    
    public boolean isClassConstructor() {
        return this.getFlag(4194304);
    }
    
    public boolean isSubclassConstructor() {
        return this.getFlag(8388608);
    }
    
    public boolean usesNewTarget() {
        return this.getFlag(33554432);
    }
    
    public boolean isModule() {
        return this.kind == Kind.MODULE;
    }
    
    public Module getModule() {
        return this.module;
    }
    
    @Override
    public CompileUnit getCompileUnit() {
        return this.compileUnit;
    }
    
    public FunctionNode setCompileUnit(final LexicalContext lc, final CompileUnit compileUnit) {
        if (this.compileUnit == compileUnit) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, this.flags, this.name, this.returnType, compileUnit, this.body, this.parameters, this.thisProperties, this.rootClass, this.source, this.namespace));
    }
    
    public Symbol compilerConstant(final CompilerConstants cc) {
        return this.body.getExistingSymbol(cc.symbolName());
    }
    
    public Class<?> getRootClass() {
        return this.rootClass;
    }
    
    public FunctionNode setRootClass(final LexicalContext lc, final Class<?> rootClass) {
        if (this.rootClass == rootClass) {
            return this;
        }
        return Node.replaceInLexicalContext(lc, this, new FunctionNode(this, this.lastToken, this.endParserState, this.flags, this.name, this.returnType, this.compileUnit, this.body, this.parameters, this.thisProperties, rootClass, this.source, this.namespace));
    }
    
    static {
        FUNCTION_TYPE = Type.typeFor(ScriptFunction.class);
    }
    
    public enum Kind
    {
        NORMAL, 
        SCRIPT, 
        GETTER, 
        SETTER, 
        ARROW, 
        GENERATOR, 
        MODULE;
    }
}
