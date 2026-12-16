// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.Symbol;
import java.util.Map;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.ScriptNode;

public class NodeTransformer
{
    private ObjArray loops;
    private ObjArray loopEnds;
    private boolean hasFinally;
    
    public final void transform(final ScriptNode tree) {
        this.transform(tree, false);
    }
    
    public final void transform(final ScriptNode tree, boolean inStrictMode) {
        inStrictMode = (inStrictMode || tree.isInStrictMode());
        this.transformCompilationUnit(tree, inStrictMode);
        for (int i = 0; i != tree.getFunctionCount(); ++i) {
            final FunctionNode fn = tree.getFunctionNode(i);
            this.transform(fn, inStrictMode);
        }
    }
    
    private void transformCompilationUnit(final ScriptNode tree, final boolean inStrictMode) {
        this.loops = new ObjArray();
        this.loopEnds = new ObjArray();
        this.hasFinally = false;
        final boolean createScopeObjects = tree.getType() != 110 || ((FunctionNode)tree).requiresActivation();
        tree.flattenSymbolTable(!createScopeObjects);
        this.transformCompilationUnit_r(tree, tree, tree, createScopeObjects, inStrictMode);
    }
    
    private void transformCompilationUnit_r(final ScriptNode tree, final Node parent, final Scope scope, final boolean createScopeObjects, final boolean inStrictMode) {
        Node node = null;
        while (true) {
            Node previous = null;
            if (node == null) {
                node = parent.getFirstChild();
            }
            else {
                previous = node;
                node = node.getNext();
            }
            if (node == null) {
                return;
            }
            int type = node.getType();
            if (createScopeObjects && (type == 130 || type == 133 || type == 158) && node instanceof Scope) {
                final Scope newScope = (Scope)node;
                if (newScope.getSymbolTable() != null) {
                    final Node let = new Node((type == 158) ? 159 : 154);
                    final Node innerLet = new Node(154);
                    let.addChildToBack(innerLet);
                    for (final String name : newScope.getSymbolTable().keySet()) {
                        innerLet.addChildToBack(Node.newString(39, name));
                    }
                    newScope.setSymbolTable(null);
                    final Node oldNode = node;
                    node = replaceCurrent(parent, previous, node, let);
                    type = node.getType();
                    let.addChildToBack(oldNode);
                }
            }
            Label_1734: {
                switch (type) {
                    case 115:
                    case 131:
                    case 133: {
                        this.loops.push(node);
                        this.loopEnds.push(((Jump)node).target);
                        break;
                    }
                    case 124: {
                        this.loops.push(node);
                        final Node leave = node.getNext();
                        if (leave.getType() != 3) {
                            Kit.codeBug();
                        }
                        this.loopEnds.push(leave);
                        break;
                    }
                    case 82: {
                        final Jump jump = (Jump)node;
                        final Node finallytarget = jump.getFinally();
                        if (finallytarget != null) {
                            this.hasFinally = true;
                            this.loops.push(node);
                            this.loopEnds.push(finallytarget);
                            break;
                        }
                        break;
                    }
                    case 3:
                    case 132: {
                        if (!this.loopEnds.isEmpty() && this.loopEnds.peek() == node) {
                            this.loopEnds.pop();
                            this.loops.pop();
                            break;
                        }
                        break;
                    }
                    case 73: {
                        ((FunctionNode)tree).addResumptionPoint(node);
                        break;
                    }
                    case 4: {
                        final boolean isGenerator = tree.getType() == 110 && ((FunctionNode)tree).isGenerator();
                        if (isGenerator) {
                            node.putIntProp(20, 1);
                        }
                        if (!this.hasFinally) {
                            break;
                        }
                        Node unwindBlock = null;
                        for (int i = this.loops.size() - 1; i >= 0; --i) {
                            final Node n = (Node)this.loops.get(i);
                            final int elemtype = n.getType();
                            if (elemtype == 82 || elemtype == 124) {
                                Node unwind;
                                if (elemtype == 82) {
                                    final Jump jsrnode = new Jump(136);
                                    final Node jsrtarget = ((Jump)n).getFinally();
                                    jsrnode.target = jsrtarget;
                                    unwind = jsrnode;
                                }
                                else {
                                    unwind = new Node(3);
                                }
                                if (unwindBlock == null) {
                                    unwindBlock = new Node(130, node.getLineno());
                                }
                                unwindBlock.addChildToBack(unwind);
                            }
                        }
                        if (unwindBlock == null) {
                            break;
                        }
                        Node returnNode = node;
                        final Node returnExpr = returnNode.getFirstChild();
                        node = replaceCurrent(parent, previous, node, unwindBlock);
                        if (returnExpr == null || isGenerator) {
                            unwindBlock.addChildToBack(returnNode);
                            continue;
                        }
                        final Node store = new Node(135, returnExpr);
                        unwindBlock.addChildToFront(store);
                        returnNode = new Node(65);
                        unwindBlock.addChildToBack(returnNode);
                        this.transformCompilationUnit_r(tree, store, scope, createScopeObjects, inStrictMode);
                        continue;
                    }
                    case 121:
                    case 122: {
                        final Jump jump = (Jump)node;
                        final Jump jumpStatement = jump.getJumpStatement();
                        if (jumpStatement == null) {
                            Kit.codeBug();
                        }
                        int i = this.loops.size();
                        while (i != 0) {
                            --i;
                            final Node n = (Node)this.loops.get(i);
                            if (n == jumpStatement) {
                                if (type == 121) {
                                    jump.target = jumpStatement.target;
                                }
                                else {
                                    jump.target = jumpStatement.getContinue();
                                }
                                jump.setType(5);
                                break Label_1734;
                            }
                            final int elemtype = n.getType();
                            if (elemtype == 124) {
                                final Node leave2 = new Node(3);
                                previous = addBeforeCurrent(parent, previous, node, leave2);
                            }
                            else {
                                if (elemtype != 82) {
                                    continue;
                                }
                                final Jump tryNode = (Jump)n;
                                final Jump jsrFinally = new Jump(136);
                                jsrFinally.target = tryNode.getFinally();
                                previous = addBeforeCurrent(parent, previous, node, jsrFinally);
                            }
                        }
                        throw Kit.codeBug();
                    }
                    case 38: {
                        this.visitCall(node, tree);
                        break;
                    }
                    case 30: {
                        this.visitNew(node, tree);
                        break;
                    }
                    case 154:
                    case 159: {
                        final Node child = node.getFirstChild();
                        if (child.getType() == 154) {
                            final boolean createWith = tree.getType() != 110 || ((FunctionNode)tree).requiresActivation();
                            node = this.visitLet(createWith, parent, previous, node);
                            break;
                        }
                    }
                    case 123:
                    case 155: {
                        final Node result = new Node(130);
                        Node cursor = node.getFirstChild();
                        while (cursor != null) {
                            Node n2 = cursor;
                            cursor = cursor.getNext();
                            if (n2.getType() == 39) {
                                if (!n2.hasChildren()) {
                                    continue;
                                }
                                final Node init = n2.getFirstChild();
                                n2.removeChild(init);
                                n2.setType(49);
                                n2 = new Node((type == 155) ? 156 : 8, n2, init);
                            }
                            else if (n2.getType() != 159) {
                                throw Kit.codeBug();
                            }
                            final Node pop = new Node(134, n2, node.getLineno());
                            result.addChildToBack(pop);
                        }
                        node = replaceCurrent(parent, previous, node, result);
                        break;
                    }
                    case 138: {
                        final Scope defining = scope.getDefiningScope(node.getString());
                        if (defining != null) {
                            node.setScope(defining);
                            break;
                        }
                        break;
                    }
                    case 7:
                    case 32: {
                        Node child = node.getFirstChild();
                        if (type == 7) {
                            while (child.getType() == 26) {
                                child = child.getFirstChild();
                            }
                            if (child.getType() == 12 || child.getType() == 13) {
                                final Node first = child.getFirstChild();
                                final Node last = child.getLastChild();
                                if (first.getType() == 39 && first.getString().equals("undefined")) {
                                    child = last;
                                }
                                else if (last.getType() == 39 && last.getString().equals("undefined")) {
                                    child = first;
                                }
                            }
                        }
                        if (child.getType() == 33) {
                            child.setType(34);
                            break;
                        }
                        break;
                    }
                    case 8: {
                        if (inStrictMode) {
                            node.setType(74);
                        }
                    }
                    case 31:
                    case 39:
                    case 156: {
                        if (createScopeObjects) {
                            break;
                        }
                        Node nameSource;
                        if (type == 39) {
                            nameSource = node;
                        }
                        else {
                            nameSource = node.getFirstChild();
                            if (nameSource.getType() != 49) {
                                if (type == 31) {
                                    break;
                                }
                                throw Kit.codeBug();
                            }
                        }
                        if (nameSource.getScope() != null) {
                            break;
                        }
                        final String name2 = nameSource.getString();
                        final Scope defining2 = scope.getDefiningScope(name2);
                        if (defining2 == null) {
                            break;
                        }
                        nameSource.setScope(defining2);
                        if (type == 39) {
                            node.setType(55);
                            break;
                        }
                        if (type == 8 || type == 74) {
                            node.setType(56);
                            nameSource.setType(41);
                            break;
                        }
                        if (type == 156) {
                            node.setType(157);
                            nameSource.setType(41);
                            break;
                        }
                        if (type == 31) {
                            final Node n = new Node(44);
                            node = replaceCurrent(parent, previous, node, n);
                            break;
                        }
                        throw Kit.codeBug();
                    }
                }
            }
            this.transformCompilationUnit_r(tree, node, (node instanceof Scope) ? ((Scope)node) : scope, createScopeObjects, inStrictMode);
        }
    }
    
