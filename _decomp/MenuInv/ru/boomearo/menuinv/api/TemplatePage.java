// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import java.util.List;
import ru.boomearo.menuinv.api.frames.PagedElementBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.BottomInventoryClickHandler;
import ru.boomearo.menuinv.api.icon.UpdateExceptionHandler;
import ru.boomearo.menuinv.api.icon.ClickExceptionHandler;

public interface TemplatePage
{
    String getName();
    
    PluginTemplatePages getPluginTemplatePages();
    
    MenuType getMenuType();
    
    TemplatePage setMenuType(final MenuType p0);
    
    InventoryTitleHandler getInventoryTitle();
    
    TemplatePage setInventoryTitle(final InventoryTitleHandler p0);
    
    InventoryReopenHandler getInventoryReopen();
    
    TemplatePage setInventoryReopen(final InventoryReopenHandler p0);
    
    ClickExceptionHandler getClickExceptionHandler();
    
    TemplatePage setClickExceptionHandler(final ClickExceptionHandler p0);
    
    UpdateExceptionHandler getUpdateExceptionHandler();
    
    TemplatePage setUpdateExceptionHandler(final UpdateExceptionHandler p0);
    
    InventoryCloseHandler getInventoryCloseHandler();
    
    TemplatePage setInventoryCloseHandler(final InventoryCloseHandler p0);
    
    TemplatePage setBottomInventoryClickHandler(final BottomInventoryClickHandler p0);
    
    Delayable<InventoryPage> getGlobalUpdateDelay();
    
    TemplatePage setGlobalUpdateDelay(final Delayable<InventoryPage> p0);
    
    TemplatePage setIcon(final int p0, final ElementBuilder p1);
    
    TemplatePage setImmutableIcon(final int p0, final ElementBuilder p1);
    
    TemplatePage setPagedIcons(final String p0, final InventoryLocation p1, final int p2, final int p3, final PagedElementBuilder p4);
    
    TemplatePage setPagedIcons(final String p0, final InventoryLocation p1, final InventoryLocation p2, final PagedElementBuilder p3);
    
    TemplatePage setPagedIconsIngredients(final String p0, final char p1, final char p2, final PagedElementBuilder p3);
    
    TemplatePage setImmutablePagedIcons(final String p0, final InventoryLocation p1, final int p2, final int p3, final PagedElementBuilder p4);
    
    TemplatePage setImmutablePagedIcons(final String p0, final InventoryLocation p1, final InventoryLocation p2, final PagedElementBuilder p3);
    
    TemplatePage setImmutablePagedIconsIngredients(final String p0, final char p1, final char p2, final PagedElementBuilder p3);
    
    TemplatePage setBackground(final ElementBuilder p0);
    
    TemplatePage setImmutableBackground(final ElementBuilder p0);
    
    TemplatePage setStructure(final String... p0);
    
    TemplatePage setStructure(final List<String> p0);
    
    TemplatePage setIngredient(final char p0, final ElementBuilder p1);
    
    TemplatePage setImmutableIngredient(final char p0, final ElementBuilder p1);
}
