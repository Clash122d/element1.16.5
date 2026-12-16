// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders.conditions;

import java.util.HashMap;
import com.google.common.collect.Lists;
import me.neznamy.tab.api.TabPlayer;
import java.util.Iterator;
import me.neznamy.tab.shared.TAB;
import java.util.ArrayList;
import me.neznamy.tab.shared.placeholders.conditions.simple.SimpleCondition;
import java.util.List;
import java.util.Map;

public abstract class Condition
{
    public static Map<String, Condition> conditions;
    private String name;
    protected List<SimpleCondition> subconditions;
    public String yes;
    public String no;
    
    public Condition(final String name, final List<String> conditions, final String yes, final String no) {
        this.subconditions = new ArrayList<SimpleCondition>();
        this.name = name;
        for (final String line : conditions) {
            final SimpleCondition condition = SimpleCondition.compile(line);
            if (condition != null) {
                this.subconditions.add(condition);
            }
            else {
                TAB.getInstance().getErrorManager().startupWarn("\"" + line + "\" is not a defined condition nor a condition pattern");
            }
        }
        this.yes = yes;
        this.no = no;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getText(final TabPlayer p) {
        return this.isMet(p) ? this.yes : this.no;
    }
    
    public abstract boolean isMet(final TabPlayer p0);
    
    public static Condition compile(final String name, final List<String> conditions, final String conditionType, final String yes, final String no) {
        ConditionType type;
        try {
            type = ConditionType.valueOf(conditionType);
        }
        catch (final Exception e) {
            type = ConditionType.AND;
            if (conditions.size() > 1) {
                TAB.getInstance().getErrorManager().startupWarn("Invalid condition type: " + conditionType);
            }
        }
        switch (type) {
            case AND: {
                return new ConditionAND(name, conditions, yes, no);
            }
            case OR: {
                return new ConditionOR(name, conditions, yes, no);
            }
            default: {
                return null;
            }
        }
    }
    
    public static Condition getCondition(final String string) {
        if (string == null) {
            return null;
        }
        if (Condition.conditions.containsKey(string)) {
            return Condition.conditions.get(string);
        }
        return compile(null, Lists.newArrayList((Object[])string.split(";")), "AND", null, null);
    }
    
    static {
        Condition.conditions = new HashMap<String, Condition>();
    }
}
