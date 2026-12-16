// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.condition;

import java.util.NoSuchElementException;
import java.util.HashMap;
import java.util.Map;

public class ConditionParser
{
    Map<String, Condition> conditions;
    
    public ConditionParser() {
        this.conditions = new HashMap<String, Condition>();
    }
    
    public void register(final Condition condition) {
        this.conditions.put(condition.name(), condition);
    }
    
    public boolean parse(final String condition) {
        if (condition == null || condition.isEmpty()) {
            return true;
        }
        final boolean inverse = condition.startsWith("!");
        final int argStarts = condition.indexOf("(");
        final int argEnds = condition.indexOf(")");
        final String conditionName = condition.substring(inverse ? 1 : 0, argStarts);
        final Condition conditionInstance = this.conditions.get(conditionName);
        if (conditionInstance == null) {
            throw new NoSuchElementException("Condition with name %s not found. (%s)".formatted(conditionName, condition));
        }
        final String args = condition.substring(argStarts + 1, argEnds);
        return conditionInstance.process(args) ^ inverse;
    }
}
