// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.commands.argument;

import java.util.function.Function;
import ru.cwcode.tkach.comprador.data.Category;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.tkach.comprador.config.BuyerCategoriesRepository;
import ru.cwcode.commands.Argument;

public class CategoryArg extends Argument
{
    private static BuyerCategoriesRepository categoriesRepository;
    
    public boolean valid(final String s) {
        return CategoryArg.categoriesRepository.get((Object)s).isPresent();
    }
    
    public Collection<String> completions(final Sender sender) {
        return CategoryArg.categoriesRepository.list().stream().map(Category::getKey).toList();
    }
    
    public String argumentName() {
        return "\u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f";
    }
    
    public Object map() {
        return CategoryArg.categoriesRepository.get((Object)this.raw).orElseThrow();
    }
}
