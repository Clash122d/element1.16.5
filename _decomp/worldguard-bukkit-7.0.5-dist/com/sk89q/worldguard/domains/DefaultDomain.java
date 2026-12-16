// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.domains;

import java.util.Map;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Comparator;
import com.sk89q.worldguard.util.profile.Profile;
import java.util.ArrayList;
import javax.annotation.Nullable;
import com.sk89q.worldguard.util.profile.cache.ProfileCache;
import java.util.Set;
import java.util.Iterator;
import com.sk89q.worldguard.LocalPlayer;
import java.util.UUID;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.util.ChangeTracked;

public class DefaultDomain implements Domain, ChangeTracked
{
    private PlayerDomain playerDomain;
    private GroupDomain groupDomain;
    
    public DefaultDomain() {
        this.playerDomain = new PlayerDomain();
        this.groupDomain = new GroupDomain();
    }
    
    public DefaultDomain(final DefaultDomain existing) {
        this.playerDomain = new PlayerDomain();
        this.groupDomain = new GroupDomain();
        this.setPlayerDomain(existing.getPlayerDomain());
        this.setGroupDomain(existing.getGroupDomain());
    }
    
    public PlayerDomain getPlayerDomain() {
        return this.playerDomain;
    }
    
    public void setPlayerDomain(final PlayerDomain playerDomain) {
        Preconditions.checkNotNull((Object)playerDomain);
        this.playerDomain = new PlayerDomain(playerDomain);
    }
    
    public GroupDomain getGroupDomain() {
        return this.groupDomain;
    }
    
    public void setGroupDomain(final GroupDomain groupDomain) {
        Preconditions.checkNotNull((Object)groupDomain);
        this.groupDomain = new GroupDomain(groupDomain);
    }
    
    public void addPlayer(final String name) {
        this.playerDomain.addPlayer(name);
    }
    
    public void removePlayer(final String name) {
        this.playerDomain.removePlayer(name);
    }
    
    public void removePlayer(final UUID uuid) {
        this.playerDomain.removePlayer(uuid);
    }
    
    public void addPlayer(final UUID uniqueId) {
        this.playerDomain.addPlayer(uniqueId);
    }
    
    public void removePlayer(final LocalPlayer player) {
        this.playerDomain.removePlayer(player);
    }
    
    public void addPlayer(final LocalPlayer player) {
        this.playerDomain.addPlayer(player);
    }
    
    public void addAll(final DefaultDomain other) {
        Preconditions.checkNotNull((Object)other);
        for (final String player : other.getPlayers()) {
            this.addPlayer(player);
        }
        for (final UUID uuid : other.getUniqueIds()) {
            this.addPlayer(uuid);
        }
        for (final String group : other.getGroups()) {
            this.addGroup(group);
        }
    }
    
    public void removeAll(final DefaultDomain other) {
        Preconditions.checkNotNull((Object)other);
        for (final String player : other.getPlayers()) {
            this.removePlayer(player);
        }
        for (final UUID uuid : other.getUniqueIds()) {
            this.removePlayer(uuid);
        }
        for (final String group : other.getGroups()) {
            this.removeGroup(group);
        }
    }
    
    public Set<String> getPlayers() {
        return this.playerDomain.getPlayers();
    }
    
    public Set<UUID> getUniqueIds() {
        return this.playerDomain.getUniqueIds();
    }
    
    public void addGroup(final String name) {
        this.groupDomain.addGroup(name);
    }
    
    public void removeGroup(final String name) {
        this.groupDomain.removeGroup(name);
    }
    
    public Set<String> getGroups() {
        return this.groupDomain.getGroups();
    }
    
    @Override
    public boolean contains(final LocalPlayer player) {
        return this.playerDomain.contains(player) || this.groupDomain.contains(player);
    }
    
    @Override
    public boolean contains(final UUID uniqueId) {
        return this.playerDomain.contains(uniqueId);
    }
    
    @Override
    public boolean contains(final String playerName) {
        return this.playerDomain.contains(playerName);
    }
    
    @Override
    public int size() {
        return this.groupDomain.size() + this.playerDomain.size();
    }
    
    @Override
    public void clear() {
        this.playerDomain.clear();
        this.groupDomain.clear();
    }
    
    public void removeAll() {
        this.clear();
    }
    
    public String toPlayersString() {
        return this.toPlayersString(null);
    }
    
    public String toPlayersString(@Nullable final ProfileCache cache) {
        final StringBuilder str = new StringBuilder();
        final List<String> output = new ArrayList<String>();
        for (final String name : this.playerDomain.getPlayers()) {
            output.add("name:" + name);
        }
        if (cache != null) {
            final ImmutableMap<UUID, Profile> results = cache.getAllPresent(this.playerDomain.getUniqueIds());
            for (final UUID uuid : this.playerDomain.getUniqueIds()) {
                final Profile profile = (Profile)results.get((Object)uuid);
                if (profile != null) {
                    output.add(profile.getName() + "*");
                }
                else {
                    output.add("uuid:" + uuid);
                }
            }
        }
        else {
            for (final UUID uuid2 : this.playerDomain.getUniqueIds()) {
                output.add("uuid:" + uuid2);
            }
        }
        output.sort(String.CASE_INSENSITIVE_ORDER);
        final Iterator<String> it = output.iterator();
        while (it.hasNext()) {
            str.append(it.next());
            if (it.hasNext()) {
                str.append(", ");
            }
        }
        return str.toString();
    }
    
