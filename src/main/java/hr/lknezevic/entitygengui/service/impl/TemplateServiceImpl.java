package hr.lknezevic.entitygengui.service.impl;

import hr.lknezevic.entitygen.core.config.UserConfig;
import hr.lknezevic.entitygen.core.enums.ComponentType;
import hr.lknezevic.entitygen.core.model.domain.Entity;
import hr.lknezevic.entitygen.template.helper.TemplateRunnerHelper;
import hr.lknezevic.entitygengui.service.TemplateService;

import java.util.List;

public class TemplateServiceImpl implements TemplateService {

    public TemplateServiceImpl() {}

    @Override
    public String generateComponentForTable(ComponentType componentType, UserConfig userConfig, Entity targetEntity, List<Entity> allEntities) {
        TemplateRunnerHelper templateRunnerHelper = new TemplateRunnerHelper(userConfig);
        templateRunnerHelper.setEntityByClassName(allEntities);
        return templateRunnerHelper.generateComponent(componentType, targetEntity);
    }

}
