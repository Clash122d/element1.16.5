// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.SetMultimap;
import com.google.common.collect.HashMultimap;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.google.common.collect.ImmutableMap;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.scripting.CraftScriptEngine;
import java.io.InputStream;
import javax.script.ScriptException;
import com.google.common.base.Throwables;
import com.sk89q.worldedit.internal.expression.invoke.ReturnException;
import java.util.HashMap;
import com.sk89q.worldedit.scripting.RhinoCraftScriptEngine;
import com.sk89q.worldedit.scripting.CraftScriptContext;
import com.sk89q.worldedit.session.SessionOwner;
import java.nio.charset.StandardCharsets;
import java.io.DataInputStream;
import java.io.FileInputStream;
import com.sk89q.worldedit.event.platform.BlockInteractEvent;
import com.sk89q.worldedit.event.platform.Interaction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.event.platform.PlayerInputEvent;
import com.sk89q.worldedit.event.platform.InputType;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Locale;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.entity.Player;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import com.sk89q.worldedit.world.registry.BundledItemData;
import com.sk89q.worldedit.world.registry.BundledBlockData;
import java.util.Iterator;
import com.sk89q.worldedit.util.io.file.InvalidFilenameException;
import java.nio.file.Path;
import java.util.List;
import java.nio.file.InvalidPathException;
import java.io.IOException;
import com.sk89q.worldedit.util.io.file.FilenameResolutionException;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.io.file.FileSelectionAbortedException;
import com.fastasyncworldedit.core.configuration.Caption;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.io.file.FilenameException;
import java.io.File;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.internal.SchematicsEventListener;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.util.task.SimpleSupervisor;
import com.google.common.util.concurrent.MoreExecutors;
import com.sk89q.worldedit.util.concurrency.EvenMoreExecutors;
import com.sk89q.worldedit.util.Direction;
import java.util.Map;
import com.fastasyncworldedit.core.extension.factory.TransformFactory;
import com.sk89q.worldedit.extension.factory.PatternFactory;
import com.sk89q.worldedit.extension.factory.MaskFactory;
import com.sk89q.worldedit.extension.factory.ItemFactory;
import com.sk89q.worldedit.extension.factory.BlockFactory;
import com.sk89q.worldedit.util.translation.TranslationManager;
import com.sk89q.worldedit.util.concurrency.LazyReference;
import com.sk89q.worldedit.util.task.Supervisor;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.sk89q.worldedit.session.SessionManager;
import com.sk89q.worldedit.extension.platform.PlatformManager;
import com.sk89q.worldedit.util.eventbus.EventBus;
import org.apache.logging.log4j.Logger;

public final class WorldEdit
{
    public static final Logger logger;
    private static final WorldEdit instance;
    private static String version;
    private final EventBus eventBus;
    private final PlatformManager platformManager;
    @Deprecated
    private final EditSessionFactory editSessionFactory;
    private final SessionManager sessions;
    private final ListeningExecutorService executorService;
    private final Supervisor supervisor;
    private final LazyReference<TranslationManager> translationManager;
    private final BlockFactory blockFactory;
    private final ItemFactory itemFactory;
    private final MaskFactory maskFactory;
    private final PatternFactory patternFactory;
    private final TransformFactory transformFactory;
    private static final Map<String, Direction> NAME_TO_DIRECTION_MAP;
    
    private WorldEdit() {
        this.eventBus = new EventBus();
        this.platformManager = new PlatformManager(this);
        this.editSessionFactory = new EditSessionFactory.EditSessionFactoryImpl();
        this.sessions = new SessionManager(this);
        this.executorService = MoreExecutors.listeningDecorator(EvenMoreExecutors.newBoundedCachedThreadPool(0, 1, 20, "WorldEdit Task Executor - %s"));
        this.supervisor = new SimpleSupervisor();
        this.translationManager = LazyReference.from(() -> new TranslationManager(getInstance().getPlatformManager().queryCapability(Capability.CONFIGURATION).getResourceLoader()));
        this.blockFactory = new BlockFactory(this);
        this.itemFactory = new ItemFactory(this);
        this.maskFactory = new MaskFactory(this);
        this.patternFactory = new PatternFactory(this);
        this.transformFactory = new TransformFactory(this);
        this.eventBus.register(new SchematicsEventListener());
    }
    
