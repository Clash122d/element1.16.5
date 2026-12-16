// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.configuration;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import java.util.List;
import org.bukkit.block.Biome;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000F
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0002\b\u0002
                                                   \u0002\u0010 
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0018
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010	\u001a\u00020\b\u0012\u000e\b\u0002\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J	\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J	\u0010!\u001a\u00020\bH\u00c6\u0003J	\u0010"\u001a\u00020\bH\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0003J	\u0010$\u001a\u00020\fH\u00c6\u0003J	\u0010%\u001a\u00020\u000fH\u00c6\u0003J[\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010	\u001a\u00020\b2\u000e\b\u0002\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010*\u001a\u00020+H\u00d6\u0001J	\u0010,\u001a\u00020\fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010	\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\f¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-""" }, d2 = { "Lru/elementcraft/dailytasks/configuration/Configuration;", "", "messages", "Lru/elementcraft/dailytasks/configuration/Messages;", "acceptedBiomes", "", "Lorg/bukkit/block/Biome;", "defaultTaskReward", "", "bonusTaskReward", "bonusTaskCommands", "", "", "completedToastCommand", "gui", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "<init>", "(Lru/elementcraft/dailytasks/configuration/Messages;Ljava/util/Set;JJLjava/util/List;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;)V", "getMessages", "()Lru/elementcraft/dailytasks/configuration/Messages;", "getAcceptedBiomes", "()Ljava/util/Set;", "getDefaultTaskReward", "()J", "getBonusTaskReward", "getBonusTaskCommands", "()Ljava/util/List;", "getCompletedToastCommand", "()Ljava/lang/String;", "getGui", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        Configuration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 Configuration.kt
                        ru/elementcraft/dailytasks/configuration/Configuration
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,112:1
                        1557#2:113
                        1628#2,3:114
                        1557#2:117
                        1628#2,3:118
                        1557#2:121
                        1628#2,3:122
                        1557#2:125
                        1628#2,3:126
                        1557#2:129
                        1628#2,3:130
                        1557#2:133
                        1628#2,3:134
                        *S KotlinDebug
                        *F
                        + 1 Configuration.kt
                        ru/elementcraft/dailytasks/configuration/Configuration
                        *L
                        42#1:113
                        42#1:114,3
                        53#1:117
                        53#1:118,3
                        62#1:121
                        62#1:122,3
                        74#1:125
                        74#1:126,3
                        85#1:129
                        85#1:130,3
                        94#1:133
                        94#1:134,3
                        *E
                        """ })
public final class Configuration
{
    @NotNull
    private final Messages messages;
    @NotNull
    private final Set<Biome> acceptedBiomes;
    private final long defaultTaskReward;
    private final long bonusTaskReward;
    @NotNull
    private final List<String> bonusTaskCommands;
    @NotNull
    private final String completedToastCommand;
    @NotNull
    private final MenuTemplate gui;
    
    public Configuration(@NotNull final Messages messages, @NotNull final Set<? extends Biome> acceptedBiomes, final long defaultTaskReward, final long bonusTaskReward, @NotNull final List<String> bonusTaskCommands, @NotNull final String completedToastCommand, @NotNull final MenuTemplate gui) {
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)acceptedBiomes, "acceptedBiomes");
        Intrinsics.checkNotNullParameter((Object)bonusTaskCommands, "bonusTaskCommands");
        Intrinsics.checkNotNullParameter((Object)completedToastCommand, "completedToastCommand");
        Intrinsics.checkNotNullParameter((Object)gui, "gui");
        this.messages = messages;
        this.acceptedBiomes = (Set<Biome>)acceptedBiomes;
        this.defaultTaskReward = defaultTaskReward;
        this.bonusTaskReward = bonusTaskReward;
        this.bonusTaskCommands = bonusTaskCommands;
        this.completedToastCommand = completedToastCommand;
        this.gui = gui;
    }
    
    @NotNull
    public final Messages getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final Set<Biome> getAcceptedBiomes() {
        return this.acceptedBiomes;
    }
    
    public final long getDefaultTaskReward() {
        return this.defaultTaskReward;
    }
    
    public final long getBonusTaskReward() {
        return this.bonusTaskReward;
    }
    
    @NotNull
    public final List<String> getBonusTaskCommands() {
        return this.bonusTaskCommands;
    }
    
    @NotNull
    public final String getCompletedToastCommand() {
        return this.completedToastCommand;
    }
    
    @NotNull
    public final MenuTemplate getGui() {
        return this.gui;
    }
    
    @NotNull
    public final Messages component1() {
        return this.messages;
    }
    
    @NotNull
    public final Set<Biome> component2() {
        return this.acceptedBiomes;
    }
    
    public final long component3() {
        return this.defaultTaskReward;
    }
    
    public final long component4() {
        return this.bonusTaskReward;
    }
    
    @NotNull
    public final List<String> component5() {
        return this.bonusTaskCommands;
    }
    
    @NotNull
    public final String component6() {
        return this.completedToastCommand;
    }
    
    @NotNull
    public final MenuTemplate component7() {
        return this.gui;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final Messages messages, @NotNull final Set<? extends Biome> acceptedBiomes, final long defaultTaskReward, final long bonusTaskReward, @NotNull final List<String> bonusTaskCommands, @NotNull final String completedToastCommand, @NotNull final MenuTemplate gui) {
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)acceptedBiomes, "acceptedBiomes");
        Intrinsics.checkNotNullParameter((Object)bonusTaskCommands, "bonusTaskCommands");
        Intrinsics.checkNotNullParameter((Object)completedToastCommand, "completedToastCommand");
        Intrinsics.checkNotNullParameter((Object)gui, "gui");
        return new Configuration(messages, acceptedBiomes, defaultTaskReward, bonusTaskReward, bonusTaskCommands, completedToastCommand, gui);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(messages=" + this.messages + ", acceptedBiomes=" + this.acceptedBiomes + ", defaultTaskReward=" + this.defaultTaskReward + ", bonusTaskReward=" + this.bonusTaskReward + ", bonusTaskCommands=" + this.bonusTaskCommands + ", completedToastCommand=" + this.completedToastCommand + ", gui=" + this.gui;
    }
    
    @Override
    public int hashCode() {
        int result = this.messages.hashCode();
        result = result * 31 + this.acceptedBiomes.hashCode();
        result = result * 31 + Long.hashCode(this.defaultTaskReward);
        result = result * 31 + Long.hashCode(this.bonusTaskReward);
        result = result * 31 + this.bonusTaskCommands.hashCode();
        result = result * 31 + this.completedToastCommand.hashCode();
        result = result * 31 + this.gui.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return Intrinsics.areEqual((Object)this.messages, (Object)configuration.messages) && Intrinsics.areEqual((Object)this.acceptedBiomes, (Object)configuration.acceptedBiomes) && this.defaultTaskReward == configuration.defaultTaskReward && this.bonusTaskReward == configuration.bonusTaskReward && Intrinsics.areEqual((Object)this.bonusTaskCommands, (Object)configuration.bonusTaskCommands) && Intrinsics.areEqual((Object)this.completedToastCommand, (Object)configuration.completedToastCommand) && Intrinsics.areEqual((Object)this.gui, (Object)configuration.gui);
    }
    
    public Configuration() {
        this(null, null, 0L, 0L, null, null, null, 127, null);
    }
}
