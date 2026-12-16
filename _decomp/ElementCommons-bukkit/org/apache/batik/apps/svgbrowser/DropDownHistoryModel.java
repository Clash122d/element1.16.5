// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.util.Locale;
import java.util.Iterator;
import java.util.ArrayList;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.DropDownComponent;

public class DropDownHistoryModel implements DropDownComponent.ScrollablePopupMenuModel
{
    private static final String RESOURCES = "org.apache.batik.apps.svgbrowser.resources.DropDownHistoryModelMessages";
    private static ResourceBundle bundle;
    private static ResourceManager resources;
    protected ArrayList items;
    protected HistoryBrowserInterface historyBrowserInterface;
    protected DropDownComponent.ScrollablePopupMenu parent;
    
    public DropDownHistoryModel(final DropDownComponent.ScrollablePopupMenu parent, final HistoryBrowserInterface historyBrowserInterface) {
        this.items = new ArrayList();
        this.parent = parent;
        this.historyBrowserInterface = historyBrowserInterface;
        historyBrowserInterface.getHistoryBrowser().addListener(new HistoryBrowser.HistoryBrowserAdapter() {
            @Override
            public void historyReset(final HistoryBrowser.HistoryBrowserEvent event) {
                DropDownHistoryModel.this.clearAllScrollablePopupMenuItems("");
            }
        });
    }
    
    @Override
    public String getFooterText() {
        return "";
    }
    
    public DropDownComponent.ScrollablePopupMenuItem createItem(final String itemName) {
        return new DropDownComponent.DefaultScrollablePopupMenuItem(this.parent, itemName);
    }
    
    protected void addItem(final DropDownComponent.ScrollablePopupMenuItem item, final String details) {
        final int oldSize = this.items.size();
        this.items.add(0, item);
        this.parent.add(item, 0, oldSize, this.items.size());
        this.parent.fireItemsWereAdded(new DropDownComponent.ScrollablePopupMenuEvent(this.parent, 1, 1, details));
    }
    
    protected void removeItem(final DropDownComponent.ScrollablePopupMenuItem item, final String details) {
        final int oldSize = this.items.size();
        this.items.remove(item);
        this.parent.remove(item, oldSize, this.items.size());
        this.parent.fireItemsWereRemoved(new DropDownComponent.ScrollablePopupMenuEvent(this.parent, 2, 1, details));
    }
    
    protected boolean removeLastScrollablePopupMenuItem(final String details) {
        final int i = this.items.size() - 1;
        if (i >= 0) {
            final DropDownComponent.ScrollablePopupMenuItem item = this.items.get(i);
            this.removeItem(item, details);
            return true;
        }
        return false;
    }
    
    protected boolean removeFirstScrollablePopupMenuItem(final String details) {
        final Iterator iterator = this.items.iterator();
        if (iterator.hasNext()) {
            final Object item1 = iterator.next();
            final DropDownComponent.ScrollablePopupMenuItem item2 = (DropDownComponent.ScrollablePopupMenuItem)item1;
            this.removeItem(item2, details);
            return true;
        }
        return false;
    }
    
    protected void clearAllScrollablePopupMenuItems(final String details) {
        while (this.removeLastScrollablePopupMenuItem(details)) {}
    }
    
    @Override
    public void processItemClicked() {
    }
    
    @Override
    public void processBeforeShowed() {
        this.historyBrowserInterface.performCurrentCompoundCommand();
    }
    
    @Override
    public void processAfterShowed() {
    }
    
    static {
        DropDownHistoryModel.bundle = ResourceBundle.getBundle("org.apache.batik.apps.svgbrowser.resources.DropDownHistoryModelMessages", Locale.getDefault());
        DropDownHistoryModel.resources = new ResourceManager(DropDownHistoryModel.bundle);
    }
    
    public static class UndoPopUpMenuModel extends DropDownHistoryModel
    {
        protected static String UNDO_FOOTER_TEXT;
        protected static String UNDO_TOOLTIP_PREFIX;
        
        public UndoPopUpMenuModel(final DropDownComponent.ScrollablePopupMenu parent, final HistoryBrowserInterface historyBrowserInterface) {
            super(parent, historyBrowserInterface);
            this.init();
        }
        
