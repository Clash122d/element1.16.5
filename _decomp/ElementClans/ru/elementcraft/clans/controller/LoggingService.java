// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import org.bukkit.Material;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import java.time.Instant;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import kotlin.text.Charsets;
import kotlin.io.path.PathsKt;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.universal.ExtensionsKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import java.util.function.Function;
import kotlin.jvm.internal.Reflection;
import java.nio.file.Path;
import java.util.concurrent.ExecutorService;
import kotlin.reflect.KClass;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import me.lucko.helper.terminable.Terminable;
import ru.elementcraft.clans.model.logging.LogEntry;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   \b\u0007\u0018\u00002\u00020\u0001:	\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\u00020	2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0012\u0010\u0006\u001a\u00060\u0007R\u00020\u0000X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lorg/bukkit/plugin/Plugin;)V", "repository", "Lru/elementcraft/clans/controller/LoggingService$LogRepository;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "log", "obj", "Lru/elementcraft/clans/model/logging/LogEntry;", "LogRepository", "ExperienceEarnActive", "ExperienceEarnPassive", "ExchangeSellOperation", "BankDepositOperation", "BuyBoostOperation", "BuyLevelOperation", "ClanCreateOperation", "ClanDisbandOperation", "element-clans" })
public final class LoggingService implements TerminableModule
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final LogRepository repository;
    
    @Inject
    public LoggingService(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.plugin = plugin;
        this.repository = new LogRepository();
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        consumer.bind((AutoCloseable)this.repository);
    }
    
    public final void log(@NotNull final LogEntry obj) {
        Intrinsics.checkNotNullParameter((Object)obj, "obj");
        this.repository.write(obj);
    }
    
    public static final /* synthetic */ Plugin access$getPlugin$p(final LoggingService $this) {
        return $this.plugin;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000@
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0004
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R"\u0010\u0004\u001a\u0016\u0012\f\u0012
                                                       \u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010	\u001a\u00020
                                                       X\u0082\u000e¢\u0006\u0002
                                                       \u0000R\u0016\u0010\u000b\u001a
                                                        \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$LogRepository;", "Lme/lucko/helper/terminable/Terminable;", "<init>", "(Lru/elementcraft/clans/controller/LoggingService;)V", "workingThreads", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/reflect/KClass;", "Lru/elementcraft/clans/model/logging/LogEntry;", "Ljava/util/concurrent/ExecutorService;", "isShuttingDown", "", "logsFolder", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "write", "", "obj", "close", "doWrite", "format", "", "instant", "Ljava/time/Instant;", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            LoggingService.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 LoggingService.kt
                            ru/elementcraft/clans/controller/LoggingService$LogRepository
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,156:1
                            1863#2,2:157
                            *S KotlinDebug
                            *F
                            + 1 LoggingService.kt
                            ru/elementcraft/clans/controller/LoggingService$LogRepository
                            *L
                            57#1:157,2
                            *E
                            """ })
    private final class LogRepository implements Terminable
    {
        @NotNull
        private final ConcurrentHashMap<KClass<? extends LogEntry>, ExecutorService> workingThreads;
        private boolean isShuttingDown;
        private final Path logsFolder;
        
        public LogRepository() {
            this.workingThreads = new ConcurrentHashMap<KClass<? extends LogEntry>, ExecutorService>();
            this.logsFolder = LoggingService.access$getPlugin$p(LoggingService.this).getDataFolder().toPath().resolve("logs");
        }
        
        public final void write(@NotNull final LogEntry obj) {
            Intrinsics.checkNotNullParameter((Object)obj, "obj");
            if (!this.isShuttingDown) {
                this.workingThreads.computeIfAbsent((KClass<? extends LogEntry>)Reflection.getOrCreateKotlinClass((Class)obj.getClass()), LogRepository::write$lambda$1).submit(LogRepository::write$lambda$2);
            }
        }
        
        public void close() {
            this.isShuttingDown = true;
            final Collection<ExecutorService> values = this.workingThreads.values();
            Intrinsics.checkNotNullExpressionValue((Object)values, "<get-values>(...)");
            final Iterable $this$forEach$iv = values;
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final ExecutorService it = (ExecutorService)element$iv;
                final int n = 0;
                it.shutdown();
                Intrinsics.checkNotNull((Object)it);
                final ExecutorService executorService = it;
                final Duration.Companion companion = Duration.Companion;
                ExtensionsKt.awaitTermination-HG0u8IE(executorService, DurationKt.toDuration(10, DurationUnit.SECONDS));
            }
        }
        
        public final void doWrite(@NotNull final LogEntry obj) {
            Intrinsics.checkNotNullParameter((Object)obj, "obj");
            final Path file = this.logsFolder.resolve(obj.getFileName());
            Intrinsics.checkNotNull((Object)file);
            PathsKt.createParentDirectories(file, new FileAttribute[0]);
            PathsKt.writeText(file, (CharSequence)(System.lineSeparator() + "[" + this.format(obj.getDate()) + "] " + obj.getSerializer().invoke()), Charsets.UTF_8, new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.APPEND });
        }
        
        private final String format(final Instant instant) {
            return ExtensionsKt.format(instant, DateTimeFormatters.Companion.getYearMouthDayHourMinuteSecond());
        }
        
        private static final ExecutorService write$lambda$0(final KClass <unused var>) {
            Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
            return Executors.newSingleThreadExecutor();
        }
        
        private static final ExecutorService write$lambda$1(final Function1 $tmp0, final Object p0) {
            return (ExecutorService)$tmp0.invoke(p0);
        }
        
        private static final void write$lambda$2(final LogRepository this$0, final LogEntry $obj) {
            this$0.doWrite($obj);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000:
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0010\u0006
                                                       \u0002\b\u000b
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J	\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J	\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$ExperienceEarnActive;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "amount", "", "<init>", "(Ljava/time/Instant;Ljava/lang/String;D)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getAmount", "()D", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
    public static final class ExperienceEarnActive implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        private final double amount;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public ExperienceEarnActive(@NotNull final Instant date, @NotNull final String playerName, final double amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            this.date = date;
            this.playerName = playerName;
            this.amount = amount;
            this.fileName = "experience_earn_passive.txt";
            this.serializer = (Function0<String>)ExperienceEarnActive::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        public final double getAmount() {
            return this.amount;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        public final double component3() {
            return this.amount;
        }
        
        @NotNull
        public final ExperienceEarnActive copy(@NotNull final Instant date, @NotNull final String playerName, final double amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            return new ExperienceEarnActive(date, playerName, amount);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ExperienceEarnActive(date=" + this.date + ", playerName=" + this.playerName + ", amount=" + this.amount;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + Double.hashCode(this.amount);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceEarnActive)) {
                return false;
            }
            final ExperienceEarnActive experienceEarnActive = (ExperienceEarnActive)other;
            return Intrinsics.areEqual((Object)this.date, (Object)experienceEarnActive.date) && Intrinsics.areEqual((Object)this.playerName, (Object)experienceEarnActive.playerName) && Double.compare(this.amount, experienceEarnActive.amount) == 0;
        }
        
        private static final String serializer$lambda$0(final ExperienceEarnActive this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u043f\u0430\u0441\u0441\u0438\u0432\u043d\u043e \u0437\u0430\u0440\u0430\u0431\u043e\u0442\u0430\u043b " + this$0.amount;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000:
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0010\u0006
                                                       \u0002\b\u000b
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J	\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J	\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$ExperienceEarnPassive;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "amount", "", "<init>", "(Ljava/time/Instant;Ljava/lang/String;D)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getAmount", "()D", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
    public static final class ExperienceEarnPassive implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        private final double amount;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public ExperienceEarnPassive(@NotNull final Instant date, @NotNull final String playerName, final double amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            this.date = date;
            this.playerName = playerName;
            this.amount = amount;
            this.fileName = "experience_earn_active.txt";
            this.serializer = (Function0<String>)ExperienceEarnPassive::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        public final double getAmount() {
            return this.amount;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        public final double component3() {
            return this.amount;
        }
        
        @NotNull
        public final ExperienceEarnPassive copy(@NotNull final Instant date, @NotNull final String playerName, final double amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            return new ExperienceEarnPassive(date, playerName, amount);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ExperienceEarnPassive(date=" + this.date + ", playerName=" + this.playerName + ", amount=" + this.amount;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + Double.hashCode(this.amount);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceEarnPassive)) {
                return false;
            }
            final ExperienceEarnPassive experienceEarnPassive = (ExperienceEarnPassive)other;
            return Intrinsics.areEqual((Object)this.date, (Object)experienceEarnPassive.date) && Intrinsics.areEqual((Object)this.playerName, (Object)experienceEarnPassive.playerName) && Double.compare(this.amount, experienceEarnPassive.amount) == 0;
        }
        
        private static final String serializer$lambda$0(final ExperienceEarnPassive this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u0430\u043a\u0442\u0438\u0432\u043d\u043e \u0437\u0430\u0440\u0430\u0431\u043e\u0442\u0430\u043b " + this$0.amount;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000@
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u0006
                                                       \u0002\b\r
                                                       \u0002\u0018\u0002
                                                       \u0002\b\b
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	¢\u0006\u0004\b
                                                       \u0010\u000bJ	\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J	\u0010\u001d\u001a\u00020	H\u00c6\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010"H\u00d6\u0003J	\u0010#\u001a\u00020$H\u00d6\u0001J	\u0010%\u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$ExchangeSellOperation;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "item", "Lorg/bukkit/Material;", "amount", "", "<init>", "(Ljava/time/Instant;Ljava/lang/String;Lorg/bukkit/Material;D)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getItem", "()Lorg/bukkit/Material;", "getAmount", "()D", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
    public static final class ExchangeSellOperation implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        @NotNull
        private final Material item;
        private final double amount;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public ExchangeSellOperation(@NotNull final Instant date, @NotNull final String playerName, @NotNull final Material item, final double amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)item, "item");
            this.date = date;
            this.playerName = playerName;
            this.item = item;
            this.amount = amount;
            this.fileName = "exchange_sells.txt";
            this.serializer = (Function0<String>)ExchangeSellOperation::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        @NotNull
        public final Material getItem() {
            return this.item;
        }
        
        public final double getAmount() {
            return this.amount;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        @NotNull
        public final Material component3() {
            return this.item;
        }
        
        public final double component4() {
            return this.amount;
        }
        
        @NotNull
        public final ExchangeSellOperation copy(@NotNull final Instant date, @NotNull final String playerName, @NotNull final Material item, final double amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)item, "item");
            return new ExchangeSellOperation(date, playerName, item, amount);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ExchangeSellOperation(date=" + this.date + ", playerName=" + this.playerName + ", item=" + this.item + ", amount=" + this.amount;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + this.item.hashCode();
            result = result * 31 + Double.hashCode(this.amount);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExchangeSellOperation)) {
                return false;
            }
            final ExchangeSellOperation exchangeSellOperation = (ExchangeSellOperation)other;
            return Intrinsics.areEqual((Object)this.date, (Object)exchangeSellOperation.date) && Intrinsics.areEqual((Object)this.playerName, (Object)exchangeSellOperation.playerName) && this.item == exchangeSellOperation.item && Double.compare(this.amount, exchangeSellOperation.amount) == 0;
        }
        
        private static final String serializer$lambda$0(final ExchangeSellOperation this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u043f\u0440\u043e\u0434\u0430\u043b " + this$0.item + " \u0438 \u0437\u0430\u0440\u0430\u0431\u043e\u0442\u0430\u043b " + this$0.amount;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000<
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002
                                                       \u0002\u0010	
                                                       \u0002\b\f
                                                       \u0002\u0018\u0002
                                                       \u0002\b\b
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                       J	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001b\u001a\u00020\bH\u00c6\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0003J	\u0010!\u001a\u00020"H\u00d6\u0001J	\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$BankDepositOperation;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "clanName", "amount", "", "<init>", "(Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;J)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getClanName", "getAmount", "()J", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
    public static final class BankDepositOperation implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        @NotNull
        private final String clanName;
        private final long amount;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public BankDepositOperation(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName, final long amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            this.date = date;
            this.playerName = playerName;
            this.clanName = clanName;
            this.amount = amount;
            this.fileName = "bank_deposits.txt";
            this.serializer = (Function0<String>)BankDepositOperation::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        @NotNull
        public final String getClanName() {
            return this.clanName;
        }
        
        public final long getAmount() {
            return this.amount;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        @NotNull
        public final String component3() {
            return this.clanName;
        }
        
        public final long component4() {
            return this.amount;
        }
        
        @NotNull
        public final BankDepositOperation copy(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName, final long amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            return new BankDepositOperation(date, playerName, clanName, amount);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "BankDepositOperation(date=" + this.date + ", playerName=" + this.playerName + ", clanName=" + this.clanName + ", amount=" + this.amount;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + this.clanName.hashCode();
            result = result * 31 + Long.hashCode(this.amount);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BankDepositOperation)) {
                return false;
            }
            final BankDepositOperation bankDepositOperation = (BankDepositOperation)other;
            return Intrinsics.areEqual((Object)this.date, (Object)bankDepositOperation.date) && Intrinsics.areEqual((Object)this.playerName, (Object)bankDepositOperation.playerName) && Intrinsics.areEqual((Object)this.clanName, (Object)bankDepositOperation.clanName) && this.amount == bankDepositOperation.amount;
        }
        
        private static final String serializer$lambda$0(final BankDepositOperation this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u0432\u043b\u043e\u0436\u0438\u043b " + this$0.amount + " \u0432 \u0431\u0430\u043d\u043a \u043a\u043b\u0430\u043d\u0430 " + this$0.clanName;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00006
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\f
                                                       \u0002\u0018\u0002
                                                       \u0002\b\b
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                       J	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001b\u001a\u00020\bH\u00c6\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0003J	\u0010!\u001a\u00020\bH\u00d6\u0001J	\u0010"\u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$BuyBoostOperation;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "clanName", "amount", "", "<init>", "(Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;I)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getClanName", "getAmount", "()I", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "element-clans" })
    public static final class BuyBoostOperation implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        @NotNull
        private final String clanName;
        private final int amount;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public BuyBoostOperation(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName, final int amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            this.date = date;
            this.playerName = playerName;
            this.clanName = clanName;
            this.amount = amount;
            this.fileName = "buy_boost.txt";
            this.serializer = (Function0<String>)BuyBoostOperation::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        @NotNull
        public final String getClanName() {
            return this.clanName;
        }
        
        public final int getAmount() {
            return this.amount;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        @NotNull
        public final String component3() {
            return this.clanName;
        }
        
        public final int component4() {
            return this.amount;
        }
        
        @NotNull
        public final BuyBoostOperation copy(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName, final int amount) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            return new BuyBoostOperation(date, playerName, clanName, amount);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "BuyBoostOperation(date=" + this.date + ", playerName=" + this.playerName + ", clanName=" + this.clanName + ", amount=" + this.amount;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + this.clanName.hashCode();
            result = result * 31 + Integer.hashCode(this.amount);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BuyBoostOperation)) {
                return false;
            }
            final BuyBoostOperation buyBoostOperation = (BuyBoostOperation)other;
            return Intrinsics.areEqual((Object)this.date, (Object)buyBoostOperation.date) && Intrinsics.areEqual((Object)this.playerName, (Object)buyBoostOperation.playerName) && Intrinsics.areEqual((Object)this.clanName, (Object)buyBoostOperation.clanName) && this.amount == buyBoostOperation.amount;
        }
        
        private static final String serializer$lambda$0(final BuyBoostOperation this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u043a\u0443\u043f\u0438\u043b " + this$0.amount + " \u0431\u0443\u0441\u0442\u043e\u0432 \u0434\u043b\u044f \u043a\u043b\u0430\u043d\u0430 " + this$0.clanName;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00004
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u000b
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J	\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J	\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$BuyLevelOperation;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "clanName", "<init>", "(Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getClanName", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
    public static final class BuyLevelOperation implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        @NotNull
        private final String clanName;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public BuyLevelOperation(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            this.date = date;
            this.playerName = playerName;
            this.clanName = clanName;
            this.fileName = "buy_levels.txt";
            this.serializer = (Function0<String>)BuyLevelOperation::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        @NotNull
        public final String getClanName() {
            return this.clanName;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        @NotNull
        public final String component3() {
            return this.clanName;
        }
        
        @NotNull
        public final BuyLevelOperation copy(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            return new BuyLevelOperation(date, playerName, clanName);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "BuyLevelOperation(date=" + this.date + ", playerName=" + this.playerName + ", clanName=" + this.clanName;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + this.clanName.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BuyLevelOperation)) {
                return false;
            }
            final BuyLevelOperation buyLevelOperation = (BuyLevelOperation)other;
            return Intrinsics.areEqual((Object)this.date, (Object)buyLevelOperation.date) && Intrinsics.areEqual((Object)this.playerName, (Object)buyLevelOperation.playerName) && Intrinsics.areEqual((Object)this.clanName, (Object)buyLevelOperation.clanName);
        }
        
        private static final String serializer$lambda$0(final BuyLevelOperation this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u043a\u0443\u043f\u0438\u043b \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u0434\u043b\u044f \u043a\u043b\u0430\u043d\u0430 " + this$0.clanName;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00004
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u000b
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J	\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J	\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$ClanCreateOperation;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "clanName", "<init>", "(Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getClanName", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
    public static final class ClanCreateOperation implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        @NotNull
        private final String clanName;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public ClanCreateOperation(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            this.date = date;
            this.playerName = playerName;
            this.clanName = clanName;
            this.fileName = "clan_create.txt";
            this.serializer = (Function0<String>)ClanCreateOperation::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        @NotNull
        public final String getClanName() {
            return this.clanName;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        @NotNull
        public final String component3() {
            return this.clanName;
        }
        
        @NotNull
        public final ClanCreateOperation copy(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            return new ClanCreateOperation(date, playerName, clanName);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ClanCreateOperation(date=" + this.date + ", playerName=" + this.playerName + ", clanName=" + this.clanName;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + this.clanName.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClanCreateOperation)) {
                return false;
            }
            final ClanCreateOperation clanCreateOperation = (ClanCreateOperation)other;
            return Intrinsics.areEqual((Object)this.date, (Object)clanCreateOperation.date) && Intrinsics.areEqual((Object)this.playerName, (Object)clanCreateOperation.playerName) && Intrinsics.areEqual((Object)this.clanName, (Object)clanCreateOperation.clanName);
        }
        
        private static final String serializer$lambda$0(final ClanCreateOperation this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u0441\u043e\u0437\u0434\u0430\u043b \u043a\u043b\u0430\u043d " + this$0.clanName;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00004
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u000b
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J	\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J	\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u0005X\u0096D¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0096\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f""" }, d2 = { "Lru/elementcraft/clans/controller/LoggingService$ClanDisbandOperation;", "Lru/elementcraft/clans/model/logging/LogEntry;", "date", "Ljava/time/Instant;", "playerName", "", "clanName", "<init>", "(Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/time/Instant;", "getPlayerName", "()Ljava/lang/String;", "getClanName", "fileName", "getFileName", "serializer", "Lkotlin/Function0;", "getSerializer", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "element-clans" })
    public static final class ClanDisbandOperation implements LogEntry
    {
        @NotNull
        private final Instant date;
        @NotNull
        private final String playerName;
        @NotNull
        private final String clanName;
        @NotNull
        private final String fileName;
        @NotNull
        private final Function0<String> serializer;
        
        public ClanDisbandOperation(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            this.date = date;
            this.playerName = playerName;
            this.clanName = clanName;
            this.fileName = "clan_disband.txt";
            this.serializer = (Function0<String>)ClanDisbandOperation::serializer$lambda$0;
        }
        
        @NotNull
        @Override
        public Instant getDate() {
            return this.date;
        }
        
        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }
        
        @NotNull
        public final String getClanName() {
            return this.clanName;
        }
        
        @NotNull
        @Override
        public String getFileName() {
            return this.fileName;
        }
        
        @NotNull
        @Override
        public Function0<String> getSerializer() {
            return this.serializer;
        }
        
        @NotNull
        public final Instant component1() {
            return this.date;
        }
        
        @NotNull
        public final String component2() {
            return this.playerName;
        }
        
        @NotNull
        public final String component3() {
            return this.clanName;
        }
        
        @NotNull
        public final ClanDisbandOperation copy(@NotNull final Instant date, @NotNull final String playerName, @NotNull final String clanName) {
            Intrinsics.checkNotNullParameter((Object)date, "date");
            Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
            Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
            return new ClanDisbandOperation(date, playerName, clanName);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ClanDisbandOperation(date=" + this.date + ", playerName=" + this.playerName + ", clanName=" + this.clanName;
        }
        
        @Override
        public int hashCode() {
            int result = this.date.hashCode();
            result = result * 31 + this.playerName.hashCode();
            result = result * 31 + this.clanName.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClanDisbandOperation)) {
                return false;
            }
            final ClanDisbandOperation clanDisbandOperation = (ClanDisbandOperation)other;
            return Intrinsics.areEqual((Object)this.date, (Object)clanDisbandOperation.date) && Intrinsics.areEqual((Object)this.playerName, (Object)clanDisbandOperation.playerName) && Intrinsics.areEqual((Object)this.clanName, (Object)clanDisbandOperation.clanName);
        }
        
        private static final String serializer$lambda$0(final ClanDisbandOperation this$0) {
            return "\u0418\u0433\u0440\u043e\u043a " + this$0.playerName + " \u0440\u0430\u0441\u0444\u043e\u0440\u043c\u0438\u0440\u043e\u0432\u0430\u043b \u043a\u043b\u0430\u043d " + this$0.clanName;
        }
    }
}
