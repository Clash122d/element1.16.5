// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.processor;

import ru.cwcode.cwutils.scheduler.VoidScheduler;
import ru.cwcode.tkach.minedi.processing.event.Event;
import revxrsal.asm.BoundMethodCaller;
import java.lang.reflect.Method;
import java.util.Objects;
import ru.cwcode.cwutils.scheduler.Scheduler;
import revxrsal.asm.MethodCaller;
import ru.cwcode.cwutils.scheduler.annotationRepeatable.Repeat;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.extension.paper.PaperExtension;
import ru.cwcode.tkach.minedi.processing.event.CustomMethodAnnotationEvent;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;

public class RepeatableAnnotationProcessor extends EventProcessor<CustomMethodAnnotationEvent>
{
    private final PaperExtension extension;
    
    public RepeatableAnnotationProcessor(final PaperExtension extension) {
        super(CustomMethodAnnotationEvent.class);
        this.extension = extension;
    }
    
    @Override
    public void process(final CustomMethodAnnotationEvent event, final DiApplication application) {
        if (!event.getAnnotation().annotationType().equals(Repeat.class)) {
            return;
        }
        final Repeat annotation = (Repeat)event.getAnnotation();
        final Method method = event.getMethod();
        method.setAccessible(true);
        final BoundMethodCaller boundMethodCaller = MethodCaller.wrap(method).bindTo(event.getBean());
        this.extension.addDelayedTask(() -> {
            Scheduler.create().async(annotation.async()).infinite();
            Objects.requireNonNull(boundMethodCaller);
            final Object o;
            ((VoidScheduler)o).perform(() -> rec$.call(new Object[0])).register(this.extension.getPlugin(), annotation.delay());
        });
    }
}
