package hr.lknezevic.entitygengui.service.impl;

import hr.lknezevic.entitygen.core.config.UserConfig;
import hr.lknezevic.entitygen.core.exceptions.unchecked.MetadataExtractionException;
import hr.lknezevic.entitygen.core.extractor.MetadataExtractor;
import hr.lknezevic.entitygen.core.extractor.MetadataExtractorFactory;
import hr.lknezevic.entitygen.core.model.Schema;
import hr.lknezevic.entitygen.core.model.Table;
import hr.lknezevic.entitygen.core.model.domain.Entity;
import hr.lknezevic.entitygen.core.providers.ConnectionProvider;
import hr.lknezevic.entitygen.core.providers.GuiConnectionProvider;
import hr.lknezevic.entitygen.core.utils.LoggingUtility;
import hr.lknezevic.entitygen.core.wrapper.ConnectionProviderObject;
import hr.lknezevic.entitygen.template.mapper.DefaultEntityModelMapper;
import hr.lknezevic.entitygengui.service.ExtractionService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ExtractionServiceImpl implements ExtractionService {

    public ExtractionServiceImpl() {}

    @Override
    public List<Schema> extractSchemas(ConnectionProviderObject cpo, UserConfig userConfig, String databaseProductName) {
        ConnectionProvider connectionProvider = new GuiConnectionProvider(cpo);

        try (Connection connection = connectionProvider.getConnection()) {
            MetadataExtractor extractor = MetadataExtractorFactory.getMetadataExtractor(userConfig, databaseProductName);
            return extractor.extractSchemas(connection);
        } catch (SQLException e) {
            LoggingUtility.error("Error extracting schemas: " + e.getMessage(), e);
            throw new MetadataExtractionException("Error extracting schemas: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Entity> convertToEntities(UserConfig userConfig, List<Table> tables) {
        return new DefaultEntityModelMapper(userConfig).mapEntities(tables);
    }

    @Override
    public Entity convertToEntity(UserConfig userConfig, Table table) {
        return new DefaultEntityModelMapper(userConfig).mapEntity(table);
    }
}
