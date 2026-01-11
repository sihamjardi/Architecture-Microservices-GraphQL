package ma.siham.bankgraphql.exception;

import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;
import graphql.language.SourceLocation;
import graphql.ErrorClassification;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Gestionnaire global des erreurs GraphQL
 * Intercepte toutes les exceptions et retourne un message clair au client
 */
@Component
public class GraphQLGlobalExceptionHandler extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {

        return new GraphQLError() {

            // Message d'erreur envoyé au client GraphQL
            @Override
            public String getMessage() {
                return ex.getMessage();
            }

            // Localisation de l'erreur dans la requête (optionnel)
            @Override
            public List<SourceLocation> getLocations() {
                return null;
            }

            // Type d'erreur (optionnel)
            @Override
            public ErrorClassification getErrorType() {
                return null;
            }
        };
    }
}
