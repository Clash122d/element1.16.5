// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.feature.pagination;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;

final class PaginationBuilder implements Pagination.Builder
{
    private int width;
    private int resultsPerPage;
    private char lineCharacter;
    private Style lineStyle;
    private Pagination.Renderer renderer;
    private char previousPageButtonCharacter;
    private Style previousPageButtonStyle;
    private char nextPageButtonCharacter;
    private Style nextPageButtonStyle;
    
    PaginationBuilder() {
        this.width = 55;
        this.resultsPerPage = 6;
        this.lineCharacter = '-';
        this.lineStyle = Pagination.LINE_STYLE;
        this.renderer = Pagination.DEFAULT_RENDERER;
        this.previousPageButtonCharacter = '«';
        this.previousPageButtonStyle = Pagination.PREVIOUS_PAGE_BUTTON_STYLE;
        this.nextPageButtonCharacter = '»';
        this.nextPageButtonStyle = Pagination.NEXT_PAGE_BUTTON_STYLE;
    }
    
    @Override
    public Pagination.Builder width(final int width) {
        this.width = width;
        return this;
    }
    
    @Override
    public Pagination.Builder resultsPerPage(final int resultsPerPage) {
        this.resultsPerPage = resultsPerPage;
        return this;
    }
    
    @Override
    public Pagination.Builder renderer(final Pagination.Renderer renderer) {
        this.renderer = renderer;
        return this;
    }
    
    @Override
    public Pagination.Builder line(@NotNull final Consumer<CharacterAndStyle> line) {
        line.accept(new CharacterAndStyle() {
            @NotNull
            @Override
            public CharacterAndStyle character(final char character) {
                PaginationBuilder.this.lineCharacter = character;
                return this;
            }
            
            @NotNull
            @Override
            public CharacterAndStyle style(@NotNull final Style style) {
                PaginationBuilder.this.lineStyle = style;
                return this;
            }
        });
        return this;
    }
    
    @Override
    public Pagination.Builder previousButton(@NotNull final Consumer<CharacterAndStyle> previousButton) {
        previousButton.accept(new CharacterAndStyle() {
            @NotNull
            @Override
            public CharacterAndStyle character(final char character) {
                PaginationBuilder.this.previousPageButtonCharacter = character;
                return this;
            }
            
            @NotNull
            @Override
            public CharacterAndStyle style(@NotNull final Style style) {
                PaginationBuilder.this.previousPageButtonStyle = style;
                return this;
            }
        });
        return this;
    }
    
    @Override
    public Pagination.Builder nextButton(@NotNull final Consumer<CharacterAndStyle> nextButton) {
        nextButton.accept(new CharacterAndStyle() {
            @NotNull
            @Override
            public CharacterAndStyle character(final char character) {
                PaginationBuilder.this.nextPageButtonCharacter = character;
                return this;
            }
            
            @NotNull
            @Override
            public CharacterAndStyle style(@NotNull final Style style) {
                PaginationBuilder.this.nextPageButtonStyle = style;
                return this;
            }
        });
        return this;
    }
    
    @NotNull
    @Override
    public <T> Pagination<T> build(@NotNull final Component title, final Pagination.Renderer.RowRenderer<T> rowRenderer, final Pagination.PageCommandFunction pageCommand) {
        return new PaginationImpl<T>(this.width, this.resultsPerPage, this.renderer, this.lineCharacter, this.lineStyle, this.previousPageButtonCharacter, this.previousPageButtonStyle, this.nextPageButtonCharacter, this.nextPageButtonStyle, title, rowRenderer, pageCommand);
    }
}
