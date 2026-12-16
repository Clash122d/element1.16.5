// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.inventory;

import org.jetbrains.annotations.Contract;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;
import net.kyori.examination.Examinable;
import net.kyori.adventure.util.Buildable;

@ApiStatus.NonExtendable
public interface Book extends Buildable<Book, Builder>, Examinable
{
    default Book book(final Component title, final Component author, final Collection<Component> pages) {
        return new BookImpl(title, author, new ArrayList<Component>(pages));
    }
    
    default Book book(final Component title, final Component author, final Component... pages) {
        return book(title, author, Arrays.asList(pages));
    }
    
    default Builder builder() {
        return new BookImpl.BuilderImpl();
    }
    
    Component title();
    
    @Contract(value = "_ -> new", pure = true)
    Book title(final Component title);
    
    Component author();
    
    @Contract(value = "_ -> new", pure = true)
    Book author(final Component author);
    
    List<Component> pages();
    
    @Contract(value = "_ -> new", pure = true)
    default Book pages(final Component... pages) {
        return this.pages(Arrays.asList(pages));
    }
    
    @Contract(value = "_ -> new", pure = true)
    Book pages(final List<Component> pages);
    
    default Builder toBuilder() {
        return builder().title(this.title()).author(this.author()).pages(this.pages());
    }
    
    public interface Builder extends Buildable.Builder<Book>
    {
        @Contract("_ -> this")
        Builder title(final Component title);
        
        @Contract("_ -> this")
        Builder author(final Component author);
        
        @Contract("_ -> this")
        Builder addPage(final Component page);
        
        @Contract("_ -> this")
        Builder pages(final Component... pages);
        
        @Contract("_ -> this")
        Builder pages(final Collection<Component> pages);
        
        Book build();
    }
}
