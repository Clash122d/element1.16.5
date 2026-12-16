// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\fH\u00c6\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003Jz\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00c6\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\u0006H\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0005\u0010\u0010R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012R\u0017\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u000b\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006&" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/Audio;", "", "fileId", "", "fileUniqueId", "duration", "", "performer", "title", "fileName", "mimeType", "fileSize", "", "thumbnail", "Lru/elementcraft/commons/__libraries__/telegrambot/model/PhotoSize;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/pengrad/telegrambot/model/PhotoSize;)V", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/String;", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Lcom/pengrad/telegrambot/model/PhotoSize;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/pengrad/telegrambot/model/PhotoSize;)Lcom/pengrad/telegrambot/model/Audio;", "equals", "", "other", "hashCode", "toString", "library" })
public final class Audio
{
    @Nullable
    private final String fileId;
    @Nullable
    private final String fileUniqueId;
    @Nullable
    private final Integer duration;
    @Nullable
    private final String performer;
    @Nullable
    private final String title;
    @Nullable
    private final String fileName;
    @Nullable
    private final String mimeType;
    @Nullable
    private final Long fileSize;
    @Nullable
    private final PhotoSize thumbnail;
    
    public Audio(@Nullable final String fileId, @Nullable final String fileUniqueId, @Nullable final Integer duration, @Nullable final String performer, @Nullable final String title, @Nullable final String fileName, @Nullable final String mimeType, @Nullable final Long fileSize, @Nullable final PhotoSize thumbnail) {
        this.fileId = fileId;
        this.fileUniqueId = fileUniqueId;
        this.duration = duration;
        this.performer = performer;
        this.title = title;
        this.fileName = fileName;
        this.mimeType = mimeType;
        this.fileSize = fileSize;
        this.thumbnail = thumbnail;
    }
    
    @JvmName(name = "fileId")
    @Nullable
    public final String fileId() {
        return this.fileId;
    }
    
    @JvmName(name = "fileUniqueId")
    @Nullable
    public final String fileUniqueId() {
        return this.fileUniqueId;
    }
    
    @JvmName(name = "duration")
    @Nullable
    public final Integer duration() {
        return this.duration;
    }
    
    @JvmName(name = "performer")
    @Nullable
    public final String performer() {
        return this.performer;
    }
    
    @JvmName(name = "title")
    @Nullable
    public final String title() {
        return this.title;
    }
    
    @JvmName(name = "fileName")
    @Nullable
    public final String fileName() {
        return this.fileName;
    }
    
    @JvmName(name = "mimeType")
    @Nullable
    public final String mimeType() {
        return this.mimeType;
    }
    
    @JvmName(name = "fileSize")
    @Nullable
    public final Long fileSize() {
        return this.fileSize;
    }
    
    @JvmName(name = "thumbnail")
    @Nullable
    public final PhotoSize thumbnail() {
        return this.thumbnail;
    }
    
    @Nullable
    public final String component1() {
        return this.fileId;
    }
    
    @Nullable
    public final String component2() {
        return this.fileUniqueId;
    }
    
    @Nullable
    public final Integer component3() {
        return this.duration;
    }
    
    @Nullable
    public final String component4() {
        return this.performer;
    }
    
    @Nullable
    public final String component5() {
        return this.title;
    }
    
    @Nullable
    public final String component6() {
        return this.fileName;
    }
    
    @Nullable
    public final String component7() {
        return this.mimeType;
    }
    
    @Nullable
    public final Long component8() {
        return this.fileSize;
    }
    
    @Nullable
    public final PhotoSize component9() {
        return this.thumbnail;
    }
    
    @NotNull
    public final Audio copy(@Nullable final String fileId, @Nullable final String fileUniqueId, @Nullable final Integer duration, @Nullable final String performer, @Nullable final String title, @Nullable final String fileName, @Nullable final String mimeType, @Nullable final Long fileSize, @Nullable final PhotoSize thumbnail) {
        return new Audio(fileId, fileUniqueId, duration, performer, title, fileName, mimeType, fileSize, thumbnail);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Audio(fileId=" + this.fileId + ", fileUniqueId=" + this.fileUniqueId + ", duration=" + this.duration + ", performer=" + this.performer + ", title=" + this.title + ", fileName=" + this.fileName + ", mimeType=" + this.mimeType + ", fileSize=" + this.fileSize + ", thumbnail=" + this.thumbnail + ')';
    }
    
    @Override
    public int hashCode() {
        int result = (this.fileId == null) ? 0 : this.fileId.hashCode();
        result = result * 31 + ((this.fileUniqueId == null) ? 0 : this.fileUniqueId.hashCode());
        result = result * 31 + ((this.duration == null) ? 0 : this.duration.hashCode());
        result = result * 31 + ((this.performer == null) ? 0 : this.performer.hashCode());
        result = result * 31 + ((this.title == null) ? 0 : this.title.hashCode());
        result = result * 31 + ((this.fileName == null) ? 0 : this.fileName.hashCode());
        result = result * 31 + ((this.mimeType == null) ? 0 : this.mimeType.hashCode());
        result = result * 31 + ((this.fileSize == null) ? 0 : this.fileSize.hashCode());
        result = result * 31 + ((this.thumbnail == null) ? 0 : this.thumbnail.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Audio)) {
            return false;
        }
        final Audio audio = (Audio)other;
        return Intrinsics.areEqual(this.fileId, audio.fileId) && Intrinsics.areEqual(this.fileUniqueId, audio.fileUniqueId) && Intrinsics.areEqual(this.duration, audio.duration) && Intrinsics.areEqual(this.performer, audio.performer) && Intrinsics.areEqual(this.title, audio.title) && Intrinsics.areEqual(this.fileName, audio.fileName) && Intrinsics.areEqual(this.mimeType, audio.mimeType) && Intrinsics.areEqual(this.fileSize, audio.fileSize) && Intrinsics.areEqual(this.thumbnail, audio.thumbnail);
    }
    
    public Audio() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
