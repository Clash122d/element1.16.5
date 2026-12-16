// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.placeholder;

import ru.cwcode.tkach.minedi.processing.event.Event;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.processing.event.CustomMethodAnnotationEvent;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;

public class PlaceholderAnnotationProcessor extends EventProcessor<CustomMethodAnnotationEvent>
{
    private final PlaceholderAdapter placeholderAdapter;
    
    public PlaceholderAnnotationProcessor(final PlaceholderAdapter placeholderAdapter) {
        super(CustomMethodAnnotationEvent.class);
        this.placeholderAdapter = placeholderAdapter;
    }
    
    @Override
    public void process(final CustomMethodAnnotationEvent event, final DiApplication application) {
        if (!event.getAnnotation().annotationType().equals(Placeholder.class)) {
            return;
        }
        final Placeholder annotation = (Placeholder)event.getAnnotation();
        final String name = annotation.name();
        this.placeholderAdapter.register(event.getBean(), event.getMethod(), name);
    }
}
