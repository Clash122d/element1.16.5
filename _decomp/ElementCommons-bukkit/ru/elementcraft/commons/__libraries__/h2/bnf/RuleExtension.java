// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.HashMap;

public class RuleExtension implements Rule
{
    private final Rule rule;
    private final boolean compatibility;
    private boolean mapSet;
    
    public RuleExtension(final Rule rule, final boolean compatibility) {
        this.rule = rule;
        this.compatibility = compatibility;
    }
    
    @Override
    public void accept(final BnfVisitor bnfVisitor) {
        bnfVisitor.visitRuleExtension(this.rule, this.compatibility);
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
        return (this.compatibility ? "@c@ " : "@h2@ ") + this.rule.toString();
    }
}
