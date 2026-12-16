// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.custom;

import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.GroupModifiers;
import com.froobworld.saml.group.entity.EntityGroupOperations;
import com.google.gson.JsonElement;
import java.util.Iterator;
import java.text.ParseException;
import java.util.function.BiFunction;
import java.util.function.Function;
import com.froobworld.saml.group.entity.EntityGroup;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import com.froobworld.saml.group.entity.EntityGroupStore;

public class CustomGroupParser
{
    private EntityGroupStore entityGroupStore;
    private Map<Character, GroupOperation> operations;
    private Map<Character, GroupModifier> modifiers;
    
    public CustomGroupParser(final EntityGroupStore entityGroupStore) {
        this.entityGroupStore = entityGroupStore;
        this.operations = new HashMap<Character, GroupOperation>();
        this.modifiers = new HashMap<Character, GroupModifier>();
        this.addGroupOperations();
        this.addGroupModifiers();
    }
    
    public EntityGroup parse(final String resultName, String toParse, final JsonObject jsonPart, final Map<String, Object> arguments) throws ParseException {
        for (final String key : arguments.keySet()) {
            if (!key.contains(".")) {
                String replacement;
                if (jsonPart.has(key)) {
                    final JsonElement argumentValue = jsonPart.get(key);
                    replacement = (argumentValue.isJsonArray() ? argumentValue.toString() : argumentValue.getAsString());
                }
                else {
                    if (arguments.containsKey(key + ".required") && arguments.get(key + ".required").equals(true)) {
                        throw new IllegalArgumentException("The argument '" + key + "' is required for custom group '" + resultName + "'");
                    }
                    replacement = (arguments.containsKey(key + ".default") ? arguments.get(key + ".default").toString() : "null");
                }
                toParse = toParse.replace("%" + key + "%", replacement);
            }
        }
        final String[] lines = toParse.split("\\r?\\n");
        final GroupEvaluator groupEvaluator = new GroupEvaluator();
        for (int i = 0; i < lines.length; ++i) {
            String line = lines[i];
            int cursorPosition = 0;
            while (line.length() > 0) {
                int remove = 0;
                for (final char c : line.toCharArray()) {
                    if (c == ' ') {
                        ++remove;
                    }
                    else if (c == '(') {
                        groupEvaluator.openParen();
                        ++remove;
                    }
                    else if (c == ')') {
                        groupEvaluator.closeParen();
                        ++remove;
                    }
                    else if (this.modifiers.containsKey(c)) {
                        final GroupModifier modifier = this.modifiers.get(c);
                        groupEvaluator.passModifier(modifier.modifier, modifier.actsOn, modifier.precedence);
                        ++remove;
                    }
                    else {
                        if (!this.operations.containsKey(c)) {
                            break;
                        }
                        final GroupOperation operation = this.operations.get(c);
                        groupEvaluator.passOperation(operation.operation, operation.associativity, operation.precedence);
                        ++remove;
                    }
                }
                if (remove >= line.length()) {
                    line = "";
                }
                else {
                    line = line.substring(remove);
                }
                cursorPosition += remove;
                if (line.length() > 0) {
                    final String possibleGroupString = getFirstPossibleGroupSubstring(line);
                    if (possibleGroupString == null) {
                        throw new ParseException("Problem parsing line " + i + ": '" + lines[i] + "' at column " + cursorPosition, -1);
                    }
                    groupEvaluator.passGroup(this.entityGroupStore.getGroup(possibleGroupString, true));
                    if (possibleGroupString.length() >= line.length()) {
                        line = "";
                    }
                    else {
                        line = line.substring(possibleGroupString.length());
                    }
                    cursorPosition += possibleGroupString.length();
                }
            }
        }
        return groupEvaluator.evaluate();
    }
    