    public String toGroupsString() {
        final StringBuilder str = new StringBuilder();
        final Iterator<String> it = this.groupDomain.getGroups().iterator();
        while (it.hasNext()) {
            str.append("g:");
            str.append(it.next());
            if (it.hasNext()) {
                str.append(", ");
            }
        }
        return str.toString();
    }
    
    public String toUserFriendlyString() {
        final StringBuilder str = new StringBuilder();
        if (this.playerDomain.size() > 0) {
            str.append(this.toPlayersString());
        }
        if (this.groupDomain.size() > 0) {
            if (str.length() > 0) {
                str.append("; ");
            }
            str.append(this.toGroupsString());
        }
        return str.toString();
    }
    
    public String toUserFriendlyString(final ProfileCache cache) {
        final StringBuilder str = new StringBuilder();
        if (this.playerDomain.size() > 0) {
            str.append(this.toPlayersString(cache));
        }
        if (this.groupDomain.size() > 0) {
            if (str.length() > 0) {
                str.append("; ");
            }
            str.append(this.toGroupsString());
        }
        return str.toString();
    }
    
    public Component toUserFriendlyComponent(@Nullable final ProfileCache cache) {
        final TextComponent.Builder builder = TextComponent.builder("");
        if (this.playerDomain.size() > 0) {
            builder.append(this.toPlayersComponent(cache));
        }
        if (this.groupDomain.size() > 0) {
            if (this.playerDomain.size() > 0) {
                builder.append((Component)TextComponent.of("; "));
            }
            builder.append(this.toGroupsComponent());
        }
        return (Component)builder.build();
    }
    
    private Component toGroupsComponent() {
        final TextComponent.Builder builder = TextComponent.builder("");
        final Iterator<String> it = this.groupDomain.getGroups().iterator();
        while (it.hasNext()) {
            ((TextComponent.Builder)builder.append((Component)TextComponent.of("g:", TextColor.GRAY))).append((Component)TextComponent.of((String)it.next(), TextColor.GOLD));
            if (it.hasNext()) {
                builder.append((Component)TextComponent.of(", "));
            }
        }
        return ((TextComponent)builder.build()).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("Groups")));
    }
    
    private Component toPlayersComponent(final ProfileCache cache) {
        final List<String> uuids = Lists.newArrayList();
        final Map<String, UUID> profileMap = Maps.newHashMap();
        final Iterator<String> iterator = this.playerDomain.getPlayers().iterator();
        String name = null;
        while (iterator.hasNext()) {
            name = iterator.next();
            profileMap.put(name, null);
        }
        if (cache != null) {
            final ImmutableMap<UUID, Profile> results = cache.getAllPresent(this.playerDomain.getUniqueIds());
            for (final UUID uuid : this.playerDomain.getUniqueIds()) {
                final Profile profile = (Profile)results.get((Object)uuid);
                if (profile != null) {
                    profileMap.put(profile.getName(), uuid);
                }
                else {
                    uuids.add(uuid.toString());
                }
            }
        }
        else {
            for (final UUID uuid2 : this.playerDomain.getUniqueIds()) {
                uuids.add(uuid2.toString());
            }
        }
        final TextComponent.Builder builder = TextComponent.builder("");
        final Iterator<TextComponent> profiles = profileMap.keySet().stream().sorted().map(name -> {
            final UUID uuid3 = profileMap.get(name);
            final TextComponent component = (TextComponent)TextComponent.of(name, TextColor.YELLOW).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)((uuid3 == null) ? TextComponent.of("Name only", TextColor.GRAY) : TextComponent.of("\u041f\u043e\u0441\u043b\u0435\u0434\u043d\u0435\u0435 \u0438\u0437\u0432\u0435\u0441\u0442\u043d\u043e\u0435 \u0438\u043c\u044f uuid: ", TextColor.GRAY).append((Component)TextComponent.of(uuid3.toString(), TextColor.WHITE)))));
            if (uuid3 == null) {
                return component;
            }
            else {
                return (TextComponent)component.clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, uuid3.toString()));
            }
        }).iterator();
        while (profiles.hasNext()) {
            builder.append((Component)profiles.next());
            if (profiles.hasNext() || !uuids.isEmpty()) {
                builder.append((Component)TextComponent.of(", "));
            }
        }
        if (!uuids.isEmpty()) {
            builder.append(((TextComponent)TextComponent.of(uuids.size() + " unknown uuid" + ((uuids.size() == 1) ? "" : "s"), TextColor.GRAY).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, TextComponent.of(String.join("\n", uuids)).append(TextComponent.newline().append((Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435, \u0447\u0442\u043e\u0431\u044b \u0432\u044b\u0431\u0440\u0430\u0442\u044c")))))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, String.join(",", uuids))));
        }
        return (Component)builder.build();
    }
    
    @Override
    public boolean isDirty() {
        return this.playerDomain.isDirty() || this.groupDomain.isDirty();
    }
    
    @Override
    public void setDirty(final boolean dirty) {
        this.playerDomain.setDirty(dirty);
        this.groupDomain.setDirty(dirty);
    }
    
    @Override
    public String toString() {
        return "{players=" + this.playerDomain + ", groups=" + this.groupDomain + '}';
    }
}
