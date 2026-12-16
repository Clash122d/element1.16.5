// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.region;

import com.sk89q.worldedit.util.formatting.component.MessageBox;
import com.sk89q.worldedit.util.formatting.component.SubtleFormat;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.util.formatting.component.LabelFormat;
import com.sk89q.worldedit.util.formatting.component.ErrorFormat;
import com.sk89q.worldguard.domains.DefaultDomain;
import java.util.ListIterator;
import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldguard.protection.flags.RegionGroupFlag;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldguard.protection.flags.registry.UnknownFlag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import com.sk89q.worldedit.util.formatting.component.TextComponentProducer;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import com.sk89q.worldguard.util.profile.cache.ProfileCache;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.concurrent.Callable;

public class RegionPrintoutBuilder implements Callable<TextComponent>
{
    private final String world;
    private final ProtectedRegion region;
    @Nullable
    private final ProfileCache cache;
    private final TextComponentProducer builder;
    private final RegionPermissionModel perms;
    
    public RegionPrintoutBuilder(final String world, final ProtectedRegion region, @Nullable final ProfileCache cache, @Nullable final Actor actor) {
        this.builder = new TextComponentProducer();
        this.world = world;
        this.region = region;
        this.cache = cache;
        this.perms = ((actor != null && actor.isPlayer()) ? new RegionPermissionModel(actor) : null);
    }
    
    public void newline() {
        this.builder.append((Component)TextComponent.newline());
    }
    
