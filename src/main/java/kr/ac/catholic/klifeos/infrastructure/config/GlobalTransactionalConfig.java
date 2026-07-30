package kr.ac.catholic.klifeos.infrastructure.config;

import org.springframework.aop.Advisor;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.interceptor.MatchAlwaysTransactionAttributeSource;
import org.springframework.transaction.interceptor.TransactionInterceptor;

@Configuration
public class GlobalTransactionalConfig {

    @Bean
    public Advisor globalTransactionAdvisor(TransactionManager transactionManager) {

        // 1. Cấu hình tính năng Transaction
        MatchAlwaysTransactionAttributeSource source = new MatchAlwaysTransactionAttributeSource();
        TransactionInterceptor txInterceptor = new TransactionInterceptor(transactionManager, source);

        // 2. Chỉ định ĐỊA CHỈ những class sẽ bị bọc Transaction tự động
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        // Quét toàn bộ các hàm execute trong tất cả các class UseCaseImpl trong usecase
        pointcut.setExpression("execution(* kr.ac.catholic.klifeos.core.usecase..*UseCaseImpl.execute(..))");
        // 3. Trả về kết hợp giữa 1 và 2
        return new DefaultPointcutAdvisor(pointcut, txInterceptor);
    }
}
