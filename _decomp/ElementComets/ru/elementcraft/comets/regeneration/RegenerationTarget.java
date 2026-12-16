// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.regeneration;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import java.util.Iterator;
import ru.elementcraft.commons.paper.FastWorldInteractions;
import kotlin.Unit;
import kotlin.NoWhenBranchMatchedException;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.commons.paper.world.task.ReplaceAllBlocksTask;
import ru.elementcraft.commons.paper.world.BukkitTaskManager;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.paper.area.Area;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.world.wrapper.BlockInformation;
import java.util.Collection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000P
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001fBK\b\u0007\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\u001e\u001a\u00020\u0006R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002
                                                   \u0000¨\u0006 """ }, d2 = { "Lru/elementcraft/comets/regeneration/RegenerationTarget;", "", "blocks", "", "Lru/elementcraft/commons/paper/world/wrapper/BlockInformation;", "regenerationArea", "Lru/elementcraft/commons/paper/area/Area;", "nonPlayerArea", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "bukkitTaskManager", "Lru/elementcraft/commons/paper/world/BukkitTaskManager;", "<init>", "(Ljava/util/Collection;Lru/elementcraft/commons/paper/area/Area;Lru/elementcraft/commons/paper/area/Area;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/paper/concurrent/BukkitThread;Lru/elementcraft/commons/paper/world/BukkitTaskManager;)V", "value", "Lru/elementcraft/comets/regeneration/RegenerationTarget$State;", "state", "getState", "()Lru/elementcraft/comets/regeneration/RegenerationTarget$State;", "stateLock", "task", "Lru/elementcraft/commons/paper/world/task/ReplaceAllBlocksTask;", "startRegenerationIfNotStarted", "", "startRegeneration", "", "finishNow", "targetArea", "State", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        RegenerationTarget.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 RegenerationTarget.kt
                        ru/elementcraft/comets/regeneration/RegenerationTarget
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,90:1
                        1#2:91
                        1863#3,2:92
                        1863#3,2:94
                        *S KotlinDebug
                        *F
                        + 1 RegenerationTarget.kt
                        ru/elementcraft/comets/regeneration/RegenerationTarget
                        *L
                        58#1:92,2
                        64#1:94,2
                        *E
                        """ })
public final class RegenerationTarget
{
    @NotNull
    private final Collection<BlockInformation> blocks;
    @NotNull
    private final Area regenerationArea;
    @NotNull
    private final Area nonPlayerArea;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final BukkitThread bukkitThread;
    @NotNull
    private final BukkitTaskManager bukkitTaskManager;
    @NotNull
    private State state;
    @NotNull
    private final Object stateLock;
    private ReplaceAllBlocksTask task;
    
    @Inject
    public RegenerationTarget(@Assisted @NotNull final Collection<BlockInformation> blocks, @Assisted("regenerationArea") @NotNull final Area regenerationArea, @Assisted("nonPlayerArea") @NotNull final Area nonPlayerArea, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final BukkitThread bukkitThread, @NotNull final BukkitTaskManager bukkitTaskManager) {
        Intrinsics.checkNotNullParameter((Object)blocks, "blocks");
        Intrinsics.checkNotNullParameter((Object)regenerationArea, "regenerationArea");
        Intrinsics.checkNotNullParameter((Object)nonPlayerArea, "nonPlayerArea");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        Intrinsics.checkNotNullParameter((Object)bukkitTaskManager, "bukkitTaskManager");
        this.blocks = blocks;
        this.regenerationArea = regenerationArea;
        this.nonPlayerArea = nonPlayerArea;
        this.configurationProvider = configurationProvider;
        this.bukkitThread = bukkitThread;
        this.bukkitTaskManager = bukkitTaskManager;
        this.state = State.IDLE;
        this.stateLock = new Object();
    }
    
    @NotNull
    public final State getState() {
        return this.state;
    }
    
    public final boolean startRegenerationIfNotStarted() {
        synchronized (this.stateLock) {
            final int n = 0;
            boolean b;
            if (this.state == State.IDLE) {
                this.startRegeneration();
                b = true;
            }
            else {
                b = false;
            }
            return b;
        }
    }
    
    public final void startRegeneration() {
        synchronized (this.stateLock) {
            final int n = 0;
            if (this.state != State.IDLE) {
                final int n2 = 0;
                throw new IllegalStateException("Regeneration already started".toString());
            }
            this.state = State.RUNNING;
            this.task = this.bukkitTaskManager.replaceBlocks((Collection)this.blocks, ((Configuration)this.configurationProvider.get()).getPerfomance().getSetBlocksPerTick());
            ReplaceAllBlocksTask task;
            if ((task = this.task) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
                task = null;
            }
            task.run().thenRun(RegenerationTarget::startRegeneration$lambda$4$lambda$3);
        }
    }
    
    public final void finishNow() {
        synchronized (this.stateLock) {
            final int n = 0;
            switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
                case 1: {
                    this.bukkitThread.execute(RegenerationTarget::finishNow$lambda$9$lambda$6);
                    break;
                }
                case 2: {
                    this.bukkitThread.execute(RegenerationTarget::finishNow$lambda$9$lambda$8);
                    break;
                }
                case 3: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            this.state = State.FINISHED;
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    @NotNull
    public final Area nonPlayerArea() {
        return this.nonPlayerArea;
    }
    
    @NotNull
    public final Area targetArea() {
        return this.regenerationArea;
    }
    
    private static final void startRegeneration$lambda$4$lambda$3(final RegenerationTarget this$0) {
        synchronized (this$0.stateLock) {
            final int n = 0;
            this$0.state = State.FINISHED;
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    private static final Unit finishNow$lambda$9$lambda$6(final RegenerationTarget this$0) {
        final Iterable $this$forEach$iv = this$0.blocks;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final BlockInformation it = (BlockInformation)element$iv;
            final int n = 0;
            FastWorldInteractions.Companion.setBlock(it);
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit finishNow$lambda$9$lambda$8(final RegenerationTarget this$0) {
        ReplaceAllBlocksTask task;
        if ((task = this$0.task) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("task");
            task = null;
        }
        task.cancel();
        ReplaceAllBlocksTask task2;
        if ((task2 = this$0.task) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("task");
            task2 = null;
        }
        final Iterable $this$forEach$iv = task2.remainingBlocks();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final BlockInformation it = (BlockInformation)element$iv;
            final int n = 0;
            FastWorldInteractions.Companion.setBlock(it);
        }
        return Unit.INSTANCE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\f
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/comets/regeneration/RegenerationTarget$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "RUNNING", "FINISHED", "element-comets" })
    public enum State
    {
        IDLE, 
        RUNNING, 
        FINISHED;
        
        private static final /* synthetic */ State[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        @NotNull
        public static EnumEntries<State> getEntries() {
            return (EnumEntries<State>)State.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])State.$VALUES);
        }
    }
}
