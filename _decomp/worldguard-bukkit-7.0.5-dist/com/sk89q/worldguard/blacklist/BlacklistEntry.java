// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist;

import com.sk89q.worldguard.blacklist.action.ActionResult;
import com.google.common.cache.LoadingCache;
import java.util.ArrayList;
import java.util.Iterator;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.HashMap;
import com.sk89q.worldguard.blacklist.action.Action;
import java.util.List;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import java.util.Map;
import java.util.Set;

public class BlacklistEntry
{
    private Blacklist blacklist;
    private Set<String> ignoreGroups;
    private Set<String> ignorePermissions;
    private Map<Class<? extends BlacklistEvent>, List<Action>> actions;
    private String message;
    private String comment;
    
    public BlacklistEntry(final Blacklist blacklist) {
        this.actions = new HashMap<Class<? extends BlacklistEvent>, List<Action>>();
        this.blacklist = blacklist;
    }
    
    public String[] getIgnoreGroups() {
        return this.ignoreGroups.toArray(new String[this.ignoreGroups.size()]);
    }
    
    public String[] getIgnorePermissions() {
        return this.ignorePermissions.toArray(new String[this.ignorePermissions.size()]);
    }
    
    public void setIgnoreGroups(final String[] ignoreGroups) {
        final Set<String> ignoreGroupsSet = new HashSet<String>();
        for (final String group : ignoreGroups) {
            ignoreGroupsSet.add(group.toLowerCase());
        }
        this.ignoreGroups = ignoreGroupsSet;
    }
    
    public void setIgnorePermissions(final String[] ignorePermissions) {
        final Set<String> ignorePermissionsSet = new HashSet<String>();
        Collections.addAll(ignorePermissionsSet, ignorePermissions);
        this.ignorePermissions = ignorePermissionsSet;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public boolean shouldIgnore(@Nullable final LocalPlayer player) {
        if (player == null) {
            return false;
        }
        if (this.ignoreGroups != null) {
            for (final String group : player.getGroups()) {
                if (this.ignoreGroups.contains(group.toLowerCase())) {
                    return true;
                }
            }
        }
        if (this.ignorePermissions != null) {
            for (final String perm : this.ignorePermissions) {
                if (player.hasPermission(perm)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public List<Action> getActions(final Class<? extends BlacklistEvent> eventCls) {
        return this.actions.computeIfAbsent(eventCls, k -> new ArrayList());
    }
    
    public boolean check(final boolean useAsWhitelist, final BlacklistEvent event, final boolean forceRepeat, final boolean silent) {
        final LocalPlayer player = event.getPlayer();
        if (this.shouldIgnore(player)) {
            return true;
        }
        boolean repeating = false;
        final String eventCacheKey = event.getCauseName();
        final LoadingCache<String, TrackedEvent> repeatingEventCache = this.blacklist.getRepeatingEventCache();
        final TrackedEvent tracked = (TrackedEvent)repeatingEventCache.getUnchecked((Object)eventCacheKey);
        if (tracked.matches(event)) {
            repeating = true;
        }
        else {
            tracked.setLastEvent(event);
            tracked.resetTimer();
        }
        final List<Action> actions = this.getActions(event.getClass());
        boolean ret = !useAsWhitelist;
        if (actions == null) {
            return ret;
        }
        for (final Action action : actions) {
            final ActionResult result = action.apply(event, silent, repeating, forceRepeat);
            switch (result) {
                case INHERIT: {
                    continue;
                }
                case ALLOW: {
                    ret = true;
                    continue;
                }
                case DENY: {
                    ret = false;
                    continue;
                }
                case ALLOW_OVERRIDE: {
                    return true;
                }
                case DENY_OVERRIDE: {
                    return false;
                }
            }
        }
        return ret;
    }
}
