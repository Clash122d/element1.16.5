// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.schematic;

import kotlin.jdk7.AutoCloseableKt;
import kotlin.Unit;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.session.ClipboardHolder;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import com.sk89q.worldedit.WorldEdit;
import org.jetbrains.annotations.NotNull;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u000e\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/comets/schematic/Schematic;", "", "clipboard", "Lcom/sk89q/worldedit/extent/clipboard/Clipboard;", "worldEdit", "Lcom/sk89q/worldedit/WorldEdit;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "<init>", "(Lcom/sk89q/worldedit/extent/clipboard/Clipboard;Lcom/sk89q/worldedit/WorldEdit;Lru/elementcraft/commons/paper/concurrent/BukkitThread;)V", "paste", "", "location", "Lorg/bukkit/Location;", "doPaste", "element-comets" })
public final class Schematic
{
    @NotNull
    private final Clipboard clipboard;
    @NotNull
    private final WorldEdit worldEdit;
    @NotNull
    private final BukkitThread bukkitThread;
    
    @Inject
    public Schematic(@Assisted @NotNull final Clipboard clipboard, @NotNull final WorldEdit worldEdit, @NotNull final BukkitThread bukkitThread) {
        Intrinsics.checkNotNullParameter((Object)clipboard, "clipboard");
        Intrinsics.checkNotNullParameter((Object)worldEdit, "worldEdit");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        this.clipboard = clipboard;
        this.worldEdit = worldEdit;
        this.bukkitThread = bukkitThread;
    }
    
    public final void paste(@NotNull final Location location) {
        Intrinsics.checkNotNullParameter((Object)location, "location");
        this.bukkitThread.execute(Schematic::paste$lambda$0);
    }
    
    private final void doPaste(final Location location) {
        final ClipboardHolder clipboardHolder = new ClipboardHolder(this.clipboard);
        final AutoCloseable autoCloseable = (AutoCloseable)this.worldEdit.newEditSession(BukkitAdapter.adapt(location.getWorld()));
        Throwable t = null;
        try {
            final EditSession it = (EditSession)autoCloseable;
            final int n = 0;
            Operations.complete(clipboardHolder.createPaste((Extent)it).to(BlockVector3.at(location.getX(), location.getY(), location.getZ())).ignoreAirBlocks(false).build());
            final Unit instance = Unit.INSTANCE;
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            AutoCloseableKt.closeFinally(autoCloseable, t);
        }
    }
    
    private static final Unit paste$lambda$0(final Schematic this$0, final Location $location) {
        this$0.doPaste($location);
        return Unit.INSTANCE;
    }
}
