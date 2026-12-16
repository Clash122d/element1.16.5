// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.ArrayList;

public interface BnfVisitor
{
    void visitRuleElement(final boolean p0, final String p1, final Rule p2);
    
    void visitRuleRepeat(final boolean p0, final Rule p1);
    
    void visitRuleFixed(final int p0);
    
    void visitRuleList(final boolean p0, final ArrayList<Rule> p1);
    
    void visitRuleOptional(final Rule p0);
    
    void visitRuleOptional(final ArrayList<Rule> p0);
    
    void visitRuleExtension(final Rule p0, final boolean p1);
}