        private void init() {
            this.historyBrowserInterface.getHistoryBrowser().addListener(new HistoryBrowser.HistoryBrowserAdapter() {
                @Override
                public void executePerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                    final HistoryBrowser.CommandNamesInfo info = (HistoryBrowser.CommandNamesInfo)event.getSource();
                    final String details = UndoPopUpMenuModel.UNDO_TOOLTIP_PREFIX + info.getLastUndoableCommandName();
                    UndoPopUpMenuModel.this.addItem(UndoPopUpMenuModel.this.createItem(info.getCommandName()), details);
                }
                
                @Override
                public void undoPerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                    final HistoryBrowser.CommandNamesInfo info = (HistoryBrowser.CommandNamesInfo)event.getSource();
                    final String details = UndoPopUpMenuModel.UNDO_TOOLTIP_PREFIX + info.getLastUndoableCommandName();
                    UndoPopUpMenuModel.this.removeFirstScrollablePopupMenuItem(details);
                }
                
                @Override
                public void redoPerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                    final HistoryBrowser.CommandNamesInfo info = (HistoryBrowser.CommandNamesInfo)event.getSource();
                    final String details = UndoPopUpMenuModel.UNDO_TOOLTIP_PREFIX + info.getLastUndoableCommandName();
                    UndoPopUpMenuModel.this.addItem(UndoPopUpMenuModel.this.createItem(info.getCommandName()), details);
                }
                
                @Override
                public void doCompoundEdit(final HistoryBrowser.HistoryBrowserEvent event) {
                    if (!UndoPopUpMenuModel.this.parent.isEnabled()) {
                        UndoPopUpMenuModel.this.parent.setEnabled(true);
                    }
                }
                
                @Override
                public void compoundEditPerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                }
            });
        }
        
        @Override
        public String getFooterText() {
            return UndoPopUpMenuModel.UNDO_FOOTER_TEXT;
        }
        
        @Override
        public void processItemClicked() {
            this.historyBrowserInterface.getHistoryBrowser().compoundUndo(this.parent.getSelectedItemsCount());
        }
        
        static {
            UndoPopUpMenuModel.UNDO_FOOTER_TEXT = DropDownHistoryModel.resources.getString("UndoModel.footerText");
            UndoPopUpMenuModel.UNDO_TOOLTIP_PREFIX = DropDownHistoryModel.resources.getString("UndoModel.tooltipPrefix");
        }
    }
    
    public static class RedoPopUpMenuModel extends DropDownHistoryModel
    {
        protected static String REDO_FOOTER_TEXT;
        protected static String REDO_TOOLTIP_PREFIX;
        
        public RedoPopUpMenuModel(final DropDownComponent.ScrollablePopupMenu parent, final HistoryBrowserInterface historyBrowserInterface) {
            super(parent, historyBrowserInterface);
            this.init();
        }
        
        private void init() {
            this.historyBrowserInterface.getHistoryBrowser().addListener(new HistoryBrowser.HistoryBrowserAdapter() {
                @Override
                public void executePerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                    final HistoryBrowser.CommandNamesInfo info = (HistoryBrowser.CommandNamesInfo)event.getSource();
                    final String details = RedoPopUpMenuModel.REDO_TOOLTIP_PREFIX + info.getLastRedoableCommandName();
                    RedoPopUpMenuModel.this.clearAllScrollablePopupMenuItems(details);
                }
                
                @Override
                public void undoPerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                    final HistoryBrowser.CommandNamesInfo info = (HistoryBrowser.CommandNamesInfo)event.getSource();
                    final String details = RedoPopUpMenuModel.REDO_TOOLTIP_PREFIX + info.getLastRedoableCommandName();
                    RedoPopUpMenuModel.this.addItem(RedoPopUpMenuModel.this.createItem(info.getCommandName()), details);
                }
                
                @Override
                public void redoPerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                    final HistoryBrowser.CommandNamesInfo info = (HistoryBrowser.CommandNamesInfo)event.getSource();
                    final String details = RedoPopUpMenuModel.REDO_TOOLTIP_PREFIX + info.getLastRedoableCommandName();
                    RedoPopUpMenuModel.this.removeFirstScrollablePopupMenuItem(details);
                }
                
                @Override
                public void doCompoundEdit(final HistoryBrowser.HistoryBrowserEvent event) {
                    if (RedoPopUpMenuModel.this.parent.isEnabled()) {
                        RedoPopUpMenuModel.this.parent.setEnabled(false);
                    }
                }
                
                @Override
                public void compoundEditPerformed(final HistoryBrowser.HistoryBrowserEvent event) {
                }
            });
        }
        
        @Override
        public String getFooterText() {
            return RedoPopUpMenuModel.REDO_FOOTER_TEXT;
        }
        
        @Override
        public void processItemClicked() {
            this.historyBrowserInterface.getHistoryBrowser().compoundRedo(this.parent.getSelectedItemsCount());
        }
        
        static {
            RedoPopUpMenuModel.REDO_FOOTER_TEXT = DropDownHistoryModel.resources.getString("RedoModel.footerText");
            RedoPopUpMenuModel.REDO_TOOLTIP_PREFIX = DropDownHistoryModel.resources.getString("RedoModel.tooltipPrefix");
        }
    }
}
