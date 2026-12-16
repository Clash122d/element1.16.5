// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.war;

import kotlin.jvm.internal.Reflection;
import org.bukkit.entity.Player;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import kotlin.Unit;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.paper.ExtensionsKt;
import me.lucko.helper.Schedulers;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.clans.model.war.stage.WarProcessStage;
import ru.elementcraft.commons.paper.SmartLifoCompositeTerminable;
import org.slf4j.Logger;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.assistedinject.MatchmakingWarProcessStageFactory;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000V
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u000b
                                                   \u0002\b
                                                   
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b\u0018\u00002\u00020\u0001BI\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010!\u001a\u00020"J\u0006\u0010#\u001a\u00020"J\u000e\u0010$\u001a\u00020"2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020"2\u0006\u0010%\u001a\u00020&J\u000e\u0010(\u001a\u00020"2\u0006\u0010%\u001a\u00020&J\u000e\u0010)\u001a\u00020"2\u0006\u0010%\u001a\u00020&J\u000e\u0010*\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&J\b\u0010+\u001a\u00020"H\u0002J\u0010\u0010,\u001a\u00020"2\u0006\u0010-\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020	8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002
                                                   \u0000R\u000e\u0010 \u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006.""" }, d2 = { "Lru/elementcraft/clans/model/war/WarProcess;", "", "firstClanId", "", "secondClanId", "matchmakingWarProcessStageFactory", "Lru/elementcraft/clans/assistedinject/MatchmakingWarProcessStageFactory;", "messagesConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "logger", "Lorg/slf4j/Logger;", "<init>", "(IILru/elementcraft/clans/assistedinject/MatchmakingWarProcessStageFactory;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "activeLock", "value", "", "active", "getActive", "()Z", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "compositeTerminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "currentStage", "Lru/elementcraft/clans/model/war/stage/WarProcessStage;", "currentStageLock", "start", "", "forceStop", "join", "player", "Lorg/bukkit/entity/Player;", "toggleSpectating", "markReady", "markUnready", "isWarMember", "checkCurrentStageResult", "stopProcess", "force", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        WarProcess.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 WarProcess.kt
                        ru/elementcraft/clans/model/war/WarProcess
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,121:1
                        1#2:122
                        *E
                        """ })
public final class WarProcess
{
    private final int firstClanId;
    private final int secondClanId;
    @NotNull
    private final MatchmakingWarProcessStageFactory matchmakingWarProcessStageFactory;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messagesConfiguration;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Logger logger;
    @NotNull
    private final Object activeLock;
    private boolean active;
    @NotNull
    private final SmartLifoCompositeTerminable compositeTerminable;
    private WarProcessStage currentStage;
    @NotNull
    private final Object currentStageLock;
    
