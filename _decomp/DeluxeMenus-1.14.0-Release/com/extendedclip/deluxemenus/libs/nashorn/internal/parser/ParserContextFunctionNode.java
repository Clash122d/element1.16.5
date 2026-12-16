// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Module;
import java.util.HashSet;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.Namespace;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;

class ParserContextFunctionNode extends ParserContextBaseNode
{
    private final String name;
    private final IdentNode ident;
    private final Namespace namespace;
    private final int line;
    private final FunctionNode.Kind kind;
    private List<IdentNode> parameters;
    private final long token;
    private long lastToken;
    private Object endParserState;
    private HashSet<String> parameterBoundNames;
    private IdentNode duplicateParameterBinding;
    private boolean simpleParameterList;
    private Module module;
    private int debugFlags;
    private Map<IdentNode, Expression> parameterExpressions;
    
    public ParserContextFunctionNode(final long token, final IdentNode ident, final String name, final Namespace namespace, final int line, final FunctionNode.Kind kind, final List<IdentNode> parameters) {
        this.simpleParameterList = true;
        this.ident = ident;
        this.namespace = namespace;
        this.line = line;
        this.kind = kind;
        this.name = name;
        this.parameters = parameters;
        this.token = token;
    }
    
    public String getName() {
        return this.name;
    }
    
    public IdentNode getIdent() {
        return this.ident;
    }
    
    public boolean isProgram() {
        return this.getFlag(8192) != 0;
    }
    
    public boolean isStrict() {
        return this.getFlag(4) != 0;
    }
    
    public boolean hasNestedEval() {
        return this.getFlag(64) != 0;
    }
    
    public boolean hasScopeBlock() {
        return this.getFlag(128) != 0;
    }
    
    public String uniqueName(final String base) {
        return this.namespace.uniqueName(base);
    }
    
    public int getLineNumber() {
        return this.line;
    }
    
    public FunctionNode.Kind getKind() {
        return this.kind;
    }
    
    public List<IdentNode> getParameters() {
        return this.parameters;
    }
    
    void setParameters(final List<IdentNode> parameters) {
        this.parameters = parameters;
    }
    
    public Map<IdentNode, Expression> getParameterExpressions() {
        return this.parameterExpressions;
    }
    
    void addParameterExpression(final IdentNode ident, final Expression node) {
        if (this.parameterExpressions == null) {
            this.parameterExpressions = new HashMap<IdentNode, Expression>();
        }
        this.parameterExpressions.put(ident, node);
    }
    
    public void setLastToken(final long token) {
        this.lastToken = token;
    }
    
    public long getLastToken() {
        return this.lastToken;
    }
    
    public Object getEndParserState() {
        return this.endParserState;
    }
    
    public void setEndParserState(final Object endParserState) {
        this.endParserState = endParserState;
    }
    
    public int getId() {
        return this.isProgram() ? -1 : Token.descPosition(this.token);
    }
    
    int getDebugFlags() {
        return this.debugFlags;
    }
    
    void setDebugFlag(final int debugFlag) {
        this.debugFlags |= debugFlag;
    }
    
    public boolean isMethod() {
        return this.getFlag(2097152) != 0;
    }
    
    public boolean isClassConstructor() {
        return this.getFlag(4194304) != 0;
    }
    
    public boolean isSubclassConstructor() {
        return this.getFlag(8388608) != 0;
    }
    
    void addParameterBinding(final IdentNode bindingIdentifier) {
        if (Parser.isArguments(bindingIdentifier)) {
            this.setFlag(256);
        }
        if (this.parameterBoundNames == null) {
            this.parameterBoundNames = new HashSet<String>();
        }
        if (!this.parameterBoundNames.add(bindingIdentifier.getName())) {
            this.duplicateParameterBinding = bindingIdentifier;
        }
    }
    
    public IdentNode getDuplicateParameterBinding() {
        return this.duplicateParameterBinding;
    }
    
    public boolean isSimpleParameterList() {
        return this.simpleParameterList;
    }
    
    public void setSimpleParameterList(final boolean simpleParameterList) {
        this.simpleParameterList = simpleParameterList;
    }
    
    public Module getModule() {
        return this.module;
    }
    
    public void setModule(final Module module) {
        this.module = module;
    }
}
