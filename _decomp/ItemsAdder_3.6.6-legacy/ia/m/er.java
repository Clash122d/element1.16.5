// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.LoneLibs.chat.Comp;
import lonelibs.net.kyori.adventure.text.format.TextDecoration$State;
import lonelibs.net.kyori.adventure.text.format.TextDecoration;
import lonelibs.net.kyori.adventure.text.format.TextColor;
import lonelibs.net.kyori.adventure.text.TranslatableComponent;
import lonelibs.net.kyori.adventure.text.Component;

class eR
{
    public static final eR vf;
    public final Component vg;
    public final String vh;
    public final String vi;
    
    eR(final String s) {
        this(s, 11184810);
    }
    
    eR(final String vh, final int n) {
        this.vg = ((TranslatableComponent)Component.translatable(vh).color(TextColor.color(n))).decorationIfAbsent(TextDecoration.ITALIC, TextDecoration$State.FALSE);
        this.vh = vh;
        this.vi = Comp.componentToJson(this.vg);
    }
    
    eR() {
        this.vg = (Component)Component.empty();
        this.vh = null;
        this.vi = Comp.componentToJson((Component)Component.empty());
    }
    
    public static Component e(final Component component) {
        return component.color(TextColor.color(43520)).decorationIfAbsent(TextDecoration.ITALIC, TextDecoration$State.FALSE);
    }
    
    static {
        vf = new eR();
    }
}
