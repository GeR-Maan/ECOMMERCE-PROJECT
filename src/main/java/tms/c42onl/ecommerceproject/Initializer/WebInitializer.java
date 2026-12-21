package tms.c42onl.ecommerceproject.Initializer;

import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;
import tms.c42onl.ecommerceproject.config.HibernateConfiguration;
import tms.c42onl.ecommerceproject.config.SecurityConfiguration;
import tms.c42onl.ecommerceproject.config.WebConfiguration;

public class WebInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{ HibernateConfiguration.class,
                SecurityConfiguration.class, WebConfiguration.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }
}