    protected void visitNew(final Node node, final ScriptNode tree) {
    }
    
    protected void visitCall(final Node node, final ScriptNode tree) {
    }
    
    protected Node visitLet(final boolean createWith, final Node parent, final Node previous, final Node scopeNode) {
        final Node vars = scopeNode.getFirstChild();
        Node body = vars.getNext();
        scopeNode.removeChild(vars);
        scopeNode.removeChild(body);
        final boolean isExpression = scopeNode.getType() == 159;
        Node result;
        if (createWith) {
            result = new Node(isExpression ? 160 : 130);
            result = replaceCurrent(parent, previous, scopeNode, result);
            final ArrayList<Object> list = new ArrayList<Object>();
            final Node objectLiteral = new Node(67);
            for (Node v = vars.getFirstChild(); v != null; v = v.getNext()) {
                Node current = v;
                if (current.getType() == 159) {
                    final List<?> destructuringNames = (List<?>)current.getProp(22);
                    final Node c = current.getFirstChild();
                    if (c.getType() != 154) {
                        throw Kit.codeBug();
                    }
                    if (isExpression) {
                        body = new Node(90, c.getNext(), body);
                    }
                    else {
                        body = new Node(130, new Node(134, c.getNext()), body);
                    }
                    if (destructuringNames != null) {
                        list.addAll(destructuringNames);
                        for (int i = 0; i < destructuringNames.size(); ++i) {
                            objectLiteral.addChildToBack(new Node(127, Node.newNumber(0.0)));
                        }
                    }
                    current = c.getFirstChild();
                }
                if (current.getType() != 39) {
                    throw Kit.codeBug();
                }
                list.add(ScriptRuntime.getIndexObject(current.getString()));
                Node init = current.getFirstChild();
                if (init == null) {
                    init = new Node(127, Node.newNumber(0.0));
                }
                objectLiteral.addChildToBack(init);
            }
            objectLiteral.putProp(12, list.toArray());
            final Node newVars = new Node(2, objectLiteral);
            result.addChildToBack(newVars);
            result.addChildToBack(new Node(124, body));
            result.addChildToBack(new Node(3));
        }
        else {
            result = new Node(isExpression ? 90 : 130);
            result = replaceCurrent(parent, previous, scopeNode, result);
            final Node newVars = new Node(90);
            for (Node v2 = vars.getFirstChild(); v2 != null; v2 = v2.getNext()) {
                Node current2 = v2;
                if (current2.getType() == 159) {
                    final Node c2 = current2.getFirstChild();
                    if (c2.getType() != 154) {
                        throw Kit.codeBug();
                    }
                    if (isExpression) {
                        body = new Node(90, c2.getNext(), body);
                    }
                    else {
                        body = new Node(130, new Node(134, c2.getNext()), body);
                    }
                    Scope.joinScopes((Scope)current2, (Scope)scopeNode);
                    current2 = c2.getFirstChild();
                }
                if (current2.getType() != 39) {
                    throw Kit.codeBug();
                }
                final Node stringNode = Node.newString(current2.getString());
                stringNode.setScope((Scope)scopeNode);
                Node init2 = current2.getFirstChild();
                if (init2 == null) {
                    init2 = new Node(127, Node.newNumber(0.0));
                }
                newVars.addChildToBack(new Node(56, stringNode, init2));
            }
            if (isExpression) {
                result.addChildToBack(newVars);
                scopeNode.setType(90);
                result.addChildToBack(scopeNode);
                scopeNode.addChildToBack(body);
                if (body instanceof Scope) {
                    final Scope scopeParent = ((Scope)body).getParentScope();
                    ((Scope)body).setParentScope((Scope)scopeNode);
                    ((Scope)scopeNode).setParentScope(scopeParent);
                }
            }
            else {
                result.addChildToBack(new Node(134, newVars));
                scopeNode.setType(130);
                result.addChildToBack(scopeNode);
                scopeNode.addChildrenToBack(body);
                if (body instanceof Scope) {
                    final Scope scopeParent = ((Scope)body).getParentScope();
                    ((Scope)body).setParentScope((Scope)scopeNode);
                    ((Scope)scopeNode).setParentScope(scopeParent);
                }
            }
        }
        return result;
    }
    
    private static Node addBeforeCurrent(final Node parent, final Node previous, final Node current, final Node toAdd) {
        if (previous == null) {
            if (current != parent.getFirstChild()) {
                Kit.codeBug();
            }
            parent.addChildToFront(toAdd);
        }
        else {
            if (current != previous.getNext()) {
                Kit.codeBug();
            }
            parent.addChildAfter(toAdd, previous);
        }
        return toAdd;
    }
    
    private static Node replaceCurrent(final Node parent, final Node previous, final Node current, final Node replacement) {
        if (previous == null) {
            if (current != parent.getFirstChild()) {
                Kit.codeBug();
            }
            parent.replaceChild(current, replacement);
        }
        else if (previous.next == current) {
            parent.replaceChildAfter(previous, replacement);
        }
        else {
            parent.replaceChild(current, replacement);
        }
        return replacement;
    }
}
