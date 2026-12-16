// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.event;

record ComponentPreRegisteredEvent(Class<?> component) implements Event {
    @Override
    public String toString() {
        return "ComponentPreRegisteredEvent{component=" + this.component.getSimpleName();
    }
}
