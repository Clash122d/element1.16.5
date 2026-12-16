// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher.thread;

import ru.elementcraft.comets.comet.Comet;
import java.util.Iterator;
import ru.elementcraft.commons.universal.util.IntRange;
import java.util.Map;
import org.bukkit.Location;
import ru.elementcraft.comets.schematic.Schematic;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import org.slf4j.Logger;
import ru.elementcraft.comets.schematic.SchematicLoader;
import ru.elementcraft.comets.watcher.CometWatcher;
import ru.elementcraft.comets.watcher.handler.CometDamageHandler;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.watcher.CometWatchSession;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.universal.timer.TimerRunnable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/comets/watcher/thread/CometUpdaterThread;", "Lru/elementcraft/commons/universal/timer/TimerRunnable;", "cometWatchSession", "Lru/elementcraft/comets/watcher/CometWatchSession;", "cometDamageHandler", "Lru/elementcraft/comets/watcher/handler/CometDamageHandler;", "cometWatcher", "Lru/elementcraft/comets/watcher/CometWatcher;", "schematicLoader", "Lru/elementcraft/comets/schematic/SchematicLoader;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/comets/watcher/CometWatchSession;Lru/elementcraft/comets/watcher/handler/CometDamageHandler;Lru/elementcraft/comets/watcher/CometWatcher;Lru/elementcraft/comets/schematic/SchematicLoader;Lorg/slf4j/Logger;)V", "lastSchematicName", "", "run", "", "updateSchematic", "", "schematicNameForHealthLevel", "healthPercent", "", "comet", "Lru/elementcraft/comets/comet/Comet;", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometUpdaterThread.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometUpdaterThread.kt
                        ru/elementcraft/comets/watcher/thread/CometUpdaterThread
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,57:1
                        1#2:58
                        *E
                        """ })
public final class CometUpdaterThread implements TimerRunnable
{
    @NotNull
    private final CometWatchSession cometWatchSession;
    @NotNull
    private final CometDamageHandler cometDamageHandler;
    @NotNull
    private final CometWatcher cometWatcher;
    @NotNull
    private final SchematicLoader schematicLoader;
    @NotNull
    private final Logger logger;
    @NotNull
    private String lastSchematicName;
    
    @Inject
    public CometUpdaterThread(@Assisted @NotNull final CometWatchSession cometWatchSession, @Assisted @NotNull final CometDamageHandler cometDamageHandler, @NotNull final CometWatcher cometWatcher, @NotNull final SchematicLoader schematicLoader, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)cometWatchSession, "cometWatchSession");
        Intrinsics.checkNotNullParameter((Object)cometDamageHandler, "cometDamageHandler");
        Intrinsics.checkNotNullParameter((Object)cometWatcher, "cometWatcher");
        Intrinsics.checkNotNullParameter((Object)schematicLoader, "schematicLoader");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.cometWatchSession = cometWatchSession;
        this.cometDamageHandler = cometDamageHandler;
        this.cometWatcher = cometWatcher;
        this.schematicLoader = schematicLoader;
        this.logger = logger;
        this.lastSchematicName = "";
    }
    
    public void run() {
        final boolean isUpdated = this.updateSchematic();
        if (this.comet().healthPercent() == 0) {
            this.cometWatcher.destroyComet();
            return;
        }
        if (isUpdated) {
            this.cometDamageHandler.startNewStage();
        }
    }
    
    private final boolean updateSchematic() {
        final String schematicName = this.schematicNameForHealthLevel(this.comet().healthPercent());
        boolean b;
        if (Intrinsics.areEqual((Object)this.lastSchematicName, (Object)schematicName)) {
            b = false;
        }
        else {
            boolean b2;
            try {
                final Schematic load = this.schematicLoader.load(schematicName);
                final Location add = this.comet().getCraterCenter().clone().add(0.0, 8.0, 0.0);
                Intrinsics.checkNotNullExpressionValue((Object)add, "add(...)");
                load.paste(add);
                this.lastSchematicName = schematicName;
                this.logger.debug("Successfully applied schematic {}", (Object)schematicName);
                b2 = true;
            }
            catch (final Exception e) {
                this.logger.error("Failed to load and paste schematic", (Throwable)e);
                throw new RuntimeException(e);
            }
            b = b2;
        }
        return b;
    }
    
    private final String schematicNameForHealthLevel(final double healthPercent) {
        while (true) {
            for (final Object next : this.cometWatchSession.getComet().getConfig().getSchematics().entrySet()) {
                final Map.Entry it = (Map.Entry)next;
                final int n = 0;
                if (it.getKey().inside((int)healthPercent)) {
                    final Map.Entry entry2;
                    final Map.Entry entry = entry2 = (Map.Entry)next;
                    Intrinsics.checkNotNull((Object)entry2);
                    return (String)entry.getValue();
                }
            }
            Map.Entry entry2;
            final Map.Entry entry = entry2 = null;
            continue;
        }
    }
    
    private final Comet comet() {
        return this.cometWatchSession.getComet();
    }
}
