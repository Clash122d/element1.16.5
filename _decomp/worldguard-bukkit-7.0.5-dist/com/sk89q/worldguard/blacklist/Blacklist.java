// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist;

import com.sk89q.worldguard.util.formatting.component.BlacklistNotify;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.blacklist.action.ActionType;
import java.io.IOException;
import com.sk89q.worldguard.blacklist.target.TargetMatcher;
import com.sk89q.worldguard.blacklist.action.Action;
import java.util.Collection;
import com.sk89q.worldguard.blacklist.event.EventType;
import com.sk89q.worldguard.commands.CommandUtils;
import com.sk89q.worldguard.blacklist.target.TargetMatcherParseException;
import java.util.logging.Level;
import java.util.ArrayList;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import com.sk89q.worldguard.blacklist.target.TargetMatcherParser;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import java.util.logging.Logger;

public class Blacklist
{
    private static final Logger log;
    private MatcherIndex index;
    private final BlacklistLoggerHandler blacklistLogger;
    private BlacklistEvent lastEvent;
    private boolean useAsWhitelist;
    private LoadingCache<String, TrackedEvent> repeatingEventCache;
    
    public Blacklist(final boolean useAsWhitelist) {
        this.index = MatcherIndex.getEmptyInstance();
        this.blacklistLogger = new BlacklistLoggerHandler();
        this.repeatingEventCache = (LoadingCache<String, TrackedEvent>)CacheBuilder.newBuilder().maximumSize(1000L).expireAfterAccess(30L, TimeUnit.SECONDS).build(CacheLoader.from(TrackedEvent::new));
        this.useAsWhitelist = useAsWhitelist;
    }
    
    public boolean isEmpty() {
        return this.index.isEmpty();
    }
    
    public int getItemCount() {
        return this.index.size();
    }
    
    public boolean isWhitelist() {
        return this.useAsWhitelist;
    }
    
    public BlacklistLoggerHandler getLogger() {
        return this.blacklistLogger;
    }
    
    public boolean check(final BlacklistEvent event, final boolean forceRepeat, final boolean silent) {
        final List<BlacklistEntry> entries = this.index.getEntries(event.getTarget());
        if (entries == null) {
            return true;
        }
        boolean ret = true;
        for (final BlacklistEntry entry : entries) {
            if (!entry.check(this.useAsWhitelist, event, forceRepeat, silent)) {
                ret = false;
            }
        }
        return ret;
    }
    
    public void load(final File file) throws IOException {
        final MatcherIndex.Builder builder = new MatcherIndex.Builder();
        final TargetMatcherParser targetMatcherParser = new TargetMatcherParser();
        try (final FileReader input = new FileReader(file)) {
            final BufferedReader buff = new BufferedReader(input);
            List<BlacklistEntry> currentEntries = null;
            String line;
            while ((line = buff.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (line.charAt(0) == ';') {
                    continue;
                }
                if (line.charAt(0) == '#') {
                    continue;
                }
                if (line.matches("^\\[.*\\]$")) {
                    final String[] items = line.substring(1, line.length() - 1).split(",");
                    currentEntries = new ArrayList<BlacklistEntry>();
                    for (final String item : items) {
                        try {
                            final TargetMatcher matcher = targetMatcherParser.fromInput(item.trim());
                            final BlacklistEntry entry = new BlacklistEntry(this);
                            builder.add(matcher, entry);
                            currentEntries.add(entry);
                        }
                        catch (final TargetMatcherParseException e) {
                            Blacklist.log.log(Level.WARNING, "Could not parse a block/item heading: " + e.getMessage());
                        }
                    }
                }
                else if (currentEntries != null) {
                    final String[] parts = line.split("=");
                    if (parts.length == 1) {
                        Blacklist.log.log(Level.WARNING, "Found option with no value " + file.getName() + " for '" + line + "'");
                    }
                    else {
                        boolean unknownOption = false;
                        for (final BlacklistEntry entry2 : currentEntries) {
                            if (parts[0].equalsIgnoreCase("ignore-groups")) {
                                entry2.setIgnoreGroups(parts[1].split(","));
                            }
                            else if (parts[0].equalsIgnoreCase("ignore-perms")) {
                                entry2.setIgnorePermissions(parts[1].split(","));
                            }
                            else if (parts[0].equalsIgnoreCase("message")) {
                                entry2.setMessage(CommandUtils.replaceColorMacros(parts[1].trim()));
                            }
                            else if (parts[0].equalsIgnoreCase("comment")) {
                                entry2.setComment(CommandUtils.replaceColorMacros(parts[1].trim()));
                            }
                            else {
                                boolean found = false;
                                for (final EventType type : EventType.values()) {
                                    if (type.getRuleName().equalsIgnoreCase(parts[0])) {
                                        entry2.getActions(type.getEventClass()).addAll(this.parseActions(entry2, parts[1]));
                                        found = true;
                                        break;
                                    }
                                }
                                if (found) {
                                    continue;
                                }
                                unknownOption = true;
                            }
                        }
                        if (!unknownOption) {
                            continue;
                        }
                        Blacklist.log.log(Level.WARNING, "Unknown option '" + parts[0] + "' in " + file.getName() + " for '" + line + "'");
                    }
                }
                else {
                    Blacklist.log.log(Level.WARNING, "Found option with no heading " + file.getName() + " for '" + line + "'");
                }
            }
            this.index = builder.build();
        }
    }
    
    private List<Action> parseActions(final BlacklistEntry entry, final String raw) {
        final String[] split = raw.split(",");
        final List<Action> actions = new ArrayList<Action>();
        for (String name : split) {
            name = name.trim();
            boolean found = false;
            for (final ActionType type : ActionType.values()) {
                if (type.getActionName().equalsIgnoreCase(name)) {
                    actions.add(type.parseInput(this, entry));
                    found = true;
                    break;
                }
            }
            if (!found) {
                Blacklist.log.log(Level.WARNING, "Unknown blacklist action: " + name);
            }
        }
        return actions;
    }
    
    public BlacklistEvent getLastEvent() {
        return this.lastEvent;
    }
    
    public void notify(final BlacklistEvent event, final String comment) {
        this.lastEvent = event;
        WorldGuard.getInstance().getPlatform().broadcastNotification(new BlacklistNotify(event, comment).create());
    }
    
    public LoadingCache<String, TrackedEvent> getRepeatingEventCache() {
        return this.repeatingEventCache;
    }
    
    static {
        log = Logger.getLogger(Blacklist.class.getCanonicalName());
    }
}
