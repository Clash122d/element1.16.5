// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.Tree;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.Interval;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ErrorNodeImpl;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNodeImpl;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ErrorNode;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTree;
import java.util.List;

public class ParserRuleContext extends RuleContext
{
    public static final ParserRuleContext EMPTY;
    public List<ParseTree> children;
    public Token start;
    public Token stop;
    public RecognitionException exception;
    
    public ParserRuleContext() {
    }
    
    public void copyFrom(final ParserRuleContext ctx) {
        this.parent = ctx.parent;
        this.invokingState = ctx.invokingState;
        this.start = ctx.start;
        this.stop = ctx.stop;
        if (ctx.children != null) {
            this.children = new ArrayList<ParseTree>();
            for (final ParseTree child : ctx.children) {
                if (child instanceof ErrorNode) {
                    this.addChild((TerminalNode)child);
                }
            }
        }
    }
    
    public ParserRuleContext(final ParserRuleContext parent, final int invokingStateNumber) {
        super(parent, invokingStateNumber);
    }
    
    public void enterRule(final ParseTreeListener listener) {
    }
    
    public void exitRule(final ParseTreeListener listener) {
    }
    
    public <T extends ParseTree> T addAnyChild(final T t) {
        if (this.children == null) {
            this.children = new ArrayList<ParseTree>();
        }
        this.children.add(t);
        return t;
    }
    
    public RuleContext addChild(final RuleContext ruleInvocation) {
        return this.addAnyChild(ruleInvocation);
    }
    
    public TerminalNode addChild(final TerminalNode t) {
        t.setParent(this);
        return this.addAnyChild(t);
    }
    
    public ErrorNode addErrorNode(final ErrorNode errorNode) {
        errorNode.setParent(this);
        return this.addAnyChild(errorNode);
    }
    
    @Deprecated
    public TerminalNode addChild(final Token matchedToken) {
        final TerminalNodeImpl t = new TerminalNodeImpl(matchedToken);
        this.addAnyChild(t);
        t.setParent(this);
        return t;
    }
    
    @Deprecated
    public ErrorNode addErrorNode(final Token badToken) {
        final ErrorNodeImpl t = new ErrorNodeImpl(badToken);
        this.addAnyChild(t);
        t.setParent(this);
        return t;
    }
    
    public void removeLastChild() {
        if (this.children != null) {
            this.children.remove(this.children.size() - 1);
        }
    }
    
    @Override
    public ParserRuleContext getParent() {
        return (ParserRuleContext)super.getParent();
    }
    
    @Override
    public ParseTree getChild(final int i) {
        return (this.children != null && i >= 0 && i < this.children.size()) ? this.children.get(i) : null;
    }
    
    public <T extends ParseTree> T getChild(final Class<? extends T> ctxType, final int i) {
        if (this.children == null || i < 0 || i >= this.children.size()) {
            return null;
        }
        int j = -1;
        for (final ParseTree o : this.children) {
            if (ctxType.isInstance(o) && ++j == i) {
                return (T)ctxType.cast(o);
            }
        }
        return null;
    }
    
    public TerminalNode getToken(final int ttype, final int i) {
        if (this.children == null || i < 0 || i >= this.children.size()) {
            return null;
        }
        int j = -1;
        for (final ParseTree o : this.children) {
            if (o instanceof TerminalNode) {
                final TerminalNode tnode = (TerminalNode)o;
                final Token symbol = tnode.getSymbol();
                if (symbol.getType() == ttype && ++j == i) {
                    return tnode;
                }
                continue;
            }
        }
        return null;
    }
    
    public List<TerminalNode> getTokens(final int ttype) {
        if (this.children == null) {
            return Collections.emptyList();
        }
        List<TerminalNode> tokens = null;
        for (final ParseTree o : this.children) {
            if (o instanceof TerminalNode) {
                final TerminalNode tnode = (TerminalNode)o;
                final Token symbol = tnode.getSymbol();
                if (symbol.getType() != ttype) {
                    continue;
                }
                if (tokens == null) {
                    tokens = new ArrayList<TerminalNode>();
                }
                tokens.add(tnode);
            }
        }
        if (tokens == null) {
            return Collections.emptyList();
        }
        return tokens;
    }
    
    public <T extends ParserRuleContext> T getRuleContext(final Class<? extends T> ctxType, final int i) {
        return this.getChild(ctxType, i);
    }
    
    public <T extends ParserRuleContext> List<T> getRuleContexts(final Class<? extends T> ctxType) {
        if (this.children == null) {
            return Collections.emptyList();
        }
        List<T> contexts = null;
        for (final ParseTree o : this.children) {
            if (ctxType.isInstance(o)) {
                if (contexts == null) {
                    contexts = new ArrayList<T>();
                }
                contexts.add((T)ctxType.cast(o));
            }
        }
        if (contexts == null) {
            return Collections.emptyList();
        }
        return contexts;
    }
    
    @Override
    public int getChildCount() {
        return (this.children != null) ? this.children.size() : 0;
    }
    
    @Override
    public Interval getSourceInterval() {
        if (this.start == null) {
            return Interval.INVALID;
        }
        if (this.stop == null || this.stop.getTokenIndex() < this.start.getTokenIndex()) {
            return Interval.of(this.start.getTokenIndex(), this.start.getTokenIndex() - 1);
        }
        return Interval.of(this.start.getTokenIndex(), this.stop.getTokenIndex());
    }
    
    public Token getStart() {
        return this.start;
    }
    
    public Token getStop() {
        return this.stop;
    }
    
    public String toInfoString(final Parser recognizer) {
        final List<String> rules = recognizer.getRuleInvocationStack(this);
        Collections.reverse(rules);
        return "ParserRuleContext" + rules + "{start=" + this.start + ", stop=" + this.stop + '}';
    }
    
    static {
        EMPTY = new ParserRuleContext();
    }
}
