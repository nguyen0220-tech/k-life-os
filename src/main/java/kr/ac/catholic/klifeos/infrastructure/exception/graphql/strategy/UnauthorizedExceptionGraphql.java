package kr.ac.catholic.klifeos.infrastructure.exception.graphql.strategy;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import kr.ac.catholic.klifeos.core.exception.UnauthorizedException;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Component;

@Component
public class UnauthorizedExceptionGraphql implements ExceptionResolverStrategy<UnauthorizedException> {
    @Override
    public GraphQLError resolve(UnauthorizedException ex, DataFetchingEnvironment env) {
        return GraphqlErrorBuilder.newError()
                .errorType(ErrorType.UNAUTHORIZED)
                .message(ex.getMessage())
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }

    @Override
    public Class<UnauthorizedException> getExceptionClass() {
        return UnauthorizedException.class;
    }
}