    private void addGroupOperations() {
        this.operations.put('&', new GroupOperation((u, v) -> EntityGroupOperations.conjunction(null, u, v), 2, GroupEvaluator.Associativity.LEFT));
        this.operations.put('^', new GroupOperation((u, v) -> EntityGroupOperations.weakConjunction(null, u, v), 3, GroupEvaluator.Associativity.LEFT));
        this.operations.put('|', new GroupOperation((u, v) -> EntityGroupOperations.disjunction(null, u, v), 4, GroupEvaluator.Associativity.LEFT));
    }
    
    private void addGroupModifiers() {
        this.modifiers.put('*', new GroupModifier(EntityGroup.transformGroupModifier(g -> GroupModifiers.conditionalise(null, (Group<Object>)g)), 1, GroupEvaluator.Associativity.RIGHT));
        this.modifiers.put('!', new GroupModifier(EntityGroup.transformGroupModifier(g -> GroupModifiers.negateStatus(null, (Group<Object>)g)), 1, GroupEvaluator.Associativity.RIGHT));
        this.modifiers.put('~', new GroupModifier(EntityGroup.transformGroupModifier(g -> GroupModifiers.negateMembers(null, (Group<Object>)g)), 1, GroupEvaluator.Associativity.RIGHT));
    }
    
    private static String getFirstPossibleGroupSubstring(final String line) {
        final StringBuilder subStringBuilder = new StringBuilder();
        int openBraces = 0;
        boolean startedJsonPart = false;
        boolean inQuotes = false;
        boolean escapeNext = false;
        for (final char c : line.toCharArray()) {
            if (!startedJsonPart) {
                if ((Character.isLetter(c) && Character.isLowerCase(c)) || c == '_' || Character.isDigit(c)) {
                    subStringBuilder.append(c);
                }
                else {
                    if (c != '{') {
                        return (subStringBuilder.length() == 0) ? null : subStringBuilder.toString();
                    }
                    subStringBuilder.append(c);
                    startedJsonPart = true;
                    ++openBraces;
                }
                if (subStringBuilder.length() == 0) {
                    return subStringBuilder.toString();
                }
            }
            else {
                if (subStringBuilder.length() == 0) {
                    return null;
                }
                if (c == '\\') {
                    subStringBuilder.append(c);
                    escapeNext = true;
                }
                else {
                    if (c == '{') {
                        subStringBuilder.append(c);
                        if (!escapeNext && !inQuotes) {
                            ++openBraces;
                        }
                    }
                    else if (c == '}') {
                        subStringBuilder.append(c);
                        if (!escapeNext && !inQuotes) {
                            --openBraces;
                        }
                    }
                    else if (c == '\"') {
                        subStringBuilder.append(c);
                        if (!escapeNext) {
                            inQuotes = !inQuotes;
                        }
                    }
                    else {
                        subStringBuilder.append(c);
                    }
                    if (openBraces == 0) {
                        return subStringBuilder.toString();
                    }
                    escapeNext = false;
                }
            }
        }
        return (subStringBuilder.length() == 0 || openBraces > 0) ? null : subStringBuilder.toString();
    }
    
    private static class GroupOperation
    {
        private BiFunction<EntityGroup, EntityGroup, EntityGroup> operation;
        private int precedence;
        private GroupEvaluator.Associativity associativity;
        
        public GroupOperation(final BiFunction<EntityGroup, EntityGroup, EntityGroup> operation, final int precedence, final GroupEvaluator.Associativity associativity) {
            this.operation = operation;
            this.precedence = precedence;
            this.associativity = associativity;
        }
    }
    
    private static class GroupModifier
    {
        private Function<EntityGroup, EntityGroup> modifier;
        private int precedence;
        private GroupEvaluator.Associativity actsOn;
        
        public GroupModifier(final Function<EntityGroup, EntityGroup> modifier, final int precedence, final GroupEvaluator.Associativity actsOn) {
            this.modifier = modifier;
            this.precedence = precedence;
            this.actsOn = actsOn;
        }
    }
}
