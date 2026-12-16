// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.task;

import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import java.util.Collections;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Map;
import java.util.ArrayList;
import com.sk89q.worldguard.util.profile.Profile;
import java.io.IOException;
import com.sk89q.minecraft.util.commands.CommandException;
import java.util.logging.Level;
import com.sk89q.worldguard.WorldGuard;
import java.util.UUID;
import com.sk89q.worldguard.domains.DefaultDomain;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.logging.Logger;
import java.util.concurrent.Callable;

public class RegionLister implements Callable<Integer>
{
    private static final Logger log;
    private final Actor sender;
    private final RegionManager manager;
    private final String world;
    private OwnerMatcher ownerMatcher;
    private int page;
    private String playerName;
    private boolean nameOnly;
    
    public RegionLister(final RegionManager manager, final Actor sender, final String world) {
        Preconditions.checkNotNull((Object)manager);
        Preconditions.checkNotNull((Object)sender);
        Preconditions.checkNotNull((Object)world);
        this.manager = manager;
        this.sender = sender;
        this.world = world;
    }
    
    public int getPage() {
        return this.page;
    }
    
    public void setPage(final int page) {
        this.page = page;
    }
    
    public void filterOwnedByName(final String name, final boolean nameOnly) {
        this.playerName = name;
        this.nameOnly = nameOnly;
        if (nameOnly) {
            this.filterOwnedByName(name);
        }
        else {
            this.filterOwnedByProfile(name);
        }
    }
    
    private void filterOwnedByName(final String name) {
        this.ownerMatcher = new OwnerMatcher() {
            @Override
            public String getName() {
                return name;
            }
            
            @Override
            public boolean isContainedWithin(final DefaultDomain domain) {
                return domain.contains(name);
            }
        };
    }
    
    private void filterOwnedByProfile(final String name) {
        this.ownerMatcher = new OwnerMatcher() {
            private UUID uniqueId;
            
            @Override
            public String getName() {
                return name;
            }
            
            @Override
            public boolean isContainedWithin(final DefaultDomain domain) throws CommandException {
                if (domain.contains(name)) {
                    return true;
                }
                if (this.uniqueId == null) {
                    Profile profile;
                    try {
                        profile = WorldGuard.getInstance().getProfileService().findByName(name);
                    }
                    catch (final IOException e) {
                        RegionLister.log.log(Level.WARNING, "Failed UUID lookup of '" + name + "'", e);
                        throw new CommandException("Failed to lookup the UUID of '" + name + "'");
                    }
                    catch (final InterruptedException e2) {
                        RegionLister.log.log(Level.WARNING, "Failed UUID lookup of '" + name + "'", e2);
                        throw new CommandException("The lookup the UUID of '" + name + "' was interrupted");
                    }
                    if (profile == null) {
                        throw new CommandException("A user by the name of '" + name + "' does not seem to exist.");
                    }
                    this.uniqueId = profile.getUniqueId();
                }
                return domain.contains(this.uniqueId);
            }
        };
    }
    
    @Override
    public Integer call() throws Exception {
        final Map<String, ProtectedRegion> regions = this.manager.getRegions();
        final List<RegionListEntry> entries = new ArrayList<RegionListEntry>();
        for (final Map.Entry<String, ProtectedRegion> rg : regions.entrySet()) {
            if (rg.getKey().equals("__global__")) {
                continue;
            }
            final ProtectedRegion region = rg.getValue();
            final RegionListEntry entry = new RegionListEntry(region);
            if (!entry.matches(this.ownerMatcher)) {
                continue;
            }
            entries.add(entry);
        }
        if (this.ownerMatcher == null) {
            Collections.sort(entries);
        }
        if (regions.containsKey("__global__")) {
            final RegionListEntry entry2 = new RegionListEntry((ProtectedRegion)regions.get("__global__"));
            if (entry2.matches(this.ownerMatcher)) {
                entries.add(0, entry2);
            }
        }
        if (this.ownerMatcher != null) {
            Collections.sort(entries);
        }
        final RegionPermissionModel perms = this.sender.isPlayer() ? new RegionPermissionModel(this.sender) : null;
        final String title = (this.ownerMatcher == null) ? "\u0420\u0435\u0433\u0438\u043e\u043d\u044b" : ("Regions for " + this.ownerMatcher.getName());
        final String cmd = "/rg list -w \"" + this.world + "\"" + ((this.playerName != null) ? (" -p " + this.playerName) : "") + (this.nameOnly ? " -n" : "") + " %page%";
        final PaginationBox box = new RegionListBox(title, cmd, perms, entries, this.world);
        this.sender.print(box.create(this.page));
        return this.page;
    }
    