    public static WorldEdit getInstance() {
        return WorldEdit.instance;
    }
    
    public PlatformManager getPlatformManager() {
        return this.platformManager;
    }
    
    public EventBus getEventBus() {
        return this.eventBus;
    }
    
    public Supervisor getSupervisor() {
        return this.supervisor;
    }
    
    public ListeningExecutorService getExecutorService() {
        return this.executorService;
    }
    
    public BlockFactory getBlockFactory() {
        return this.blockFactory;
    }
    
    public ItemFactory getItemFactory() {
        return this.itemFactory;
    }
    
    public MaskFactory getMaskFactory() {
        return this.maskFactory;
    }
    
    public PatternFactory getPatternFactory() {
        return this.patternFactory;
    }
    
    public TransformFactory getTransformFactory() {
        return this.transformFactory;
    }
    
    public SessionManager getSessionManager() {
        return this.sessions;
    }
    
    public TranslationManager getTranslationManager() {
        return this.translationManager.getValue();
    }
    
    public File getSafeSaveFile(final Actor actor, final File dir, final String filename, final String defaultExt, final String... extensions) throws FilenameException {
        return this.getSafeFile(actor, dir, filename, defaultExt, extensions, true);
    }
    
    public File getSafeOpenFile(final Actor actor, final File dir, final String filename, final String defaultExt, final String... extensions) throws FilenameException {
        return this.getSafeFile(actor, dir, filename, defaultExt, extensions, false);
    }
    
    private File getSafeFile(@Nullable final Actor actor, final File dir, final String filename, final String defaultExt, String[] extensions, final boolean isSave) throws FilenameException {
        if (extensions != null && extensions.length == 1 && extensions[0] == null) {
            extensions = null;
        }
        File f;
        if (filename.equals("#") && actor != null) {
            if (isSave) {
                f = actor.openFileSaveDialog(extensions);
            }
            else {
                f = actor.openFileOpenDialog(extensions);
            }
            if (f == null) {
                throw new FileSelectionAbortedException(Caption.of("worldedit.error.no-file-selected", new Object[0]));
            }
        }
        else {
            final List<String> exts = (List<String>)((extensions == null) ? ImmutableList.of((Object)defaultExt) : Lists.asList((Object)defaultExt, (Object[])extensions));
            f = this.getSafeFileWithExtensions(dir, filename, exts, isSave);
        }
        try {
            final Path filePath = Paths.get(f.toURI()).normalize();
            final Path dirPath = Paths.get(dir.toURI()).normalize();
            final boolean inDir = filePath.startsWith(dirPath);
            Path existingParent = filePath;
            do {
                existingParent = existingParent.getParent();
            } while (existingParent != null && !existingParent.toFile().exists());
            final boolean isSym = existingParent != null && !existingParent.toRealPath(new LinkOption[0]).equals(existingParent);
            if (!inDir || (!this.getConfiguration().allowSymlinks && isSym)) {
                throw new FilenameResolutionException(filename, Caption.of("worldedit.error.file-resolution.outside-root", new Object[0]));
            }
            return filePath.toFile();
        }
        catch (final IOException | InvalidPathException e) {
            throw new FilenameResolutionException(filename, Caption.of("worldedit.error.file-resolution.resolve-failed", new Object[0]));
        }
    }
    
    private File getSafeFileWithExtensions(final File dir, final String filename, List<String> exts, final boolean isSave) throws InvalidFilenameException {
        if (isSave) {
            if (exts.size() != 1) {
                exts = exts.subList(0, 1);
            }
        }
        else {
            final int dot = filename.lastIndexOf(46);
            if (dot < 0 || dot == filename.length() - 1) {
                final String currentExt = filename.substring(dot + 1);
                if (exts.contains(currentExt) && this.checkFilename(filename)) {
                    final File f = new File(dir, filename);
                    if (f.exists()) {
                        return f;
                    }
                }
            }
        }
        File result = null;
        for (Iterator<String> iter = exts.iterator(); iter.hasNext() && (result == null || (!isSave && !result.exists())); result = this.getSafeFileWithExtension(dir, filename, iter.next())) {}
        if (result == null) {
            throw new InvalidFilenameException(filename, Caption.of("worldedit.error.invalid-filename.invalid-characters", new Object[0]));
        }
        return result;
    }
    
