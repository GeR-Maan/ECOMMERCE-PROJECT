package tms.c42onl.ecommerceproject.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import tms.c42onl.ecommerceproject.model.UserRole;
import tms.c42onl.ecommerceproject.service.RoleAccessService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductAccessControllerTest {

    @Mock
    private RoleAccessService roleAccessService;

    @Mock
    private HttpSession session;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private ProductAccessController controller;

    @Test
    void showCreateForm_whenSeller_returnsFormView() {
        when(session.getAttribute("userRole")).thenReturn(UserRole.SELLER);
        when(roleAccessService.canPublishProduct(UserRole.SELLER)).thenReturn(true);
        when(roleAccessService.isSeller(UserRole.SELLER)).thenReturn(true);
        when(roleAccessService.isBuyer(UserRole.SELLER)).thenReturn(false);

        Model model = new ExtendedModelMap();
        String view = controller.showCreateForm(session, response, model);

        assertEquals("product-create", view);
        assertEquals(true, model.getAttribute("canPublish"));
        verify(response, never()).setStatus(HttpServletResponse.SC_FORBIDDEN);
    }

    @Test
    void showCreateForm_whenBuyer_returnsForbidden() {
        when(session.getAttribute("userRole")).thenReturn(UserRole.BUYER);
        when(roleAccessService.canPublishProduct(UserRole.BUYER)).thenReturn(false);

        Model model = new ExtendedModelMap();
        String view = controller.showCreateForm(session, response, model);

        assertEquals("error/403", view);
        verify(response).setStatus(HttpServletResponse.SC_FORBIDDEN);
    }

    @Test
    void publishProduct_whenSeller_redirectsToProducts() {
        when(session.getAttribute("userRole")).thenReturn(UserRole.SELLER);
        when(roleAccessService.canPublishProduct(UserRole.SELLER)).thenReturn(true);

        String view = controller.publishProduct(session, response);

        assertEquals("redirect:/products", view);
        verify(response, never()).setStatus(HttpServletResponse.SC_FORBIDDEN);
    }

    @Test
    void publishProduct_whenBuyer_returnsForbidden() {
        when(session.getAttribute("userRole")).thenReturn(UserRole.BUYER);
        when(roleAccessService.canPublishProduct(UserRole.BUYER)).thenReturn(false);

        String view = controller.publishProduct(session, response);

        assertEquals("error/403", view);
        verify(response).setStatus(HttpServletResponse.SC_FORBIDDEN);
    }

    @Test
    void publishProduct_whenSessionIsNull_returnsForbidden() {
        when(roleAccessService.canPublishProduct(null)).thenReturn(false);

        String view = controller.publishProduct(null, response);

        assertEquals("error/403", view);
        verify(response).setStatus(HttpServletResponse.SC_FORBIDDEN);
    }
}