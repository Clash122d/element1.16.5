// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation;

import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.format.Style;
import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.minimessage.Context;
import net.kyori.examination.Examinable;

public abstract class Transformation implements Examinable
{
    private String name;
    protected Context context;
    
    protected Transformation() {
    }
    
    public void load(final String name, final List<Token> args) {
        this.name = name;
    }
    
    public final String name() {
        return this.name;
    }
    
    public abstract Component apply(final Component component, final TextComponent.Builder parent);
    
    public boolean allowedInPre() {
        return false;
    }
    
    void context(final Context context) {
        this.context = context;
    }
    
    @Override
    public final String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
    
    @Override
    public abstract boolean equals(final Object o);
    
    @Override
    public abstract int hashCode();
    
    protected Component merge(final Component target, final Component template) {
        Component result = target.style(target.style().merge(template.style(), Style.Merge.Strategy.IF_ABSENT_ON_TARGET, Style.Merge.all()));
        if (template.hoverEvent() != null) {
            result = result.hoverEvent(template.hoverEvent());
        }
        if (template.clickEvent() != null) {
            result = result.clickEvent(template.clickEvent());
        }
        if (template.insertion() != null) {
            result = result.insertion(template.insertion());
        }
        return result;
    }
}
