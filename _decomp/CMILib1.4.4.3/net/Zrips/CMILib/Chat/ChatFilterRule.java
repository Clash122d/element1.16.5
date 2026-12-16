// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import java.util.regex.Matcher;
import java.util.Iterator;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.List;

public class ChatFilterRule
{
    private String replaceWith;
    private ChatFilterBlockType blockType;
    private String ruleName;
    private List<Pattern> pattern;
    private String messageToStaff;
    private List<String> commands;
    private String group;
    private boolean informConsole;
    private boolean applyToPrivateMessages;
    
    public ChatFilterRule(final String ruleName, final String group, final List<String> list, final String replaceWith, final ChatFilterBlockType blockType, final String messageToStaff, final List<String> commands) {
        this.pattern = new ArrayList<Pattern>();
        this.commands = new ArrayList<String>();
        this.informConsole = false;
        this.applyToPrivateMessages = true;
        this.group = group;
        this.ruleName = ruleName;
        this.commands = commands;
        this.setPattern(list);
        this.messageToStaff = messageToStaff;
        this.replaceWith = replaceWith;
        this.blockType = blockType;
    }
    
    public ChatFilterRule(final String ruleName, final List<String> list) {
        this.pattern = new ArrayList<Pattern>();
        this.commands = new ArrayList<String>();
        this.informConsole = false;
        this.applyToPrivateMessages = true;
        this.ruleName = ruleName;
        this.setPattern(list);
        this.blockType = ChatFilterBlockType.None;
    }
    
    public ChatFilterRule() {
        this.pattern = new ArrayList<Pattern>();
        this.commands = new ArrayList<String>();
        this.informConsole = false;
        this.applyToPrivateMessages = true;
    }
    
    public List<Pattern> getPattern() {
        return this.pattern;
    }
    
    public ChatFilterRule setPattern(final String list) {
        this.setPattern(Arrays.asList(list));
        return this;
    }
    
    public void setPattern(final List<String> list) {
        this.pattern.clear();
        for (final String one : list) {
            this.pattern.add(Pattern.compile(one));
        }
    }
    
    public String getReplaceWith() {
        return this.replaceWith;
    }
    
    public void setReplaceWith(final String replaceWith) {
        this.replaceWith = replaceWith;
    }
    
    public ChatFilterBlockType getBlockType() {
        return this.blockType;
    }
    
    public void setBlockType(final ChatFilterBlockType blockType) {
        this.blockType = blockType;
    }
    
    public String getRuleName() {
        return this.ruleName;
    }
    
    public void setRuleName(final String ruleName) {
        this.ruleName = ruleName;
    }
    
    public Matcher getMatcher(final String msg) {
        Matcher matcher = null;
        for (final Pattern one : this.pattern) {
            if (one.matcher(msg).find()) {
                matcher = one.matcher(msg);
                break;
            }
        }
        return matcher;
    }
    
    public String getMessageToStaff() {
        return this.messageToStaff;
    }
    
    public void setMessageToStaff(final String messageToStaff) {
        this.messageToStaff = messageToStaff;
    }
    
    public List<String> getCommands() {
        return this.commands;
    }
    
    public void setCommands(final List<String> commands) {
        this.commands = commands;
    }
    
    public String getGroup() {
        return this.group;
    }
    
    public void setGroup(final String group) {
        this.group = group;
    }
    
    public boolean isInformConsole() {
        return this.informConsole;
    }
    
    public void setInformConsole(final boolean informConsole) {
        this.informConsole = informConsole;
    }
    
    public boolean isApplyToPrivateMessages() {
        return this.applyToPrivateMessages;
    }
    
    public void setApplyToPrivateMessages(final boolean applyToPrivateMessages) {
        this.applyToPrivateMessages = applyToPrivateMessages;
    }
}
