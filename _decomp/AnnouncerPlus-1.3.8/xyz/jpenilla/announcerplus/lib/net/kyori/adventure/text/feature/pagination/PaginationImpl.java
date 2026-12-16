// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.feature.pagination;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilder;
import xyz.jpenilla.announcerplus.lib.net.kyori.examination.string.StringExaminer;
import xyz.jpenilla.announcerplus.lib.net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.net.kyori.examination.Examinable;

final class PaginationImpl<T> implements Examinable, Pagination<T>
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
    
    PaginationImpl(final int width, final int resultsPerPage, @NotNull final Renderer renderer, final char lineCharacter, @NotNull final Style lineStyle, final char previousPageButtonCharacter, @NotNull final Style previousPageButtonStyle, final char nextPageButtonCharacter, @NotNull final Style nextPageButtonStyle, @NotNull final Component title, final Renderer.RowRenderer<T> rowRenderer, @NotNull final PageCommandFunction pageCommand) {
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
    
    @NotNull
    @Override
    public List<Component> render(@NotNull final Collection<? extends T> content, final int page) {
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
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(dashes)).append(header)).append(dashes)).build();
    }
    
    private Component renderFooter(final int page, final int pages) {
        if (page == 1 && page == pages) {
            return this.line(this.width);
        }
        final Component buttons = this.renderFooterButtons(page, pages);
        final Component dashes = this.line(buttons);
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(dashes)).append(buttons)).append(dashes)).build();
    }
    
    private Component renderFooterButtons(final int page, final int pages) {
        final boolean hasPreviousPage = page > 1 && pages > 1;
        final boolean hasNextPage = (page < pages && page == 1) || (hasPreviousPage && page > 1 && page != pages);
        final TextComponent.Builder buttons = Component.text();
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
    
    @NotNull
    private Component line(@NotNull final Component component) {
        return this.line((this.width - length(component)) / 2);
    }
    
    @NotNull
    private Component line(final int characters) {
        return Component.text(repeat(String.valueOf(this.lineCharacter), characters), this.lineStyle);
    }
    
    static int length(@NotNull final Component component) {
        int length = 0;
        if (component instanceof TextComponent) {
            length += ((TextComponent)component).content().length();
        }
        for (final Component child : component.children()) {
            length += length(child);
        }
        return length;
    }
    
    @NotNull
    static String repeat(@NotNull final String character, final int count) {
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
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("width", this.width), ExaminableProperty.of("resultsPerPage", this.resultsPerPage), ExaminableProperty.of("renderer", this.renderer), ExaminableProperty.of("lineCharacter", this.lineCharacter), ExaminableProperty.of("lineStyle", this.lineStyle), ExaminableProperty.of("previousPageButtonCharacter", this.previousPageButtonCharacter), ExaminableProperty.of("previousPageButtonStyle", this.previousPageButtonStyle), ExaminableProperty.of("nextPageButtonCharacter", this.nextPageButtonCharacter), ExaminableProperty.of("nextPageButtonStyle", this.nextPageButtonStyle), ExaminableProperty.of("title", this.title), ExaminableProperty.of("rowRenderer", this.rowRenderer), ExaminableProperty.of("pageCommand", this.pageCommand) });
    }
    
    @Override
    public String toString() {
        return StringExaminer.simpleEscaping().examine(this);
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
