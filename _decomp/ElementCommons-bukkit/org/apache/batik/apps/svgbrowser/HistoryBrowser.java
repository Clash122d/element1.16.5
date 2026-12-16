// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.util.EventListener;
import java.util.EventObject;
import java.util.ArrayList;
import javax.swing.event.EventListenerList;

public class HistoryBrowser
{
    public static final int EXECUTING = 1;
    public static final int UNDOING = 2;
    public static final int REDOING = 3;
    public static final int IDLE = 4;
    protected EventListenerList eventListeners;
    protected ArrayList history;
    protected int currentCommandIndex;
    protected int historySize;
    protected int state;
    protected CommandController commandController;
    
    public HistoryBrowser(final CommandController commandController) {
        this.eventListeners = new EventListenerList();
        this.currentCommandIndex = -1;
        this.historySize = 1000;
        this.state = 4;
        this.history = new ArrayList();
        this.commandController = commandController;
    }
    
    public HistoryBrowser(final int historySize) {
        this.eventListeners = new EventListenerList();
        this.currentCommandIndex = -1;
        this.historySize = 1000;
        this.state = 4;
        this.history = new ArrayList();
        this.setHistorySize(historySize);
    }
    
    protected void setHistorySize(final int size) {
        this.historySize = size;
    }
    
    public void setCommandController(final CommandController newCommandController) {
        this.commandController = newCommandController;
    }
    
    public void addCommand(final UndoableCommand command) {
        final int n = this.history.size();
        for (int i = n - 1; i > this.currentCommandIndex; --i) {
            this.history.remove(i);
        }
        if (this.commandController != null) {
            this.commandController.execute(command);
        }
        else {
            this.state = 1;
            command.execute();
            this.state = 4;
        }
        this.history.add(command);
        this.currentCommandIndex = this.history.size() - 1;
        if (this.currentCommandIndex >= this.historySize) {
            this.history.remove(0);
            --this.currentCommandIndex;
        }
        this.fireExecutePerformed(new HistoryBrowserEvent(new CommandNamesInfo(command.getName(), this.getLastUndoableCommandName(), this.getLastRedoableCommandName())));
    }
    
    public void undo() {
        if (this.history.isEmpty() || this.currentCommandIndex < 0) {
            return;
        }
        final UndoableCommand command = this.history.get(this.currentCommandIndex);
        if (this.commandController != null) {
            this.commandController.undo(command);
        }
        else {
            this.state = 2;
            command.undo();
            this.state = 4;
        }
        --this.currentCommandIndex;
        this.fireUndoPerformed(new HistoryBrowserEvent(new CommandNamesInfo(command.getName(), this.getLastUndoableCommandName(), this.getLastRedoableCommandName())));
    }
    
    public void redo() {
        if (this.history.isEmpty() || this.currentCommandIndex == this.history.size() - 1) {
            return;
        }
        final UndoableCommand command = this.history.get(++this.currentCommandIndex);
        if (this.commandController != null) {
            this.commandController.redo(command);
        }
        else {
            this.state = 3;
            command.redo();
            this.state = 4;
        }
        this.fireRedoPerformed(new HistoryBrowserEvent(new CommandNamesInfo(command.getName(), this.getLastUndoableCommandName(), this.getLastRedoableCommandName())));
    }
    
    public void compoundUndo(final int undoNumber) {
        for (int i = 0; i < undoNumber; ++i) {
            this.undo();
        }
    }
    
    public void compoundRedo(final int redoNumber) {
        for (int i = 0; i < redoNumber; ++i) {
            this.redo();
        }
    }
    
    public String getLastUndoableCommandName() {
        if (this.history.isEmpty() || this.currentCommandIndex < 0) {
            return "";
        }
        return this.history.get(this.currentCommandIndex).getName();
    }
    
    public String getLastRedoableCommandName() {
        if (this.history.isEmpty() || this.currentCommandIndex == this.history.size() - 1) {
            return "";
        }
        return this.history.get(this.currentCommandIndex + 1).getName();
    }
    
    public void resetHistory() {
        this.history.clear();
        this.currentCommandIndex = -1;
        this.fireHistoryReset(new HistoryBrowserEvent(new Object()));
    }
    
    public int getState() {
        if (this.commandController != null) {
            return this.commandController.getState();
        }
        return this.state;
    }
    
    public void addListener(final HistoryBrowserListener listener) {
        this.eventListeners.add(HistoryBrowserListener.class, listener);
    }
    
