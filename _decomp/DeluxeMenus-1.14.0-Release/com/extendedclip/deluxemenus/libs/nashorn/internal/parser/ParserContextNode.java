// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import java.util.List;

interface ParserContextNode
{
    int getFlags();
    
    int setFlag(final int flag);
    
    List<Statement> getStatements();
    
    void setStatements(final List<Statement> statements);
    
    void appendStatement(final Statement statement);
    
    void prependStatement(final Statement statement);
}
