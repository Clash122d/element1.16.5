// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.convertor;

import java.util.List;
import java.io.File;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorResult;

public interface IConvertor
{
    ConvertorResult convert();
    
    ConvertorResult convert(final File p0);
    
    List<String> prepareLines(final List<String> p0);
}
