// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.factory;

import java.util.Iterator;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

public class CommandEditorRegistry
{
    private final Map<Class<?>, CommandEditor> editors;
    private final Map<String, CommandEditor> editorsByName;
    private final Set<CommandEditor> globalEditors;
    
    public CommandEditorRegistry() {
        this.editors = new HashMap<Class<?>, CommandEditor>();
        this.editorsByName = new HashMap<String, CommandEditor>();
        this.globalEditors = new HashSet<CommandEditor>();
    }
    
    public void registerEditor(final Class<?> on, final CommandEditor editor) {
        this.editors.put(on, editor);
    }
    
    public void registerEditor(final String on, final CommandEditor editor) {
        this.editorsByName.put(on, editor);
    }
    
    public void registerGlobalEditor(final CommandEditor editor) {
        this.globalEditors.add(editor);
    }
    
    public CommandEditor.State apply(final Class<?> sectionClass, CommandEditor.State root) {
        for (final CommandEditor editor : this.globalEditors) {
            root = editor.edit(root);
        }
        final CommandEditor editorByName = this.editorsByName.get(root.getName());
        if (editorByName != null) {
            root = editorByName.edit(root);
        }
        CommandEditor editor = this.editors.get(sectionClass);
        if (editor != null) {
            root = editor.edit(root);
        }
        return root;
    }
}
