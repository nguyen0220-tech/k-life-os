package kr.ac.catholic.klifeos.infrastructure.config.usecase;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
        basePackages = "kr.ac.catholic.klifeos.core.feature",   // Trỏ Spring tới thư mục
        includeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = UseCase.class         // Chỉ định:class nào có gắn @UseCase đều biến thành Bean
        ))
public class UseCaseAutoConfig {
}
