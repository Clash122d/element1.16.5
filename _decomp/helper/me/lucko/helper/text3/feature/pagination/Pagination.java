// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.feature.pagination;

import me.lucko.helper.text3.ComponentBuilder;
import java.util.function.Consumer;
import me.lucko.helper.text3.event.ClickEvent;
import me.lucko.helper.text3.event.HoverEvent;
import me.lucko.helper.text3.TextComponent;
import me.lucko.helper.text3.format.TextColor;
import me.lucko.helper.text3.Component;
import java.util.List;
import java.util.Collection;
import me.lucko.helper.text3.format.Style;

@FunctionalInterface
public interface Pagination<T>
{
    public static final int WIDTH = 55;
    public static final int RESULTS_PER_PAGE = 6;
    public static final char LINE_CHARACTER = '-';
    public static final Style LINE_STYLE = Style.of(TextColor.DARK_GRAY);
    public static final char PREVIOUS_PAGE_BUTTON_CHARACTER = '«';
    public static final Style PREVIOUS_PAGE_BUTTON_STYLE = Style.builder().color(TextColor.RED).hoverEvent(HoverEvent.showText(TextComponent.of("Previous Page", TextColor.RED))).build();
    public static final char NEXT_PAGE_BUTTON_CHARACTER = '»';
    public static final Style NEXT_PAGE_BUTTON_STYLE = Style.builder().color(TextColor.GREEN).hoverEvent(HoverEvent.showText(TextComponent.of("Next Page", TextColor.GREEN))).build();
    public static final Renderer DEFAULT_RENDERER = new Renderer() {
        @Override
        public String toString() {
            return "Pagination.DEFAULT_RENDERER";
        }
    };
    
    default Builder builder() {
        return new PaginationBuilder();
    }
    
    List<Component> render(final Collection<? extends T> content, final int page);
    
    public interface Renderer
    {
        public static final Component GRAY_LEFT_ROUND_BRACKET = TextComponent.of("(", TextColor.GRAY);
        public static final Component GRAY_LEFT_SQUARE_BRACKET = TextComponent.of("[", TextColor.GRAY);
        public static final Component GRAY_RIGHT_ROUND_BRACKET = TextComponent.of(")", TextColor.GRAY);
        public static final Component GRAY_RIGHT_SQUARE_BRACKET = TextComponent.of("]", TextColor.GRAY);
        public static final Component GRAY_FORWARD_SLASH = TextComponent.of("/", TextColor.GRAY);
        
        default Component renderEmpty() {
            return TextComponent.of("No results match.", TextColor.GRAY);
        }
        
        default Component renderUnknownPage(final int page, final int pages) {
            return TextComponent.of("Unknown page selected. " + pages + " total pages.", TextColor.GRAY);
        }
        
        default Component renderHeader(final Component title, final int page, final int pages) {
            return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(TextComponent.space())).append(title)).append(TextComponent.space())).append(Renderer.GRAY_LEFT_ROUND_BRACKET)).append(TextComponent.of(page, TextColor.WHITE))).append(Renderer.GRAY_FORWARD_SLASH)).append(TextComponent.of(pages, TextColor.WHITE))).append(Renderer.GRAY_RIGHT_ROUND_BRACKET)).append(TextComponent.space())).build();
        }
        
        default Component renderPreviousPageButton(final char character, final Style style, final ClickEvent clickEvent) {
            return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(TextComponent.space())).append(Renderer.GRAY_LEFT_SQUARE_BRACKET)).append(TextComponent.of(character, style.clickEvent(clickEvent)))).append(Renderer.GRAY_RIGHT_SQUARE_BRACKET)).append(TextComponent.space())).build();
        }
        
        default Component renderNextPageButton(final char character, final Style style, final ClickEvent clickEvent) {
            return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(TextComponent.space())).append(Renderer.GRAY_LEFT_SQUARE_BRACKET)).append(TextComponent.of(character, style.clickEvent(clickEvent)))).append(Renderer.GRAY_RIGHT_SQUARE_BRACKET)).append(TextComponent.space())).build();
        }
        
        @FunctionalInterface
        public interface RowRenderer<T>
        {
            Collection<Component> renderRow(final T value, final int index);
        }
    }
    
    public interface Builder
    {
        Builder width(final int width);
        
        Builder resultsPerPage(final int resultsPerPage);
        
        Builder renderer(final Renderer renderer);
        
        Builder line(final Consumer<CharacterAndStyle> line);
        
        Builder previousButton(final Consumer<CharacterAndStyle> previousButton);
        
        Builder nextButton(final Consumer<CharacterAndStyle> nextButton);
        
         <T> Pagination<T> build(final Component title, final Renderer.RowRenderer<T> rowRenderer, final PageCommandFunction pageCommand);
        
        public interface CharacterAndStyle
        {
            CharacterAndStyle character(final char character);
            
            CharacterAndStyle style(final Style style);
        }
    }
    
    @FunctionalInterface
    public interface PageCommandFunction
    {
        String pageCommand(final int page);
    }
}
