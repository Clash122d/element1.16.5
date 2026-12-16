// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.preprocessor;

import java.util.Collection;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface PreprocessorHolder<C>
{
    Collection<ComponentPreprocessor<C>> preprocessors();
}
