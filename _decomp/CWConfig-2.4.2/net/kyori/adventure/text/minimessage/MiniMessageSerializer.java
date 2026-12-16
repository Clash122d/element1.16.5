// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage;

import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.KeybindComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.TextDecoration;
import java.util.Objects;
import net.kyori.adventure.text.format.TextColor;
import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedList;
import net.kyori.adventure.text.format.Style;
import java.util.List;
import net.kyori.adventure.text.Component;

final class MiniMessageSerializer
{
    private MiniMessageSerializer() {
    }
    
    static String serialize(final Component component) {
        final List<ComponentNode> nodes = traverseNode(new ComponentNode(component));
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nodes.size(); ++i) {
            final Style previous = (i - 1 >= 0) ? nodes.get(i - 1).style() : null;
            final Style next = (i + 1 < nodes.size()) ? nodes.get(i + 1).style() : null;
            final ComponentNode node = nodes.get(i);
            sb.append(serializeNode(node, previous, next));
        }
        return sb.toString();
    }
    
    private static List<ComponentNode> traverseNode(final ComponentNode root) {
        final List<ComponentNode> nodes = new LinkedList<ComponentNode>();
        nodes.add(root);
        if (!root.component().children().isEmpty()) {
            for (final Component child : root.component().children()) {
                nodes.addAll(traverseNode(new ComponentNode(child, root.style())));
            }
        }
        return nodes;
    }
    
    private static String serializeNode(final ComponentNode node, final Style previous, final Style next) {
        final StringBuilder sb = new StringBuilder();
        final Style style = node.style();
        if (style.color() != null && (previous == null || previous.color() != style.color())) {
            sb.append(startColor(Objects.requireNonNull(style.color())));
        }
        if (style.hasDecoration(TextDecoration.BOLD) && (previous == null || !previous.hasDecoration(TextDecoration.BOLD))) {
            sb.append(startTag("bold"));
        }
        if (style.hasDecoration(TextDecoration.ITALIC) && (previous == null || !previous.hasDecoration(TextDecoration.ITALIC))) {
            sb.append(startTag("italic"));
        }
        if (style.hasDecoration(TextDecoration.OBFUSCATED) && (previous == null || !previous.hasDecoration(TextDecoration.OBFUSCATED))) {
            sb.append(startTag("obfuscated"));
        }
        if (style.hasDecoration(TextDecoration.STRIKETHROUGH) && (previous == null || !previous.hasDecoration(TextDecoration.STRIKETHROUGH))) {
            sb.append(startTag("strikethrough"));
        }
        if (style.hasDecoration(TextDecoration.UNDERLINED) && (previous == null || !previous.hasDecoration(TextDecoration.UNDERLINED))) {
            sb.append(startTag("underlined"));
        }
        final HoverEvent<?> hov = style.hoverEvent();
        if (hov != null && (previous == null || areDifferent(hov, previous.hoverEvent()))) {
            serializeHoverEvent(sb, hov);
        }
        final ClickEvent click = style.clickEvent();
        if (click != null && (previous == null || areDifferent(click, previous.clickEvent()))) {
            sb.append(startTag(String.format("%s:%s:\"%s\"", "click", ClickEvent.Action.NAMES.key(click.action()), click.value())));
        }
        final String insert = style.insertion();
        if (insert != null && (previous == null || !insert.equals(previous.insertion()))) {
            sb.append(startTag("insert:" + insert));
        }
        final Key font = style.font();
        if (font != null && (previous == null || !font.equals(previous.font()))) {
            sb.append(startTag("font:" + font.asString()));
        }
        if (node.component() instanceof TextComponent) {
            sb.append(((TextComponent)node.component()).content());
        }
        else {
            handleDifferentComponent(node.component(), sb);
        }
        if (next != null && style.color() != null && next.color() != style.color()) {
            sb.append(endColor(Objects.requireNonNull(style.color())));
        }
        if (next != null) {
            if (style.hasDecoration(TextDecoration.BOLD) && !next.hasDecoration(TextDecoration.BOLD)) {
                sb.append(endTag("bold"));
            }
            if (style.hasDecoration(TextDecoration.ITALIC) && !next.hasDecoration(TextDecoration.ITALIC)) {
                sb.append(endTag("italic"));
            }
            if (style.hasDecoration(TextDecoration.OBFUSCATED) && !next.hasDecoration(TextDecoration.OBFUSCATED)) {
                sb.append(endTag("obfuscated"));
            }
            if (style.hasDecoration(TextDecoration.STRIKETHROUGH) && !next.hasDecoration(TextDecoration.STRIKETHROUGH)) {
                sb.append(endTag("strikethrough"));
            }
            if (style.hasDecoration(TextDecoration.UNDERLINED) && !next.hasDecoration(TextDecoration.UNDERLINED)) {
                sb.append(endTag("underlined"));
            }
        }
        if (next != null && style.hoverEvent() != null && areDifferent(Objects.requireNonNull(style.hoverEvent()), next.hoverEvent())) {
            sb.append(endTag("hover"));
        }
        if (next != null && style.clickEvent() != null && areDifferent(Objects.requireNonNull(style.clickEvent()), next.clickEvent())) {
            sb.append(endTag("click"));
        }
        if (next != null && style.insertion() != null && !Objects.equals(style.insertion(), next.insertion())) {
            sb.append(endTag("insert"));
        }
        if (next != null && style.font() != null && !Objects.equals(style.font(), next.font())) {
            sb.append(endTag("font"));
        }
        return sb.toString();
    }
    
    private static void serializeHoverEvent(final StringBuilder sb, final HoverEvent<?> hov) {
        if (hov.action() == HoverEvent.Action.SHOW_TEXT) {
            sb.append(startTag("hover:" + HoverEvent.Action.NAMES.key(hov.action()) + ":" + "\"" + serialize((Component)hov.value()).replace("\"", "\\\"") + "\""));
        }
        else if (hov.action() == HoverEvent.Action.SHOW_ITEM) {
            final HoverEvent.ShowItem showItem = (HoverEvent.ShowItem)hov.value();
            String nbt;
            if (showItem.nbt() != null) {
                nbt = ":\"" + showItem.nbt().string().replace("\"", "\\\"") + "\"";
            }
            else {
                nbt = "";
            }
            sb.append(startTag("hover:" + HoverEvent.Action.NAMES.key(hov.action()) + ":" + "'" + showItem.item().asString() + "'" + ":" + showItem.count() + nbt));
        }
        else {
            if (hov.action() != HoverEvent.Action.SHOW_ENTITY) {
                throw new RuntimeException("Don't know how to serialize '" + hov + "'!");
            }
            final HoverEvent.ShowEntity showEntity = (HoverEvent.ShowEntity)hov.value();
            String displayName;
            if (showEntity.name() != null) {
                displayName = ":\"" + serialize(showEntity.name()).replace("\"", "\\\"") + "\"";
            }
            else {
                displayName = "";
            }
            sb.append(startTag("hover:" + HoverEvent.Action.NAMES.key(hov.action()) + ":" + "'" + showEntity.type().asString() + "'" + ":" + showEntity.id().toString() + displayName));
        }
    }
    
    private static boolean areDifferent(final ClickEvent c1, final ClickEvent c2) {
        return c2 == null || (!c1.equals(c2) && (!c1.action().equals(c2.action()) || !c1.value().equals(c2.value())));
    }
    
    private static boolean areDifferent(final HoverEvent<?> h1, final HoverEvent<?> h2) {
        return h2 == null || (!h1.equals(h2) && !h1.action().equals(h2.action()));
    }
    
    private static String startColor(final TextColor color) {
        if (color instanceof NamedTextColor) {
            return startTag(Objects.requireNonNull(NamedTextColor.NAMES.key((NamedTextColor)color)));
        }
        return startTag("color:" + color.asHexString());
    }
    
    private static String endColor(final TextColor color) {
        if (color instanceof NamedTextColor) {
            return endTag(Objects.requireNonNull(NamedTextColor.NAMES.key((NamedTextColor)color)));
        }
        return endTag("color:" + color.asHexString());
    }
    
    private static String startTag(final String content) {
        return "<" + content + ">";
    }
    
    private static String endTag(final String content) {
        return "</" + content + ">";
    }
    
    private static void handleDifferentComponent(final Component component, final StringBuilder sb) {
        if (component instanceof KeybindComponent) {
            sb.append(startTag("key:" + ((KeybindComponent)component).keybind()));
        }
        else if (component instanceof TranslatableComponent) {
            final StringBuilder args = new StringBuilder();
            for (final Component arg : ((TranslatableComponent)component).args()) {
                args.append(":").append("\"").append(serialize(arg).replace("\"", "\\\"")).append("\"");
            }
            sb.append(startTag("lang:" + ((TranslatableComponent)component).key() + (Object)args));
        }
    }
    
    private static class ComponentNode
    {
        private final Component component;
        private final Style style;
        
        ComponentNode(final Component component) {
            this(component, null);
        }
        
        ComponentNode(final Component component, final Style parent) {
            this.component = component;
            this.style = ((parent == null) ? component.style() : component.style().merge(parent, Style.Merge.Strategy.IF_ABSENT_ON_TARGET));
        }
        
        public Component component() {
            return this.component;
        }
        
        public Style style() {
            return this.style;
        }
    }
}
