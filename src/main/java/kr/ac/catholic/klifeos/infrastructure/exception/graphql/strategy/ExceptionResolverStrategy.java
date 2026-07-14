package kr.ac.catholic.klifeos.infrastructure.exception.graphql.strategy;

import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;

public interface ExceptionResolverStrategy<T extends Throwable> {
    GraphQLError resolve(T ex, DataFetchingEnvironment env);

    Class<T> getExceptionClass();

    default GraphQLError handle(Throwable ex, DataFetchingEnvironment env) {
        if (getExceptionClass().isInstance(ex)) {
            return resolve(getExceptionClass().cast(ex), env);
        }
        return null;
    }
}