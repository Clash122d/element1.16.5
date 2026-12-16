// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import ru.cwcode.tkach.minedi.processing.event.ApplicationEvent;
import ru.cwcode.tkach.config.base.Config;

record ConfigReloadEvent<C extends Config<C>>(C config) implements ApplicationEvent {}
