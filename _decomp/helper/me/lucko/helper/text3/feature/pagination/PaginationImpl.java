// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.feature.pagination;

import me.lucko.helper.text3.ComponentBuilder;
import java.util.Map;
import me.lucko.helper.text3.util.ShadyPines;
import java.util.LinkedHashMap;
import java.util.Iterator;
import me.lucko.helper.text3.event.ClickEvent;
import me.lucko.helper.text3.TextComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Collection;
import me.lucko.helper.text3.Component;
import me.lucko.helper.text3.format.Style;

final class PaginationImpl<T> implements Pagination<T>
{
    private static final int LINE_CHARACTER_LENGTH = 1;
    private final int width;
    private final int resultsPerPage;
    private final Renderer renderer;
    private final char lineCharacter;
    private final Style lineStyle;
    private final char previousPageButtonCharacter;
    private final Style previousPageButtonStyle;
    private final char nextPageButtonCharacter;
    private final Style nextPageButtonStyle;
    private final Component title;
    private final Renderer.RowRenderer<T> rowRenderer;
    private final PageCommandFunction pageCommand;
    
    PaginationImpl(final int width, final int resultsPerPage, final Renderer renderer, final char lineCharacter, final Style lineStyle, final char previousPageButtonCharacter, final Style previousPageButtonStyle, final char nextPageButtonCharacter, final Style nextPageButtonStyle, final Component title, final Renderer.RowRenderer<T> rowRenderer, final PageCommandFunction pageCommand) {
        this.width = width;
        this.resultsPerPage = resultsPerPage;
        this.renderer = renderer;
        this.lineCharacter = lineCharacter;
        this.lineStyle = lineStyle;
        this.previousPageButtonCharacter = previousPageButtonCharacter;
        this.previousPageButtonStyle = previousPageButtonStyle;
        this.nextPageButtonCharacter = nextPageButtonCharacter;
        this.nextPageButtonStyle = nextPageButtonStyle;
        this.title = title;
        this.rowRenderer = rowRenderer;
        this.pageCommand = pageCommand;
    }
    
    @Override
    public List<Component> render(final Collection<? extends T> content, final int page) {
        if (content.isEmpty()) {
            return Collections.singletonList(this.renderer.renderEmpty());
        }
        final int pages = pages(this.resultsPerPage, content.size());
        if (!pageInRange(page, pages)) {
            return Collections.singletonList(this.renderer.renderUnknownPage(page, pages));
        }
        final List<Component> components = new ArrayList<Component>();
        components.add(this.renderHeader(page, pages));
        Paginator.forEachPageEntry((Collection<?>)content, this.resultsPerPage, page, (value, index) -> components.addAll(this.rowRenderer.renderRow((T)value, index)));
        components.add(this.renderFooter(page, pages));
        return Collections.unmodifiableList((List<? extends Component>)components);
    }
    
    private Component renderHeader(final int page, final int pages) {
        final Component header = this.renderer.renderHeader(this.title, page, pages);
        final Component dashes = this.line(header);
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(dashes)).append(header)).append(dashes)).build();
    }
    
    private Component renderFooter(final int page, final int pages) {
        if (page == 1 && page == pages) {
            return this.line(this.width);
        }
        final Component buttons = this.renderFooterButtons(page, pages);
        final Component dashes = this.line(buttons);
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(dashes)).append(buttons)).append(dashes)).build();
    }
    
    private Component renderFooterButtons(final int page, final int pages) {
        final boolean hasPreviousPage = page > 1 && pages > 1;
        final boolean hasNextPage = (page < pages && page == 1) || (hasPreviousPage && page > 1 && page != pages);
        final TextComponent.Builder buttons = TextComponent.builder();
        if (hasPreviousPage) {
            buttons.append(this.renderer.renderPreviousPageButton(this.previousPageButtonCharacter, this.previousPageButtonStyle, ClickEvent.runCommand(this.pageCommand.pageCommand(page - 1))));
            if (hasNextPage) {
                buttons.append(this.line(8));
            }
        }
        if (hasNextPage) {
            buttons.append(this.renderer.renderNextPageButton(this.nextPageButtonCharacter, this.nextPageButtonStyle, ClickEvent.runCommand(this.pageCommand.pageCommand(page + 1))));
        }
        return ((ComponentBuilder<Component, B>)buttons).build();
    }
    
    private Component line(final Component component) {
        return this.line((this.width - length(component)) / 2);
    }
    
    private Component line(final int characters) {
        return TextComponent.of(repeat(String.valueOf(this.lineCharacter), characters), this.lineStyle);
    }
    
    static int length(final Component component) {
        int length = 0;
        if (component instanceof TextComponent) {
            length += ((TextComponent)component).content().length();
        }
        for (final Component child : component.children()) {
            length += length(child);
        }
        return length;
    }
    
    static String repeat(final String character, final int count) {
        return String.join("", Collections.nCopies(count, character));
    }
    
    static int pages(final int pageSize, final int count) {
        final int pages = count / pageSize + 1;
        if (count % pageSize == 0) {
            return pages - 1;
        }
        return pages;
    }
    
    static boolean pageInRange(final int page, final int pages) {
        return page > 0 && page <= pages;
    }
    
    @Override
    public String toString() {
        final Map<String, Object> builder = new LinkedHashMap<String, Object>();
        builder.put("width", this.width);
        builder.put("resultsPerPage", this.resultsPerPage);
        builder.put("renderer", this.renderer);
        builder.put("lineCharacter", this.lineCharacter);
        builder.put("lineStyle", this.lineStyle);
        builder.put("previousPageButtonCharacter", this.previousPageButtonCharacter);
        builder.put("previousPageButtonStyle", this.previousPageButtonStyle);
        builder.put("nextPageButtonCharacter", this.nextPageButtonCharacter);
        builder.put("nextPageButtonStyle", this.nextPageButtonStyle);
        builder.put("title", this.title);
        builder.put("rowRenderer", this.rowRenderer);
        builder.put("pageCommand", this.pageCommand);
        return ShadyPines.toString(this, builder);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final PaginationImpl<?> that = (PaginationImpl<?>)other;
        return this.width == that.width && this.resultsPerPage == that.resultsPerPage && this.lineCharacter == that.lineCharacter && this.previousPageButtonCharacter == that.previousPageButtonCharacter && this.nextPageButtonCharacter == that.nextPageButtonCharacter && this.renderer.equals(that.renderer) && this.lineStyle.equals(that.lineStyle) && this.previousPageButtonStyle.equals(that.previousPageButtonStyle) && this.nextPageButtonStyle.equals(that.nextPageButtonStyle) && this.title.equals(that.title) && this.rowRenderer.equals(that.rowRenderer) && this.pageCommand.equals(that.pageCommand);
    }
    
    @Override
    public int hashCode() {
        int result = this.width;
        result = 31 * result + this.resultsPerPage;
        result = 31 * result + this.renderer.hashCode();
        result = 31 * result + this.lineCharacter;
        result = 31 * result + this.lineStyle.hashCode();
        result = 31 * result + this.previousPageButtonCharacter;
        result = 31 * result + this.previousPageButtonStyle.hashCode();
        result = 31 * result + this.nextPageButtonCharacter;
        result = 31 * result + this.nextPageButtonStyle.hashCode();
        result = 31 * result + this.title.hashCode();
        result = 31 * result + this.rowRenderer.hashCode();
        result = 31 * result + this.pageCommand.hashCode();
        return result;
    }
}