    public void fireExecutePerformed(final HistoryBrowserEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == HistoryBrowserListener.class) {
                ((HistoryBrowserListener)listeners[i + 1]).executePerformed(event);
            }
        }
    }
    
    public void fireUndoPerformed(final HistoryBrowserEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == HistoryBrowserListener.class) {
                ((HistoryBrowserListener)listeners[i + 1]).undoPerformed(event);
            }
        }
    }
    
    public void fireRedoPerformed(final HistoryBrowserEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == HistoryBrowserListener.class) {
                ((HistoryBrowserListener)listeners[i + 1]).redoPerformed(event);
            }
        }
    }
    
    public void fireHistoryReset(final HistoryBrowserEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == HistoryBrowserListener.class) {
                ((HistoryBrowserListener)listeners[i + 1]).historyReset(event);
            }
        }
    }
    
    public void fireDoCompoundEdit(final HistoryBrowserEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == HistoryBrowserListener.class) {
                ((HistoryBrowserListener)listeners[i + 1]).doCompoundEdit(event);
            }
        }
    }
    
    public void fireCompoundEditPerformed(final HistoryBrowserEvent event) {
        final Object[] listeners = this.eventListeners.getListenerList();
        for (int length = listeners.length, i = 0; i < length; i += 2) {
            if (listeners[i] == HistoryBrowserListener.class) {
                ((HistoryBrowserListener)listeners[i + 1]).compoundEditPerformed(event);
            }
        }
    }
    
    public static class HistoryBrowserEvent extends EventObject
    {
        public HistoryBrowserEvent(final Object source) {
            super(source);
        }
    }
    
    public static class HistoryBrowserAdapter implements HistoryBrowserListener
    {
        @Override
        public void executePerformed(final HistoryBrowserEvent event) {
        }
        
        @Override
        public void undoPerformed(final HistoryBrowserEvent event) {
        }
        
        @Override
        public void redoPerformed(final HistoryBrowserEvent event) {
        }
        
        @Override
        public void historyReset(final HistoryBrowserEvent event) {
        }
        
        @Override
        public void compoundEditPerformed(final HistoryBrowserEvent event) {
        }
        
        @Override
        public void doCompoundEdit(final HistoryBrowserEvent event) {
        }
    }
    
    public static class CommandNamesInfo
    {
        private String lastUndoableCommandName;
        private String lastRedoableCommandName;
        private String commandName;
        
        public CommandNamesInfo(final String commandName, final String lastUndoableCommandName, final String lastRedoableCommandName) {
            this.lastUndoableCommandName = lastUndoableCommandName;
            this.lastRedoableCommandName = lastRedoableCommandName;
            this.commandName = commandName;
        }
        
        public String getLastRedoableCommandName() {
            return this.lastRedoableCommandName;
        }
        
        public String getLastUndoableCommandName() {
            return this.lastUndoableCommandName;
        }
        
        public String getCommandName() {
            return this.commandName;
        }
    }
    
    public static class DocumentCommandController implements CommandController
    {
        protected DOMViewerController controller;
        protected int state;
        
        public DocumentCommandController(final DOMViewerController controller) {
            this.state = 4;
            this.controller = controller;
        }
        
        @Override
        public void execute(final UndoableCommand command) {
            final Runnable r = new Runnable() {
                @Override
                public void run() {
                    DocumentCommandController.this.state = 1;
                    command.execute();
                    DocumentCommandController.this.state = 4;
                }
            };
            this.controller.performUpdate(r);
        }
        
        @Override
        public void undo(final UndoableCommand command) {
            final Runnable r = new Runnable() {
                @Override
                public void run() {
                    DocumentCommandController.this.state = 2;
                    command.undo();
                    DocumentCommandController.this.state = 4;
                }
            };
            this.controller.performUpdate(r);
        }
        
        @Override
        public void redo(final UndoableCommand command) {
            final Runnable r = new Runnable() {
                @Override
                public void run() {
                    DocumentCommandController.this.state = 3;
                    command.redo();
                    DocumentCommandController.this.state = 4;
                }
            };
            this.controller.performUpdate(r);
        }
        
        @Override
        public int getState() {
            return this.state;
        }
    }
    
    public interface CommandController
    {
        void execute(final UndoableCommand p0);
        
        void undo(final UndoableCommand p0);
        
        void redo(final UndoableCommand p0);
        
        int getState();
    }
    
    public interface HistoryBrowserListener extends EventListener
    {
        void executePerformed(final HistoryBrowserEvent p0);
        
        void undoPerformed(final HistoryBrowserEvent p0);
        
        void redoPerformed(final HistoryBrowserEvent p0);
        
        void historyReset(final HistoryBrowserEvent p0);
        
        void doCompoundEdit(final HistoryBrowserEvent p0);
        
        void compoundEditPerformed(final HistoryBrowserEvent p0);
    }
}
