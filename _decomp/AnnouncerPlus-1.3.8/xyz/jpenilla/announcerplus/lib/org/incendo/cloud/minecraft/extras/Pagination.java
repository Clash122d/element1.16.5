// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.List;
import java.util.function.BiFunction;

final class Pagination<T>
{
    private final BiFunction<Integer, Integer, List<Component>> headerRenderer;
    private final BiFunction<T, Boolean, Component> rowRenderer;
    private final BiFunction<Integer, Integer, Component> footerRenderer;
    private final BiFunction<Integer, Integer, Component> outOfRangeRenderer;
    
    Pagination(final BiFunction<Integer, Integer, List<Component>> headerRenderer, final BiFunction<T, Boolean, Component> rowRenderer, final BiFunction<Integer, Integer, Component> footerRenderer, final BiFunction<Integer, Integer, Component> outOfRangeRenderer) {
        this.headerRenderer = headerRenderer;
        this.rowRenderer = rowRenderer;
        this.footerRenderer = footerRenderer;
        this.outOfRangeRenderer = outOfRangeRenderer;
    }
    
    List<Component> render(final List<T> content, final int page, final int itemsPerPage) {
        final int pages = (int)Math.ceil(content.size() / (itemsPerPage * 1.0));
        if (page < 1 || page > pages) {
            return Collections.singletonList(this.outOfRangeRenderer.apply(page, pages));
        }
        final List<Component> renderedContent = new ArrayList<Component>(this.headerRenderer.apply(page, pages));
        final int start = itemsPerPage * (page - 1);
        for (int maxIndex = start + itemsPerPage, index = start; index < maxIndex && index <= content.size() - 1; ++index) {
            renderedContent.add(this.rowRenderer.apply(content.get(index), index == maxIndex - 1));
        }
        renderedContent.add(this.footerRenderer.apply(page, pages));
        return Collections.unmodifiableList((List<? extends Component>)renderedContent);
    }
}
