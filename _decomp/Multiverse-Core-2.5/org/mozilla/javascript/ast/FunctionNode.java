// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Map;
import org.mozilla.javascript.Node;
import java.util.List;

public class FunctionNode extends ScriptNode
{
    public static final int FUNCTION_STATEMENT = 1;
    public static final int FUNCTION_EXPRESSION = 2;
    public static final int FUNCTION_EXPRESSION_STATEMENT = 3;
    public static final int ARROW_FUNCTION = 4;
    private static final List<AstNode> NO_PARAMS;
    private Name functionName;
    private List<AstNode> params;
    private AstNode body;
    private boolean isExpressionClosure;
    private Form functionForm;
    private int lp;
    private int rp;
    private int functionType;
    private boolean needsActivation;
    private boolean isGenerator;
    private List<Node> generatorResumePoints;
    private Map<Node, int[]> liveLocals;
    private AstNode memberExprNode;
    
    static {
        NO_PARAMS = Collections.unmodifiableList((List<? extends AstNode>)new ArrayList<AstNode>());
    }
    
    public FunctionNode() {
        this.functionForm = Form.FUNCTION;
        this.lp = -1;
        this.rp = -1;
        this.type = 110;
    }
    
    public FunctionNode(final int pos) {
        super(pos);
        this.functionForm = Form.FUNCTION;
        this.lp = -1;
        this.rp = -1;
        this.type = 110;
    }
    
    public FunctionNode(final int pos, final Name name) {
        super(pos);
        this.functionForm = Form.FUNCTION;
        this.lp = -1;
        this.rp = -1;
        this.type = 110;
        this.setFunctionName(name);
    }
    
    public Name getFunctionName() {
        return this.functionName;
    }
    
    public void setFunctionName(final Name name) {
        this.functionName = name;
        if (name != null) {
            name.setParent(this);
        }
    }
    
    public String getName() {
        return (this.functionName != null) ? this.functionName.getIdentifier() : "";
    }
    
    public List<AstNode> getParams() {
        return (this.params != null) ? this.params : FunctionNode.NO_PARAMS;
    }
    
    public void setParams(final List<AstNode> params) {
        if (params == null) {
            this.params = null;
        }
        else {
            if (this.params != null) {
                this.params.clear();
            }
            for (final AstNode param : params) {
                this.addParam(param);
            }
        }
    }
    
    public void addParam(final AstNode param) {
        this.assertNotNull(param);
        if (this.params == null) {
            this.params = new ArrayList<AstNode>();
        }
        this.params.add(param);
        param.setParent(this);
    }
    
    public boolean isParam(final AstNode node) {
        return this.params != null && this.params.contains(node);
    }
    
    public AstNode getBody() {
        return this.body;
    }
    
    public void setBody(final AstNode body) {
        this.assertNotNull(body);
        this.body = body;
        if (Boolean.TRUE.equals(body.getProp(25))) {
            this.setIsExpressionClosure(true);
        }
        final int absEnd = body.getPosition() + body.getLength();
        body.setParent(this);
        this.setLength(absEnd - this.position);
        this.setEncodedSourceBounds(this.position, absEnd);
    }
    
    public int getLp() {
        return this.lp;
    }
    
    public void setLp(final int lp) {
        this.lp = lp;
    }
    
    public int getRp() {
        return this.rp;
    }
    
    public void setRp(final int rp) {
        this.rp = rp;
    }
    
    public void setParens(final int lp, final int rp) {
        this.lp = lp;
        this.rp = rp;
    }
    
    public boolean isExpressionClosure() {
        return this.isExpressionClosure;
    }
    
    public void setIsExpressionClosure(final boolean isExpressionClosure) {
        this.isExpressionClosure = isExpressionClosure;
    }
    
    public boolean requiresActivation() {
        return this.needsActivation;
    }
    
    public void setRequiresActivation() {
        this.needsActivation = true;
    }
    
