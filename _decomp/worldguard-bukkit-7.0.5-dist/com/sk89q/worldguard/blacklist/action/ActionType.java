// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.BlacklistEntry;
import com.sk89q.worldguard.blacklist.Blacklist;

public enum ActionType
{
    ALLOW("allow") {
        @Override
        public Action parseInput(final Blacklist blacklist, final BlacklistEntry entry) {
            return AllowAction.getInstance();
        }
    }, 
    DENY("deny") {
        @Override
        public Action parseInput(final Blacklist blacklist, final BlacklistEntry entry) {
            return DenyAction.getInstance();
        }
    }, 
    BAN("ban") {
        @Override
        public Action parseInput(final Blacklist blacklist, final BlacklistEntry entry) {
            return new BanAction(entry);
        }
    }, 
    KICK("kick") {
        @Override
        public Action parseInput(final Blacklist blacklist, final BlacklistEntry entry) {
            return new KickAction(entry);
        }
    }, 
    LOG("log") {
        @Override
        public Action parseInput(final Blacklist blacklist, final BlacklistEntry entry) {
            return new LogAction(blacklist, entry);
        }
    }, 
    NOTIFY("notify") {
        @Override
        public Action parseInput(final Blacklist blacklist, final BlacklistEntry entry) {
            return new NotifyAction(blacklist, entry);
        }
    }, 
    TELL("tell") {
        @Override
        public Action parseInput(final Blacklist blacklist, final BlacklistEntry entry) {
            return new TellAction(entry);
        }
    };
    
    private final String actionName;
    
    private ActionType(final String actionName) {
        this.actionName = actionName;
    }
    
    public abstract Action parseInput(final Blacklist p0, final BlacklistEntry p1);
    
    public String getActionName() {
        return this.actionName;
    }
}
