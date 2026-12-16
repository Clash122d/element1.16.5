// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.SpringTasksInjector;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.executor.TaskListener;
import java.util.List;
import org.springframework.beans.factory.BeanFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.TasksInjector;
import java.util.concurrent.ExecutorService;

public final class WorkerOptions
{
    private int workers;
    private ExecutorService executorService;
    private TasksInjector tasksInjector;
    private BeanFactory beanFactory;
    private long taskTimeout;
    private List<TaskListener> listeners;
    
    private WorkerOptions() {
        this.workers = 1;
        this.listeners = new ArrayList<TaskListener>();
    }
    
    public static WorkerOptions defaults() {
        return new WorkerOptions();
    }
    
    public int getWorkers() {
        return this.workers;
    }
    
    public WorkerOptions workers(final int workers) {
        this.workers = workers;
        return this;
    }
    
    public BeanFactory getBeanFactory() {
        return this.beanFactory;
    }
    
    public WorkerOptions beanFactory(final BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
        if (beanFactory != null) {
            this.tasksInjector = new SpringTasksInjector(beanFactory);
        }
        return this;
    }
    
    public TasksInjector getTasksInjector() {
        return this.tasksInjector;
    }
    
    public ExecutorService getExecutorService() {
        return this.executorService;
    }
    
    public WorkerOptions executorService(final ExecutorService executorService) {
        this.executorService = executorService;
        return this;
    }
    
    public WorkerOptions taskTimeout(final long timeout, final TimeUnit unit) {
        this.taskTimeout = unit.toMillis(timeout);
        return this;
    }
    
    public long getTaskTimeout() {
        return this.taskTimeout;
    }
    
    public WorkerOptions addListener(final TaskListener listener) {
        this.listeners.add(listener);
        return this;
    }
    
    public List<TaskListener> getListeners() {
        return this.listeners;
    }
}
