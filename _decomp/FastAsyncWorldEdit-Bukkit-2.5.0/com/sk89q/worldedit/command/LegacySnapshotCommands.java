// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import java.time.temporal.TemporalAccessor;
import java.time.ZonedDateTime;
import com.sk89q.worldedit.world.snapshot.InvalidSnapshotException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.WorldEditException;
import java.io.File;
import com.sk89q.worldedit.world.snapshot.Snapshot;
import java.util.List;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.world.storage.MissingWorldException;
import java.io.IOException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;
import java.time.format.DateTimeFormatter;

class LegacySnapshotCommands
{
    private static final DateTimeFormatter dateFormat;
    private final WorldEdit we;
    
    LegacySnapshotCommands(final WorldEdit we) {
        this.we = we;
    }
    
    void list(final Actor actor, final World world, final int page) throws WorldEditException {
        final LocalConfiguration config = this.we.getConfiguration();
        try {
            final List<Snapshot> snapshots = config.snapshotRepo.getSnapshots(true, world.getName());
            if (!snapshots.isEmpty()) {
                actor.print(new SnapshotListBox(world.getName(), snapshots).create(page));
            }
            else {
                actor.print(Caption.of("worldedit.restore.none-found-console", new Object[0]));
                final File dir = config.snapshotRepo.getDirectory();
                try {
                    WorldEdit.logger.info("WorldEdit found no snapshots: looked in: " + dir.getCanonicalPath());
                }
                catch (final IOException e) {
                    WorldEdit.logger.info("WorldEdit found no snapshots: looked in (NON-RESOLVABLE PATH - does it exist?): " + dir.getPath());
                }
            }
        }
        catch (final MissingWorldException ex) {
            actor.print(Caption.of("worldedit.restore.none-for-world", new Object[0]));
        }
    }
    
    void use(final Actor actor, final World world, final LocalSession session, final String name) {
        final LocalConfiguration config = this.we.getConfiguration();
        if (name.equalsIgnoreCase("latest")) {
            try {
                final Snapshot snapshot = config.snapshotRepo.getDefaultSnapshot(world.getName());
                if (snapshot != null) {
                    session.setSnapshot(null);
                    actor.print(Caption.of("worldedit.snapshot.use.newest", new Object[0]));
                }
                else {
                    actor.print(Caption.of("worldedit.restore.none-found", new Object[0]));
                }
            }
            catch (final MissingWorldException ex) {
                actor.print(Caption.of("worldedit.restore.none-for-world", new Object[0]));
            }
        }
        else {
            try {
                session.setSnapshot(config.snapshotRepo.getSnapshot(name));
                actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(name)));
            }
            catch (final InvalidSnapshotException e) {
                actor.print(Caption.of("worldedit.restore.not-available", new Object[0]));
            }
        }
    }
    
    void sel(final Actor actor, final World world, final LocalSession session, final int index) {
        final LocalConfiguration config = this.we.getConfiguration();
        if (index < 1) {
            actor.print(Caption.of("worldedit.snapshot.index-above-0", new Object[0]));
            return;
        }
        try {
            final List<Snapshot> snapshots = config.snapshotRepo.getSnapshots(true, world.getName());
            if (snapshots.size() < index) {
                actor.print(Caption.of("worldedit.snapshot.index-oob", TextComponent.of(snapshots.size())));
                return;
            }
            final Snapshot snapshot = snapshots.get(index - 1);
            if (snapshot == null) {
                actor.print(Caption.of("worldedit.restore.not-available", new Object[0]));
                return;
            }
            session.setSnapshot(snapshot);
            actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(snapshot.getName())));
        }
        catch (final MissingWorldException e) {
            actor.print(Caption.of("worldedit.restore.none-for-world", new Object[0]));
        }
    }
    
    void before(final Actor actor, final World world, final LocalSession session, final ZonedDateTime date) {
        final LocalConfiguration config = this.we.getConfiguration();
        try {
            final Snapshot snapshot = config.snapshotRepo.getSnapshotBefore(date, world.getName());
            if (snapshot == null) {
                actor.print(Caption.of("worldedit.snapshot.none-before", TextComponent.of(LegacySnapshotCommands.dateFormat.withZone(session.getTimeZone()).format(date))));
            }
            else {
                session.setSnapshot(snapshot);
                actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(snapshot.getName())));
            }
        }
        catch (final MissingWorldException ex) {
            actor.print(Caption.of("worldedit.restore.none-for-world", new Object[0]));
        }
    }
    
    void after(final Actor actor, final World world, final LocalSession session, final ZonedDateTime date) {
        final LocalConfiguration config = this.we.getConfiguration();
        try {
            final Snapshot snapshot = config.snapshotRepo.getSnapshotAfter(date, world.getName());
            if (snapshot == null) {
                actor.print(Caption.of("worldedit.snapshot.none-after", TextComponent.of(LegacySnapshotCommands.dateFormat.withZone(session.getTimeZone()).format(date))));
            }
            else {
                session.setSnapshot(snapshot);
                actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(snapshot.getName())));
            }
        }
        catch (final MissingWorldException ex) {
            actor.print(Caption.of("worldedit.restore.none-for-world", new Object[0]));
        }
    }
    
    static {
        dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
    }
    
    private static class SnapshotListBox extends PaginationBox
    {
        private final List<Snapshot> snapshots;
        
        SnapshotListBox(final String world, final List<Snapshot> snapshots) {
            super("Snapshots for: " + world, "/snap list -p %page%");
            this.snapshots = snapshots;
        }
        
        @Override
        public Component getComponent(final int number) {
            final Snapshot snapshot = this.snapshots.get(number);
            return TextComponent.of(number + 1 + ". ", TextColor.GOLD).append(TextComponent.of(snapshot.getName(), TextColor.LIGHT_PURPLE).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, TextComponent.of("Click to use"))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/snap use " + snapshot.getName())));
        }
        
        @Override
        public int getComponentsSize() {
            return this.snapshots.size();
        }
    }
}
