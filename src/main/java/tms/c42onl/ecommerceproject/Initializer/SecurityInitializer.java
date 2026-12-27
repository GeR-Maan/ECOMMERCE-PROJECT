package tms.c42onl.ecommerceproject.Initializer;

import org.jspecify.annotations.Nullable;
import org.springframework.security.web.context.AbstractSecurityWebApplicationInitializer;

public class SecurityInitializer extends AbstractSecurityWebApplicationInitializer {
    @Override
    protected @Nullable String getDispatcherWebApplicationContextSuffix() {
        return "dispatcher";
    }
}
