// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.inventory.Book;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class BookTypeSerializer implements TypeSerializer<Book>
{
    static final BookTypeSerializer INSTANCE;
    static final String TITLE = "title";
    static final String AUTHOR = "author";
    static final String PAGES = "pages";
    
    private BookTypeSerializer() {
    }
    
    @Override
    public Book deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        final Component title = value.node("title").get(Component.class);
        final Component author = value.node("author").get(Component.class);
        final List<Component> pages = value.node("pages").get(ComponentTypeSerializer.LIST_TYPE);
        if (title == null || author == null || pages == null) {
            throw new SerializationException("title, author, and pages fields are all required to deserialize a Book");
        }
        return Book.book(title, author, pages);
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Book obj, @NotNull final ConfigurationNode value) throws SerializationException {
        if (obj == null) {
            value.set(null);
            return;
        }
        value.node("title").set(Component.class, obj.title());
        value.node("author").set(Component.class, obj.author());
        value.node("pages").set(ComponentTypeSerializer.LIST_TYPE, obj.pages());
    }
    
    static {
        INSTANCE = new BookTypeSerializer();
    }
}
