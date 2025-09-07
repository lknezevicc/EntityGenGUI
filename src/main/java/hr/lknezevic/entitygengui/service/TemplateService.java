package hr.lknezevic.entitygengui.service;

import hr.lknezevic.entitygen.core.config.UserConfig;
import hr.lknezevic.entitygen.core.enums.ComponentType;
import hr.lknezevic.entitygen.core.model.domain.Entity;

import java.util.List;

public interface TemplateService {
    String generateComponentForTable(ComponentType componentType, UserConfig userConfig, Entity targetEntity, List<Entity> allEntities);
}
