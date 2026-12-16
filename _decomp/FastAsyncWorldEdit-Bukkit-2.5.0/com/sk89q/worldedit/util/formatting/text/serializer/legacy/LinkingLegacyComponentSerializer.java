// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.serializer.legacy;

import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.Queue;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import java.util.Collections;
import java.util.ArrayDeque;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.ArrayList;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.regex.Pattern;

final class LinkingLegacyComponentSerializer extends AbstractLegacyComponentSerializer
{
    static final LegacyComponentSerializer NO_STYLE;
    private static final Pattern URL_PATTERN;
    private final Style style;
    
    LinkingLegacyComponentSerializer(final Style style) {
        this.style = style;
    }
    
    @Override
    protected TextComponent finish(final TextComponent original) {
        final List<Component> produced = new ArrayList<Component>();
        final Queue<TextComponent> queue = new ArrayDeque<TextComponent>();
        queue.add(original);
        while (!queue.isEmpty()) {
            final TextComponent current = queue.remove();
            final String content = current.content();
            final Matcher matcher = LinkingLegacyComponentSerializer.URL_PATTERN.matcher(content);
            final TextComponent withoutChildren = (TextComponent)current.children(Collections.emptyList());
            if (matcher.find()) {
                int lastEnd = 0;
                do {
                    final int start = matcher.start();
                    final int end = matcher.end();
                    final String matched = matcher.group();
                    final String prefix = content.substring(lastEnd, start);
                    if (!prefix.isEmpty()) {
                        produced.add(withoutChildren.content(prefix));
                    }
                    Component link = withoutChildren.content(matched).clickEvent(ClickEvent.openUrl(matched));
                    if (this.style != null) {
                        link = link.style(link.style().merge(this.style));
                    }
                    produced.add(link);
                    lastEnd = end;
                } while (matcher.find());
                if (content.length() - lastEnd > 0) {
                    produced.add(withoutChildren.content(content.substring(lastEnd)));
                }
            }
            else {
                produced.add(withoutChildren);
            }
            for (final Component child : current.children()) {
                queue.add((TextComponent)child);
            }
        }
        if (produced.size() == 1) {
            return produced.get(0);
        }
        final List<Component> children = produced.subList(1, produced.size());
        return (TextComponent)produced.get(0).children(children);
    }
    
    static {
        NO_STYLE = new LinkingLegacyComponentSerializer(null);
        URL_PATTERN = Pattern.compile("(?:(https?)://)?([-\\w_.]+\\.\\w{2,})(/\\S*)?");
    }
}