    public void appendBasics() {
        this.builder.append((Component)TextComponent.of("\u0420\u0435\u0433\u0438\u043e\u043d: ", TextColor.BLUE));
        this.builder.append(TextComponent.of(this.region.getId(), TextColor.YELLOW).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg info " + this.region.getId())));
        this.builder.append((Component)TextComponent.of(" (\u0442\u0438\u043f=", TextColor.GRAY));
        this.builder.append((Component)TextComponent.of(this.region.getType().getName()));
        this.builder.append((Component)TextComponent.of(", \u043f\u0440\u0438\u043e\u0440\u0438\u0442\u0435\u0442=", TextColor.GRAY));
        this.appendPriorityComponent(this.region);
        this.builder.append((Component)TextComponent.of(")", TextColor.GRAY));
        this.newline();
    }
    
    public void appendFlags() {
        this.builder.append((Component)TextComponent.of("\u0424\u043b\u0430\u0433\u0438: ", TextColor.BLUE));
        this.appendFlagsList(true);
        this.newline();
    }
    
    public void appendFlagsList(final boolean useColors) {
        boolean hasFlags = false;
        for (Flag<?> flag : WorldGuard.getInstance().getFlagRegistry()) {
            final Object val = this.region.getFlag(flag);
            if (val != null) {
                if (hasFlags) {
                    this.builder.append((Component)TextComponent.of(", "));
                }
                final RegionGroupFlag groupFlag = flag.getRegionGroupFlag();
                Object group = null;
                if (groupFlag != null) {
                    group = this.region.getFlag(groupFlag);
                }
                String flagString;
                if (group == null) {
                    flagString = flag.getName() + ": ";
                }
                else {
                    flagString = flag.getName() + " -g " + group + ": ";
                }
                TextColor flagColor = TextColor.WHITE;
                if (useColors) {
                    if (!FlagHelperBox.DANGER_ZONE.contains(flag) || (this.region.getId().equals("__global__") && flag == Flags.PASSTHROUGH)) {
                        if (Flags.INBUILT_FLAGS.contains(flag.getName())) {
                            flagColor = TextColor.GOLD;
                        }
                        else if (flag instanceof UnknownFlag) {
                            flagColor = TextColor.GRAY;
                        }
                        else {
                            flagColor = TextColor.LIGHT_PURPLE;
                        }
                    }
                    else {
                        flagColor = TextColor.DARK_RED;
                    }
                }
                TextComponent flagText = (TextComponent)TextComponent.of(flagString, flagColor).append((Component)TextComponent.of(String.valueOf(val), useColors ? TextColor.YELLOW : TextColor.WHITE));
                if (this.perms != null && this.perms.maySetFlag(this.region, flag)) {
                    flagText = (TextComponent)((TextComponent)flagText.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438 \u0444\u043b\u0430\u0433\u0430")))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/rg flag " + this.region.getId() + " " + flag.getName()));
                }
                this.builder.append((Component)flagText);
                hasFlags = true;
            }
        }
        if (!hasFlags) {
            final TextComponent noFlags = TextComponent.of("(\u043d\u0435\u0442)", useColors ? TextColor.RED : TextColor.WHITE);
            this.builder.append((Component)noFlags);
        }
        if (this.perms != null && this.perms.maySetFlag(this.region)) {
            this.builder.append((Component)TextComponent.space()).append(((TextComponent)TextComponent.of("[\u0424\u043b\u0430\u0433\u0438]", useColors ? TextColor.GREEN : TextColor.GRAY).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438 \u0444\u043b\u0430\u0433\u0430")))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg flags " + this.region.getId())));
        }
    }
    
    public void appendParents() {
        this.appendParentTree(true);
    }
    
    public void appendParentTree(final boolean useColors) {
        if (this.region.getParent() != null) {
            final List<ProtectedRegion> inheritance = new ArrayList<ProtectedRegion>();
            ProtectedRegion r = this.region;
            inheritance.add(r);
            while (r.getParent() != null) {
                r = r.getParent();
                inheritance.add(r);
            }
            final ListIterator<ProtectedRegion> it = inheritance.listIterator(inheritance.size());
            ProtectedRegion last = null;
            int indent = 0;
            while (it.hasPrevious()) {
                final ProtectedRegion cur = it.previous();
                final StringBuilder namePrefix = new StringBuilder();
                if (indent != 0) {
                    for (int i = 0; i < indent; ++i) {
                        namePrefix.append(" ");
                    }
                    namePrefix.append("\u2937");
                }
                this.builder.append((Component)TextComponent.of(namePrefix.toString(), useColors ? TextColor.GREEN : TextColor.WHITE));
                if (this.perms != null && this.perms.mayLookup(cur)) {
                    this.builder.append(((TextComponent)TextComponent.of(cur.getId(), useColors ? TextColor.GREEN : TextColor.WHITE).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u0438\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u0438")))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg info " + cur.getId())));
                }
                else {
                    this.builder.append((Component)TextComponent.of(cur.getId(), useColors ? TextColor.GREEN : TextColor.WHITE));
                }
                if (!cur.equals(this.region)) {
                    this.builder.append((Component)TextComponent.of(" (parent, priority=", useColors ? TextColor.GRAY : TextColor.WHITE));
                    this.appendPriorityComponent(cur);
                    this.builder.append((Component)TextComponent.of(")", useColors ? TextColor.GRAY : TextColor.WHITE));
                }
                if (last != null && cur.equals(this.region) && this.perms != null && this.perms.maySetParent(cur, last)) {
                    this.builder.append((Component)TextComponent.space());
                    this.builder.append(((TextComponent)TextComponent.of("[X]", TextColor.RED).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("Click to unlink parent")))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/rg setparent " + cur.getId())));
                }
                last = cur;
                ++indent;
                this.newline();
            }
        }
    }
    
    public void appendDomain() {
        this.builder.append((Component)TextComponent.of("\u0412\u043b\u0430\u0434\u0435\u043b\u044c\u0446\u044b: ", TextColor.BLUE));
        this.addDomainString(this.region.getOwners(), (this.perms != null && this.perms.mayAddOwners(this.region)) ? "addowner" : null, (this.perms != null && this.perms.mayRemoveOwners(this.region)) ? "removeowner" : null);
        this.newline();
        this.builder.append((Component)TextComponent.of("\u0423\u0447\u0430\u0441\u0442\u043d\u0438\u043a\u0438: ", TextColor.BLUE));
        this.addDomainString(this.region.getMembers(), (this.perms != null && this.perms.mayAddMembers(this.region)) ? "addmember" : null, (this.perms != null && this.perms.mayRemoveMembers(this.region)) ? "removemember" : null);
        this.newline();
    }
    
    private void addDomainString(final DefaultDomain domain, final String addCommand, final String removeCommand) {
        if (domain.size() == 0) {
            this.builder.append((Component)ErrorFormat.wrap(new String[] { "(\u043d\u0435\u0442)" }));
        }
        else if (this.perms != null) {
            this.builder.append(domain.toUserFriendlyComponent(this.cache));
        }
        else {
            this.builder.append((Component)LabelFormat.wrap(new String[] { domain.toUserFriendlyString(this.cache) }));
        }
        if (addCommand != null) {
            this.builder.append(TextComponent.space().append(((TextComponent)TextComponent.of("[\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c]", TextColor.GREEN).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0434\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u0438\u0433\u0440\u043e\u043a\u0430 \u0438\u043b\u0438 \u0433\u0440\u0443\u043f\u043f\u0443 \u0438\u0433\u0440\u043e\u043a\u043e\u0432")))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/rg " + addCommand + " " + this.region.getId()))));
        }
        if (removeCommand != null && domain.size() > 0) {
            this.builder.append(TextComponent.space().append(((TextComponent)TextComponent.of("[\u0423\u0434\u0430\u043b\u0438\u0442\u044c]", TextColor.RED).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0443\u0434\u0430\u043b\u0438\u0442\u044c \u0438\u0433\u0440\u043e\u043a\u0430 \u0438\u043b\u0438 \u0433\u0440\u0443\u043f\u043f\u0443 \u0438\u0433\u0440\u043e\u043a\u043e\u0432")))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/rg " + removeCommand + " " + this.region.getId()))));
            this.builder.append(TextComponent.space().append(((TextComponent)TextComponent.of("[\u041e\u0447\u0438\u0441\u0442\u0438\u0442\u044c]", TextColor.RED).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043e\u0447\u0438\u0441\u0442\u0438\u0442\u044c")))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/rg " + removeCommand + " -a " + this.region.getId()))));
        }
    }
    
    public void appendBounds() {
        final BlockVector3 min = this.region.getMinimumPoint();
        final BlockVector3 max = this.region.getMaximumPoint();
        this.builder.append((Component)TextComponent.of("\u0413\u0440\u0430\u043d\u0438\u0446\u044b:", TextColor.BLUE));
        TextComponent bound = TextComponent.of(" " + min + " -> " + max, TextColor.YELLOW);
        if (this.perms != null && this.perms.maySelect(this.region)) {
            bound = (TextComponent)((TextComponent)bound.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0432\u044b\u0431\u0440\u0430\u0442\u044c")))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg select " + this.region.getId()));
        }
        this.builder.append((Component)bound);
        final Location teleFlag = this.region.getFlag(Flags.TELE_LOC);
        if (teleFlag != null && this.perms != null && this.perms.mayTeleportTo(this.region)) {
            this.builder.append(TextComponent.space().append(((TextComponent)TextComponent.of("[Teleport]", TextColor.GRAY).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, ((TextComponent)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446\u0438\u0438").append((Component)TextComponent.newline())).append((Component)TextComponent.of(teleFlag.getBlockX() + ", " + teleFlag.getBlockY() + ", " + teleFlag.getBlockZ()))))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg tp " + this.region.getId()))));
        }
        this.newline();
    }
    
    private void appendPriorityComponent(final ProtectedRegion rg) {
        final String content = String.valueOf(rg.getPriority());
        if (this.perms != null && this.perms.maySetPriority(rg)) {
            this.builder.append(((TextComponent)TextComponent.of(content, TextColor.GOLD).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u0438\u0437\u043c\u0435\u043d\u0435\u043d\u0438\u044f")))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/rg setpriority " + rg.getId())));
        }
        else {
            this.builder.append((Component)TextComponent.of(content, TextColor.WHITE));
        }
    }
    
    private void appendRegionInformation() {
        this.appendBasics();
        this.appendFlags();
        this.appendParents();
        this.appendDomain();
        this.appendBounds();
        if (this.cache != null && this.perms == null) {
            this.builder.append((Component)SubtleFormat.wrap(new String[] { "Any names suffixed by * are 'last seen names' and may not be up to date." }));
        }
    }
    
    @Override
    public TextComponent call() {
        final MessageBox box = new MessageBox("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f \u043e \u0440\u0435\u0433\u0438\u043e\u043d\u0435", this.builder);
        this.appendRegionInformation();
        return box.create();
    }
    
    public void send(final Actor sender) {
        sender.print((Component)this.toComponent());
    }
    
    public TextComponentProducer append(final String str) {
        return this.builder.append((Component)TextComponent.of(str));
    }
    
    public TextComponentProducer append(final TextComponent component) {
        return this.builder.append((Component)component);
    }
    
    public TextComponent toComponent() {
        return this.builder.create();
    }
    
    @Override
    public String toString() {
        return this.builder.toString().trim();
    }
}
