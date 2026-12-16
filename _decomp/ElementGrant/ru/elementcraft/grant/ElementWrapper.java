// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.Element;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00060\u0005"\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u001b\u0010\u0004\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006
                                                   
                                                   \u0002\u0010\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/grant/ElementWrapper;", "", "element", "Lcom/projectkorra/projectkorra/Element;", "subElements", "", "Lcom/projectkorra/projectkorra/Element$SubElement;", "<init>", "(Ljava/lang/String;ILcom/projectkorra/projectkorra/Element;[Lcom/projectkorra/projectkorra/Element$SubElement;)V", "getElement", "()Lcom/projectkorra/projectkorra/Element;", "getSubElements", "()[Lcom/projectkorra/projectkorra/Element$SubElement;", "[Lcom/projectkorra/projectkorra/Element$SubElement;", "AIR", "WATER", "EARTH", "FIRE", "element-grant" })
public enum ElementWrapper
{
    @NotNull
    private final Element element;
    @NotNull
    private final Element.SubElement[] subElements;
    
    AIR(air, new Element.SubElement[0]), 
    WATER(water, new Element.SubElement[] { Element.ICE, Element.HEALING, Element.PLANT }), 
    EARTH(earth, new Element.SubElement[] { Element.SAND, Element.METAL }), 
    FIRE(fire, new Element.SubElement[] { Element.COMBUSTION, Element.LIGHTNING });
    
    private static final /* synthetic */ ElementWrapper[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private ElementWrapper(final Element element, final Element.SubElement[] subElements) {
        this.element = element;
        this.subElements = subElements;
    }
    
    @NotNull
    public final Element getElement() {
        return this.element;
    }
    
    @NotNull
    public final Element.SubElement[] getSubElements() {
        return this.subElements;
    }
    
    @NotNull
    public static EnumEntries<ElementWrapper> getEntries() {
        return (EnumEntries<ElementWrapper>)ElementWrapper.$ENTRIES;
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
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ElementWrapper.$VALUES);
    }
}
