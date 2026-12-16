// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree;

import java.util.Deque;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.IntegerStack;
import java.util.ArrayDeque;

public class IterativeParseTreeWalker extends ParseTreeWalker
{
    @Override
    public void walk(final ParseTreeListener listener, final ParseTree t) {
        final Deque<ParseTree> nodeStack = new ArrayDeque<ParseTree>();
        final IntegerStack indexStack = new IntegerStack();
        ParseTree currentNode = t;
        int currentIndex = 0;
        while (currentNode != null) {
            if (currentNode instanceof ErrorNode) {
                listener.visitErrorNode((ErrorNode)currentNode);
            }
            else if (currentNode instanceof TerminalNode) {
                listener.visitTerminal((TerminalNode)currentNode);
            }
            else {
                final RuleNode r = (RuleNode)currentNode;
                this.enterRule(listener, r);
            }
            if (currentNode.getChildCount() > 0) {
                nodeStack.push(currentNode);
                indexStack.push(currentIndex);
                currentIndex = 0;
                currentNode = currentNode.getChild(0);
            }
            else {
                do {
                    if (currentNode instanceof RuleNode) {
                        this.exitRule(listener, (RuleNode)currentNode);
                    }
                    if (nodeStack.isEmpty()) {
                        currentNode = null;
                        currentIndex = 0;
                        break;
                    }
                    currentNode = nodeStack.peek().getChild(++currentIndex);
                    if (currentNode != null) {
                        break;
                    }
                    currentNode = nodeStack.pop();
                    currentIndex = indexStack.pop();
                } while (currentNode != null);
            }
        }
    }
}
