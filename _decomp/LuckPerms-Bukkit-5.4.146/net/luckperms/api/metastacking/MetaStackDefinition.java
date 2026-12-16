// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.metastacking;

import java.util.List;
import net.luckperms.api.query.OptionKey;

public interface MetaStackDefinition
{
    public static final OptionKey<MetaStackDefinition> PREFIX_STACK_KEY = OptionKey.of("prefixstack", MetaStackDefinition.class);
    public static final OptionKey<MetaStackDefinition> SUFFIX_STACK_KEY = OptionKey.of("suffixstack", MetaStackDefinition.class);
    
    List<MetaStackElement> getElements();
    
    DuplicateRemovalFunction getDuplicateRemovalFunction();
    
    String getStartSpacer();
    
    String getMiddleSpacer();
    
    String getEndSpacer();
}
