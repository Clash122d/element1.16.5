// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.graph;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;

public interface GraphLanguageParserListener extends ParseTreeListener
{
    void enterGraph(final GraphLanguageParser.GraphContext p0);
    
    void exitGraph(final GraphLanguageParser.GraphContext p0);
    
    void enterAttributeList(final GraphLanguageParser.AttributeListContext p0);
    
    void exitAttributeList(final GraphLanguageParser.AttributeListContext p0);
    
    void enterAttributeNode(final GraphLanguageParser.AttributeNodeContext p0);
    
    void exitAttributeNode(final GraphLanguageParser.AttributeNodeContext p0);
    
    void enterAttributePath(final GraphLanguageParser.AttributePathContext p0);
    
    void exitAttributePath(final GraphLanguageParser.AttributePathContext p0);
    
    void enterAttributeQualifier(final GraphLanguageParser.AttributeQualifierContext p0);
    
    void exitAttributeQualifier(final GraphLanguageParser.AttributeQualifierContext p0);
    
    void enterSubGraph(final GraphLanguageParser.SubGraphContext p0);
    
    void exitSubGraph(final GraphLanguageParser.SubGraphContext p0);
    
    void enterSubType(final GraphLanguageParser.SubTypeContext p0);
    
    void exitSubType(final GraphLanguageParser.SubTypeContext p0);
}
