// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/CopyTextButton;", "", "text", "", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "library" })
public final class CopyTextButton
{
    @NotNull
    private final String text;
    
    public CopyTextButton(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }
    
    @NotNull
    public final String getText() {
        return this.text;
    }
    
    @NotNull
    public final String component1() {
        return this.text;
    }
    
    @NotNull
    public final CopyTextButton copy(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new CopyTextButton(text);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CopyTextButton(text=" + this.text + ')';
    }
    
    @Override
    public int hashCode() {
        return this.text.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof CopyTextButton && Intrinsics.areEqual(this.text, ((CopyTextButton)other).text));
    }
}
