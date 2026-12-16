// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.graph;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;

public interface GraphLanguageParserVisitor<T> extends ParseTreeVisitor<T>
{
    T visitGraph(final GraphLanguageParser.GraphContext p0);
    
    T visitAttributeList(final GraphLanguageParser.AttributeListContext p0);
    
    T visitAttributeNode(final GraphLanguageParser.AttributeNodeContext p0);
    
    T visitAttributePath(final GraphLanguageParser.AttributePathContext p0);
    
    T visitAttributeQualifier(final GraphLanguageParser.AttributeQualifierContext p0);
    
    T visitSubGraph(final GraphLanguageParser.SubGraphContext p0);
    
    T visitSubType(final GraphLanguageParser.SubTypeContext p0);
}
