package GymPackage;

import com.Membership.controller.GymPackageController;
import com.Membership.entity.GymPackage;
import com.Membership.service.GymPackageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;

class GymPackageControllerTest {

    private MockMvc mockMvc;

    @Mock
    private GymPackageService gymPackageService;

    @InjectMocks
    private GymPackageController gymPackageController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(gymPackageController).build();
    }

    @Test
    void testCreatePackage() throws Exception {
        GymPackage gymPackage = new GymPackage();
        when(gymPackageService.createPackage(any())).thenReturn(gymPackage);

        mockMvc.perform(post("/packages/admin/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(gymPackage)))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllPackages() throws Exception {
        when(gymPackageService.getAllPackages()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/packages/member-admin/all"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetPackageById() throws Exception {
        GymPackage gymPackage = new GymPackage();
        when(gymPackageService.getPackageById(1L)).thenReturn(gymPackage);

        mockMvc.perform(get("/packages/admin/1"))
                .andExpect(status().isOk());
    }
}