    private File getSafeFileWithExtension(final File dir, String filename, final String extension) {
        if (extension != null) {
            final int dot = filename.lastIndexOf(46);
            if (dot < 0 || dot == filename.length() - 1 || !filename.substring(dot + 1).equalsIgnoreCase(extension)) {
                filename = filename + "." + extension;
            }
        }
        if (!this.checkFilename(filename)) {
            return null;
        }
        return new File(dir, filename);
    }
    
    private boolean checkFilename(final String filename) {
        return filename.matches("^[A-Za-z0-9_\\- \\./\\\\'\\$@~!%\\^\\*\\(\\)\\[\\]\\+\\{\\},\\?]+\\.[A-Za-z0-9]+$");
    }
    
    public void loadMappings() {
        BundledBlockData.getInstance();
        BundledItemData.getInstance();
        LegacyMapper.getInstance();
    }
    
    public void checkMaxRadius(final double radius) throws MaxRadiusException {
        if (this.getConfiguration().maxRadius > 0 && radius > this.getConfiguration().maxRadius) {
            throw new MaxRadiusException();
        }
    }
    
    public void checkMaxBrushRadius(final double radius) throws MaxBrushRadiusException {
        if (this.getConfiguration().maxBrushRadius > 0 && radius > this.getConfiguration().maxBrushRadius) {
            throw new MaxBrushRadiusException();
        }
    }
    
    public void checkMaxBrushRadius(final Expression radius) throws MaxBrushRadiusException {
        final double val = radius.evaluate(new double[0]);
        Preconditions.checkArgument(val >= 0.0, (Object)"Radius must be a positive number.");
        if (this.getConfiguration().maxBrushRadius > 0 && val > this.getConfiguration().maxBrushRadius) {
            throw new MaxBrushRadiusException();
        }
    }
    
    @Deprecated
    public File getWorkingDirectoryFile(final String path) {
        return this.getWorkingDirectoryPath(path).toFile();
    }
    
    public Path getWorkingDirectoryPath(final String path) {
        final Path p = Paths.get(path, new String[0]);
        if (p.isAbsolute()) {
            return p;
        }
        return this.getConfiguration().getWorkingDirectoryPath().resolve(path);
    }
    
    public Path getSchematicsFolderPath() {
        return this.getWorkingDirectoryPath(this.getConfiguration().saveDir);
    }
    
    public BlockVector3 getDirection(@Nullable final Player player, String dirStr) throws UnknownDirectionException {
        dirStr = dirStr.toLowerCase(Locale.ROOT);
        final Direction dir = this.getPlayerDirection(player, dirStr);
        if (dir.isUpright() || dir.isCardinal()) {
            return dir.toBlockVector();
        }
        throw new UnknownDirectionException(dir.name());
    }
    
    public BlockVector3 getDiagonalDirection(@Nullable final Player player, String dirStr) throws UnknownDirectionException {
        dirStr = dirStr.toLowerCase(Locale.ROOT);
        final Direction dir = this.getPlayerDirection(player, dirStr);
        if (dir.isCardinal() || dir.isOrdinal() || dir.isUpright()) {
            return dir.toBlockVector();
        }
        throw new UnknownDirectionException(dir.name());
    }
    
    private Direction getPlayerDirection(@Nullable final Player player, final String dirStr) throws UnknownDirectionException {
        final Direction byName = WorldEdit.NAME_TO_DIRECTION_MAP.get(dirStr);
        if (byName != null) {
            return byName;
        }
        switch (dirStr) {
            case "m":
            case "me":
            case "f":
            case "forward": {
                return this.getDirectionRelative(player, 0);
            }
            case "b":
            case "back": {
                Direction dir = this.getDirectionRelative(player, 180);
                if (dir.isUpright()) {
                    dir = ((dir == Direction.UP) ? Direction.DOWN : Direction.UP);
                }
                return dir;
            }
            case "l":
            case "left": {
                return this.getDirectionRelative(player, -90);
            }
            case "r":
            case "right": {
                return this.getDirectionRelative(player, 90);
            }
            default: {
                throw new UnknownDirectionException(dirStr);
            }
        }
    }
    
