package kr.ac.catholic.klifeos.infrastructure.exception.graphql.strategy;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Component;

@Component
public class IllegalArgumentExceptionGraphql implements ExceptionResolverStrategy<IllegalArgumentException> {
    @Override
    public GraphQLError resolve(IllegalArgumentException ex, DataFetchingEnvironment env) {
        return GraphqlErrorBuilder.newError()
                .errorType(ErrorType.BAD_REQUEST)
                .message(ex.getMessage())
                .path(env.getExecutionStepInfo().getPath())
                .build();
    }

    @Override
    public Class<IllegalArgumentException> getExceptionClass() {
        return IllegalArgumentException.class;
    }

}
