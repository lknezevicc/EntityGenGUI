package hr.lknezevic.entitygengui.service;

import hr.lknezevic.entitygen.core.config.UserConfig;
import hr.lknezevic.entitygen.core.model.Schema;
import hr.lknezevic.entitygen.core.model.Table;
import hr.lknezevic.entitygen.core.model.domain.Entity;
import hr.lknezevic.entitygen.core.wrapper.ConnectionProviderObject;

import java.util.List;

public interface ExtractionService {
    List<Schema> extractSchemas(ConnectionProviderObject cpo, UserConfig userConfig, String databaseProductName);
    List<Entity> convertToEntities(UserConfig userConfig, List<Table> tables);
    Entity convertToEntity(UserConfig userConfig, Table table);
}
