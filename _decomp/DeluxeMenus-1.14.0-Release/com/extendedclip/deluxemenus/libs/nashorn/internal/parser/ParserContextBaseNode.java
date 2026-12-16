// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import java.util.List;

abstract class ParserContextBaseNode implements ParserContextNode
{
    protected int flags;
    private List<Statement> statements;
    
    public ParserContextBaseNode() {
        this.statements = new ArrayList<Statement>();
    }
    
    @Override
    public int getFlags() {
        return this.flags;
    }
    
    protected int getFlag(final int flag) {
        return this.flags & flag;
    }
    
    @Override
    public int setFlag(final int flag) {
        return this.flags |= flag;
    }
    
    @Override
    public List<Statement> getStatements() {
        return this.statements;
    }
    
    @Override
    public void setStatements(final List<Statement> statements) {
        this.statements = statements;
    }
    
    @Override
    public void appendStatement(final Statement statement) {
        this.statements.add(statement);
    }
    
    @Override
    public void prependStatement(final Statement statement) {
        this.statements.add(0, statement);
    }
}
