// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.AnvilGUI;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012
                                                   \b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010	J\u000e\u0010\u0010\u001a
                                                    \u0012*\u0004\u0018\u00010\u00110\u0011J	\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052
                                                   \b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J	\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/InputMenuTemplate;", "", "initialText", "", "leftItem", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "middleItem", "rightItem", "<init>", "(Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V", "getInitialText", "()Ljava/lang/String;", "getLeftItem", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getMiddleItem", "getRightItem", "toBuilder", "Lru/elementcraft/commons/__libraries__/net/wesjd/anvilgui/AnvilGUI$Builder;", "kotlin.jvm.PlatformType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "paper" })
public final class InputMenuTemplate
{
    @NotNull
    private final String initialText;
    @NotNull
    private final ItemConfiguration leftItem;
    @Nullable
    private final ItemConfiguration middleItem;
    @Nullable
    private final ItemConfiguration rightItem;
    
    public InputMenuTemplate(@NotNull final String initialText, @NotNull final ItemConfiguration leftItem, @Nullable final ItemConfiguration middleItem, @Nullable final ItemConfiguration rightItem) {
        Intrinsics.checkNotNullParameter(initialText, "initialText");
        Intrinsics.checkNotNullParameter(leftItem, "leftItem");
        this.initialText = initialText;
        this.leftItem = leftItem;
        this.middleItem = middleItem;
        this.rightItem = rightItem;
    }
    
    @NotNull
    public final String getInitialText() {
        return this.initialText;
    }
    
    @NotNull
    public final ItemConfiguration getLeftItem() {
        return this.leftItem;
    }
    
    @Nullable
    public final ItemConfiguration getMiddleItem() {
        return this.middleItem;
    }
    
    @Nullable
    public final ItemConfiguration getRightItem() {
        return this.rightItem;
    }
    
    public final AnvilGUI.Builder toBuilder() {
        final AnvilGUI.Builder itemLeft = new AnvilGUI.Builder().text(this.initialText).itemLeft(this.leftItem.toItem());
        final ItemConfiguration middleItem = this.middleItem;
        final AnvilGUI.Builder itemRight = itemLeft.itemRight((middleItem != null) ? middleItem.toItem() : null);
        final ItemConfiguration rightItem = this.rightItem;
        return itemRight.itemOutput((rightItem != null) ? rightItem.toItem() : null);
    }
    
    @NotNull
    public final String component1() {
        return this.initialText;
    }
    
    @NotNull
    public final ItemConfiguration component2() {
        return this.leftItem;
    }
    
    @Nullable
    public final ItemConfiguration component3() {
        return this.middleItem;
    }
    
    @Nullable
    public final ItemConfiguration component4() {
        return this.rightItem;
    }
    
    @NotNull
    public final InputMenuTemplate copy(@NotNull final String initialText, @NotNull final ItemConfiguration leftItem, @Nullable final ItemConfiguration middleItem, @Nullable final ItemConfiguration rightItem) {
        Intrinsics.checkNotNullParameter(initialText, "initialText");
        Intrinsics.checkNotNullParameter(leftItem, "leftItem");
        return new InputMenuTemplate(initialText, leftItem, middleItem, rightItem);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "InputMenuTemplate(initialText=" + this.initialText + ", leftItem=" + this.leftItem + ", middleItem=" + this.middleItem + ", rightItem=" + this.rightItem;
    }
    
    @Override
    public int hashCode() {
        int result = this.initialText.hashCode();
        result = result * 31 + this.leftItem.hashCode();
        result = result * 31 + ((this.middleItem == null) ? 0 : this.middleItem.hashCode());
        result = result * 31 + ((this.rightItem == null) ? 0 : this.rightItem.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputMenuTemplate)) {
            return false;
        }
        final InputMenuTemplate inputMenuTemplate = (InputMenuTemplate)other;
        return Intrinsics.areEqual(this.initialText, inputMenuTemplate.initialText) && Intrinsics.areEqual(this.leftItem, inputMenuTemplate.leftItem) && Intrinsics.areEqual(this.middleItem, inputMenuTemplate.middleItem) && Intrinsics.areEqual(this.rightItem, inputMenuTemplate.rightItem);
    }
}
