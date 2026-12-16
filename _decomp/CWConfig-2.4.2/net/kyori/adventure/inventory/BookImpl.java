// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.inventory;

import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.List;
import net.kyori.adventure.text.Component;

final class BookImpl implements Book
{
    private final Component title;
    private final Component author;
    private final List<Component> pages;
    
    BookImpl(final Component title, final Component author, final List<Component> pages) {
        this.title = Objects.requireNonNull(title, "title");
        this.author = Objects.requireNonNull(author, "author");
        this.pages = Collections.unmodifiableList((List<? extends Component>)Objects.requireNonNull((List<? extends T>)pages, "pages"));
    }
    
    @Override
    public Component title() {
        return this.title;
    }
    
    @Override
    public Book title(final Component title) {
        return new BookImpl(Objects.requireNonNull(title, "title"), this.author, this.pages);
    }
    
    @Override
    public Component author() {
        return this.author;
    }
    
    @Override
    public Book author(final Component author) {
        return new BookImpl(this.title, Objects.requireNonNull(author, "author"), this.pages);
    }
    
    @Override
    public List<Component> pages() {
        return this.pages;
    }
    
    @Override
    public Book pages(final List<Component> pages) {
        return new BookImpl(this.title, this.author, new ArrayList<Component>(Objects.requireNonNull(pages, "pages")));
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("title", this.title), ExaminableProperty.of("author", this.author), ExaminableProperty.of("pages", this.pages) });
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BookImpl)) {
            return false;
        }
        final BookImpl that = (BookImpl)o;
        return this.title.equals(that.title) && this.author.equals(that.author) && this.pages.equals(that.pages);
    }
    
    @Override
    public int hashCode() {
        int result = this.title.hashCode();
        result = 31 * result + this.author.hashCode();
        result = 31 * result + this.pages.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
    
    static final class BuilderImpl implements Builder
    {
        private Component title;
        private Component author;
        private final List<Component> pages;
        
        BuilderImpl() {
            this.title = Component.empty();
            this.author = Component.empty();
            this.pages = new ArrayList<Component>();
        }
        
        @Override
        public Builder title(final Component title) {
            this.title = Objects.requireNonNull(title, "title");
            return this;
        }
        
        @Override
        public Builder author(final Component author) {
            this.author = Objects.requireNonNull(author, "author");
            return this;
        }
        
        @Override
        public Builder addPage(final Component page) {
            this.pages.add(Objects.requireNonNull(page, "page"));
            return this;
        }
        
        @Override
        public Builder pages(final Collection<Component> pages) {
            this.pages.addAll(Objects.requireNonNull(pages, "pages"));
            return this;
        }
        
        @Override
        public Builder pages(final Component... pages) {
            Collections.addAll(this.pages, pages);
            return this;
        }
        
        @Override
        public Book build() {
            return new BookImpl(this.title, this.author, new ArrayList<Component>(this.pages));
        }
    }
}
