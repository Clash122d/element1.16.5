// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.HashMap;

public class RuleRepeat implements Rule
{
    private final Rule rule;
    private final boolean comma;
    
    public RuleRepeat(final Rule rule, final boolean comma) {
        this.rule = rule;
        this.comma = comma;
    }
    
    @Override
    public void accept(final BnfVisitor bnfVisitor) {
        bnfVisitor.visitRuleRepeat(this.comma, this.rule);
    }
    
    @Override
    public void setLinks(final HashMap<String, RuleHead> hashMap) {
    }
    
    @Override
    public boolean autoComplete(final Sentence sentence) {
        sentence.stopIfRequired();
        while (this.rule.autoComplete(sentence)) {}
        String query;
        for (query = sentence.getQuery(); Bnf.startWithSpace(query); query = query.substring(1)) {}
        sentence.setQuery(query);
        return true;
    }
    
    @Override
    public String toString() {
        return this.comma ? ", ..." : " ...";
    }
}
