// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms.LeadFormsUpdateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms.LeadFormsListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms.LeadFormsGetUploadURLQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms.LeadFormsGetLeadsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms.LeadFormsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms.LeadFormsDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms.LeadFormsCreateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class LeadForms extends AbstractAction
{
    public LeadForms(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("leadForms.create")
    public LeadFormsCreateQuery create(final UserActor actor, final Long groupId, final String name, final String title, final String description, final String questions, final String policyLinkUrl) {
        return new LeadFormsCreateQuery(this.getClient(), actor, groupId, name, title, description, questions, policyLinkUrl);
    }
    
    @ApiMethod("leadForms.create")
    public LeadFormsCreateQuery create(final UserActor actor) {
        return new LeadFormsCreateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("leadForms.delete")
    public LeadFormsDeleteQuery delete(final UserActor actor, final Long groupId, final Integer formId) {
        return new LeadFormsDeleteQuery(this.getClient(), actor, groupId, formId);
    }
    
    @ApiMethod("leadForms.delete")
    public LeadFormsDeleteQuery delete(final UserActor actor) {
        return new LeadFormsDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("leadForms.get")
    public LeadFormsGetQuery get(final UserActor actor, final Long groupId, final Integer formId) {
        return new LeadFormsGetQuery(this.getClient(), actor, groupId, formId);
    }
    
    @ApiMethod("leadForms.get")
    public LeadFormsGetQuery get(final UserActor actor) {
        return new LeadFormsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("leadForms.getLeads")
    public LeadFormsGetLeadsQuery getLeads(final UserActor actor, final Long groupId, final Integer formId) {
        return new LeadFormsGetLeadsQuery(this.getClient(), actor, groupId, formId);
    }
    
    @ApiMethod("leadForms.getLeads")
    public LeadFormsGetLeadsQuery getLeads(final UserActor actor) {
        return new LeadFormsGetLeadsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("leadForms.getUploadURL")
    public LeadFormsGetUploadURLQuery getUploadURL(final UserActor actor) {
        return new LeadFormsGetUploadURLQuery(this.getClient(), actor);
    }
    
    @ApiMethod("leadForms.list")
    public LeadFormsListQuery list(final UserActor actor, final Long groupId) {
        return new LeadFormsListQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("leadForms.list")
    public LeadFormsListQuery list(final UserActor actor) {
        return new LeadFormsListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("leadForms.update")
    public LeadFormsUpdateQuery update(final UserActor actor, final Long groupId, final Integer formId, final String name, final String title, final String description, final String questions, final String policyLinkUrl) {
        return new LeadFormsUpdateQuery(this.getClient(), actor, groupId, formId, name, title, description, questions, policyLinkUrl);
    }
    
    @ApiMethod("leadForms.update")
    public LeadFormsUpdateQuery update(final UserActor actor) {
        return new LeadFormsUpdateQuery(this.getClient(), actor);
    }
}
