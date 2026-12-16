// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.Collections2;
import com.google.common.base.Function;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.configuration.Caption;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.formatting.text.Component;

public abstract class PaginationBox extends MessageBox
{
    private static final int IDEAL_ROWS_FOR_PLAYER = 8;
    private String pageCommand;
    private int componentsPerPage;
    private int currentPage;
    
    protected PaginationBox(final String title) {
        this(title, (String)null);
    }
    
    public abstract Component getComponent(final int number);
    
    public abstract int getComponentsSize();
    
    public void setComponentsPerPage(final int componentsPerPage) {
        this.componentsPerPage = componentsPerPage;
    }
    
    public void formatForConsole() {
        this.pageCommand = null;
        this.componentsPerPage = 20;
    }
    
    protected final int getCurrentPage() {
        return this.currentPage;
    }
    
    protected PaginationBox(final String title, @Nullable String pageCommand) {
        super(title, new TextComponentProducer());
        this.componentsPerPage = 8;
        this.currentPage = -1;
        if (pageCommand != null && !pageCommand.contains("%page%")) {
            if (pageCommand.contains("-p ")) {
                pageCommand = pageCommand.replaceAll("-p [0-9]+", "-p %page%");
            }
            else {
                pageCommand += " -p %page%";
            }
        }
        this.pageCommand = pageCommand;
    }
    
    public Component create(final int page) throws InvalidComponentException {
        if (page == 1 && this.getComponentsSize() == 0) {
            return this.getContents().reset().append("No results found.").create();
        }
        final int pageCount = (int)Math.ceil(this.getComponentsSize() / (double)this.componentsPerPage);
        if (page < 1 || page > pageCount) {
            throw new InvalidComponentException(Caption.of("worldedit.error.invalid-page", new Object[0]));
        }
        this.currentPage = page;
        for (int lastComp = Math.min(page * this.componentsPerPage, this.getComponentsSize()), i = (page - 1) * this.componentsPerPage; i < lastComp; ++i) {
            this.getContents().append(this.getComponent(i));
            if (i + 1 != lastComp) {
                this.getContents().newline();
            }
        }
        if (pageCount == 1) {
            return super.create();
        }
        this.getContents().newline();
        final TextComponent pageNumberComponent = (TextComponent)TextComponent.of("Page ", TextColor.YELLOW).append(TextComponent.of(String.valueOf(page), TextColor.GOLD)).append(TextComponent.of(" of ")).append(TextComponent.of(String.valueOf(pageCount), TextColor.GOLD));
        if (this.pageCommand != null) {
            final TextComponentProducer navProducer = new TextComponentProducer();
            if (page > 1) {
                final TextComponent prevComponent = (TextComponent)TextComponent.of("<<< ", TextColor.GOLD).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, this.pageCommand.replace("%page%", String.valueOf(page - 1)))).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, TextComponent.of("Click to navigate")));
                navProducer.append(prevComponent);
            }
            navProducer.append(pageNumberComponent);
            if (page < pageCount) {
                final TextComponent nextComponent = (TextComponent)TextComponent.of(" >>>", TextColor.GOLD).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, this.pageCommand.replace("%page%", String.valueOf(page + 1)))).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, TextComponent.of("Click to navigate")));
                navProducer.append(nextComponent);
            }
            this.getContents().append(this.centerAndBorder(navProducer.create()));
        }
        else {
            this.getContents().append(this.centerAndBorder(pageNumberComponent));
        }
        return super.create();
    }
    
    @Override
    public TextComponent create() {
        throw new IllegalStateException("Pagination components must be created with a page");
    }
    
    public static <T> PaginationBox fromStrings(final String header, @Nullable final String pageCommand, final Collection<T> lines, final Function<T, Component> adapt) {
        return fromComponents(header, pageCommand, Collections2.transform((Collection)lines, (Function)adapt));
    }
    
    public static PaginationBox fromStrings(final String header, @Nullable final String pageCommand, final Collection<String> lines) {
        return fromComponents(header, pageCommand, (Collection<Component>)lines.stream().map((java.util.function.Function<? super String, ?>)TextComponent::of).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public static PaginationBox fromComponents(final String header, @Nullable final String pageCommand, final Collection<Component> lines) {
        return new ListPaginationBox(header, pageCommand, lines);
    }
    
    private static class ListPaginationBox extends PaginationBox
    {
        private final List<Component> lines;
        
        ListPaginationBox(final String header, final String pageCommand, final Collection<Component> lines) {
            super(header, pageCommand);
            this.lines = (List<Component>)ImmutableList.copyOf((Collection)lines);
        }
        
        @Override
        public Component getComponent(final int number) {
            return this.lines.get(number);
        }
        
        @Override
        public int getComponentsSize() {
            return this.lines.size();
        }
    }
    
    public static class MergedPaginationBox extends PaginationBox
    {
        private final PaginationBox[] values;
        
        public MergedPaginationBox(final String header, final String pageCommand, final PaginationBox... values) {
            super(header, pageCommand);
            this.values = values;
        }
        
        @Override
        public Component getComponent(int number) {
            for (final PaginationBox box : this.values) {
                if (box != null) {
                    final int size = box.getComponentsSize();
                    if (size > number) {
                        return box.getComponent(number);
                    }
                    number -= size;
                }
            }
            return null;
        }
        
        @Override
        public int getComponentsSize() {
            int size = 0;
            for (final PaginationBox box : this.values) {
                if (box != null) {
                    size += box.getComponentsSize();
                }
            }
            return size;
        }
    }
}
