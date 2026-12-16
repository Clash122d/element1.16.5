// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

public class RuleHead
{
    private final String section;
    private final String topic;
    private Rule rule;
    
    RuleHead(final String section, final String topic, final Rule rule) {
        this.section = section;
        this.topic = topic;
        this.rule = rule;
    }
    
    public String getTopic() {
        return this.topic;
    }
    
    public Rule getRule() {
        return this.rule;
    }
    
    void setRule(final Rule rule) {
        this.rule = rule;
    }
    
    public String getSection() {
        return this.section;
    }
}