    @Inject
    public WarProcess(@Assisted("firstClanId") final int firstClanId, @Assisted("secondClanId") final int secondClanId, @NotNull final MatchmakingWarProcessStageFactory matchmakingWarProcessStageFactory, @NotNull final ConfigurationProvider<MessagesConfiguration> messagesConfiguration, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)matchmakingWarProcessStageFactory, "matchmakingWarProcessStageFactory");
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.firstClanId = firstClanId;
        this.secondClanId = secondClanId;
        this.matchmakingWarProcessStageFactory = matchmakingWarProcessStageFactory;
        this.messagesConfiguration = messagesConfiguration;
        this.configurationProvider = configurationProvider;
        this.logger = logger;
        this.activeLock = new Object();
        this.active = true;
        this.compositeTerminable = new SmartLifoCompositeTerminable(this.logger, (Duration)null, 2, (DefaultConstructorMarker)null);
        this.currentStageLock = new Object();
    }
    
    public final boolean getActive() {
        return this.active;
    }
    
    private final MessagesConfiguration getMessages() {
        return (MessagesConfiguration)this.messagesConfiguration.get();
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    public final void start() {
        synchronized (this.currentStageLock) {
            final int n = 0;
            if (this.currentStage != null) {
                final int n2 = 0;
                throw new IllegalArgumentException("First stage already initialized".toString());
            }
            this.currentStage = this.matchmakingWarProcessStageFactory.create(this.firstClanId, this.secondClanId);
            WarProcessStage currentStage;
            if ((currentStage = this.currentStage) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                currentStage = null;
            }
            currentStage.start();
            final TaskBuilder.ThreadContextual async = Schedulers.builder().async();
            Intrinsics.checkNotNullExpressionValue((Object)async, "async(...)");
            ExtensionsKt.every(async, this.getConfig().getWars().getWarStatusCheckPeriod()).run(WarProcess::start$lambda$2$lambda$1).bindWith((TerminableConsumer)this.compositeTerminable);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void forceStop() {
        this.stopProcess(true);
    }
    
    public final void join(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        synchronized (this.currentStageLock) {
            final int n = 0;
            WarProcessStage currentStage;
            if ((currentStage = this.currentStage) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                currentStage = null;
            }
            currentStage.join(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void toggleSpectating(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        synchronized (this.currentStageLock) {
            final int n = 0;
            WarProcessStage currentStage;
            if ((currentStage = this.currentStage) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                currentStage = null;
            }
            currentStage.toggleSpectating(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void markReady(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        synchronized (this.currentStageLock) {
            final int n = 0;
            WarProcessStage currentStage;
            if ((currentStage = this.currentStage) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                currentStage = null;
            }
            currentStage.markReady(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void markUnready(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        synchronized (this.currentStageLock) {
            final int n = 0;
            WarProcessStage currentStage;
            if ((currentStage = this.currentStage) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                currentStage = null;
            }
            currentStage.markUnready(player);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final boolean isWarMember(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        synchronized (this.currentStageLock) {
            final int n = 0;
            WarProcessStage currentStage;
            if ((currentStage = this.currentStage) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                currentStage = null;
            }
            return currentStage.isWarMember(player);
        }
    }
    
    private final void checkCurrentStageResult() {
        synchronized (this.activeLock) {
            final int n = 0;
            if (!this.active) {
                return;
            }
            synchronized (this.currentStageLock) {
                final int n2 = 0;
                WarProcessStage currentStage;
                if ((currentStage = this.currentStage) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                    currentStage = null;
                }
                final WarProcessStage.Result result = currentStage.getResult();
                if (result == null) {
                    return;
                }
                if (result instanceof WarProcessStage.StopWarResult) {
                    this.logger.info("Handled war stage result: StopWarResult");
                    this.stopProcess(false);
                }
                else if (result instanceof final WarProcessStage.StartNewStageResult startNewStageResult) {
                    this.logger.info("Handled war stage result: StartNewStageResult{" + Reflection.getOrCreateKotlinClass((Class)startNewStageResult.getNewStage().getClass()).getSimpleName());
                    WarProcessStage currentStage2;
                    if ((currentStage2 = this.currentStage) == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                        currentStage2 = null;
                    }
                    currentStage2.stop(false);
                    this.currentStage = ((WarProcessStage.StartNewStageResult)result).getNewStage();
                    WarProcessStage currentStage3;
                    if ((currentStage3 = this.currentStage) == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                        currentStage3 = null;
                    }
                    currentStage3.start();
                }
                final Unit instance = Unit.INSTANCE;
            }
            final Unit instance2 = Unit.INSTANCE;
        }
    }
    
    private final void stopProcess(final boolean force) {
        synchronized (this.activeLock) {
            final int n = 0;
            if (!this.active) {
                return;
            }
            this.active = false;
            synchronized (this.currentStageLock) {
                final int n2 = 0;
                if (this.currentStage != null) {
                    WarProcessStage currentStage;
                    if ((currentStage = this.currentStage) == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentStage");
                        currentStage = null;
                    }
                    currentStage.stop(force);
                }
                this.compositeTerminable.close();
                final Unit instance = Unit.INSTANCE;
            }
            final Unit instance2 = Unit.INSTANCE;
        }
    }
    
    private static final void start$lambda$2$lambda$1(final WarProcess this$0) {
        this$0.checkCurrentStageResult();
    }
}
