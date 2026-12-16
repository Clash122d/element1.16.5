// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders.conditions.simple;

import java.util.Map;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import java.util.List;
import java.util.LinkedHashMap;

public abstract class SimpleCondition
{
    private static LinkedHashMap<String, Class<? extends SimpleCondition>> conditionTypes;
    private String leftSide;
    private List<String> leftSidePlaceholders;
    private String rightSide;
    private List<String> rightSidePlaceholders;
    
    protected void setSides(final String leftSide, final String rightSide) {
        this.leftSide = leftSide;
        this.leftSidePlaceholders = TAB.getInstance().getPlaceholderManager().detectAll(leftSide);
        this.rightSide = rightSide;
        this.rightSidePlaceholders = TAB.getInstance().getPlaceholderManager().detectAll(rightSide);
    }
    
    public String parseLeftSide(final TabPlayer p) {
        return this.parseSide(p, this.leftSide, this.leftSidePlaceholders);
    }
    
    public String parseRightSide(final TabPlayer p) {
        return this.parseSide(p, this.rightSide, this.rightSidePlaceholders);
    }
    
    public String parseSide(final TabPlayer p, final String value, final List<String> placeholders) {
        String result = value;
        for (final String identifier : placeholders) {
            final Placeholder pl = TAB.getInstance().getPlaceholderManager().getPlaceholder(identifier);
            if (pl != null) {
                result = pl.set(result, p);
            }
        }
        return result;
    }
    
    public abstract boolean isMet(final TabPlayer p0);
    
    public static SimpleCondition compile(final String line) {
        for (final Map.Entry<String, Class<? extends SimpleCondition>> entry : SimpleCondition.conditionTypes.entrySet()) {
            if (line.contains(entry.getKey())) {
                try {
                    final SimpleCondition c = entry.getValue().getConstructor(String.class).newInstance(line);
                    if (c != null) {
                        return c;
                    }
                    continue;
                }
                catch (final Exception e) {
                    TAB.getInstance().getErrorManager().printError("Failed to create condition from line \"" + line + "\"", e);
                }
            }
        }
        return null;
    }
    
    static {
        (SimpleCondition.conditionTypes = new LinkedHashMap<String, Class<? extends SimpleCondition>>()).put("permission:", PermissionCondition.class);
        SimpleCondition.conditionTypes.put("!=", NotEqualsCondition.class);
        SimpleCondition.conditionTypes.put("=", EqualsCondition.class);
        SimpleCondition.conditionTypes.put("<-", ContainsCondition.class);
        SimpleCondition.conditionTypes.put(">=", MoreThanOrEqualsCondition.class);
        SimpleCondition.conditionTypes.put(">", MoreThanCondition.class);
        SimpleCondition.conditionTypes.put("<=", LessThanOrEqualsCondition.class);
        SimpleCondition.conditionTypes.put("<", LessThanCondition.class);
    }
}
