// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.codegen;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.UnaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IndexNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.AccessNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CallNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.VarNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Optimistic;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;
import java.util.HashSet;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import java.util.Set;
import com.extendedclip.deluxemenus.libs.nashorn.internal.IntDeque;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.SimpleNodeVisitor;

class ProgramPoints extends SimpleNodeVisitor
{
    private final IntDeque nextProgramPoint;
    private final Set<Node> noProgramPoint;
    
    ProgramPoints() {
        this.nextProgramPoint = new IntDeque();
        this.noProgramPoint = new HashSet<Node>();
    }
    
    private int next() {
        final int next = this.nextProgramPoint.getAndIncrement();
        if (next > 131071) {
            throw new AssertionError((Object)"Function has more than 131071 program points");
        }
        return next;
    }
    
    @Override
    public boolean enterFunctionNode(final FunctionNode functionNode) {
        this.nextProgramPoint.push(1);
        return true;
    }
    
    @Override
    public Node leaveFunctionNode(final FunctionNode functionNode) {
        this.nextProgramPoint.pop();
        return functionNode;
    }
    
    private Expression setProgramPoint(final Optimistic optimistic) {
        if (this.noProgramPoint.contains(optimistic)) {
            return (Expression)optimistic;
        }
        return (Expression)(optimistic.canBeOptimistic() ? optimistic.setProgramPoint(this.next()) : optimistic);
    }
    
    @Override
    public boolean enterVarNode(final VarNode varNode) {
        this.noProgramPoint.add(varNode.getName());
        return true;
    }
    
    @Override
    public boolean enterIdentNode(final IdentNode identNode) {
        if (identNode.isInternal()) {
            this.noProgramPoint.add(identNode);
        }
        return true;
    }
    
    @Override
    public Node leaveIdentNode(final IdentNode identNode) {
        if (identNode.isPropertyName()) {
            return identNode;
        }
        return this.setProgramPoint(identNode);
    }
    
    @Override
    public Node leaveCallNode(final CallNode callNode) {
        return this.setProgramPoint(callNode);
    }
    
    @Override
    public Node leaveAccessNode(final AccessNode accessNode) {
        return this.setProgramPoint(accessNode);
    }
    
    @Override
    public Node leaveIndexNode(final IndexNode indexNode) {
        return this.setProgramPoint(indexNode);
    }
    
    @Override
    public Node leaveBinaryNode(final BinaryNode binaryNode) {
        return this.setProgramPoint(binaryNode);
    }
    
    @Override
    public Node leaveUnaryNode(final UnaryNode unaryNode) {
        return this.setProgramPoint(unaryNode);
    }
}
