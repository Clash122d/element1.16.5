// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u00020\u00038\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/ForceReply;", "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/Keyboard;", "selective", "", "inputFieldPlaceholder", "", "(ZLjava/lang/String;)V", "force_reply", "()Ljava/lang/String;", "setInputFieldPlaceholder", "(Ljava/lang/String;)V", "()Z", "setSelective", "(Z)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "library" })
public final class ForceReply extends Keyboard
{
    private boolean selective;
    @Nullable
    private String inputFieldPlaceholder;
    private final boolean force_reply;
    
    @JvmOverloads
    public ForceReply(final boolean selective, @Nullable final String inputFieldPlaceholder) {
        this.selective = selective;
        this.inputFieldPlaceholder = inputFieldPlaceholder;
        this.force_reply = true;
    }
    
    @JvmName(name = "selective")
    public final boolean selective() {
        return this.selective;
    }
    
    public final void setSelective(final boolean <set-?>) {
        this.selective = <set-?>;
    }
    
    @JvmName(name = "inputFieldPlaceholder")
    @Nullable
    public final String inputFieldPlaceholder() {
        return this.inputFieldPlaceholder;
    }
    
    public final void setInputFieldPlaceholder(@Nullable final String <set-?>) {
        this.inputFieldPlaceholder = <set-?>;
    }
    
    @NotNull
    public final ForceReply inputFieldPlaceholder(@Nullable final String inputFieldPlaceholder) {
        this.inputFieldPlaceholder = inputFieldPlaceholder;
        return this;
    }
    
    @NotNull
    public final ForceReply selective(final boolean selective) {
        this.selective = selective;
        return this;
    }
    
    public final boolean component1() {
        return this.selective;
    }
    
    @Nullable
    public final String component2() {
        return this.inputFieldPlaceholder;
    }
    
    @NotNull
    public final ForceReply copy(final boolean selective, @Nullable final String inputFieldPlaceholder) {
        return new ForceReply(selective, inputFieldPlaceholder);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ForceReply(selective=" + this.selective + ", inputFieldPlaceholder=" + this.inputFieldPlaceholder + ')';
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.selective);
        result = result * 31 + ((this.inputFieldPlaceholder == null) ? 0 : this.inputFieldPlaceholder.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForceReply)) {
            return false;
        }
        final ForceReply forceReply = (ForceReply)other;
        return this.selective == forceReply.selective && Intrinsics.areEqual(this.inputFieldPlaceholder, forceReply.inputFieldPlaceholder);
    }
    
    @JvmOverloads
    public ForceReply(final boolean selective) {
        this(selective, null, 2, null);
    }
    
    @JvmOverloads
    public ForceReply() {
        this(false, null, 3, null);
    }
}