    public boolean isGenerator() {
        return this.isGenerator;
    }
    
    public void setIsGenerator() {
        this.isGenerator = true;
    }
    
    public void addResumptionPoint(final Node target) {
        if (this.generatorResumePoints == null) {
            this.generatorResumePoints = new ArrayList<Node>();
        }
        this.generatorResumePoints.add(target);
    }
    
    public List<Node> getResumptionPoints() {
        return this.generatorResumePoints;
    }
    
    public Map<Node, int[]> getLiveLocals() {
        return this.liveLocals;
    }
    
    public void addLiveLocals(final Node node, final int[] locals) {
        if (this.liveLocals == null) {
            this.liveLocals = new HashMap<Node, int[]>();
        }
        this.liveLocals.put(node, locals);
    }
    
    @Override
    public int addFunction(final FunctionNode fnNode) {
        final int result = super.addFunction(fnNode);
        if (this.getFunctionCount() > 0) {
            this.needsActivation = true;
        }
        return result;
    }
    
    public int getFunctionType() {
        return this.functionType;
    }
    
    public void setFunctionType(final int type) {
        this.functionType = type;
    }
    
    public boolean isMethod() {
        return this.functionForm == Form.GETTER || this.functionForm == Form.SETTER || this.functionForm == Form.METHOD;
    }
    
    public boolean isGetterMethod() {
        return this.functionForm == Form.GETTER;
    }
    
    public boolean isSetterMethod() {
        return this.functionForm == Form.SETTER;
    }
    
    public boolean isNormalMethod() {
        return this.functionForm == Form.METHOD;
    }
    
    public void setFunctionIsGetterMethod() {
        this.functionForm = Form.GETTER;
    }
    
    public void setFunctionIsSetterMethod() {
        this.functionForm = Form.SETTER;
    }
    
    public void setFunctionIsNormalMethod() {
        this.functionForm = Form.METHOD;
    }
    
    public void setMemberExprNode(final AstNode node) {
        this.memberExprNode = node;
        if (node != null) {
            node.setParent(this);
        }
    }
    
    public AstNode getMemberExprNode() {
        return this.memberExprNode;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        final boolean isArrow = this.functionType == 4;
        if (!this.isMethod()) {
            sb.append(this.makeIndent(depth));
            if (!isArrow) {
                sb.append("function");
            }
        }
        if (this.functionName != null) {
            sb.append(" ");
            sb.append(this.functionName.toSource(0));
        }
        if (this.params == null) {
            sb.append("() ");
        }
        else if (isArrow && this.lp == -1) {
            this.printList(this.params, sb);
            sb.append(" ");
        }
        else {
            sb.append("(");
            this.printList(this.params, sb);
            sb.append(") ");
        }
        if (isArrow) {
            sb.append("=> ");
        }
        if (this.isExpressionClosure) {
            AstNode body = this.getBody();
            if (body.getLastChild() instanceof ReturnStatement) {
                body = ((ReturnStatement)body.getLastChild()).getReturnValue();
                sb.append(body.toSource(0));
                if (this.functionType == 1) {
                    sb.append(";");
                }
            }
            else {
                sb.append(" ");
                sb.append(body.toSource(0));
            }
        }
        else {
            sb.append(this.getBody().toSource(depth).trim());
        }
        if (this.functionType == 1 || this.isMethod()) {
            sb.append("\n");
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            if (this.functionName != null) {
                this.functionName.visit(v);
            }
            for (final AstNode param : this.getParams()) {
                param.visit(v);
            }
            this.getBody().visit(v);
            if (!this.isExpressionClosure && this.memberExprNode != null) {
                this.memberExprNode.visit(v);
            }
        }
    }
    
    public enum Form
    {
        FUNCTION("FUNCTION", 0), 
        GETTER("GETTER", 1), 
        SETTER("SETTER", 2), 
        METHOD("METHOD", 3);
        
        private Form(final String name, final int ordinal) {
        }
    }
}
