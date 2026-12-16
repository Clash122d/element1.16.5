// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import kotlin.enums.EnumEntriesKt;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.Element;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b	
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\f\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00120\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b	j\u0002\b
                                                   j\u0002\b\u000b¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/clans/model/Faction;", "", "targetElement", "Lcom/projectkorra/projectkorra/Element;", "<init>", "(Ljava/lang/String;ILcom/projectkorra/projectkorra/Element;)V", "getTargetElement", "()Lcom/projectkorra/projectkorra/Element;", "AIR", "WATER", "EARTH", "FIRE", "translate", "Lnet/kyori/adventure/text/ComponentLike;", "messagesConfiguration", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "names", "", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "element-clans" })
public enum Faction
{
    @NotNull
    private final Element targetElement;
    
    AIR(air), 
    WATER(water), 
    EARTH(earth), 
    FIRE(fire);
    
    private static final /* synthetic */ Faction[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private Faction(final Element targetElement) {
        this.targetElement = targetElement;
    }
    
    @NotNull
    public final Element getTargetElement() {
        return this.targetElement;
    }
    
    @NotNull
    public final ComponentLike translate(@NotNull final MessagesConfiguration messagesConfiguration) {
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        return this.translate(messagesConfiguration.getFactions());
    }
    
    @NotNull
    public final ComponentLike translate(@NotNull final Map<Faction, ComponentWrapper> names) {
        Intrinsics.checkNotNullParameter((Object)names, "names");
        final ComponentWrapper componentWrapper = names.get(this);
        ComponentLike componentLike;
        if (componentWrapper != null) {
            componentLike = (ComponentLike)componentWrapper;
        }
        else {
            final TextComponent text = Component.text(this.name());
            Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
            componentLike = (ComponentLike)text;
        }
        return componentLike;
    }
    
    @NotNull
    public static EnumEntries<Faction> getEntries() {
        return (EnumEntries<Faction>)Faction.$ENTRIES;
    }
    
    static {
        final String $enum$name = "AIR";
        final int $enum$ordinal = 0;
        final Element air = Element.AIR;
        Intrinsics.checkNotNullExpressionValue((Object)air, "AIR");
        final String $enum$name2 = "WATER";
        final int $enum$ordinal2 = 1;
        final Element water = Element.WATER;
        Intrinsics.checkNotNullExpressionValue((Object)water, "WATER");
        final String $enum$name3 = "EARTH";
        final int $enum$ordinal3 = 2;
        final Element earth = Element.EARTH;
        Intrinsics.checkNotNullExpressionValue((Object)earth, "EARTH");
        final String $enum$name4 = "FIRE";
        final int $enum$ordinal4 = 3;
        final Element fire = Element.FIRE;
        Intrinsics.checkNotNullExpressionValue((Object)fire, "FIRE");
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Faction.$VALUES);
    }
}
