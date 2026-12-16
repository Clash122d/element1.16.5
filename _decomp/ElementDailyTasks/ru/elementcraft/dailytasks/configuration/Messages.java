// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.configuration;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.ComponentLike;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J	\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\f¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/dailytasks/configuration/Messages;", "", "tasksWereReset", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "taskClaimSuccess", "", "taskClaimFailureAlreadyClaimed", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/lang/String;Ljava/lang/String;)V", "getTasksWereReset", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getTaskClaimSuccess", "()Ljava/lang/String;", "getTaskClaimFailureAlreadyClaimed", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "element-daily-tasks" })
public final class Messages
{
    @NotNull
    private final ComponentWrapper tasksWereReset;
    @NotNull
    private final String taskClaimSuccess;
    @NotNull
    private final String taskClaimFailureAlreadyClaimed;
    
    public Messages(@NotNull final ComponentWrapper tasksWereReset, @NotNull final String taskClaimSuccess, @NotNull final String taskClaimFailureAlreadyClaimed) {
        Intrinsics.checkNotNullParameter((Object)tasksWereReset, "tasksWereReset");
        Intrinsics.checkNotNullParameter((Object)taskClaimSuccess, "taskClaimSuccess");
        Intrinsics.checkNotNullParameter((Object)taskClaimFailureAlreadyClaimed, "taskClaimFailureAlreadyClaimed");
        this.tasksWereReset = tasksWereReset;
        this.taskClaimSuccess = taskClaimSuccess;
        this.taskClaimFailureAlreadyClaimed = taskClaimFailureAlreadyClaimed;
    }
    
    @NotNull
    public final ComponentWrapper getTasksWereReset() {
        return this.tasksWereReset;
    }
    
    @NotNull
    public final String getTaskClaimSuccess() {
        return this.taskClaimSuccess;
    }
    
    @NotNull
    public final String getTaskClaimFailureAlreadyClaimed() {
        return this.taskClaimFailureAlreadyClaimed;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.tasksWereReset;
    }
    
    @NotNull
    public final String component2() {
        return this.taskClaimSuccess;
    }
    
    @NotNull
    public final String component3() {
        return this.taskClaimFailureAlreadyClaimed;
    }
    
    @NotNull
    public final Messages copy(@NotNull final ComponentWrapper tasksWereReset, @NotNull final String taskClaimSuccess, @NotNull final String taskClaimFailureAlreadyClaimed) {
        Intrinsics.checkNotNullParameter((Object)tasksWereReset, "tasksWereReset");
        Intrinsics.checkNotNullParameter((Object)taskClaimSuccess, "taskClaimSuccess");
        Intrinsics.checkNotNullParameter((Object)taskClaimFailureAlreadyClaimed, "taskClaimFailureAlreadyClaimed");
        return new Messages(tasksWereReset, taskClaimSuccess, taskClaimFailureAlreadyClaimed);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Messages(tasksWereReset=" + this.tasksWereReset + ", taskClaimSuccess=" + this.taskClaimSuccess + ", taskClaimFailureAlreadyClaimed=" + this.taskClaimFailureAlreadyClaimed;
    }
    
    @Override
    public int hashCode() {
        int result = this.tasksWereReset.hashCode();
        result = result * 31 + this.taskClaimSuccess.hashCode();
        result = result * 31 + this.taskClaimFailureAlreadyClaimed.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Messages)) {
            return false;
        }
        final Messages messages = (Messages)other;
        return Intrinsics.areEqual((Object)this.tasksWereReset, (Object)messages.tasksWereReset) && Intrinsics.areEqual((Object)this.taskClaimSuccess, (Object)messages.taskClaimSuccess) && Intrinsics.areEqual((Object)this.taskClaimFailureAlreadyClaimed, (Object)messages.taskClaimFailureAlreadyClaimed);
    }
    
    public Messages() {
        this(null, null, null, 7, null);
    }
}