    private Direction getDirectionRelative(final Player player, final int yawOffset) throws UnknownDirectionException {
        if (player != null) {
            return player.getCardinalDirection(yawOffset);
        }
        throw new UnknownDirectionException("Only a player can use relative directions");
    }
    
    public void flushBlockBag(final Actor actor, final EditSession editSession) {
        final BlockBag blockBag = editSession.getBlockBag();
        if (blockBag != null) {
            blockBag.flushChanges();
        }
        final Map<BlockType, Integer> missingBlocks = editSession.popMissingBlocks();
        if (!missingBlocks.isEmpty()) {
            final TextComponent.Builder str = TextComponent.builder();
            str.append("Missing these blocks: ");
            final int size = missingBlocks.size();
            int i = 0;
            for (final Map.Entry<BlockType, Integer> blockTypeIntegerEntry : missingBlocks.entrySet()) {
                str.append(blockTypeIntegerEntry.getKey().getRichName());
                ((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)str).append(" [Amt: ")).append(String.valueOf(blockTypeIntegerEntry.getValue())).append("]");
                if (++i != size) {
                    str.append(", ");
                }
            }
            actor.printError(((ComponentBuilder<Component, B>)str).build());
        }
    }
    
    public boolean handleArmSwing(final Player player) {
        final PlayerInputEvent event = new PlayerInputEvent(player, InputType.PRIMARY);
        this.getEventBus().post(event);
        return event.isCancelled();
    }
    
    public boolean handleRightClick(final Player player) {
        final PlayerInputEvent event = new PlayerInputEvent(player, InputType.SECONDARY);
        this.getEventBus().post(event);
        return event.isCancelled();
    }
    
    @Deprecated
    public boolean handleBlockRightClick(final Player player, final Location clicked) {
        return this.handleBlockRightClick(player, clicked, null);
    }
    
    public boolean handleBlockRightClick(final Player player, final Location clicked, @Nullable final Direction face) {
        final BlockInteractEvent event = new BlockInteractEvent(player, clicked, face, Interaction.OPEN);
        this.getEventBus().post(event);
        return event.isCancelled();
    }
    
    @Deprecated
    public boolean handleBlockLeftClick(final Player player, final Location clicked) {
        return this.handleBlockLeftClick(player, clicked, null);
    }
    
    public boolean handleBlockLeftClick(final Player player, final Location clicked, @Nullable final Direction face) {
        final BlockInteractEvent event = new BlockInteractEvent(player, clicked, face, Interaction.HIT);
        this.getEventBus().post(event);
        return event.isCancelled();
    }
    
    public void runScript(final Player player, final File f, final String[] args) throws WorldEditException {
        final String filename = f.getPath();
        final int index = filename.lastIndexOf(46);
        final String ext = filename.substring(index + 1);
        if (!ext.equalsIgnoreCase("js")) {
            player.print(Caption.of("worldedit.script.unsupported", new Object[0]));
            return;
        }
        String script;
        try {
            InputStream file;
            if (!f.exists()) {
                file = WorldEdit.class.getResourceAsStream("craftscripts/" + filename);
                if (file == null) {
                    player.print(Caption.of("worldedit.script.file-not-found", TextComponent.of(filename)));
                    return;
                }
            }
            else {
                file = new FileInputStream(f);
            }
            final DataInputStream in = new DataInputStream(file);
            final byte[] data = new byte[in.available()];
            in.readFully(data);
            in.close();
            script = new String(data, 0, data.length, StandardCharsets.UTF_8);
        }
        catch (final IOException e) {
            player.print(Caption.of("worldedit.script.read-error", TextComponent.of(e.getMessage())));
            return;
        }
        final LocalSession session = this.getSessionManager().get(player);
        final CraftScriptContext scriptContext = new CraftScriptContext(this, this.getPlatformManager().queryCapability(Capability.USER_COMMANDS), this.getConfiguration(), session, player, args);
        CraftScriptEngine engine;
        try {
            engine = new RhinoCraftScriptEngine();
        }
        catch (final NoClassDefFoundError ignored) {
            player.print(Caption.of("worldedit.script.no-script-engine", new Object[0]));
            return;
        }
        engine.setTimeLimit(this.getConfiguration().scriptTimeout);
        final Map<String, Object> vars = new HashMap<String, Object>();
        vars.put("argv", args);
        vars.put("context", scriptContext);
        vars.put("player", player);
        try {
            engine.evaluate(script, filename, vars);
        }
        catch (final ScriptException e2) {
            if (!(Throwables.getRootCause((Throwable)e2) instanceof ReturnException)) {
                player.print(Caption.of("worldedit.script.failed", TextComponent.of(e2.getMessage())));
                WorldEdit.logger.warn("Failed to execute script", (Throwable)e2);
            }
        }
        catch (final NumberFormatException | WorldEditException e3) {
            throw e3;
        }
        catch (final Throwable e4) {
            player.print(Caption.of("worldedit.script.failed-console", TextComponent.of(e4.getClass().getCanonicalName())));
            WorldEdit.logger.warn("Failed to execute script", e4);
        }
        finally {
            for (final EditSession editSession : scriptContext.getEditSessions()) {
                editSession.close();
                session.remember(editSession);
            }
        }
    }
    
    public LocalConfiguration getConfiguration() {
        return this.getPlatformManager().getConfiguration();
    }
    
    @Deprecated
    public EditSessionFactory getEditSessionFactory() {
        return this.editSessionFactory;
    }
    
    public EditSessionBuilder newEditSessionBuilder() {
        return new EditSessionBuilder(this.eventBus);
    }
    
    public EditSession newEditSession(@Nullable final World world) {
        return this.newEditSessionBuilder().world(world).build();
    }
    
    public <A extends Actor & Locatable> EditSession newEditSession(final A locatableActor) {
        return this.newEditSessionBuilder().locatableActor(locatableActor).build();
    }
    
    public static String getVersion() {
        if (WorldEdit.version != null) {
            return WorldEdit.version;
        }
        final WorldEditManifest manifest = WorldEditManifest.load();
        return WorldEdit.version = manifest.getWorldEditVersion();
    }
    
    static {
        logger = LogManagerCompat.getLogger();
        instance = new WorldEdit();
        getVersion();
        final SetMultimap<Direction, String> directionNames = (SetMultimap<Direction, String>)HashMultimap.create();
        final Iterator<Direction> iterator = Direction.valuesOf(Direction.Flag.CARDINAL | Direction.Flag.UPRIGHT).iterator();
        Direction direction = null;
        String name = null;
        while (iterator.hasNext()) {
            direction = iterator.next();
            name = direction.name().toLowerCase(Locale.ROOT);
            for (int i = 1; i <= name.length(); ++i) {
                directionNames.put((Object)direction, (Object)name.substring(0, i));
            }
        }
        final ImmutableMap.Builder<String, Direction> nameToDirectionMap = (ImmutableMap.Builder<String, Direction>)ImmutableMap.builder();
        for (final Direction direction2 : directionNames.keySet()) {
            directionNames.get((Object)direction2).forEach(name -> nameToDirectionMap.put((Object)name, (Object)direction));
        }
        for (Direction direction2 : ImmutableList.of((Object)Direction.NORTH, (Object)Direction.SOUTH)) {
            for (Direction diagonal : ImmutableList.of((Object)Direction.WEST, (Object)Direction.EAST)) {
                for (String dirName : directionNames.get((Object)direction2)) {
                    for (String diagName : directionNames.get((Object)diagonal)) {
                        nameToDirectionMap.put(dirName + diagName, (Object)Direction.valueOf(direction2.name() + diagonal.name()));
                    }
                }
            }
        }
        NAME_TO_DIRECTION_MAP = (Map)nameToDirectionMap.build();
    }
}
