// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import java.time.temporal.TemporalAccessor;
import java.time.ZonedDateTime;
import java.util.Optional;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import java.io.IOException;
import com.sk89q.worldedit.WorldEditException;
import java.nio.file.Path;
import java.util.stream.Stream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.world.snapshot.experimental.Snapshot;
import java.util.List;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.world.snapshot.experimental.fs.FileSystemSnapshotDatabase;
import java.net.URI;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.exception.StopExecutionException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.WorldEdit;
import java.time.format.DateTimeFormatter;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class SnapshotCommands
{
    private static final DateTimeFormatter dateFormat;
    private final WorldEdit we;
    private final LegacySnapshotCommands legacy;
    
    public SnapshotCommands(final WorldEdit we) {
        this.we = we;
        this.legacy = new LegacySnapshotCommands(we);
    }
    
    static void checkSnapshotsConfigured(final LocalConfiguration localConfiguration) {
        if (!localConfiguration.snapshotsConfigured) {
            throw new StopExecutionException(Caption.of("worldedit.restore.not-configured", new Object[0]));
        }
    }
    
    static URI resolveSnapshotName(final LocalConfiguration config, final String name) {
        if (!name.contains("://") && config.snapshotDatabase instanceof FileSystemSnapshotDatabase) {
            String newName;
            for (newName = name; newName.startsWith("/"); newName = newName.substring(1)) {}
            return FileSystemSnapshotDatabase.createUri(newName);
        }
        return URI.create(name);
    }
    
    @Command(name = "list", desc = "List snapshots")
    @CommandPermissions({ "worldedit.snapshots.list" })
    void list(final Actor actor, final World world, @ArgFlag(name = 'p', desc = "Page of results to return", def = { "1" }) final int page) throws WorldEditException, IOException {
        final LocalConfiguration config = this.we.getConfiguration();
        checkSnapshotsConfigured(config);
        if (config.snapshotRepo != null) {
            this.legacy.list(actor, world, page);
            return;
        }
        List<Snapshot> snapshots;
        try (final Stream<Snapshot> snapshotStream = config.snapshotDatabase.getSnapshotsNewestFirst(world.getName())) {
            snapshots = snapshotStream.collect((Collector<? super Snapshot, ?, List<Snapshot>>)Collectors.toList());
        }
        if (!snapshots.isEmpty()) {
            actor.print(new SnapshotListBox(world.getName(), snapshots).create(page));
        }
        else {
            actor.print(Caption.of("worldedit.restore.none-for-specific-world", TextComponent.of(world.getName())));
            if (config.snapshotDatabase instanceof final FileSystemSnapshotDatabase db) {
                final Path root = db.getRoot();
                if (Files.isDirectory(root, new LinkOption[0])) {
                    WorldEdit.logger.info("No snapshots were found for world '" + world.getName() + "'; looked in " + root.toRealPath(new LinkOption[0]));
                }
                else {
                    WorldEdit.logger.info("No snapshots were found for world '" + world.getName() + "'; " + root.toRealPath(new LinkOption[0]) + " is not a directory");
                }
            }
        }
    }
    
    @Command(name = "use", desc = "Choose a snapshot to use")
    @CommandPermissions({ "worldedit.snapshots.restore" })
    void use(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Snapshot to use") String name) throws IOException {
        final LocalConfiguration config = this.we.getConfiguration();
        checkSnapshotsConfigured(config);
        if (config.snapshotRepo != null) {
            this.legacy.use(actor, world, session, name);
            return;
        }
        if (name.equalsIgnoreCase("latest")) {
            Snapshot snapshot;
            try (final Stream<Snapshot> snapshotStream = config.snapshotDatabase.getSnapshotsNewestFirst(world.getName())) {
                snapshot = snapshotStream.findFirst().orElse(null);
            }
            if (snapshot != null) {
                if (session.getSnapshotExperimental() != null) {
                    session.getSnapshotExperimental().close();
                }
                session.setSnapshot(null);
                actor.print(Caption.of("worldedit.snapshot.use.newest", new Object[0]));
            }
            else {
                actor.print(Caption.of("worldedit.restore.none-for-world", new Object[0]));
            }
        }
        else {
            final URI uri = resolveSnapshotName(config, name);
            final Optional<Snapshot> snapshot2 = config.snapshotDatabase.getSnapshot(uri);
            if (snapshot2.isPresent()) {
                if (session.getSnapshotExperimental() != null) {
                    session.getSnapshotExperimental().close();
                }
                session.setSnapshotExperimental(snapshot2.get());
                actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(name)));
            }
            else {
                actor.print(Caption.of("worldedit.restore.not-available", new Object[0]));
            }
        }
    }
    
    @Command(name = "sel", desc = "Choose the snapshot based on the list id")
    @CommandPermissions({ "worldedit.snapshots.restore" })
    void sel(final Actor actor, final World world, final LocalSession session, @Arg(desc = "The list ID to select") final int index) throws IOException {
        final LocalConfiguration config = this.we.getConfiguration();
        checkSnapshotsConfigured(config);
        if (config.snapshotRepo != null) {
            this.legacy.sel(actor, world, session, index);
            return;
        }
        if (index < 1) {
            actor.print(Caption.of("worldedit.snapshot.index-above-0", new Object[0]));
            return;
        }
        List<Snapshot> snapshots;
        try (final Stream<Snapshot> snapshotStream = config.snapshotDatabase.getSnapshotsNewestFirst(world.getName())) {
            snapshots = snapshotStream.collect((Collector<? super Snapshot, ?, List<Snapshot>>)Collectors.toList());
        }
        if (snapshots.size() < index) {
            actor.print(Caption.of("worldedit.snapshot.index-oob", TextComponent.of(snapshots.size())));
            return;
        }
        final Snapshot snapshot = snapshots.get(index - 1);
        if (snapshot == null) {
            actor.print(Caption.of("worldedit.restore.not-available", new Object[0]));
            return;
        }
        if (session.getSnapshotExperimental() != null) {
            session.getSnapshotExperimental().close();
        }
        session.setSnapshotExperimental(snapshot);
        actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(snapshot.getInfo().getDisplayName())));
    }
    
    @Command(name = "before", desc = "Choose the nearest snapshot before a date")
    @CommandPermissions({ "worldedit.snapshots.restore" })
    void before(final Actor actor, final World world, final LocalSession session, @Arg(desc = "The soonest date that may be used") final ZonedDateTime date) throws IOException {
        final LocalConfiguration config = this.we.getConfiguration();
        checkSnapshotsConfigured(config);
        if (config.snapshotRepo != null) {
            this.legacy.before(actor, world, session, date);
            return;
        }
        Snapshot snapshot;
        try (final Stream<Snapshot> snapshotStream = config.snapshotDatabase.getSnapshotsNewestFirst(world.getName())) {
            snapshot = snapshotStream.findFirst().orElse(null);
        }
        if (snapshot == null) {
            actor.print(Caption.of("worldedit.snapshot.none-before", TextComponent.of(SnapshotCommands.dateFormat.withZone(session.getTimeZone()).format(date))));
        }
        else {
            if (session.getSnapshotExperimental() != null) {
                session.getSnapshotExperimental().close();
            }
            session.setSnapshotExperimental(snapshot);
            actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(snapshot.getInfo().getDisplayName())));
        }
    }
    
    @Command(name = "after", desc = "Choose the nearest snapshot after a date")
    @CommandPermissions({ "worldedit.snapshots.restore" })
    void after(final Actor actor, final World world, final LocalSession session, @Arg(desc = "The soonest date that may be used") final ZonedDateTime date) throws IOException {
        final LocalConfiguration config = this.we.getConfiguration();
        checkSnapshotsConfigured(config);
        if (config.snapshotRepo != null) {
            this.legacy.after(actor, world, session, date);
            return;
        }
        Snapshot snapshot;
        try (final Stream<Snapshot> snapshotStream = config.snapshotDatabase.getSnapshotsNewestFirst(world.getName())) {
            snapshot = snapshotStream.findFirst().orElse(null);
        }
        if (snapshot == null) {
            actor.print(Caption.of("worldedit.snapshot.none-after", TextComponent.of(SnapshotCommands.dateFormat.withZone(session.getTimeZone()).format(date))));
        }
        else {
            if (session.getSnapshotExperimental() != null) {
                session.getSnapshotExperimental().close();
            }
            session.setSnapshotExperimental(snapshot);
            actor.print(Caption.of("worldedit.snapshot.use", TextComponent.of(snapshot.getInfo().getDisplayName())));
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
            final String displayName = snapshot.getInfo().getDisplayName();
            return TextComponent.of(number + 1 + ". ", TextColor.GOLD).append(((ComponentBuilder<C, ComponentBuilder<?, ?>>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder(displayName, TextColor.LIGHT_PURPLE)).hoverEvent(HoverEvent.showText(TextComponent.of("Click to use")))).clickEvent(ClickEvent.runCommand("/snap use " + displayName)));
        }
        
        @Override
        public int getComponentsSize() {
            return this.snapshots.size();
        }
    }
}
