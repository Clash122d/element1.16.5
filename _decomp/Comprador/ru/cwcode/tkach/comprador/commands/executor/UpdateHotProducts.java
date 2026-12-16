// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.commands.executor;

import ru.cwcode.tkach.comprador.service.HotItemsService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class UpdateHotProducts extends AutowiredExecutor
{
    private static HotItemsService hotItemsService;
    
    public void update() {
        UpdateHotProducts.hotItemsService.forceUpdate();
    }
}
