// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task;

import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.ContextualSerializer;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import kotlin.Lazy;
import java.util.UUID;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;

@Serializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000V
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B0\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0017\u0010\u0004\u001a\u0013\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fBE\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010	\u001a\u0004\u0018\u00010
                                                   \u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u001a\u0010\u0019\u001a\u0013\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J	\u0010\u001a\u001a\u00020
                                                   H\u00c6\u0003J8\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010	\u001a\u00020
                                                   H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001f\u001a\u00020\u000eH\u00d6\u0001J	\u0010 \u001a\u00020
                                                   H\u00d6\u0001J%\u0010!\u001a\u00020"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R"\u0010\u0004\u001a\u0013\u0012	\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "progress", "", "Ljava/util/UUID;", "Lkotlinx/serialization/Contextual;", "", "internalData", "", "<init>", "(Lru/elementcraft/dailytasks/model/task/TaskType;Ljava/util/Map;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILru/elementcraft/dailytasks/model/task/TaskType;Ljava/util/Map;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "getProgress", "()Ljava/util/Map;", "getInternalData", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$element_daily_tasks", "$serializer", "Companion", "element-daily-tasks" })
public final class SerializedTaskData
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final TaskType type = type;
    @NotNull
    private final Map<UUID, Long> progress = progress;
    @NotNull
    private final String internalData = internalData;
    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers;
    
    public SerializedTaskData(@NotNull final TaskType type, @NotNull final Map<UUID, Long> progress, @NotNull final String internalData) {
        Intrinsics.checkNotNullParameter((Object)type, "type");
        Intrinsics.checkNotNullParameter((Object)progress, "progress");
        Intrinsics.checkNotNullParameter((Object)internalData, "internalData");
        this.type = type;
        this.progress = progress;
        this.internalData = internalData;
    }
    
    @NotNull
    public final TaskType getType() {
        return this.type;
    }
    
    @NotNull
    public final Map<UUID, Long> getProgress() {
        return this.progress;
    }
    
    @NotNull
    public final String getInternalData() {
        return this.internalData;
    }
    
    @NotNull
    public final TaskType component1() {
        return this.type;
    }
    
    @NotNull
    public final Map<UUID, Long> component2() {
        return this.progress;
    }
    
    @NotNull
    public final String component3() {
        return this.internalData;
    }
    
    @NotNull
    public final SerializedTaskData copy(@NotNull final TaskType type, @NotNull final Map<UUID, Long> progress, @NotNull final String internalData) {
        Intrinsics.checkNotNullParameter((Object)type, "type");
        Intrinsics.checkNotNullParameter((Object)progress, "progress");
        Intrinsics.checkNotNullParameter((Object)internalData, "internalData");
        return new SerializedTaskData(type, progress, internalData);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SerializedTaskData(type=" + this.type + ", progress=" + this.progress + ", internalData=" + this.internalData;
    }
    
    @Override
    public int hashCode() {
        int result = this.type.hashCode();
        result = result * 31 + this.progress.hashCode();
        result = result * 31 + this.internalData.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SerializedTaskData)) {
            return false;
        }
        final SerializedTaskData serializedTaskData = (SerializedTaskData)other;
        return this.type == serializedTaskData.type && Intrinsics.areEqual((Object)this.progress, (Object)serializedTaskData.progress) && Intrinsics.areEqual((Object)this.internalData, (Object)serializedTaskData.internalData);
    }
    
    static {
        Companion = new Companion(null);
        $childSerializers = new Lazy[] { LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("ru.elementcraft.dailytasks.model.task.TaskType", (Enum[])TaskType.values())), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new LinkedHashMapSerializer((KSerializer)new ContextualSerializer(Reflection.getOrCreateKotlinClass((Class)UUID.class), (KSerializer)null, new KSerializer[0]), (KSerializer)LongSerializer.INSTANCE)), null };
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0016
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/SerializedTaskData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lru/elementcraft/dailytasks/model/task/SerializedTaskData;", "element-daily-tasks" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final KSerializer<SerializedTaskData> serializer() {
            return (KSerializer<SerializedTaskData>)$serializer.INSTANCE;
        }
    }
}