    static {
        log = Logger.getLogger(RegionLister.class.getCanonicalName());
    }
    
    private static final class RegionListEntry implements Comparable<RegionListEntry>
    {
        private final ProtectedRegion region;
        private boolean isOwner;
        private boolean isMember;
        
        private RegionListEntry(final ProtectedRegion rg) {
            this.region = rg;
        }
        
        public boolean matches(final OwnerMatcher matcher) throws CommandException {
            return matcher == null || (this.isOwner = matcher.isContainedWithin(this.region.getOwners())) || (this.isMember = matcher.isContainedWithin(this.region.getMembers()));
        }
        
        public ProtectedRegion getRegion() {
            return this.region;
        }
        
        public boolean isOwner() {
            return this.isOwner;
        }
        
        public boolean isMember() {
            return this.isMember;
        }
        
        @Override
        public int compareTo(final RegionListEntry o) {
            if (this.isOwner != o.isOwner) {
                return this.isOwner ? -1 : 1;
            }
            if (this.isMember != o.isMember) {
                return this.isMember ? -1 : 1;
            }
            return this.region.getId().compareTo(o.region.getId());
        }
    }
    
    private static class RegionListBox extends PaginationBox
    {
        private final RegionPermissionModel perms;
        private final List<RegionListEntry> entries;
        private String world;
        
        RegionListBox(final String title, final String cmd, final RegionPermissionModel perms, final List<RegionListEntry> entries, final String world) {
            super(title, cmd);
            this.perms = perms;
            this.entries = entries;
            this.world = world;
        }
        
        public Component getComponent(final int number) {
            final RegionListEntry entry = this.entries.get(number);
            final TextComponent.Builder builder = (TextComponent.Builder)TextComponent.builder(number + 1 + ".").color(TextColor.LIGHT_PURPLE);
            if (entry.isOwner()) {
                ((TextComponent.Builder)builder.append((Component)TextComponent.space())).append(TextComponent.of("+", TextColor.DARK_AQUA).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("Region Owner", TextColor.GOLD))));
            }
            else if (entry.isMember()) {
                ((TextComponent.Builder)builder.append((Component)TextComponent.space())).append(TextComponent.of("-", TextColor.AQUA).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("Region Member", TextColor.GOLD))));
            }
            ((TextComponent.Builder)builder.append((Component)TextComponent.space())).append((Component)TextComponent.of(entry.getRegion().getId(), TextColor.GOLD));
            if (this.perms != null && this.perms.mayLookup(entry.region)) {
                builder.append(TextComponent.space().append(((TextComponent)TextComponent.of("[Info]", TextColor.GRAY).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u0438\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u0438")))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg info -w \"" + this.world + "\" " + entry.region.getId()))));
            }
            if (this.perms != null && entry.region.getFlag(Flags.TELE_LOC) != null && this.perms.mayTeleportTo(entry.region)) {
                builder.append(TextComponent.space().append(((TextComponent)TextComponent.of("[TP]", TextColor.GRAY).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446\u0438\u0438")))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg tp -w \"" + this.world + "\" " + entry.region.getId()))));
            }
            return (Component)builder.build();
        }
        
        public int getComponentsSize() {
            return this.entries.size();
        }
    }
    
    private interface OwnerMatcher
    {
        String getName();
        
        boolean isContainedWithin(final DefaultDomain p0) throws CommandException;
    }
}
