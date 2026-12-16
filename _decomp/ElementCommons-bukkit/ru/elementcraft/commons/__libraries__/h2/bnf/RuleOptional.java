// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.HashMap;

public class RuleOptional implements Rule
{
    private final Rule rule;
    private boolean mapSet;
    
    public RuleOptional(final Rule rule) {
        this.rule = rule;
    }
    
    @Override
    public void accept(final BnfVisitor bnfVisitor) {
        if (this.rule instanceof RuleList) {
            final RuleList list = (RuleList)this.rule;
            if (list.or) {
                bnfVisitor.visitRuleOptional(list.list);
                return;
            }
        }
        bnfVisitor.visitRuleOptional(this.rule);
    }
    
    @Override
    public void setLinks(final HashMap<String, RuleHead> links) {
        if (!this.mapSet) {
            this.rule.setLinks(links);
            this.mapSet = true;
        }
    }
    
    @Override
    public boolean autoComplete(final Sentence sentence) {
        sentence.stopIfRequired();
        this.rule.autoComplete(sentence);
        return true;
    }
    
    @Override
    public String toString() {
        return '[' + this.rule.toString() + ']';
    }
}
