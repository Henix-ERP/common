package com.henix_erp.common.tenant;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonCompanyIdConfig {

    @Bean
    @ConditionalOnMissingBean
    public Jackson2ObjectMapperBuilderCustomizer customizeCompanyIdFilter() {
        return builder -> {
            builder.modules(new SimpleModule() {
                @Override
                public void setupModule(SetupContext context) {
                    super.setupModule(context);
                    context.addBeanSerializerModifier(new BeanSerializerModifier() {
                        @Override
                        public java.util.List<BeanPropertyWriter> changeProperties(
                                com.fasterxml.jackson.databind.SerializationConfig config,
                                com.fasterxml.jackson.databind.BeanDescription beanDesc,
                                java.util.List<BeanPropertyWriter> beanProperties) {

                            beanProperties.removeIf(writer ->
                                    writer.getName().equalsIgnoreCase("companyId"));
                            return beanProperties;
                        }
                    });
                }
            });
        };
    }
}
